package X5;

import W5.B;
import kotlin.jvm.internal.m;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class c {
    public static final int a(int[] iArr, int i6, int i7, int i8) {
        m.f(iArr, "<this>");
        int i9 = i8 - 1;
        while (i7 <= i9) {
            int i10 = (i7 + i9) >>> 1;
            int i11 = iArr[i10];
            if (i11 < i6) {
                i7 = i10 + 1;
            } else {
                if (i11 <= i6) {
                    return i10;
                }
                i9 = i10 - 1;
            }
        }
        return (-i7) - 1;
    }

    public static final int b(B b6, int i6) {
        m.f(b6, "<this>");
        int iA = a(b6.I(), i6 + 1, 0, b6.J().length);
        return iA >= 0 ? iA : ~iA;
    }
}
