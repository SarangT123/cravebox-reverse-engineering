package V5;

import W5.C0432h;
import kotlin.jvm.internal.m;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public static final f f4917a = new f();

    private f() {
    }

    public final String a(int i6) {
        if (i6 < 1000 || i6 >= 5000) {
            return "Code must be in range [1000,5000): " + i6;
        }
        if ((1004 > i6 || 1006 < i6) && (1015 > i6 || 2999 < i6)) {
            return null;
        }
        return "Code " + i6 + " is reserved and may not be used.";
    }

    public final void b(C0432h.a cursor, byte[] key) {
        m.f(cursor, "cursor");
        m.f(key, "key");
        int length = key.length;
        int i6 = 0;
        do {
            byte[] bArr = cursor.f5299q;
            int i7 = cursor.f5300r;
            int i8 = cursor.f5301s;
            if (bArr != null) {
                while (i7 < i8) {
                    int i9 = i6 % length;
                    bArr[i7] = (byte) (bArr[i7] ^ key[i9]);
                    i7++;
                    i6 = i9 + 1;
                }
            }
        } while (cursor.h() != -1);
    }

    public final void c(int i6) {
        String strA = a(i6);
        if (strA == null) {
            return;
        }
        m.c(strA);
        throw new IllegalArgumentException(strA.toString());
    }
}
