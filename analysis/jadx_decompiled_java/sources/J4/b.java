package J4;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import u4.r;
import v4.C2004b;
import v4.InterfaceC2005c;
import y4.EnumC2135d;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class b extends r {

    /* renamed from: d, reason: collision with root package name */
    static final C0059b f2672d;

    /* renamed from: e, reason: collision with root package name */
    static final i f2673e;

    /* renamed from: f, reason: collision with root package name */
    static final int f2674f = g(Runtime.getRuntime().availableProcessors(), Integer.getInteger("rx2.computation-threads", 0).intValue());

    /* renamed from: g, reason: collision with root package name */
    static final c f2675g;

    /* renamed from: b, reason: collision with root package name */
    final ThreadFactory f2676b;

    /* renamed from: c, reason: collision with root package name */
    final AtomicReference f2677c;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class a extends r.c {

        /* renamed from: m, reason: collision with root package name */
        private final y4.e f2678m;

        /* renamed from: n, reason: collision with root package name */
        private final C2004b f2679n;

        /* renamed from: o, reason: collision with root package name */
        private final y4.e f2680o;

        /* renamed from: p, reason: collision with root package name */
        private final c f2681p;

        /* renamed from: q, reason: collision with root package name */
        volatile boolean f2682q;

        a(c cVar) {
            this.f2681p = cVar;
            y4.e eVar = new y4.e();
            this.f2678m = eVar;
            C2004b c2004b = new C2004b();
            this.f2679n = c2004b;
            y4.e eVar2 = new y4.e();
            this.f2680o = eVar2;
            eVar2.b(eVar);
            eVar2.b(c2004b);
        }

        @Override // u4.r.c
        public InterfaceC2005c b(Runnable runnable) {
            return this.f2682q ? EnumC2135d.INSTANCE : this.f2681p.f(runnable, 0L, TimeUnit.MILLISECONDS, this.f2678m);
        }

        @Override // u4.r.c
        public InterfaceC2005c c(Runnable runnable, long j6, TimeUnit timeUnit) {
            return this.f2682q ? EnumC2135d.INSTANCE : this.f2681p.f(runnable, j6, timeUnit, this.f2679n);
        }

        @Override // v4.InterfaceC2005c
        public void dispose() {
            if (this.f2682q) {
                return;
            }
            this.f2682q = true;
            this.f2680o.dispose();
        }

        @Override // v4.InterfaceC2005c
        public boolean e() {
            return this.f2682q;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: J4.b$b, reason: collision with other inner class name */
    static final class C0059b {

        /* renamed from: a, reason: collision with root package name */
        final int f2683a;

        /* renamed from: b, reason: collision with root package name */
        final c[] f2684b;

        /* renamed from: c, reason: collision with root package name */
        long f2685c;

        C0059b(int i6, ThreadFactory threadFactory) {
            this.f2683a = i6;
            this.f2684b = new c[i6];
            for (int i7 = 0; i7 < i6; i7++) {
                this.f2684b[i7] = new c(threadFactory);
            }
        }

        public c a() {
            int i6 = this.f2683a;
            if (i6 == 0) {
                return b.f2675g;
            }
            c[] cVarArr = this.f2684b;
            long j6 = this.f2685c;
            this.f2685c = 1 + j6;
            return cVarArr[(int) (j6 % i6)];
        }

        public void b() {
            for (c cVar : this.f2684b) {
                cVar.dispose();
            }
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class c extends h {
        c(ThreadFactory threadFactory) {
            super(threadFactory);
        }
    }

    static {
        c cVar = new c(new i("RxComputationShutdown"));
        f2675g = cVar;
        cVar.dispose();
        i iVar = new i("RxComputationThreadPool", Math.max(1, Math.min(10, Integer.getInteger("rx2.computation-priority", 5).intValue())), true);
        f2673e = iVar;
        C0059b c0059b = new C0059b(0, iVar);
        f2672d = c0059b;
        c0059b.b();
    }

    public b() {
        this(f2673e);
    }

    static int g(int i6, int i7) {
        return (i7 <= 0 || i7 > i6) ? i6 : i7;
    }

    @Override // u4.r
    public r.c a() {
        return new a(((C0059b) this.f2677c.get()).a());
    }

    @Override // u4.r
    public InterfaceC2005c d(Runnable runnable, long j6, TimeUnit timeUnit) {
        return ((C0059b) this.f2677c.get()).a().g(runnable, j6, timeUnit);
    }

    @Override // u4.r
    public InterfaceC2005c e(Runnable runnable, long j6, long j7, TimeUnit timeUnit) {
        return ((C0059b) this.f2677c.get()).a().h(runnable, j6, j7, timeUnit);
    }

    @Override // u4.r
    public void f() {
        C0059b c0059b;
        C0059b c0059b2;
        do {
            c0059b = (C0059b) this.f2677c.get();
            c0059b2 = f2672d;
            if (c0059b == c0059b2) {
                return;
            }
        } while (!com.facebook.jni.a.a(this.f2677c, c0059b, c0059b2));
        c0059b.b();
    }

    public void h() {
        C0059b c0059b = new C0059b(f2674f, this.f2676b);
        if (com.facebook.jni.a.a(this.f2677c, f2672d, c0059b)) {
            return;
        }
        c0059b.b();
    }

    public b(ThreadFactory threadFactory) {
        this.f2676b = threadFactory;
        this.f2677c = new AtomicReference(f2672d);
        h();
    }
}
