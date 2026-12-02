/*
 * Decompiled with CFR 0.152.
 */
package vn.lapro;

import vn.lapro.kd;
import vn.lapro.qk;
import vn.lapro.t6;

public final class lb {
    private int K = 0;
    private String E;

    public lb(String string) {
        this.E = string;
    }

    public final void L() {
        if (this.K > 0) {
            --this.K;
        }
    }

    public final char d() {
        lb lb2 = this;
        if (lb2.K < lb2.E.length()) {
            char c10 = this.E.charAt(this.K);
            ++this.K;
            return c10;
        }
        return '\u0000';
    }

    private String n(int n2) throws kd {
        int n3 = this.K;
        int n4 = n3 + n2;
        if (n4 >= this.E.length()) {
            throw this.v("Substring bounds error");
        }
        this.K += n2;
        return this.E.substring(n3, n4);
    }

    public final char R() throws kd {
        char c10;
        block4: while (true) {
            if ((c10 = this.d()) == '/') {
                switch (this.d()) {
                    case '*': {
                        while (true) {
                            if ((c10 = this.d()) == '\u0000') {
                                throw this.v("Unclosed comment.");
                            }
                            if (c10 != '*') continue;
                            if (this.d() == '/') continue block4;
                            this.L();
                        }
                    }
                    case '/': {
                        while ((c10 = this.d()) != '\n' && c10 != '\r' && c10 != '\u0000') {
                        }
                        continue block4;
                    }
                }
                this.L();
                return '/';
            }
            if (c10 == '#') {
                while ((c10 = this.d()) != '\n' && c10 != '\r' && c10 != '\u0000') {
                }
                continue;
            }
            if (c10 == '\u0000' || c10 > ' ') break;
        }
        return c10;
    }

    public final Object Z() throws kd {
        char c10 = this.R();
        switch (c10) {
            case '\"': 
            case '\'': {
                char c11 = c10;
                lb lb2 = this;
                StringBuffer stringBuffer = new StringBuffer();
                block30: while (true) {
                    char c12 = lb2.d();
                    switch (c12) {
                        case '\u0000': 
                        case '\n': 
                        case '\r': {
                            throw lb2.v("Unterminated string");
                        }
                        case '\\': {
                            c12 = lb2.d();
                            switch (c12) {
                                case 'b': {
                                    stringBuffer.append('\b');
                                    continue block30;
                                }
                                default: {
                                    stringBuffer.append(c12);
                                    continue block30;
                                }
                                case 'f': {
                                    stringBuffer.append('\f');
                                    continue block30;
                                }
                                case 'n': {
                                    stringBuffer.append('\n');
                                    continue block30;
                                }
                                case 'r': {
                                    stringBuffer.append('\r');
                                    continue block30;
                                }
                                case 't': {
                                    stringBuffer.append('\t');
                                    continue block30;
                                }
                                case 'u': {
                                    stringBuffer.append((char)Integer.parseInt(lb2.n(4), 16));
                                    continue block30;
                                }
                                case 'x': 
                            }
                            stringBuffer.append((char)Integer.parseInt(lb2.n(2), 16));
                            continue block30;
                        }
                    }
                    if (c12 == c11) {
                        return stringBuffer.toString();
                    }
                    stringBuffer.append(c12);
                }
            }
            case '[': {
                this.L();
                return new qk(this);
            }
            case '{': {
                this.L();
                return new t6(this);
            }
        }
        StringBuffer stringBuffer = new StringBuffer();
        char c13 = c10;
        while (c10 >= ' ' && ",:]}/\\\"[{;=#".indexOf(c10) < 0) {
            stringBuffer.append(c10);
            c10 = this.d();
        }
        this.L();
        String string = stringBuffer.toString().trim();
        if (string.equals("")) {
            throw this.v("Missing value.");
        }
        if (string.toLowerCase().equals("true")) {
            return t6.R;
        }
        if (string.toLowerCase().equals("false")) {
            return t6.i_Boolean;
        }
        if (string.toLowerCase().equals("null")) {
            return t6.Z;
        }
        if ((c13 < '0' || c13 > '9') && c13 != '.' && c13 != '-' && c13 != '+') {
            return string;
        }
        if (c13 != '0') {
            try {
                return Integer.valueOf(string);
            }
            catch (Exception exception) {
                try {
                    return new Long(Long.parseLong(string));
                }
                catch (Exception exception2) {
                    return string;
                }
            }
        }
        if (string.length() > 2 && (string.charAt(1) == 'x' || string.charAt(1) == 'X')) {
            try {
                return new Integer(Integer.parseInt(string.substring(2), 16));
            }
            catch (Exception exception) {
            }
        } else {
            try {
                return new Integer(Integer.parseInt(string, 8));
            }
            catch (Exception exception) {}
        }
        try {
            return Integer.valueOf(string);
        }
        catch (Exception exception) {
            try {
                return new Long(Long.parseLong(string));
            }
            catch (Exception exception3) {
                return string;
            }
        }
    }

    public final kd v(String string) {
        return new kd(string + this.toString());
    }

    public final String toString() {
        return " at character " + this.K + " of " + this.E;
    }

    private static Exception a(Exception exception) {
        return exception;
    }
}

