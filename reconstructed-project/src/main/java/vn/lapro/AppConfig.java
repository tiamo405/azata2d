package vn.lapro;

import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.util.Hashtable;
import java.util.Vector;

/**
 * Reads /config.conf (packed into the JAR from src/main/resources) once: "key = value" lines, '#' comments, UTF-8.
 * A missing file, key or empty value falls back to the default passed by the caller, so the client still runs
 * with the original built-in values. CLDC 1.1 has no Properties/BufferedReader, hence the manual parsing.
 */
public final class AppConfig {
    private static Hashtable values;

    private AppConfig() {
    }

    public static String get(String key, String def) {
        String v = (String) load().get(key);
        return v == null || v.length() == 0 ? def : v;
    }

    /** URL for one LAPRO backend call (msgType): "upxu.<msgType>.url", else "upxu.url", else http://upxu.net. */
    public static String upxu(String msgType) {
        return get("upxu." + msgType + ".url", get("upxu.url", "http://upxu.net"));
    }

    /** Comma-separated list; returns def when the key is missing. */
    public static String[] list(String key, String[] def) {
        String v = get(key, null);
        return v == null ? def : split(v);
    }

    /** Comma-separated integers; returns def when the key is missing or any item is not a number. */
    public static int[] ints(String key, int[] def) {
        String[] items = list(key, null);
        if (items == null) {
            return def;
        }
        int[] out = new int[items.length];
        try {
            for (int i = 0; i < items.length; i++) {
                out[i] = Integer.parseInt(items[i]);
            }
        } catch (NumberFormatException e) {
            return def;
        }
        return out;
    }

    private static synchronized Hashtable load() {
        if (values == null) {
            values = new Hashtable();
            InputStream in = null;
            try {
                // Our own class (not String) so the lookup uses the app's class loader on desktop JVMs/emulators too.
                in = new AppConfig().getClass().getResourceAsStream("/config.conf");
                if (in != null) {
                    ByteArrayOutputStream buf = new ByteArrayOutputStream();
                    int b;
                    while ((b = in.read()) != -1) {
                        buf.write(b);
                    }
                    parse(new String(buf.toByteArray(), "UTF-8"), values);
                }
            } catch (Exception e) {
                // unreadable config: keep the built-in defaults
            } finally {
                if (in != null) {
                    try {
                        in.close();
                    } catch (Exception e) {
                    }
                }
            }
        }
        return values;
    }

    static void parse(String text, Hashtable out) {
        if (text.length() > 0 && text.charAt(0) == '﻿') {
            text = text.substring(1);
        }
        int start = 0;
        while (start < text.length()) {
            int end = text.indexOf('\n', start);
            if (end < 0) {
                end = text.length();
            }
            String line = text.substring(start, end).trim();
            start = end + 1;
            int eq = line.indexOf('=');
            if (line.length() > 0 && line.charAt(0) != '#' && eq > 0) {
                out.put(line.substring(0, eq).trim(), line.substring(eq + 1).trim());
            }
        }
    }

    static String[] split(String v) {
        Vector parts = new Vector();
        int start = 0;
        while (true) {
            int comma = v.indexOf(',', start);
            String item = (comma < 0 ? v.substring(start) : v.substring(start, comma)).trim();
            if (item.length() > 0) {
                parts.addElement(item);
            }
            if (comma < 0) {
                break;
            }
            start = comma + 1;
        }
        String[] out = new String[parts.size()];
        parts.copyInto(out);
        return out;
    }
}
