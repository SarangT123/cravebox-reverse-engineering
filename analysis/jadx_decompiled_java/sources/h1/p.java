package h1;

import android.util.SparseIntArray;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class p {

    /* renamed from: a, reason: collision with root package name */
    public static final p f15496a = new p();

    /* renamed from: b, reason: collision with root package name */
    private static final int f15497b = Runtime.getRuntime().availableProcessors();

    private p() {
    }

    public static final SparseIntArray a(int i6, int i7, int i8) {
        SparseIntArray sparseIntArray = new SparseIntArray();
        while (i6 <= i7) {
            sparseIntArray.put(i6, i8);
            i6 *= 2;
        }
        return sparseIntArray;
    }

    public static final C1502F b() {
        int i6 = f15497b;
        return new C1502F(4194304, i6 * 4194304, a(131072, 4194304, i6), 131072, 4194304, i6);
    }
}
