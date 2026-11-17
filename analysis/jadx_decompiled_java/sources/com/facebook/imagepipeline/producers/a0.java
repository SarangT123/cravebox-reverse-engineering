package com.facebook.imagepipeline.producers;

import e1.InterfaceC1429d;
import e1.InterfaceC1430e;
import java.util.Map;
import java.util.concurrent.Executor;
import q0.AbstractC1825k;
import q0.C1821g;
import u0.AbstractC1951a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class a0 implements c0 {

    /* renamed from: a, reason: collision with root package name */
    private final c0 f10427a;

    /* renamed from: b, reason: collision with root package name */
    private final W0.b f10428b;

    /* renamed from: c, reason: collision with root package name */
    private final Executor f10429c;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private class a extends AbstractC0796t {

        /* renamed from: c, reason: collision with root package name */
        private final f0 f10430c;

        /* renamed from: d, reason: collision with root package name */
        private final d0 f10431d;

        /* renamed from: e, reason: collision with root package name */
        private final com.facebook.imagepipeline.request.c f10432e;

        /* renamed from: f, reason: collision with root package name */
        private boolean f10433f;

        /* renamed from: g, reason: collision with root package name */
        private AbstractC1951a f10434g;

        /* renamed from: h, reason: collision with root package name */
        private int f10435h;

        /* renamed from: i, reason: collision with root package name */
        private boolean f10436i;

        /* renamed from: j, reason: collision with root package name */
        private boolean f10437j;

        /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
        /* renamed from: com.facebook.imagepipeline.producers.a0$a$a, reason: collision with other inner class name */
        class C0205a extends AbstractC0783f {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ a0 f10439a;

            C0205a(a0 a0Var) {
                this.f10439a = a0Var;
            }

            @Override // com.facebook.imagepipeline.producers.e0
            public void a() {
                a.this.C();
            }
        }

        /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
        class b implements Runnable {
            b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                AbstractC1951a abstractC1951a;
                int i6;
                synchronized (a.this) {
                    abstractC1951a = a.this.f10434g;
                    i6 = a.this.f10435h;
                    a.this.f10434g = null;
                    a.this.f10436i = false;
                }
                if (AbstractC1951a.Z(abstractC1951a)) {
                    try {
                        a.this.z(abstractC1951a, i6);
                    } finally {
                        AbstractC1951a.T(abstractC1951a);
                    }
                }
                a.this.x();
            }
        }

        public a(InterfaceC0791n interfaceC0791n, f0 f0Var, com.facebook.imagepipeline.request.c cVar, d0 d0Var) {
            super(interfaceC0791n);
            this.f10434g = null;
            this.f10435h = 0;
            this.f10436i = false;
            this.f10437j = false;
            this.f10430c = f0Var;
            this.f10432e = cVar;
            this.f10431d = d0Var;
            d0Var.k(new C0205a(a0.this));
        }

        private Map A(f0 f0Var, d0 d0Var, com.facebook.imagepipeline.request.c cVar) {
            if (f0Var.g(d0Var, "PostprocessorProducer")) {
                return C1821g.of("Postprocessor", cVar.getName());
            }
            return null;
        }

        private synchronized boolean B() {
            return this.f10433f;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void C() {
            if (y()) {
                p().c();
            }
        }

        private void D(Throwable th) {
            if (y()) {
                p().b(th);
            }
        }

        private void E(AbstractC1951a abstractC1951a, int i6) {
            boolean zA = AbstractC0780c.a(i6);
            if ((zA || B()) && !(zA && y())) {
                return;
            }
            p().e(abstractC1951a, i6);
        }

        private AbstractC1951a G(InterfaceC1429d interfaceC1429d) {
            InterfaceC1430e interfaceC1430e = (InterfaceC1430e) interfaceC1429d;
            AbstractC1951a abstractC1951aProcess = this.f10432e.process(interfaceC1430e.S(), a0.this.f10428b);
            try {
                InterfaceC1430e interfaceC1430eL = InterfaceC1430e.l(abstractC1951aProcess, interfaceC1429d.L(), interfaceC1430e.q(), interfaceC1430e.v0());
                interfaceC1430eL.y(interfaceC1430e.getExtras());
                return AbstractC1951a.e0(interfaceC1430eL);
            } finally {
                AbstractC1951a.T(abstractC1951aProcess);
            }
        }

        private synchronized boolean H() {
            if (this.f10433f || !this.f10436i || this.f10437j || !AbstractC1951a.Z(this.f10434g)) {
                return false;
            }
            this.f10437j = true;
            return true;
        }

        private boolean I(InterfaceC1429d interfaceC1429d) {
            return interfaceC1429d instanceof InterfaceC1430e;
        }

        private void J() {
            a0.this.f10429c.execute(new b());
        }

        private void K(AbstractC1951a abstractC1951a, int i6) {
            synchronized (this) {
                try {
                    if (this.f10433f) {
                        return;
                    }
                    AbstractC1951a abstractC1951a2 = this.f10434g;
                    this.f10434g = AbstractC1951a.R(abstractC1951a);
                    this.f10435h = i6;
                    this.f10436i = true;
                    boolean zH = H();
                    AbstractC1951a.T(abstractC1951a2);
                    if (zH) {
                        J();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void x() {
            boolean zH;
            synchronized (this) {
                this.f10437j = false;
                zH = H();
            }
            if (zH) {
                J();
            }
        }

        private boolean y() {
            synchronized (this) {
                try {
                    if (this.f10433f) {
                        return false;
                    }
                    AbstractC1951a abstractC1951a = this.f10434g;
                    this.f10434g = null;
                    this.f10433f = true;
                    AbstractC1951a.T(abstractC1951a);
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void z(AbstractC1951a abstractC1951a, int i6) {
            AbstractC1825k.b(Boolean.valueOf(AbstractC1951a.Z(abstractC1951a)));
            if (!I((InterfaceC1429d) abstractC1951a.V())) {
                E(abstractC1951a, i6);
                return;
            }
            this.f10430c.e(this.f10431d, "PostprocessorProducer");
            try {
                try {
                    AbstractC1951a abstractC1951aG = G((InterfaceC1429d) abstractC1951a.V());
                    f0 f0Var = this.f10430c;
                    d0 d0Var = this.f10431d;
                    f0Var.j(d0Var, "PostprocessorProducer", A(f0Var, d0Var, this.f10432e));
                    E(abstractC1951aG, i6);
                    AbstractC1951a.T(abstractC1951aG);
                } catch (Exception e6) {
                    f0 f0Var2 = this.f10430c;
                    d0 d0Var2 = this.f10431d;
                    f0Var2.k(d0Var2, "PostprocessorProducer", e6, A(f0Var2, d0Var2, this.f10432e));
                    D(e6);
                    AbstractC1951a.T(null);
                }
            } catch (Throwable th) {
                AbstractC1951a.T(null);
                throw th;
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.facebook.imagepipeline.producers.AbstractC0780c
        /* renamed from: F, reason: merged with bridge method [inline-methods] */
        public void i(AbstractC1951a abstractC1951a, int i6) {
            if (AbstractC1951a.Z(abstractC1951a)) {
                K(abstractC1951a, i6);
            } else if (AbstractC0780c.a(i6)) {
                E(null, i6);
            }
        }

        @Override // com.facebook.imagepipeline.producers.AbstractC0796t, com.facebook.imagepipeline.producers.AbstractC0780c
        protected void g() {
            C();
        }

        @Override // com.facebook.imagepipeline.producers.AbstractC0796t, com.facebook.imagepipeline.producers.AbstractC0780c
        protected void h(Throwable th) {
            D(th);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class b extends AbstractC0796t {
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.facebook.imagepipeline.producers.AbstractC0780c
        /* renamed from: q, reason: merged with bridge method [inline-methods] */
        public void i(AbstractC1951a abstractC1951a, int i6) {
            if (AbstractC0780c.f(i6)) {
                return;
            }
            p().e(abstractC1951a, i6);
        }

        private b(a aVar) {
            super(aVar);
        }
    }

    public a0(c0 c0Var, W0.b bVar, Executor executor) {
        this.f10427a = (c0) AbstractC1825k.g(c0Var);
        this.f10428b = bVar;
        this.f10429c = (Executor) AbstractC1825k.g(executor);
    }

    @Override // com.facebook.imagepipeline.producers.c0
    public void a(InterfaceC0791n interfaceC0791n, d0 d0Var) {
        f0 f0VarV = d0Var.V();
        com.facebook.imagepipeline.request.c postprocessor = d0Var.i().getPostprocessor();
        AbstractC1825k.g(postprocessor);
        this.f10427a.a(new b(new a(interfaceC0791n, f0VarV, postprocessor, d0Var)), d0Var);
    }
}
