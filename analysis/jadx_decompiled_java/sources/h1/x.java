package h1;

import q0.AbstractC1825k;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class x {

    /* renamed from: a, reason: collision with root package name */
    public static final x f15507a = new x();

    private x() {
    }

    public static final int a(int i6, int i7, int i8) {
        return Math.min(Math.max(0, i8 - i6), i7);
    }

    public static final void b(int i6, int i7, int i8, int i9, int i10) {
        AbstractC1825k.d(i9 >= 0, "count (%d) ! >= 0", Integer.valueOf(i9));
        AbstractC1825k.d(i6 >= 0, "offset (%d) ! >= 0", Integer.valueOf(i6));
        AbstractC1825k.d(i8 >= 0, "otherOffset (%d) ! >= 0", Integer.valueOf(i8));
        AbstractC1825k.d(i6 + i9 <= i10, "offset (%d) + count (%d) ! <= %d", Integer.valueOf(i6), Integer.valueOf(i9), Integer.valueOf(i10));
        AbstractC1825k.d(i8 + i9 <= i7, "otherOffset (%d) + count (%d) ! <= %d", Integer.valueOf(i8), Integer.valueOf(i9), Integer.valueOf(i7));
    }
}
