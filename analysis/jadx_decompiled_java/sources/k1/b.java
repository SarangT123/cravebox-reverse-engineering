package k1;

import kotlin.jvm.internal.m;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public static final b f16033a = new b();

    /* renamed from: b, reason: collision with root package name */
    public static final a f16034b = new C0240b();

    /* renamed from: c, reason: collision with root package name */
    private static c f16035c;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public interface a {
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: k1.b$b, reason: collision with other inner class name */
    private static final class C0240b implements a {
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public interface c {
        void a(String str);

        void b();

        boolean isTracing();
    }

    private b() {
    }

    public static final void a(String name) {
        m.f(name, "name");
        f16033a.c().a(name);
    }

    public static final void b() {
        f16033a.c().b();
    }

    private final c c() {
        C1620a c1620a;
        c cVar = f16035c;
        if (cVar != null) {
            return cVar;
        }
        synchronized (b.class) {
            c1620a = new C1620a();
            f16035c = c1620a;
        }
        return c1620a;
    }

    public static final boolean d() {
        return f16033a.c().isTracing();
    }
}
