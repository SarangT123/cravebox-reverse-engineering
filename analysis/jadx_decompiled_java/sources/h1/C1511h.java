package h1;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: h1.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1511h {

    /* renamed from: a, reason: collision with root package name */
    public static final C1511h f15478a;

    /* renamed from: b, reason: collision with root package name */
    public static final int f15479b;

    /* renamed from: c, reason: collision with root package name */
    private static int f15480c;

    /* renamed from: d, reason: collision with root package name */
    private static volatile C1510g f15481d;

    static {
        C1511h c1511h = new C1511h();
        f15478a = c1511h;
        f15479b = c1511h.b();
        f15480c = 384;
    }

    private C1511h() {
    }

    public static final C1510g a() {
        if (f15481d == null) {
            synchronized (C1511h.class) {
                try {
                    if (f15481d == null) {
                        f15481d = new C1510g(f15480c, f15479b);
                    }
                    S4.v vVar = S4.v.f4429a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        C1510g c1510g = f15481d;
        kotlin.jvm.internal.m.c(c1510g);
        return c1510g;
    }

    private final int b() {
        int iMin = (int) Math.min(Runtime.getRuntime().maxMemory(), 2147483647L);
        return ((long) iMin) > 16777216 ? (iMin / 4) * 3 : iMin / 2;
    }
}
