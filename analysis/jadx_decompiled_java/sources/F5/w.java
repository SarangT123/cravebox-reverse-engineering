package F5;

import kotlin.KotlinNothingValueException;
import m5.AbstractC1715h;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class w extends AbstractC0315a {

    /* renamed from: e, reason: collision with root package name */
    private final String f1254e;

    public w(String source) {
        kotlin.jvm.internal.m.f(source, "source");
        this.f1254e = source;
    }

    @Override // F5.AbstractC0315a
    public int E(int i6) {
        if (i6 < A().length()) {
            return i6;
        }
        return -1;
    }

    @Override // F5.AbstractC0315a
    public int G() {
        char cCharAt;
        int i6 = this.f1205a;
        if (i6 == -1) {
            return i6;
        }
        String strA = A();
        while (i6 < strA.length() && ((cCharAt = strA.charAt(i6)) == ' ' || cCharAt == '\n' || cCharAt == '\r' || cCharAt == '\t')) {
            i6++;
        }
        this.f1205a = i6;
        return i6;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // F5.AbstractC0315a
    /* renamed from: O, reason: merged with bridge method [inline-methods] */
    public String A() {
        return this.f1254e;
    }

    @Override // F5.AbstractC0315a
    public boolean e() {
        int i6 = this.f1205a;
        if (i6 == -1) {
            return false;
        }
        String strA = A();
        while (i6 < strA.length()) {
            char cCharAt = strA.charAt(i6);
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\t') {
                this.f1205a = i6;
                return B(cCharAt);
            }
            i6++;
        }
        this.f1205a = i6;
        return false;
    }

    @Override // F5.AbstractC0315a
    public String i() {
        k('\"');
        int i6 = this.f1205a;
        int iW = AbstractC1715h.W(A(), '\"', i6, false, 4, null);
        if (iW == -1) {
            p();
            w((byte) 1, false);
            throw new KotlinNothingValueException();
        }
        for (int i7 = i6; i7 < iW; i7++) {
            if (A().charAt(i7) == '\\') {
                return o(A(), this.f1205a, i7);
            }
        }
        this.f1205a = iW + 1;
        String strSubstring = A().substring(i6, iW);
        kotlin.jvm.internal.m.e(strSubstring, "substring(...)");
        return strSubstring;
    }

    @Override // F5.AbstractC0315a
    public byte j() {
        String strA = A();
        int i6 = this.f1205a;
        while (i6 != -1 && i6 < strA.length()) {
            int i7 = i6 + 1;
            char cCharAt = strA.charAt(i6);
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\t') {
                this.f1205a = i7;
                return AbstractC0316b.a(cCharAt);
            }
            i6 = i7;
        }
        this.f1205a = strA.length();
        return (byte) 10;
    }

    @Override // F5.AbstractC0315a
    public void k(char c6) {
        if (this.f1205a == -1) {
            M(c6);
        }
        String strA = A();
        int i6 = this.f1205a;
        while (i6 < strA.length()) {
            int i7 = i6 + 1;
            char cCharAt = strA.charAt(i6);
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\t') {
                this.f1205a = i7;
                if (cCharAt == c6) {
                    return;
                } else {
                    M(c6);
                }
            }
            i6 = i7;
        }
        this.f1205a = -1;
        M(c6);
    }
}
