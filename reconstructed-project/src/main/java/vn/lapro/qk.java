package vn.lapro;

import java.util.Vector;

public final class qk {
    public Vector Q = new Vector();

    public qk() {
    }

    public qk(lb var1) throws kd {
        this();
        if (var1.R() != '[') {
            throw var1.v("A JSONArray text must start with '['");
        } else if (var1.R() != ']') {
            var1.L();

            while (true) {
                if (var1.R() == ',') {
                    var1.L();
                    this.Q.addElement(null);
                } else {
                    var1.L();
                    this.Q.addElement(var1.Z());
                }

                switch (var1.R()) {
                    case ',':
                    case ';':
                        if (var1.R() == ']') {
                            return;
                        }

                        var1.L();
                        break;
                    case ']':
                        return;
                    default:
                        throw var1.v("Expected a ',' or ']'");
                }
            }
        }
    }

    public qk(String var1) throws kd {
        this(new lb(var1));
    }

    public final Object h(int var1) throws kd {
        Object var2;
        if ((var2 = this.y(var1)) == null) {
            throw new kd("JSONArray[" + var1 + "] not found.");
        } else {
            return var2;
        }
    }

    public final t6 V(int var1) throws kd {
        Object var2;
        if ((var2 = this.h(var1)) instanceof t6) {
            return (t6)var2;
        } else {
            throw new kd("JSONArray[" + var1 + "] is not a JSONObject.");
        }
    }

    public final String P(int var1) throws kd {
        return this.h(var1).toString();
    }

    private String z(String var1) throws kd {
        int var2 = this.Q.size();
        StringBuffer var3 = new StringBuffer();

        for (int var4 = 0; var4 < var2; var4++) {
            if (var4 > 0) {
                var3.append(var1);
            }

            var3.append(t6.y(this.Q.elementAt(var4)));
        }

        return var3.toString();
    }

    public final Object y(int var1) {
        return var1 >= 0 && var1 < this.Q.size() ? this.Q.elementAt(var1) : null;
    }

    public final qk k(int var1) {
        this.c(new Integer(var1));
        return this;
    }

    public final qk c(Object var1) {
        this.Q.addElement(var1);
        return this;
    }

    public final String toString() {
        try {
            return '[' + this.z(",") + ']';
        } catch (Exception var1) {
            return null;
        }
    }
}
