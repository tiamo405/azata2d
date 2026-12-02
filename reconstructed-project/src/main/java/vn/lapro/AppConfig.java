package vn.lapro;

import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.util.Hashtable;

/** Reads key=value settings from /config.properties in the JAR (CLDC has no java.util.Properties). */
public final class AppConfig {
    private static Hashtable values;

    private AppConfig() {
    }

    public static synchronized String get(String key, String fallback) {
        if (values == null) {
            values = load();
        }
        String v = (String) values.get(key);
        return v == null || v.length() == 0 ? fallback : v;
    }

    /** URL setting: falls back when missing or not http(s). */
    public static String url(String key, String fallback) {
        String v = get(key, fallback);
        return v.startsWith("http://") || v.startsWith("https://") ? v : fallback;
    }

    static Hashtable parse(String text) {
        Hashtable out = new Hashtable();
        int start = 0;
        while (start <= text.length()) {
            int end = text.indexOf('\n', start);
            if (end < 0) {
                end = text.length();
            }
            String line = text.substring(start, end).trim();
            int eq = line.indexOf('=');
            if (line.length() > 0 && line.charAt(0) != '#' && eq > 0) {
                out.put(line.substring(0, eq).trim(), line.substring(eq + 1).trim());
            }
            start = end + 1;
        }
        return out;
    }

    private static Hashtable load() {
        InputStream in = null;
        try {
            // own class, not "".getClass(): the MIDlet JAR is only visible to the application's class loader
            in = AppConfig.class.getResourceAsStream("/config.properties");
            if (in == null) {
                return new Hashtable();
            }
            ByteArrayOutputStream buf = new ByteArrayOutputStream();
            int b;
            while ((b = in.read()) != -1) {
                buf.write(b);
            }
            return parse(new String(buf.toByteArray(), "UTF-8"));
        } catch (Exception e) {
            System.out.println("[config] cannot read /config.properties: " + e);
            return new Hashtable();
        } finally {
            try {
                if (in != null) {
                    in.close();
                }
            } catch (Exception e) {
            }
        }
    }
}
