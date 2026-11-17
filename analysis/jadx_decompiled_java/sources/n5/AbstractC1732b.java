package n5;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: n5.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1732b {

    /* renamed from: a, reason: collision with root package name */
    private static final boolean f16714a = false;

    /* renamed from: b, reason: collision with root package name */
    private static final ThreadLocal[] f16715b;

    static {
        ThreadLocal[] threadLocalArr = new ThreadLocal[4];
        for (int i6 = 0; i6 < 4; i6++) {
            threadLocalArr[i6] = new ThreadLocal();
        }
        f16715b = threadLocalArr;
    }

    public static final boolean a() {
        return f16714a;
    }
}
