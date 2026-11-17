package com.facebook.imagepipeline.producers;

import e1.C1435j;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.facebook.imagepipeline.producers.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0778a implements c0 {

    /* renamed from: a, reason: collision with root package name */
    private final c0 f10426a;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: com.facebook.imagepipeline.producers.a$a, reason: collision with other inner class name */
    private static class C0204a extends AbstractC0796t {
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.facebook.imagepipeline.producers.AbstractC0780c
        /* renamed from: q, reason: merged with bridge method [inline-methods] */
        public void i(C1435j c1435j, int i6) {
            if (c1435j == null) {
                p().e(null, i6);
                return;
            }
            if (!C1435j.g0(c1435j)) {
                c1435j.j0();
            }
            p().e(c1435j, i6);
        }

        private C0204a(InterfaceC0791n interfaceC0791n) {
            super(interfaceC0791n);
        }
    }

    public C0778a(c0 c0Var) {
        this.f10426a = c0Var;
    }

    @Override // com.facebook.imagepipeline.producers.c0
    public void a(InterfaceC0791n interfaceC0791n, d0 d0Var) {
        this.f10426a.a(new C0204a(interfaceC0791n), d0Var);
    }
}
