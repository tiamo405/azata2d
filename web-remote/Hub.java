import com.sun.net.httpserver.HttpExchange;
import java.io.BufferedOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Base64;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Stream;

/**
 * One web page with many tabs: each tab is an emulator with its own home, so its own saved game account.
 * The emulators outlive the hub, and a restarted hub finds them again.
 */
public class Hub {
    /** process is null for an emulator that was started elsewhere and has the agent attached. */
    record Tab(int port, ProcessHandle process) {
        boolean running() {
            return process == null || process.isAlive();
        }
    }

    // shortcut: fixed cap, ~400 MB RAM per tab, raise on a machine with more memory
    static final int MAX_RUNNING = 10;
    static final Map<String, Tab> TABS = new TreeMap<>();  // guarded by Hub.class
    static final HttpClient HTTP = HttpClient.newBuilder().version(HttpClient.Version.HTTP_1_1).build();
    static String agentJar, emulator, game, passwordFile, agentLogin;
    static Path homes;

    /** args: port agentJar emulatorJar gameJar passwordFile loginFile homesDir [port of an attached emulator]... */
    public static void main(String[] a) throws IOException {
        agentJar = a[1];
        emulator = a[2];
        game = a[3];
        passwordFile = a[4];
        homes = Files.createDirectories(Path.of(a[6]));
        agentLogin = "Basic " + Base64.getEncoder().encodeToString(
                ("hub:" + Files.readString(Path.of(passwordFile)).trim()).getBytes(StandardCharsets.UTF_8));
        adopt();
        for (int i = 7; i < a.length; i++) {
            TABS.put("port-" + a[i], new Tab(Integer.parseInt(a[i]), null));
        }
        Login login = new Login(Path.of(a[5]));
        WebRemote.serve(Integer.parseInt(a[0]), login, Map.of(
                "/", WebRemote.page("/hub.html"), "/game.js", WebRemote.page("/game.js"),
                "/style.css", WebRemote.page("/style.css"), "/stream", Hub::stream, "/tabs", Hub::tabs, "/t/", Hub::tab,
                "/login", login::login, "/logout", login::logout));
    }

    /** Emulators that an earlier hub started: name and port are on their command line. */
    static void adopt() {
        Pattern mine = Pattern.compile("-Duser\\.home=" + Pattern.quote(homes + "/") + "([A-Za-z0-9_-]+)\n-javaagent:[^\n]*=(\\d+),");
        ProcessHandle.allProcesses().forEach(h -> {
            Matcher m = mine.matcher(String.join("\n", h.info().arguments().orElse(new String[0])));
            if (m.find()) {
                TABS.put(m.group(1), new Tab(Integer.parseInt(m.group(2)), h));
            }
        });
    }

    /** GET /tabs: one "running|attached|stopped name" per line. POST: "open name" or "close name". */
    static void tabs(HttpExchange ex) throws IOException {
        if ("GET".equals(ex.getRequestMethod())) {
            WebRemote.send(ex, 200, "text/plain; charset=utf-8", list().getBytes(StandardCharsets.UTF_8));
            return;
        }
        if (WebRemote.forged(ex)) {
            WebRemote.send(ex, 403, null, new byte[0]);
            return;
        }
        String[] p = new String(ex.getRequestBody().readNBytes(200), StandardCharsets.UTF_8).split(" ", 2);
        String error = p.length == 2 && p[1].matches("[A-Za-z0-9_-]{1,20}")
                ? change(p[0], p[1]) : "Tên tab chỉ gồm chữ không dấu, số, _ và -, tối đa 20 ký tự";
        WebRemote.send(ex, error == null ? 204 : 400, "text/plain; charset=utf-8",
                error == null ? new byte[0] : error.getBytes(StandardCharsets.UTF_8));
    }

    static synchronized String list() throws IOException {
        Map<String, String> state = new TreeMap<>();
        try (Stream<Path> saved = Files.list(homes)) {
            saved.filter(Files::isDirectory).forEach(d -> state.put(d.getFileName().toString(), "stopped"));
        }
        TABS.forEach((name, t) -> state.put(name, t.process() == null ? "attached" : t.running() ? "running" : "stopped"));
        StringBuilder out = new StringBuilder();
        state.forEach((name, s) -> out.append(s).append(' ').append(name).append('\n'));
        return out.toString();
    }

    /** Returns null, or the reason it was refused. */
    static synchronized String change(String action, String name) throws IOException {
        Tab tab = TABS.get(name);
        boolean running = tab != null && tab.running();
        if (action.equals("open")) {
            if (running) {
                return null;
            }
            if (TABS.values().stream().filter(t -> t.process() != null && t.running()).count() >= MAX_RUNNING) {
                return "Đã đủ " + MAX_RUNNING + " tab đang chạy, hãy tắt bớt";
            }
            TABS.put(name, start(name));
            return null;
        }
        if (action.equals("close") && running && tab.process() != null) {
            tab.process().destroy();
            // a hung emulator ignores the polite request
            CompletableFuture.delayedExecutor(3, TimeUnit.SECONDS).execute(tab.process()::destroyForcibly);
            return null;
        }
        return "Không tắt được tab này";
    }

    static Tab start(String name) throws IOException {
        Path home = Files.createDirectories(homes.resolve(name));
        int port;
        try (ServerSocket free = new ServerSocket(0)) {
            port = free.getLocalPort();
        }
        // setsid: Ctrl+C on the hub must not reach the games. -terminate: the screen goes away with its emulator.
        Process x = new ProcessBuilder("setsid", "Xvfb", "-displayfd", "1", "-terminate", "-screen", "0", "800x800x24",
                "-nolisten", "tcp").redirectError(ProcessBuilder.Redirect.DISCARD).start();
        ProcessBuilder b = new ProcessBuilder("setsid",
                Path.of(System.getProperty("java.home"), "bin", "java").toString(),
                "-Xmx400m", "-XX:+UseSerialGC", "-Dfile.encoding=UTF-8", "-Duser.home=" + home,  // the game reads its texts with the default charset
                "-javaagent:" + agentJar + "=" + port + "," + passwordFile, "-jar", emulator, "file://" + game);
        b.environment().put("DISPLAY", ":" + x.inputReader().readLine());
        return new Tab(port, b.redirectErrorStream(true).redirectOutput(home.resolve("log.txt").toFile()).start().toHandle());
    }

    /** POST /t/name/input goes to that tab's emulator. */
    static void tab(HttpExchange ex) throws IOException {
        String[] p = ex.getRequestURI().getPath().split("/");  // "", "t", name, "input"
        Tab tab = p.length == 4 && p[3].equals("input") ? find(p[2]) : null;
        if (tab == null || !tab.running()) {
            WebRemote.send(ex, 404, null, new byte[0]);
        } else if (WebRemote.forged(ex)) {
            WebRemote.send(ex, 403, null, new byte[0]);
        } else {
            int status = 502;  // still starting, or just closed
            try {
                status = ask(tab, "input", ex.getRequestBody().readNBytes(8192)).statusCode();
            } catch (IOException e) {
                // reported as 502
            }
            WebRemote.send(ex, status, null, new byte[0]);
        }
    }

    static synchronized Tab find(String name) {
        return TABS.get(name);
    }

    /**
     * GET /stream?a,b: the screens of these tabs, as they change, until the viewer leaves. Each frame is
     * name length (1 byte), name, ms since the start (4), PNG length (4), PNG. Length 0 means "still there".
     */
    static void stream(HttpExchange ex) throws IOException {
        String query = ex.getRequestURI().getQuery();
        ex.getResponseHeaders().set("Content-Type", "application/octet-stream");
        ex.getResponseHeaders().set("Cache-Control", "no-store");
        ex.sendResponseHeaders(200, 0);
        DataOutputStream out = new DataOutputStream(new BufferedOutputStream(ex.getResponseBody(), 1 << 16));
        long start = System.currentTimeMillis();
        AtomicBoolean gone = new AtomicBoolean();
        List<Thread> threads = new ArrayList<>();
        for (String name : new TreeSet<>(List.of((query == null ? "" : query).split(",")))) {
            Tab tab = find(name);
            if (tab != null) {
                Thread t = new Thread(() -> screen(name, tab, out, start, gone), "stream-" + name);
                t.setDaemon(true);
                t.start();
                threads.add(t);
            }
        }
        for (Thread t : threads) {
            try {
                t.join();
            } catch (InterruptedException e) {
                gone.set(true);
            }
        }
    }

    /** Asks for the next frame only after the last one is written, so a slow viewer skips frames. */
    static void screen(String name, Tab tab, DataOutputStream out, long start, AtomicBoolean gone) {
        String version = "";
        while (!gone.get() && tab.running()) {
            byte[] png = new byte[0];
            try {
                HttpResponse<byte[]> r = ask(tab, "frame?" + version, null);
                if (r.statusCode() == 200) {
                    png = r.body();
                    version = r.headers().firstValue("X-Version").orElse("");
                }
            } catch (IOException e) {  // still starting
                WebRemote.pause(500);
            }
            try {
                synchronized (out) {
                    out.writeByte(name.length());
                    out.writeBytes(name);
                    out.writeInt((int) (System.currentTimeMillis() - start));
                    out.writeInt(png.length);
                    out.write(png);
                    out.flush();
                }
            } catch (IOException e) {
                gone.set(true);
            }
        }
    }

    /** GET, or POST when there is a body. */
    static HttpResponse<byte[]> ask(Tab tab, String path, byte[] body) throws IOException {
        // a 200 character text takes the emulator 24 s to type
        HttpRequest.Builder request = HttpRequest.newBuilder(URI.create("http://127.0.0.1:" + tab.port() + "/" + path))
                .header("Authorization", agentLogin).timeout(Duration.ofSeconds(60));
        if (body != null) {
            request.header("X-Web-Remote", "1").POST(HttpRequest.BodyPublishers.ofByteArray(body));
        }
        try {
            return HTTP.send(request.build(), HttpResponse.BodyHandlers.ofByteArray());
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new IOException(e);
        }
    }
}
