package l4;

import i4.AbstractC1587b;
import j4.InterfaceC1610k;
import java.util.concurrent.atomic.AtomicLong;
import u4.m;
import u4.q;
import u4.r;
import v4.InterfaceC2005c;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
class g implements Comparable {

    /* renamed from: p, reason: collision with root package name */
    private static final AtomicLong f16323p = new AtomicLong(0);

    /* renamed from: m, reason: collision with root package name */
    private final long f16324m = f16323p.getAndIncrement();

    /* renamed from: n, reason: collision with root package name */
    final InterfaceC1610k f16325n;

    /* renamed from: o, reason: collision with root package name */
    final m f16326o;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class a implements Runnable {

        /* renamed from: m, reason: collision with root package name */
        final /* synthetic */ j f16327m;

        /* renamed from: n, reason: collision with root package name */
        final /* synthetic */ r f16328n;

        /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
        /* renamed from: l4.g$a$a, reason: collision with other inner class name */
        class C0245a implements q {
            C0245a() {
            }

            @Override // u4.q
            public void b() {
                g.this.f16326o.b();
            }

            @Override // u4.q
            public void c(InterfaceC2005c interfaceC2005c) {
                g.this.f16326o.f(interfaceC2005c);
            }

            @Override // u4.q
            public void d(Object obj) {
                g.this.f16326o.d(obj);
            }

            @Override // u4.q
            public void onError(Throwable th) {
                g.this.f16326o.c(th);
            }
        }

        a(j jVar, r rVar) {
            this.f16327m = jVar;
            this.f16328n = rVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            g.this.f16325n.l(this.f16327m).C0(this.f16328n).a(new C0245a());
        }
    }

    g(InterfaceC1610k interfaceC1610k, m mVar) {
        this.f16325n = interfaceC1610k;
        this.f16326o = mVar;
    }

    @Override // java.lang.Comparable
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public int compareTo(g gVar) {
        int iCompareTo = this.f16325n.compareTo(gVar.f16325n);
        return (iCompareTo != 0 || gVar.f16325n == this.f16325n) ? iCompareTo : this.f16324m < gVar.f16324m ? -1 : 1;
    }

    public void i(j jVar, r rVar) {
        if (!this.f16326o.e()) {
            rVar.c(new a(jVar, rVar));
        } else {
            AbstractC1587b.r(this.f16325n);
            jVar.a();
        }
    }
}
