package com.facebook.imagepipeline.producers;

import e1.C1435j;
import java.io.InputStream;
import java.util.concurrent.Executor;
import q0.AbstractC1816b;
import u0.AbstractC1951a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class K implements c0 {

    /* renamed from: a, reason: collision with root package name */
    private final Executor f10344a;

    /* renamed from: b, reason: collision with root package name */
    private final t0.h f10345b;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class a extends l0 {

        /* renamed from: r, reason: collision with root package name */
        final /* synthetic */ com.facebook.imagepipeline.request.b f10346r;

        /* renamed from: s, reason: collision with root package name */
        final /* synthetic */ f0 f10347s;

        /* renamed from: t, reason: collision with root package name */
        final /* synthetic */ d0 f10348t;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(InterfaceC0791n interfaceC0791n, f0 f0Var, d0 d0Var, String str, com.facebook.imagepipeline.request.b bVar, f0 f0Var2, d0 d0Var2) {
            super(interfaceC0791n, f0Var, d0Var, str);
            this.f10346r = bVar;
            this.f10347s = f0Var2;
            this.f10348t = d0Var2;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // o0.f
        /* renamed from: j, reason: merged with bridge method [inline-methods] */
        public void b(C1435j c1435j) {
            C1435j.i(c1435j);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // o0.f
        /* renamed from: k, reason: merged with bridge method [inline-methods] */
        public C1435j c() {
            C1435j c1435jD = K.this.d(this.f10346r);
            if (c1435jD == null) {
                this.f10347s.c(this.f10348t, K.this.f(), false);
                this.f10348t.x("local", "fetch");
                return null;
            }
            c1435jD.j0();
            this.f10347s.c(this.f10348t, K.this.f(), true);
            this.f10348t.x("local", "fetch");
            this.f10348t.R("image_color_space", c1435jD.y());
            return c1435jD;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class b extends AbstractC0783f {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ l0 f10350a;

        b(l0 l0Var) {
            this.f10350a = l0Var;
        }

        @Override // com.facebook.imagepipeline.producers.e0
        public void a() {
            this.f10350a.a();
        }
    }

    protected K(Executor executor, t0.h hVar) {
        this.f10344a = executor;
        this.f10345b = hVar;
    }

    @Override // com.facebook.imagepipeline.producers.c0
    public void a(InterfaceC0791n interfaceC0791n, d0 d0Var) {
        f0 f0VarV = d0Var.V();
        com.facebook.imagepipeline.request.b bVarI = d0Var.i();
        d0Var.x("local", "fetch");
        a aVar = new a(interfaceC0791n, f0VarV, d0Var, f(), bVarI, f0VarV, d0Var);
        d0Var.k(new b(aVar));
        this.f10344a.execute(aVar);
    }

    protected C1435j c(InputStream inputStream, int i6) {
        AbstractC1951a abstractC1951aE0 = null;
        try {
            abstractC1951aE0 = i6 <= 0 ? AbstractC1951a.e0(this.f10345b.c(inputStream)) : AbstractC1951a.e0(this.f10345b.d(inputStream, i6));
            C1435j c1435j = new C1435j(abstractC1951aE0);
            AbstractC1816b.b(inputStream);
            AbstractC1951a.T(abstractC1951aE0);
            return c1435j;
        } catch (Throwable th) {
            AbstractC1816b.b(inputStream);
            AbstractC1951a.T(abstractC1951aE0);
            throw th;
        }
    }

    protected abstract C1435j d(com.facebook.imagepipeline.request.b bVar);

    protected C1435j e(InputStream inputStream, int i6) {
        return c(inputStream, i6);
    }

    protected abstract String f();
}
