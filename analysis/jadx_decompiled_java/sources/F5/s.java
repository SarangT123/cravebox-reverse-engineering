package F5;

import java.util.Arrays;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class s implements l {

    /* renamed from: a, reason: collision with root package name */
    private char[] f1231a = d.f1210c.d();

    /* renamed from: b, reason: collision with root package name */
    private int f1232b;

    private final void d(int i6, int i7, String str) {
        byte b6;
        int length = str.length();
        while (i6 < length) {
            int iF = f(i7, 2);
            char cCharAt = str.charAt(i6);
            if (cCharAt >= z.a().length || (b6 = z.a()[cCharAt]) == 0) {
                int i8 = iF + 1;
                this.f1231a[iF] = cCharAt;
                i7 = i8;
                i6++;
            } else {
                if (b6 == 1) {
                    String str2 = z.b()[cCharAt];
                    kotlin.jvm.internal.m.c(str2);
                    int iF2 = f(iF, str2.length());
                    str2.getChars(0, str2.length(), this.f1231a, iF2);
                    i7 = iF2 + str2.length();
                    this.f1232b = i7;
                } else {
                    char[] cArr = this.f1231a;
                    cArr[iF] = '\\';
                    cArr[iF + 1] = (char) b6;
                    i7 = iF + 2;
                    this.f1232b = i7;
                }
                i6++;
            }
        }
        int iF3 = f(i7, 1);
        this.f1231a[iF3] = '\"';
        this.f1232b = iF3 + 1;
    }

    private final void e(int i6) {
        f(this.f1232b, i6);
    }

    private final int f(int i6, int i7) {
        int i8 = i7 + i6;
        char[] cArr = this.f1231a;
        if (cArr.length <= i8) {
            char[] cArrCopyOf = Arrays.copyOf(cArr, j5.d.c(i8, i6 * 2));
            kotlin.jvm.internal.m.e(cArrCopyOf, "copyOf(...)");
            this.f1231a = cArrCopyOf;
        }
        return i6;
    }

    @Override // F5.l
    public void a(char c6) {
        e(1);
        char[] cArr = this.f1231a;
        int i6 = this.f1232b;
        this.f1232b = i6 + 1;
        cArr[i6] = c6;
    }

    @Override // F5.l
    public void b(String text) {
        kotlin.jvm.internal.m.f(text, "text");
        e(text.length() + 2);
        char[] cArr = this.f1231a;
        int i6 = this.f1232b;
        int i7 = i6 + 1;
        cArr[i6] = '\"';
        int length = text.length();
        text.getChars(0, length, cArr, i7);
        int i8 = length + i7;
        for (int i9 = i7; i9 < i8; i9++) {
            char c6 = cArr[i9];
            if (c6 < z.a().length && z.a()[c6] != 0) {
                d(i9 - i7, i9, text);
                return;
            }
        }
        cArr[i8] = '\"';
        this.f1232b = i8 + 1;
    }

    @Override // F5.l
    public void c(String text) {
        kotlin.jvm.internal.m.f(text, "text");
        int length = text.length();
        if (length == 0) {
            return;
        }
        e(length);
        text.getChars(0, text.length(), this.f1231a, this.f1232b);
        this.f1232b += length;
    }

    public void g() {
        d.f1210c.c(this.f1231a);
    }

    public String toString() {
        return new String(this.f1231a, 0, this.f1232b);
    }

    @Override // F5.l
    public void writeLong(long j6) {
        c(String.valueOf(j6));
    }
}
