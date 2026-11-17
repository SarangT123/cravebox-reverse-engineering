package com.facebook.imagepipeline.producers;

import android.graphics.Bitmap;
import e1.InterfaceC1429d;
import e1.InterfaceC1430e;
import q0.AbstractC1825k;
import u0.AbstractC1951a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.facebook.imagepipeline.producers.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0787j implements c0 {

    /* renamed from: a, reason: collision with root package name */
    private final c0 f10471a;

    /* renamed from: b, reason: collision with root package name */
    private final int f10472b;

    /* renamed from: c, reason: collision with root package name */
    private final int f10473c;

    /* renamed from: d, reason: collision with root package name */
    private final boolean f10474d;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: com.facebook.imagepipeline.producers.j$a */
    private static class a extends AbstractC0796t {

        /* renamed from: c, reason: collision with root package name */
        private final int f10475c;

        /* renamed from: d, reason: collision with root package name */
        private final int f10476d;

        a(InterfaceC0791n interfaceC0791n, int i6, int i7) {
            super(interfaceC0791n);
            this.f10475c = i6;
            this.f10476d = i7;
        }

        private void q(AbstractC1951a abstractC1951a) {
            InterfaceC1429d interfaceC1429d;
            Bitmap bitmapS;
            int rowBytes;
            if (abstractC1951a == null || !abstractC1951a.Y() || (interfaceC1429d = (InterfaceC1429d) abstractC1951a.V()) == null || interfaceC1429d.isClosed() || !(interfaceC1429d instanceof InterfaceC1430e) || (bitmapS = ((InterfaceC1430e) interfaceC1429d).S()) == null || (rowBytes = bitmapS.getRowBytes() * bitmapS.getHeight()) < this.f10475c || rowBytes > this.f10476d) {
                return;
            }
            bitmapS.prepareToDraw();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.facebook.imagepipeline.producers.AbstractC0780c
        /* renamed from: r, reason: merged with bridge method [inline-methods] */
        public void i(AbstractC1951a abstractC1951a, int i6) {
            q(abstractC1951a);
            p().e(abstractC1951a, i6);
        }
    }

    public C0787j(c0 c0Var, int i6, int i7, boolean z6) {
        AbstractC1825k.b(Boolean.valueOf(i6 <= i7));
        this.f10471a = (c0) AbstractC1825k.g(c0Var);
        this.f10472b = i6;
        this.f10473c = i7;
        this.f10474d = z6;
    }

    @Override // com.facebook.imagepipeline.producers.c0
    public void a(InterfaceC0791n interfaceC0791n, d0 d0Var) {
        if (!d0Var.D() || this.f10474d) {
            this.f10471a.a(new a(interfaceC0791n, this.f10472b, this.f10473c), d0Var);
        } else {
            this.f10471a.a(interfaceC0791n, d0Var);
        }
    }
}
