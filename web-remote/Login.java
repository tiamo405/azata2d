import com.sun.net.httpserver.Authenticator;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpPrincipal;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.Base64;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Login page of the hub: a session cookie, and a limit on wrong passwords. */
class Login extends Authenticator {
    static final long SESSION_MS = 7L * 24 * 3600 * 1000;
    static final int MAX_TRIES = 5;
    static final long LOCK_MS = 15L * 60 * 1000;

    /** Wrong passwords from one address, forgotten at "until". */
    record Tries(int count, long until) {}

    final byte[] user;
    final byte[] password;
    final HttpHandler page = WebRemote.page("/login.html");
    final Map<String, Long> sessions = new HashMap<>();  // token -> expiry, guarded by this
    final Map<String, Tries> tries = new HashMap<>();    // address -> wrong passwords, guarded by this

    /** The file holds "user password". */
    Login(Path file) throws IOException {
        String[] p = Files.readString(file).trim().split(" ", 2);
        if (p.length != 2 || p[1].length() < 8) {
            throw new IllegalArgumentException(file + " must hold: user password (at least 8 characters)");
        }
        user = WebRemote.bytes(p[0]);
        password = WebRemote.bytes(p[1]);
    }

    @Override
    public Result authenticate(HttpExchange ex) {
        String path = ex.getRequestURI().getPath();
        if (path.equals("/login") || valid(token(ex))) {
            return new Success(new HttpPrincipal("admin", "hub"));
        }
        if (path.equals("/")) {
            ex.getResponseHeaders().set("Location", "/login");
            return new Failure(303);
        }
        return new Failure(401);
    }

    synchronized boolean valid(String token) {
        sessions.values().removeIf(expiry -> expiry < System.currentTimeMillis());
        return sessions.containsKey(token);
    }

    static String token(HttpExchange ex) {
        for (String header : ex.getRequestHeaders().getOrDefault("Cookie", List.of())) {
            for (String c : header.split("; *")) {
                if (c.startsWith("session=")) {
                    return c.substring("session=".length());
                }
            }
        }
        return "";
    }

    /** GET: the page. POST "user\npassword": 204 with a cookie, 401 when wrong, 429 after too many tries. */
    void login(HttpExchange ex) throws IOException {
        if ("GET".equals(ex.getRequestMethod())) {
            page.handle(ex);
            return;
        }
        if (WebRemote.forged(ex)) {
            WebRemote.send(ex, 403, null, new byte[0]);
            return;
        }
        String[] p = new String(ex.getRequestBody().readNBytes(1000), StandardCharsets.UTF_8).split("\n", 2);
        int status = check(address(ex), WebRemote.bytes(p[0]), WebRemote.bytes(p.length == 2 ? p[1] : ""));
        if (status == 204) {
            byte[] random = new byte[32];
            new SecureRandom().nextBytes(random);
            String token = Base64.getUrlEncoder().withoutPadding().encodeToString(random);
            synchronized (this) {
                sessions.put(token, System.currentTimeMillis() + SESSION_MS);
            }
            cookie(ex, token, SESSION_MS / 1000);
        }
        WebRemote.send(ex, status, null, new byte[0]);
    }

    /** Locked addresses are refused even with the right password, so a guess never gets confirmed. */
    synchronized int check(String address, byte[] u, byte[] p) {
        long now = System.currentTimeMillis();
        tries.values().removeIf(t -> t.until() < now);
        int wrong = tries.getOrDefault(address, new Tries(0, 0)).count();
        if (wrong >= MAX_TRIES) {
            return 429;
        }
        if (MessageDigest.isEqual(user, u) & MessageDigest.isEqual(password, p)) {
            tries.remove(address);
            return 204;
        }
        tries.put(address, new Tries(wrong + 1, now + LOCK_MS));
        return 401;
    }

    /** Cloudflare overwrites this header, so a visitor cannot fake it. */
    static String address(HttpExchange ex) {
        String ip = ex.getRequestHeaders().getFirst("CF-Connecting-IP");
        if (ip == null) {
            return "local";
        }
        // one IPv6 customer owns at least a whole /64, so count that as one address
        // shortcut: many machines can still guess in parallel, use Cloudflare Access if that happens
        String[] groups = ip.split(":");
        return groups.length < 5 ? ip : String.join(":", groups[0], groups[1], groups[2], groups[3]);
    }

    void logout(HttpExchange ex) throws IOException {
        if (WebRemote.forged(ex)) {
            WebRemote.send(ex, 403, null, new byte[0]);
            return;
        }
        synchronized (this) {
            sessions.remove(token(ex));
        }
        cookie(ex, "", 0);
        WebRemote.send(ex, 204, null, new byte[0]);
    }

    static void cookie(HttpExchange ex, String token, long seconds) {
        boolean https = "https".equals(ex.getRequestHeaders().getFirst("X-Forwarded-Proto"));
        ex.getResponseHeaders().set("Set-Cookie", "session=" + token + "; Path=/; HttpOnly; SameSite=Lax; Max-Age="
                + seconds + (https ? "; Secure" : ""));
    }
}
