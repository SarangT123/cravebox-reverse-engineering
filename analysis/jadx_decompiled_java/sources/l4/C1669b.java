package l4;

import f4.p;
import i4.AbstractC1587b;
import j4.InterfaceC1610k;
import u4.l;
import u4.m;
import u4.n;
import u4.r;
import x4.InterfaceC2049a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: l4.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1669b implements InterfaceC1668a {

    /* renamed from: m, reason: collision with root package name */
    final h f16296m = new h();

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: l4.b$a */
    class a implements Runnable {

        /* renamed from: m, reason: collision with root package name */
        final /* synthetic */ r f16297m;

        a(r rVar) {
            this.f16297m = rVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            while (true) {
                try {
                    g gVarD = C1669b.this.f16296m.d();
                    InterfaceC1610k interfaceC1610k = gVarD.f16325n;
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    AbstractC1587b.s(interfaceC1610k);
                    AbstractC1587b.q(interfaceC1610k);
                    j jVar = new j();
                    gVarD.i(jVar, this.f16297m);
                    jVar.b();
                    AbstractC1587b.n(interfaceC1610k, jCurrentTimeMillis, System.currentTimeMillis());
                } catch (InterruptedException e6) {
                    p.e(e6, "Error while processing client operation queue", new Object[0]);
                }
            }
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: l4.b$b, reason: collision with other inner class name */
    class C0244b implements n {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ InterfaceC1610k f16299a;

        /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
        /* renamed from: l4.b$b$a */
        class a implements InterfaceC2049a {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ g f16301a;

            a(g gVar) {
                this.f16301a = gVar;
            }

            @Override // x4.InterfaceC2049a
            public void run() {
                if (C1669b.this.f16296m.c(this.f16301a)) {
                    AbstractC1587b.p(C0244b.this.f16299a);
                }
            }
        }

        C0244b(InterfaceC1610k interfaceC1610k) {
            this.f16299a = interfaceC1610k;
        }

        @Override // u4.n
        public void a(m mVar) {
            g gVar = new g(this.f16299a, mVar);
            mVar.f(v4.d.c(new a(gVar)));
            AbstractC1587b.o(this.f16299a);
            C1669b.this.f16296m.a(gVar);
        }
    }

    public C1669b(r rVar) {
        new Thread(new a(rVar)).start();
    }

    @Override // l4.InterfaceC1668a
    public l a(InterfaceC1610k interfaceC1610k) {
        return l.n(new C0244b(interfaceC1610k));
    }
}
