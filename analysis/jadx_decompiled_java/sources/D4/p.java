package D4;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import u4.AbstractC1988g;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class p extends D4.a {

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class a extends AtomicInteger implements u4.h, Z5.c {

        /* renamed from: m, reason: collision with root package name */
        final Z5.b f505m;

        /* renamed from: n, reason: collision with root package name */
        Z5.c f506n;

        /* renamed from: o, reason: collision with root package name */
        volatile boolean f507o;

        /* renamed from: p, reason: collision with root package name */
        Throwable f508p;

        /* renamed from: q, reason: collision with root package name */
        volatile boolean f509q;

        /* renamed from: r, reason: collision with root package name */
        final AtomicLong f510r = new AtomicLong();

        /* renamed from: s, reason: collision with root package name */
        final AtomicReference f511s = new AtomicReference();

        a(Z5.b bVar) {
            this.f505m = bVar;
        }

        boolean a(boolean z6, boolean z7, Z5.b bVar, AtomicReference atomicReference) {
            if (this.f509q) {
                atomicReference.lazySet(null);
                return true;
            }
            if (!z6) {
                return false;
            }
            Throwable th = this.f508p;
            if (th != null) {
                atomicReference.lazySet(null);
                bVar.onError(th);
                return true;
            }
            if (!z7) {
                return false;
            }
            bVar.b();
            return true;
        }

        @Override // Z5.b
        public void b() {
            this.f507o = true;
            c();
        }

        /* JADX WARN: Code restructure failed: missing block: B:20:0x003e, code lost:
        
            if (r7 != r1.get()) goto L27;
         */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x0040, code lost:
        
            r9 = r13.f507o;
         */
        /* JADX WARN: Code restructure failed: missing block: B:22:0x0046, code lost:
        
            if (r2.get() != null) goto L24;
         */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x0048, code lost:
        
            r10 = true;
         */
        /* JADX WARN: Code restructure failed: missing block: B:25:0x004d, code lost:
        
            if (a(r9, r10, r0, r2) == false) goto L27;
         */
        /* JADX WARN: Code restructure failed: missing block: B:28:0x0052, code lost:
        
            if (r7 == 0) goto L30;
         */
        /* JADX WARN: Code restructure failed: missing block: B:29:0x0054, code lost:
        
            M4.c.c(r1, r7);
         */
        /* JADX WARN: Code restructure failed: missing block: B:30:0x0057, code lost:
        
            r4 = addAndGet(-r4);
         */
        /* JADX WARN: Code restructure failed: missing block: B:40:?, code lost:
        
            return;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        void c() {
            /*
                r13 = this;
                int r0 = r13.getAndIncrement()
                if (r0 == 0) goto L7
                goto L5e
            L7:
                Z5.b r0 = r13.f505m
                java.util.concurrent.atomic.AtomicLong r1 = r13.f510r
                java.util.concurrent.atomic.AtomicReference r2 = r13.f511s
                r3 = 1
                r4 = r3
            Lf:
                r5 = 0
                r7 = r5
            L12:
                long r9 = r1.get()
                int r9 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
                r10 = 0
                if (r9 == 0) goto L38
                boolean r9 = r13.f507o
                r11 = 0
                java.lang.Object r11 = r2.getAndSet(r11)
                if (r11 != 0) goto L26
                r12 = r3
                goto L27
            L26:
                r12 = r10
            L27:
                boolean r9 = r13.a(r9, r12, r0, r2)
                if (r9 == 0) goto L2e
                goto L5e
            L2e:
                if (r12 == 0) goto L31
                goto L38
            L31:
                r0.d(r11)
                r9 = 1
                long r7 = r7 + r9
                goto L12
            L38:
                long r11 = r1.get()
                int r9 = (r7 > r11 ? 1 : (r7 == r11 ? 0 : -1))
                if (r9 != 0) goto L50
                boolean r9 = r13.f507o
                java.lang.Object r11 = r2.get()
                if (r11 != 0) goto L49
                r10 = r3
            L49:
                boolean r9 = r13.a(r9, r10, r0, r2)
                if (r9 == 0) goto L50
                goto L5e
            L50:
                int r5 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
                if (r5 == 0) goto L57
                M4.c.c(r1, r7)
            L57:
                int r4 = -r4
                int r4 = r13.addAndGet(r4)
                if (r4 != 0) goto Lf
            L5e:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: D4.p.a.c():void");
        }

        @Override // Z5.c
        public void cancel() {
            if (this.f509q) {
                return;
            }
            this.f509q = true;
            this.f506n.cancel();
            if (getAndIncrement() == 0) {
                this.f511s.lazySet(null);
            }
        }

        @Override // Z5.b
        public void d(Object obj) {
            this.f511s.lazySet(obj);
            c();
        }

        @Override // u4.h, Z5.b
        public void f(Z5.c cVar) {
            if (L4.f.q(this.f506n, cVar)) {
                this.f506n = cVar;
                this.f505m.f(this);
                cVar.i(Long.MAX_VALUE);
            }
        }

        @Override // Z5.c
        public void i(long j6) {
            if (L4.f.p(j6)) {
                M4.c.a(this.f510r, j6);
                c();
            }
        }

        @Override // Z5.b
        public void onError(Throwable th) {
            this.f508p = th;
            this.f507o = true;
            c();
        }
    }

    public p(AbstractC1988g abstractC1988g) {
        super(abstractC1988g);
    }

    @Override // u4.AbstractC1988g
    protected void u(Z5.b bVar) {
        this.f389n.t(new a(bVar));
    }
}
