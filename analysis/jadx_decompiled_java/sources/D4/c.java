package D4;

import u4.AbstractC1988g;
import w4.AbstractC2033a;
import x4.InterfaceC2049a;
import x4.InterfaceC2052d;
import x4.InterfaceC2054f;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class c extends D4.a {

    /* renamed from: o, reason: collision with root package name */
    private final InterfaceC2052d f402o;

    /* renamed from: p, reason: collision with root package name */
    private final InterfaceC2054f f403p;

    /* renamed from: q, reason: collision with root package name */
    private final InterfaceC2049a f404q;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class a implements u4.h, Z5.c {

        /* renamed from: m, reason: collision with root package name */
        final Z5.b f405m;

        /* renamed from: n, reason: collision with root package name */
        final InterfaceC2052d f406n;

        /* renamed from: o, reason: collision with root package name */
        final InterfaceC2054f f407o;

        /* renamed from: p, reason: collision with root package name */
        final InterfaceC2049a f408p;

        /* renamed from: q, reason: collision with root package name */
        Z5.c f409q;

        a(Z5.b bVar, InterfaceC2052d interfaceC2052d, InterfaceC2054f interfaceC2054f, InterfaceC2049a interfaceC2049a) {
            this.f405m = bVar;
            this.f406n = interfaceC2052d;
            this.f408p = interfaceC2049a;
            this.f407o = interfaceC2054f;
        }

        @Override // Z5.b
        public void b() {
            if (this.f409q != L4.f.CANCELLED) {
                this.f405m.b();
            }
        }

        @Override // Z5.c
        public void cancel() {
            Z5.c cVar = this.f409q;
            L4.f fVar = L4.f.CANCELLED;
            if (cVar != fVar) {
                this.f409q = fVar;
                try {
                    this.f408p.run();
                } catch (Throwable th) {
                    AbstractC2033a.a(th);
                    P4.a.q(th);
                }
                cVar.cancel();
            }
        }

        @Override // Z5.b
        public void d(Object obj) {
            this.f405m.d(obj);
        }

        @Override // u4.h, Z5.b
        public void f(Z5.c cVar) {
            try {
                this.f406n.accept(cVar);
                if (L4.f.q(this.f409q, cVar)) {
                    this.f409q = cVar;
                    this.f405m.f(this);
                }
            } catch (Throwable th) {
                AbstractC2033a.a(th);
                cVar.cancel();
                this.f409q = L4.f.CANCELLED;
                L4.d.m(th, this.f405m);
            }
        }

        @Override // Z5.c
        public void i(long j6) {
            try {
                this.f407o.accept(j6);
            } catch (Throwable th) {
                AbstractC2033a.a(th);
                P4.a.q(th);
            }
            this.f409q.i(j6);
        }

        @Override // Z5.b
        public void onError(Throwable th) {
            if (this.f409q != L4.f.CANCELLED) {
                this.f405m.onError(th);
            } else {
                P4.a.q(th);
            }
        }
    }

    public c(AbstractC1988g abstractC1988g, InterfaceC2052d interfaceC2052d, InterfaceC2054f interfaceC2054f, InterfaceC2049a interfaceC2049a) {
        super(abstractC1988g);
        this.f402o = interfaceC2052d;
        this.f403p = interfaceC2054f;
        this.f404q = interfaceC2049a;
    }

    @Override // u4.AbstractC1988g
    protected void u(Z5.b bVar) {
        this.f389n.t(new a(bVar, this.f402o, this.f403p, this.f404q));
    }
}
