package com.facebook.imagepipeline.producers;

import e1.C1435j;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.facebook.imagepipeline.producers.l, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0789l implements c0 {

    /* renamed from: a, reason: collision with root package name */
    private final c0 f10505a;

    /* renamed from: b, reason: collision with root package name */
    private final c0 f10506b;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: com.facebook.imagepipeline.producers.l$a */
    private class a extends AbstractC0796t {

        /* renamed from: c, reason: collision with root package name */
        private d0 f10507c;

        @Override // com.facebook.imagepipeline.producers.AbstractC0796t, com.facebook.imagepipeline.producers.AbstractC0780c
        protected void h(Throwable th) {
            C0789l.this.f10506b.a(p(), this.f10507c);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.facebook.imagepipeline.producers.AbstractC0780c
        /* renamed from: q, reason: merged with bridge method [inline-methods] */
        public void i(C1435j c1435j, int i6) {
            com.facebook.imagepipeline.request.b bVarI = this.f10507c.i();
            boolean zA = AbstractC0780c.a(i6);
            boolean zC = u0.c(c1435j, bVarI.getResizeOptions());
            if (c1435j != null && (zC || bVarI.getLocalThumbnailPreviewsEnabled())) {
                if (zA && zC) {
                    p().e(c1435j, i6);
                } else {
                    p().e(c1435j, AbstractC0780c.o(i6, 1));
                }
            }
            if (!zA || zC || bVarI.getLoadThumbnailOnlyForAndroidSdkAboveQ()) {
                return;
            }
            C1435j.i(c1435j);
            C0789l.this.f10506b.a(p(), this.f10507c);
        }

        private a(InterfaceC0791n interfaceC0791n, d0 d0Var) {
            super(interfaceC0791n);
            this.f10507c = d0Var;
        }
    }

    public C0789l(c0 c0Var, c0 c0Var2) {
        this.f10505a = c0Var;
        this.f10506b = c0Var2;
    }

    @Override // com.facebook.imagepipeline.producers.c0
    public void a(InterfaceC0791n interfaceC0791n, d0 d0Var) {
        this.f10505a.a(new a(interfaceC0791n, d0Var), d0Var);
    }
}
