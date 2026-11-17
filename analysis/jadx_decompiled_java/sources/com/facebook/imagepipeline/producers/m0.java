package com.facebook.imagepipeline.producers;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class m0 implements c0 {

    /* renamed from: a, reason: collision with root package name */
    private final c0 f10513a;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class a extends AbstractC0796t {
        a(InterfaceC0791n interfaceC0791n) {
            super(interfaceC0791n);
        }

        @Override // com.facebook.imagepipeline.producers.AbstractC0780c
        protected void i(Object obj, int i6) {
            if (AbstractC0780c.a(i6)) {
                p().e(null, i6);
            }
        }
    }

    public m0(c0 c0Var) {
        this.f10513a = c0Var;
    }

    @Override // com.facebook.imagepipeline.producers.c0
    public void a(InterfaceC0791n interfaceC0791n, d0 d0Var) {
        this.f10513a.a(new a(interfaceC0791n), d0Var);
    }
}
