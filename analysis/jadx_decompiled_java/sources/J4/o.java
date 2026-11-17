package J4;

import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import u4.r;
import v4.InterfaceC2005c;
import y4.EnumC2135d;
import z4.AbstractC2161b;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class o extends r {

    /* renamed from: b, reason: collision with root package name */
    private static final o f2755b = new o();

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class a implements Runnable {

        /* renamed from: m, reason: collision with root package name */
        private final Runnable f2756m;

        /* renamed from: n, reason: collision with root package name */
        private final c f2757n;

        /* renamed from: o, reason: collision with root package name */
        private final long f2758o;

        a(Runnable runnable, c cVar, long j6) {
            this.f2756m = runnable;
            this.f2757n = cVar;
            this.f2758o = j6;
        }

        @Override // java.lang.Runnable
        public void run() throws InterruptedException {
            if (this.f2757n.f2766p) {
                return;
            }
            long jA = this.f2757n.a(TimeUnit.MILLISECONDS);
            long j6 = this.f2758o;
            if (j6 > jA) {
                try {
                    Thread.sleep(j6 - jA);
                } catch (InterruptedException e6) {
                    Thread.currentThread().interrupt();
                    P4.a.q(e6);
                    return;
                }
            }
            if (this.f2757n.f2766p) {
                return;
            }
            this.f2756m.run();
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class b implements Comparable {

        /* renamed from: m, reason: collision with root package name */
        final Runnable f2759m;

        /* renamed from: n, reason: collision with root package name */
        final long f2760n;

        /* renamed from: o, reason: collision with root package name */
        final int f2761o;

        /* renamed from: p, reason: collision with root package name */
        volatile boolean f2762p;

        b(Runnable runnable, Long l6, int i6) {
            this.f2759m = runnable;
            this.f2760n = l6.longValue();
            this.f2761o = i6;
        }

        @Override // java.lang.Comparable
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public int compareTo(b bVar) {
            int iB = AbstractC2161b.b(this.f2760n, bVar.f2760n);
            return iB == 0 ? AbstractC2161b.a(this.f2761o, bVar.f2761o) : iB;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class c extends r.c implements InterfaceC2005c {

        /* renamed from: m, reason: collision with root package name */
        final PriorityBlockingQueue f2763m = new PriorityBlockingQueue();

        /* renamed from: n, reason: collision with root package name */
        private final AtomicInteger f2764n = new AtomicInteger();

        /* renamed from: o, reason: collision with root package name */
        final AtomicInteger f2765o = new AtomicInteger();

        /* renamed from: p, reason: collision with root package name */
        volatile boolean f2766p;

        /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
        final class a implements Runnable {

            /* renamed from: m, reason: collision with root package name */
            final b f2767m;

            a(b bVar) {
                this.f2767m = bVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.f2767m.f2762p = true;
                c.this.f2763m.remove(this.f2767m);
            }
        }

        c() {
        }

        @Override // u4.r.c
        public InterfaceC2005c b(Runnable runnable) {
            return f(runnable, a(TimeUnit.MILLISECONDS));
        }

        @Override // u4.r.c
        public InterfaceC2005c c(Runnable runnable, long j6, TimeUnit timeUnit) {
            long jA = a(TimeUnit.MILLISECONDS) + timeUnit.toMillis(j6);
            return f(new a(runnable, this, jA), jA);
        }

        @Override // v4.InterfaceC2005c
        public void dispose() {
            this.f2766p = true;
        }

        @Override // v4.InterfaceC2005c
        public boolean e() {
            return this.f2766p;
        }

        InterfaceC2005c f(Runnable runnable, long j6) {
            if (this.f2766p) {
                return EnumC2135d.INSTANCE;
            }
            b bVar = new b(runnable, Long.valueOf(j6), this.f2765o.incrementAndGet());
            this.f2763m.add(bVar);
            if (this.f2764n.getAndIncrement() != 0) {
                return v4.d.d(new a(bVar));
            }
            int iAddAndGet = 1;
            while (!this.f2766p) {
                b bVar2 = (b) this.f2763m.poll();
                if (bVar2 == null) {
                    iAddAndGet = this.f2764n.addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return EnumC2135d.INSTANCE;
                    }
                } else if (!bVar2.f2762p) {
                    bVar2.f2759m.run();
                }
            }
            this.f2763m.clear();
            return EnumC2135d.INSTANCE;
        }
    }

    o() {
    }

    public static o g() {
        return f2755b;
    }

    @Override // u4.r
    public r.c a() {
        return new c();
    }

    @Override // u4.r
    public InterfaceC2005c c(Runnable runnable) {
        P4.a.r(runnable).run();
        return EnumC2135d.INSTANCE;
    }

    @Override // u4.r
    public InterfaceC2005c d(Runnable runnable, long j6, TimeUnit timeUnit) throws InterruptedException {
        try {
            timeUnit.sleep(j6);
            P4.a.r(runnable).run();
        } catch (InterruptedException e6) {
            Thread.currentThread().interrupt();
            P4.a.q(e6);
        }
        return EnumC2135d.INSTANCE;
    }
}
