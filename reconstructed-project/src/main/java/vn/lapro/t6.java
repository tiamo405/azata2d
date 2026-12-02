/*
 * Decompiled with CFR 0.152.
 */
package vn.lapro;

import java.util.Enumeration;

import java.util.Hashtable;
import vn.lapro.kd;
import vn.lapro.lb;
import vn.lapro.ml;
import vn.lapro.qk;
import vn.lapro.sh;

public final class t6 {
    public static Boolean R = Boolean.TRUE;
    public static Boolean i_Boolean = Boolean.FALSE;
    private Hashtable Y = new Hashtable();
    public static Object Z = new sh();

    public t6() {
    }

    public t6(lb lb2) throws kd {
        this();
        if (lb2.R() != '{') {
            throw lb2.v("A JSONObject text must begin with '{'");
        }
        block8: while (true) {
            char c10 = lb2.R();
            switch (c10) {
                case '\u0000': {
                    throw lb2.v("A JSONObject text must end with '}'");
                }
                case '}': {
                    return;
                }
            }
            lb2.L();
            String string = lb2.Z().toString();
            c10 = lb2.R();
            if (c10 == '=') {
                if (lb2.d() != '>') {
                    lb2.L();
                }
            } else if (c10 != ':') {
                throw lb2.v("Expected a ':' after a key");
            }
            this.g(string, lb2.Z());
            switch (lb2.R()) {
                case ',': 
                case ';': {
                    if (lb2.R() == '}') {
                        return;
                    }
                    lb2.L();
                    continue block8;
                }
                case '}': {
                    return;
                }
            }
            break;
        }
        throw lb2.v("Expected a ',' or '}'");
    }

    public t6(String string) throws kd {
        this(new lb(string));
    }

    private Object O_Object(String string) throws kd {
        Object object = this.J(string);
        if (object == null) {
            throw new kd("JSONObject[" + t6.O_String(string) + "] not found.");
        }
        return object;
    }

    public final boolean G(String string) throws kd {
        Object object = this.O_Object(string);
        if (!(object.equals(i_Boolean) || object instanceof String && ((String)object).toLowerCase().equals("false"))) {
            if (!(object.equals(R) || object instanceof String && ((String)object).toLowerCase().equals("true"))) {
                throw new kd("JSONObject[" + t6.O_String(string) + "] is not a Boolean.");
            }
            return true;
        }
        return false;
    }

    private double y(String string) throws kd {
        Object object = this.O_Object(string);
        if (object instanceof Byte) {
            return ((Byte)object).byteValue();
        }
        if (object instanceof Short) {
            return ((Short)object).shortValue();
        }
        if (object instanceof Integer) {
            return ((Integer)object).intValue();
        }
        if (object instanceof Long) {
            return ((Long)object).longValue();
        }
        if (object instanceof Float) {
            return ((Float)object).floatValue();
        }
        if (object instanceof Double) {
            return ((Double)object).doubleValue();
        }
        if (object instanceof String) {
            try {
                return Double.valueOf((String)object).doubleValue();
            }
            catch (Exception exception) {
                throw new kd("JSONObject[" + t6.O_String(string) + "] is not a number.");
            }
        }
        throw new kd("JSONObject[" + t6.O_String(string) + "] is not a number.");
    }

    public final int O(String string) throws kd {
        Object object = this.O_Object(string);
        if (object instanceof Byte) {
            return ((Byte)object).byteValue();
        }
        if (object instanceof Short) {
            return ((Short)object).shortValue();
        }
        if (object instanceof Integer) {
            return ((Integer)object).intValue();
        }
        if (object instanceof Long) {
            return (int)((Long)object).longValue();
        }
        if (object instanceof Float) {
            return (int)((Float)object).floatValue();
        }
        if (object instanceof Double) {
            return (int)((Double)object).doubleValue();
        }
        if (object instanceof String) {
            return (int)this.y(string);
        }
        throw new kd("JSONObject[" + t6.O_String(string) + "] is not a number.");
    }

    public final qk V(String string) throws kd {
        Object object = this.O_Object(string);
        if (object instanceof qk) {
            return (qk)object;
        }
        throw new kd("JSONObject[" + t6.O_String(string) + "] is not a JSONArray.");
    }

    public final t6 D(String string) throws kd {
        Object object = this.O_Object(string);
        if (object instanceof t6) {
            return (t6)object;
        }
        throw new kd("JSONObject[" + t6.O_String(string) + "] is not a JSONObject.");
    }

    public final long f(String string) throws kd {
        Object object = this.O_Object(string);
        if (object instanceof Byte) {
            return ((Byte)object).byteValue();
        }
        if (object instanceof Short) {
            return ((Short)object).shortValue();
        }
        if (object instanceof Integer) {
            return ((Integer)object).intValue();
        }
        if (object instanceof Long) {
            return ((Long)object).longValue();
        }
        if (object instanceof Float) {
            return (long)((Float)object).floatValue();
        }
        if (object instanceof Double) {
            return (long)((Double)object).doubleValue();
        }
        if (object instanceof String) {
            return (long)this.y(string);
        }
        throw new kd("JSONObject[" + t6.O_String(string) + "] is not a number.");
    }

    public final String Q(String string) throws kd {
        return this.O_Object(string).toString();
    }

    public final boolean V_boolean(String string) {
        return this.Y.containsKey(string);
    }

    private static String m(Object object) throws kd {
        if (object == null) {
            throw new kd("Null pointer");
        }
        t6.G(object);
        object = object.toString();
        if (((String)object).indexOf(46) > 0 && ((String)object).indexOf(101) < 0 && ((String)object).indexOf(69) < 0) {
            while (((String)object).endsWith("0")) {
                object = ((String)object).substring(0, ((String)object).length() - 1);
            }
            if (((String)object).endsWith(".")) {
                object = ((String)object).substring(0, ((String)object).length() - 1);
            }
        }
        return (String)object;
    }

    private Object J(String string) {
        if (string == null) {
            return null;
        }
        return this.Y.get(string);
    }

    public final long A(String string, long l10) {
        try {
            return this.f(string);
        }
        catch (Exception exception) {
            return 0L;
        }
    }

    public final String b(String key, String string) {
        Object object = this.J(key);
        if (object != null) {
            return object.toString();
        }
        return string;
    }

    public final t6 g(String string, boolean bl) throws kd {
        this.g(string, bl ? Boolean.TRUE : Boolean.FALSE);
        this.g(string, bl ? R : i_Boolean);
        return this;
    }

    public final t6 k(String string, int n2) throws kd {
        this.g(string, new Integer(n2));
        return this;
    }

    public final t6 t(String string, long l10) throws kd {
        this.g(string, new Long(l10));
        return this;
    }

    public final t6 g(String object, Object object2) throws kd {
        if (object == null) {
            throw new kd("Null key.");
        }
        if (object2 != null) {
            t6.G(object2);
            this.Y.put(object, object2);
        } else {
            this.Y.remove(object);
        }
        return this;
    }

    private static String O_String(String string) {
        if (string != null && string.length() != 0) {
            char c10 = '\u0000';
            int n2 = string.length();
            StringBuffer stringBuffer = new StringBuffer(n2 + 4);
            stringBuffer.append('\"');
            block9: for (int i2 = 0; i2 < n2; ++i2) {
                char c11 = c10;
                c10 = string.charAt(i2);
                switch (c10) {
                    case '\b': {
                        stringBuffer.append("\\b");
                        continue block9;
                    }
                    case '\t': {
                        stringBuffer.append("\\t");
                        continue block9;
                    }
                    case '\n': {
                        stringBuffer.append("\\n");
                        continue block9;
                    }
                    case '\f': {
                        stringBuffer.append("\\f");
                        continue block9;
                    }
                    case '\r': {
                        stringBuffer.append("\\r");
                        continue block9;
                    }
                    case '\"': 
                    case '\\': {
                        stringBuffer.append('\\');
                        stringBuffer.append(c10);
                        continue block9;
                    }
                    case '/': {
                        if (c11 == '<') {
                            stringBuffer.append('\\');
                        }
                        stringBuffer.append(c10);
                        continue block9;
                    }
                    default: {
                        if (c10 < ' ') {
                            String string2 = "000" + Integer.toHexString(c10);
                            stringBuffer.append("\\u" + string2.substring(string2.length() - 4));
                            continue block9;
                        }
                        stringBuffer.append(c10);
                    }
                }
            }
            stringBuffer.append('\"');
            return stringBuffer.toString();
        }
        return "\"\"";
    }

    private static void G(Object object) throws kd {
        if (object != null) {
            if (object instanceof Double) {
                if (((Double)object).isInfinite() || ((Double)object).isNaN()) {
                    throw new kd("JSON does not allow non-finite numbers");
                }
            } else if (object instanceof Float && (((Float)object).isInfinite() || ((Float)object).isNaN())) {
                throw new kd("JSON does not allow non-finite numbers.");
            }
        }
    }

    public final String toString() {
        try {
            Enumeration object = this.Y.keys();
            StringBuffer stringBuffer = new StringBuffer("{");
            while (object.hasMoreElements()) {
                if (stringBuffer.length() > 1) {
                    stringBuffer.append(',');
                }
                Object object2 = object.nextElement();
                stringBuffer.append(t6.O_String(object2.toString()));
                stringBuffer.append(':');
                stringBuffer.append(t6.y(this.Y.get(object2)));
            }
            stringBuffer.append('}');
            return stringBuffer.toString();
        }
        catch (Exception exception) {
            return null;
        }
    }

    public final String G(int n2) throws kd {
        return this.t(1, 0);
    }

    private String t(int n2, int n3) throws kd {
        t6 t62 = this;
        int n4 = t62.Y.size();
        if (n4 == 0) {
            return "{}";
        }
        Enumeration object = this.Y.keys();
        StringBuffer stringBuffer = new StringBuffer("{");
        int n5 = n3 + n2;
        if (n4 == 1) {
            Object object2 = object.nextElement();
            stringBuffer.append(t6.O_String(object2.toString()));
            stringBuffer.append(": ");
            stringBuffer.append(t6.M(this.Y.get(object2), n2, n3));
        } else {
            while (object.hasMoreElements()) {
                Object object3 = object.nextElement();
                if (stringBuffer.length() > 1) {
                    stringBuffer.append(",\n");
                } else {
                    stringBuffer.append('\n');
                }
                for (int i2 = 0; i2 < n5; ++i2) {
                    stringBuffer.append(' ');
                }
                stringBuffer.append(t6.O_String(object3.toString()));
                stringBuffer.append(": ");
                stringBuffer.append(t6.M(this.Y.get(object3), n2, n5));
            }
            if (stringBuffer.length() > 1) {
                stringBuffer.append('\n');
                for (int i3 = 0; i3 < n3; ++i3) {
                    stringBuffer.append(' ');
                }
            }
        }
        stringBuffer.append('}');
        return stringBuffer.toString();
    }

    static String y(Object object) throws kd {
        if (object == null || object.equals(null)) {
            return "null";
        }
        if (object instanceof ml) {
            try {
                object = ((ml)object).X();
            }
            catch (Exception exception) {
                throw new kd(exception);
            }
            if (object instanceof String) {
                return (String)object;
            }
            throw new kd("Bad value from toJSONString: " + object);
        }
        if (object instanceof Byte || object instanceof Short || object instanceof Integer || object instanceof Long) {
            return t6.m(object);
        }
        if (!(object instanceof Boolean || object instanceof t6 || object instanceof qk)) {
            return t6.O_String(object.toString());
        }
        return object.toString();
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    static String M(Object object, int n2, int n3) throws kd {
        Object object2;
        if (object == null) return "null";
        if (object.equals(null)) return "null";
        try {
            if (object instanceof ml && (object2 = ((ml)object).X()) instanceof String) {
                return (String)object2;
            }
        }
        catch (Exception exception) {}
        if (object instanceof Byte) return t6.m(object);
        if (object instanceof Short) return t6.m(object);
        if (object instanceof Integer) return t6.m(object);
        if (object instanceof Long) {
            return t6.m(object);
        }
        if (object instanceof Boolean) {
            return object.toString();
        }
        if (object instanceof t6) {
            return ((t6)object).t(n2, n3);
        }
        if (object instanceof qk) {
            object2 = object = (qk)object;
            int n4 = ((qk)object).Q.size();
            if (n4 == 0) {
                return "[]";
            }
            StringBuffer stringBuffer = new StringBuffer("[");
            if (n4 == 1) {
                stringBuffer.append(t6.M(((qk)object).Q.elementAt(0), n2, n3));
            } else {
                int n5;
                int n6 = n3 + n2;
                stringBuffer.append('\n');
                for (n5 = 0; n5 < n4; ++n5) {
                    if (n5 > 0) {
                        stringBuffer.append(",\n");
                    }
                    for (int i2 = 0; i2 < n6; ++i2) {
                        stringBuffer.append(' ');
                    }
                    stringBuffer.append(t6.M(((qk)object).Q.elementAt(n5), n2, n6));
                }
                stringBuffer.append('\n');
                for (n5 = 0; n5 < n3; ++n5) {
                    stringBuffer.append(' ');
                }
            }
            stringBuffer.append(']');
            return stringBuffer.toString();
        }
        String string = t6.O_String(object.toString());
        return string;
    }

    private static Exception a(Exception exception) {
        return exception;
    }
}

