package F5;

import kotlin.KotlinNothingValueException;
import m5.AbstractC1715h;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class y extends w {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(String source) {
        super(source);
        kotlin.jvm.internal.m.f(source, "source");
    }

    @Override // F5.AbstractC0315a
    public byte C() {
        String strA = A();
        int iG = G();
        if (iG >= strA.length() || iG == -1) {
            return (byte) 10;
        }
        this.f1205a = iG;
        return AbstractC0316b.a(strA.charAt(iG));
    }

    @Override // F5.w, F5.AbstractC0315a
    public int G() {
        int i6;
        int iW = this.f1205a;
        if (iW == -1) {
            return iW;
        }
        String strA = A();
        while (iW < strA.length()) {
            char cCharAt = strA.charAt(iW);
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\t') {
                if (cCharAt != '/' || (i6 = iW + 1) >= strA.length()) {
                    break;
                }
                char cCharAt2 = strA.charAt(i6);
                if (cCharAt2 == '*') {
                    int iX = AbstractC1715h.X(strA, "*/", iW + 2, false, 4, null);
                    if (iX == -1) {
                        this.f1205a = strA.length();
                        AbstractC0315a.v(this, "Expected end of the block comment: \"*/\", but had EOF instead", 0, null, 6, null);
                        throw new KotlinNothingValueException();
                    }
                    iW = iX + 2;
                } else {
                    if (cCharAt2 != '/') {
                        break;
                    }
                    iW = AbstractC1715h.W(strA, '\n', iW + 2, false, 4, null);
                    iW = iW == -1 ? strA.length() : iW + 1;
                }
            }
        }
        this.f1205a = iW;
        return iW;
    }

    @Override // F5.w, F5.AbstractC0315a
    public boolean e() {
        int iG = G();
        if (iG >= A().length() || iG == -1) {
            return false;
        }
        return B(A().charAt(iG));
    }

    @Override // F5.w, F5.AbstractC0315a
    public byte j() {
        String strA = A();
        int iG = G();
        if (iG >= strA.length() || iG == -1) {
            return (byte) 10;
        }
        this.f1205a = iG + 1;
        return AbstractC0316b.a(strA.charAt(iG));
    }

    @Override // F5.w, F5.AbstractC0315a
    public void k(char c6) {
        String strA = A();
        int iG = G();
        if (iG >= strA.length() || iG == -1) {
            this.f1205a = -1;
            M(c6);
        }
        char cCharAt = strA.charAt(iG);
        this.f1205a = iG + 1;
        if (cCharAt == c6) {
            return;
        }
        M(c6);
    }
}
