package h1;

import android.util.SparseIntArray;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class n {

    /* renamed from: a, reason: collision with root package name */
    public static final n f15493a = new n();

    /* renamed from: b, reason: collision with root package name */
    private static final SparseIntArray f15494b = new SparseIntArray(0);

    private n() {
    }

    public static final C1502F a() {
        return new C1502F(0, f15493a.b(), f15494b);
    }

    private final int b() {
        int iMin = (int) Math.min(Runtime.getRuntime().maxMemory(), 2147483647L);
        return iMin > 16777216 ? (iMin / 4) * 3 : iMin / 2;
    }
}
