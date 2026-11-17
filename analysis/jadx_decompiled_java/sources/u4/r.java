package u4;

import java.util.concurrent.TimeUnit;
import v4.InterfaceC2005c;
import w4.AbstractC2033a;
import y4.EnumC2135d;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class r {

    /* renamed from: a, reason: collision with root package name */
    static final long f17522a = TimeUnit.MINUTES.toNanos(Long.getLong("rx2.scheduler.drift-tolerance", 15).longValue());

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class a implements InterfaceC2005c, Runnable {

        /* renamed from: m, reason: collision with root package name */
        final Runnable f17523m;

        /* renamed from: n, reason: collision with root package name */
        final c f17524n;

        /* renamed from: o, reason: collision with root package name */
        Thread f17525o;

        a(Runnable runnable, c cVar) {
            this.f17523m = runnable;
            this.f17524n = cVar;
        }

        @Override // v4.InterfaceC2005c
        public void dispose() {
            if (this.f17525o == Thread.currentThread()) {
                c cVar = this.f17524n;
                if (cVar instanceof J4.h) {
                    ((J4.h) cVar).i();
                    return;
                }
            }
            this.f17524n.dispose();
        }

        @Override // v4.InterfaceC2005c
        public boolean e() {
            return this.f17524n.e();
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f17525o = Thread.currentThread();
            try {
                this.f17523m.run();
            } finally {
                dispose();
                this.f17525o = null;
            }
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class b implements InterfaceC2005c, Runnable {

        /* renamed from: m, reason: collision with root package name */
        final Runnable f17526m;

        /* renamed from: n, reason: collision with root package name */
        final c f17527n;

        /* renamed from: o, reason: collision with root package name */
        volatile boolean f17528o;

        b(Runnable runnable, c cVar) {
            this.f17526m = runnable;
            this.f17527n = cVar;
        }

        @Override // v4.InterfaceC2005c
        public void dispose() {
            this.f17528o = true;
            this.f17527n.dispose();
        }

        @Override // v4.InterfaceC2005c
        public boolean e() {
            return this.f17528o;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f17528o) {
                return;
            }
            try {
                this.f17526m.run();
            } catch (Throwable th) {
                AbstractC2033a.a(th);
                this.f17527n.dispose();
                throw M4.f.e(th);
            }
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static abstract class c implements InterfaceC2005c {

        /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
        final class a implements Runnable {

            /* renamed from: m, reason: collision with root package name */
            final Runnable f17529m;

            /* renamed from: n, reason: collision with root package name */
            final y4.g f17530n;

            /* renamed from: o, reason: collision with root package name */
            final long f17531o;

            /* renamed from: p, reason: collision with root package name */
            long f17532p;

            /* renamed from: q, reason: collision with root package name */
            long f17533q;

            /* renamed from: r, reason: collision with root package name */
            long f17534r;

            a(long j6, Runnable runnable, long j7, y4.g gVar, long j8) {
                this.f17529m = runnable;
                this.f17530n = gVar;
                this.f17531o = j8;
                this.f17533q = j7;
                this.f17534r = j6;
            }

            /* JADX WARN: Removed duplicated region for block: B:10:0x0034  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public void run() {
                /*
                    r12 = this;
                    java.lang.Runnable r0 = r12.f17529m
                    r0.run()
                    y4.g r0 = r12.f17530n
                    boolean r0 = r0.e()
                    if (r0 != 0) goto L51
                    u4.r$c r0 = u4.r.c.this
                    java.util.concurrent.TimeUnit r1 = java.util.concurrent.TimeUnit.NANOSECONDS
                    long r2 = r0.a(r1)
                    long r4 = u4.r.f17522a
                    long r6 = r2 + r4
                    long r8 = r12.f17533q
                    int r0 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
                    r6 = 1
                    if (r0 < 0) goto L34
                    long r10 = r12.f17531o
                    long r8 = r8 + r10
                    long r8 = r8 + r4
                    int r0 = (r2 > r8 ? 1 : (r2 == r8 ? 0 : -1))
                    if (r0 < 0) goto L2a
                    goto L34
                L2a:
                    long r4 = r12.f17534r
                    long r8 = r12.f17532p
                    long r8 = r8 + r6
                    r12.f17532p = r8
                    long r8 = r8 * r10
                    long r4 = r4 + r8
                    goto L43
                L34:
                    long r4 = r12.f17531o
                    long r8 = r2 + r4
                    long r10 = r12.f17532p
                    long r10 = r10 + r6
                    r12.f17532p = r10
                    long r4 = r4 * r10
                    long r4 = r8 - r4
                    r12.f17534r = r4
                    r4 = r8
                L43:
                    r12.f17533q = r2
                    long r4 = r4 - r2
                    y4.g r0 = r12.f17530n
                    u4.r$c r2 = u4.r.c.this
                    v4.c r1 = r2.c(r12, r4, r1)
                    r0.a(r1)
                L51:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: u4.r.c.a.run():void");
            }
        }

        public long a(TimeUnit timeUnit) {
            return timeUnit.convert(System.currentTimeMillis(), TimeUnit.MILLISECONDS);
        }

        public InterfaceC2005c b(Runnable runnable) {
            return c(runnable, 0L, TimeUnit.NANOSECONDS);
        }

        public abstract InterfaceC2005c c(Runnable runnable, long j6, TimeUnit timeUnit);

        public InterfaceC2005c d(Runnable runnable, long j6, long j7, TimeUnit timeUnit) {
            y4.g gVar = new y4.g();
            y4.g gVar2 = new y4.g(gVar);
            Runnable runnableR = P4.a.r(runnable);
            long nanos = timeUnit.toNanos(j7);
            long jA = a(TimeUnit.NANOSECONDS);
            InterfaceC2005c interfaceC2005cC = c(new a(jA + timeUnit.toNanos(j6), runnableR, jA, gVar2, nanos), j6, timeUnit);
            if (interfaceC2005cC == EnumC2135d.INSTANCE) {
                return interfaceC2005cC;
            }
            gVar.a(interfaceC2005cC);
            return gVar2;
        }
    }

    public abstract c a();

    public long b(TimeUnit timeUnit) {
        return timeUnit.convert(System.currentTimeMillis(), TimeUnit.MILLISECONDS);
    }

    public InterfaceC2005c c(Runnable runnable) {
        return d(runnable, 0L, TimeUnit.NANOSECONDS);
    }

    public InterfaceC2005c d(Runnable runnable, long j6, TimeUnit timeUnit) {
        c cVarA = a();
        a aVar = new a(P4.a.r(runnable), cVarA);
        cVarA.c(aVar, j6, timeUnit);
        return aVar;
    }

    public InterfaceC2005c e(Runnable runnable, long j6, long j7, TimeUnit timeUnit) {
        c cVarA = a();
        b bVar = new b(P4.a.r(runnable), cVarA);
        InterfaceC2005c interfaceC2005cD = cVarA.d(bVar, j6, j7, timeUnit);
        return interfaceC2005cD == EnumC2135d.INSTANCE ? interfaceC2005cD : bVar;
    }

    public void f() {
    }
}
