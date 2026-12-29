import com.sun.net.httpserver.Authenticator;
import com.sun.net.httpserver.BasicAuthenticator;
import com.sun.net.httpserver.HttpContext;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpServer;
import java.awt.Component;
import java.awt.Container;
import java.awt.Frame;
import java.awt.event.KeyEvent;
import java.awt.event.MouseEvent;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executors;
import java.util.concurrent.FutureTask;
import javax.imageio.ImageIO;
import javax.swing.SwingUtilities;
import org.microemu.app.ui.swing.SwingDeviceComponent;
import org.microemu.device.j2se.J2SEMutableImage;

/** Java agent that serves the MicroEmulator game screen over HTTP and feeds mouse/keyboard input back into it. */
public class WebRemote {
    static final Map<String, Integer> KEYS = Map.of(
            "ArrowUp", KeyEvent.VK_UP, "ArrowDown", KeyEvent.VK_DOWN,
            "ArrowLeft", KeyEvent.VK_LEFT, "ArrowRight", KeyEvent.VK_RIGHT,
            "Enter", KeyEvent.VK_ENTER, "Backspace", KeyEvent.VK_BACK_SPACE,
            "F1", KeyEvent.VK_F1, "F2", KeyEvent.VK_F2);

    public static void premain(String args) throws IOException {
        agentmain(args);
    }

    /** args: "port,passwordFile" */
    public static void agentmain(String args) throws IOException {
        String[] a = args.split(",", 2);
        ImageIO.setUseCache(false);
        Authenticator auth = basic(a[1]);
        Map<String, HttpHandler> routes = Map.of(
                "/", page("/index.html"), "/game.js", page("/game.js"), "/style.css", page("/style.css"), "/frame", WebRemote::frame, "/input", WebRemote::input);
        // the server's thread inherits "daemon": otherwise it keeps an emulator that failed to start alive, as a black tab
        FutureTask<Void> start = new FutureTask<>(() -> {
            serve(Integer.parseInt(a[0]), auth, routes);
            return null;
        });
        Thread t = new Thread(start, "web-remote-start");
        t.setDaemon(true);
        t.start();
        try {
            start.get();
        } catch (InterruptedException | ExecutionException e) {
            throw new IOException(e);
        }
    }

    static void serve(int port, Authenticator auth, Map<String, HttpHandler> routes) throws IOException {
        // without this every small response waits ~40 ms on Nagle + delayed ACK
        System.setProperty("sun.net.httpserver.nodelay", "true");
        // loopback only: the login needs the HTTPS of the tunnel in front
        HttpServer server = HttpServer.create(new InetSocketAddress(InetAddress.getByName("127.0.0.1"), port), 0);
        routes.forEach((path, handler) -> handle(server, new HttpsFirst(auth), path, handler));
        // unbounded: every viewer holds a thread, and only after logging in
        server.setExecutor(Executors.newCachedThreadPool(r -> {
            Thread t = new Thread(r, "web-remote");
            t.setDaemon(true);
            return t;
        }));
        server.start();
        System.out.println("[WebRemote] http://127.0.0.1:" + port);
    }

    static Authenticator basic(String passwordFile) throws IOException {
        byte[] password = bytes(Files.readString(Path.of(passwordFile)).trim());
        if (password.length < 12) {
            throw new IllegalArgumentException("password in " + passwordFile + " must have at least 12 characters");
        }
        return new BasicAuthenticator("avatar") {
            @Override
            public boolean checkCredentials(String user, String pass) {
                return MessageDigest.isEqual(password, bytes(pass));
            }
        };
    }

    /** Behind a tunnel: go to HTTPS before asking, so the password never travels in clear text. */
    static class HttpsFirst extends Authenticator {
        final Authenticator next;

        HttpsFirst(Authenticator next) {
            this.next = next;
        }

        @Override
        public Result authenticate(HttpExchange ex) {
            String proto = ex.getRequestHeaders().getFirst("X-Forwarded-Proto");
            if ("http".equals(proto)) {
                ex.getResponseHeaders().set("Location",
                        "https://" + ex.getRequestHeaders().getFirst("Host") + ex.getRequestURI());
                return new Failure(308);
            }
            if ("https".equals(proto)) {
                ex.getResponseHeaders().set("Strict-Transport-Security", "max-age=31536000");
            }
            return next.authenticate(ex);
        }
    }

    static byte[] bytes(String s) {
        return s.getBytes(StandardCharsets.UTF_8);
    }

    /** Reads the page once: the JAR may be rebuilt while the game keeps running. */
    static HttpHandler page(String resource) throws IOException {
        try (InputStream in = WebRemote.class.getResourceAsStream(resource)) {
            byte[] page = in.readAllBytes();
            String type = resource.endsWith(".js") ? "text/javascript" : resource.endsWith(".css") ? "text/css" : "text/html";
            return ex -> send(ex, 200, type + "; charset=utf-8", page);
        }
    }

    /** A cross-site page cannot set this header, so it cannot reuse the viewer's saved login. */
    static boolean forged(HttpExchange ex) {
        return !"POST".equals(ex.getRequestMethod()) || !ex.getRequestHeaders().containsKey("X-Web-Remote");
    }

    static void handle(HttpServer server, Authenticator auth, String path, HttpHandler handler) {
        HttpContext context = server.createContext(path, ex -> {
            try {
                handler.handle(ex);
            } catch (RuntimeException e) {
                e.printStackTrace();
                send(ex, 400, null, new byte[0]);
            } finally {
                ex.close();
            }
        });
        context.setAuthenticator(auth);
    }

    static void send(HttpExchange ex, int status, String type, byte[] body) throws IOException {
        if (type != null) {
            ex.getResponseHeaders().set("Content-Type", type);
        }
        ex.getResponseHeaders().set("Cache-Control", "no-store");
        ex.getResponseHeaders().set("X-Frame-Options", "DENY");
        ex.sendResponseHeaders(status, body.length == 0 ? -1 : body.length);
        ex.getResponseBody().write(body);
    }

    /** GET /frame?<version>: waits until the screen differs from that version, 204 after 5 s without a change. */
    static void frame(HttpExchange ex) throws IOException {
        String known = ex.getRequestURI().getQuery();
        for (long end = System.currentTimeMillis() + 5000; System.currentTimeMillis() < end; pause(15)) {
            BufferedImage image = snapshot();
            if (image == null) {
                continue;
            }
            int[] pixels = image.getRGB(0, 0, image.getWidth(), image.getHeight(), null, 0, image.getWidth());
            String version = Integer.toString(Arrays.hashCode(pixels));
            if (!version.equals(known)) {
                ByteArrayOutputStream out = new ByteArrayOutputStream();
                ImageIO.write(image, "png", out);
                ex.getResponseHeaders().set("X-Version", version);
                send(ex, 200, "image/png", out.toByteArray());
                return;
            }
        }
        send(ex, 204, null, new byte[0]);
    }

    /** POST /input, one event per line: "down|move|up x y", "keydown|keyup name", "text ...". */
    static void input(HttpExchange ex) throws IOException {
        if (forged(ex)) {
            send(ex, 403, null, new byte[0]);
            return;
        }
        String body = new String(ex.getRequestBody().readNBytes(8192), StandardCharsets.UTF_8);
        SwingDeviceComponent device = device();
        if (device != null) {
            for (String line : body.split("\n")) {
                String[] p = line.split(" ", 2);
                switch (p[0]) {
                    case "down" -> { mouse(device, MouseEvent.MOUSE_PRESSED, p[1]); pause(60); }
                    case "move" -> mouse(device, MouseEvent.MOUSE_DRAGGED, p[1]);
                    case "up" -> mouse(device, MouseEvent.MOUSE_RELEASED, p[1]);
                    case "keydown" -> { key(device, KeyEvent.KEY_PRESSED, p[1]); pause(60); }
                    case "keyup" -> key(device, KeyEvent.KEY_RELEASED, p[1]);
                    case "text" -> {
                        for (char c : p[1].toCharArray()) {
                            key(device, KeyEvent.KEY_PRESSED, String.valueOf(c));
                            pause(60);  // the game polls its key flags once per tick
                            key(device, KeyEvent.KEY_RELEASED, String.valueOf(c));
                            pause(60);
                        }
                    }
                    default -> throw new IllegalArgumentException("unknown event " + p[0]);
                }
            }
        }
        send(ex, 204, null, new byte[0]);
    }

    static void mouse(SwingDeviceComponent device, int id, String xy) {
        String[] p = xy.split(" ");
        int x = Integer.parseInt(p[0]);
        int y = Integer.parseInt(p[1]);
        Component display = (Component) device.getDisplayComponent();
        SwingUtilities.invokeLater(() -> display.dispatchEvent(new MouseEvent(display, id, System.currentTimeMillis(),
                MouseEvent.BUTTON1_DOWN_MASK, x, y, 1, false, MouseEvent.BUTTON1)));
    }

    static void key(SwingDeviceComponent device, int id, String name) {
        Integer known = KEYS.get(name);
        if (known == null && name.length() != 1) {
            return;
        }
        char c = known == null ? name.charAt(0) : name.equals("Enter") ? '\n' : name.equals("Backspace") ? '\b'
                : KeyEvent.CHAR_UNDEFINED;
        int code = known == null ? KeyEvent.getExtendedKeyCodeForChar(c) : known;
        // modifiers stay 0: the emulator would paste this machine's clipboard on Ctrl+V
        KeyEvent event = new KeyEvent(device, id, System.currentTimeMillis(), 0, code, c);
        SwingUtilities.invokeLater(() -> {
            if (id == KeyEvent.KEY_PRESSED) {
                device.keyPressed(event);
            } else {
                device.keyReleased(event);
            }
        });
    }

    static BufferedImage snapshot() {
        SwingDeviceComponent device = device();
        J2SEMutableImage screen = device == null ? null
                : (J2SEMutableImage) device.getDisplayComponent().getDisplayImage();
        if (screen == null) {
            return null;
        }
        BufferedImage copy = new BufferedImage(screen.getWidth(), screen.getHeight(), BufferedImage.TYPE_INT_RGB);
        synchronized (screen) {  // same lock the emulator holds while painting
            copy.getGraphics().drawImage(screen.getImage(), 0, 0, null);
        }
        return copy;
    }

    static SwingDeviceComponent device() {
        for (Frame frame : Frame.getFrames()) {
            SwingDeviceComponent found = find(frame);
            if (found != null) {
                return found;
            }
        }
        return null;
    }

    static SwingDeviceComponent find(Container parent) {
        for (Component child : parent.getComponents()) {
            if (child instanceof SwingDeviceComponent) {
                return (SwingDeviceComponent) child;
            }
            SwingDeviceComponent found = child instanceof Container ? find((Container) child) : null;
            if (found != null) {
                return found;
            }
        }
        return null;
    }

    static void pause(long ms) {
        try {
            Thread.sleep(ms);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
