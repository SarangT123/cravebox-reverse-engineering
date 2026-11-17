package D4;

import java.util.concurrent.atomic.AtomicLong;
import u4.AbstractC1988g;
import w4.AbstractC2033a;
import x4.InterfaceC2052d;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class n extends D4.a implements InterfaceC2052d {

    /* renamed from: o, reason: collision with root package name */
    final InterfaceC2052d f497o;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class a extends AtomicLong implements u4.h, Z5.c {

        /* renamed from: m, reason: collision with root package name */
        final Z5.b f498m;

        /* renamed from: n, reason: collision with root package name */
        final InterfaceC2052d f499n;

        /* renamed from: o, reason: collision with root package name */
        Z5.c f500o;

        /* renamed from: p, reason: collision with root package name */
        boolean f501p;

        a(Z5.b bVar, InterfaceC2052d interfaceC2052d) {
            this.f498m = bVar;
            this.f499n = interfaceC2052d;
        }

        @Override // Z5.b
        public void b() {
            if (this.f501p) {
                return;
            }
            this.f501p = true;
            this.f498m.b();
        }

        @Override // Z5.c
        public void cancel() {
            this.f500o.cancel();
        }

        @Override // Z5.b
        public void d(Object obj) {
            if (this.f501p) {
                return;
            }
            if (get() != 0) {
                this.f498m.d(obj);
                M4.c.c(this, 1L);
                return;
            }
            try {
                this.f499n.accept(obj);
            } catch (Throwable th) {
                AbstractC2033a.a(th);
                cancel();
                onError(th);
            }
        }

        @Override // u4.h, Z5.b
        public void f(Z5.c cVar) {
            if (L4.f.q(this.f500o, cVar)) {
                this.f500o = cVar;
                this.f498m.f(this);
                cVar.i(Long.MAX_VALUE);
            }
        }

        @Override // Z5.c
        public void i(long j6) {
            if (L4.f.p(j6)) {
                M4.c.a(this, j6);
            }
        }

        @Override // Z5.b
        public void onError(Throwable th) {
            if (this.f501p) {
                P4.a.q(th);
            } else {
                this.f501p = true;
                this.f498m.onError(th);
            }
        }
    }

    public n(AbstractC1988g abstractC1988g) {
        super(abstractC1988g);
        this.f497o = this;
    }

    @Override // u4.AbstractC1988g
    protected void u(Z5.b bVar) {
        this.f389n.t(new a(bVar, this.f497o));
    }

    @Override // x4.InterfaceC2052d
    public void accept(Object obj) {
    }
}
