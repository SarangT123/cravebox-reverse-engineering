package com.facebook.imagepipeline.producers;

import android.content.ContentResolver;
import android.graphics.Bitmap;
import android.media.ThumbnailUtils;
import android.os.CancellationSignal;
import android.util.Size;
import e1.InterfaceC1430e;
import java.io.File;
import java.io.IOException;
import java.util.Map;
import java.util.concurrent.Executor;
import q0.C1821g;
import s0.C1883a;
import u0.AbstractC1951a;
import y0.AbstractC2084e;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class Q implements c0 {

    /* renamed from: a, reason: collision with root package name */
    private final Executor f10363a;

    /* renamed from: b, reason: collision with root package name */
    private final ContentResolver f10364b;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class a extends l0 {

        /* renamed from: r, reason: collision with root package name */
        final /* synthetic */ f0 f10365r;

        /* renamed from: s, reason: collision with root package name */
        final /* synthetic */ d0 f10366s;

        /* renamed from: t, reason: collision with root package name */
        final /* synthetic */ com.facebook.imagepipeline.request.b f10367t;

        /* renamed from: u, reason: collision with root package name */
        final /* synthetic */ CancellationSignal f10368u;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(InterfaceC0791n interfaceC0791n, f0 f0Var, d0 d0Var, String str, f0 f0Var2, d0 d0Var2, com.facebook.imagepipeline.request.b bVar, CancellationSignal cancellationSignal) {
            super(interfaceC0791n, f0Var, d0Var, str);
            this.f10365r = f0Var2;
            this.f10366s = d0Var2;
            this.f10367t = bVar;
            this.f10368u = cancellationSignal;
        }

        @Override // com.facebook.imagepipeline.producers.l0, o0.f
        protected void d() {
            super.d();
            this.f10368u.cancel();
        }

        @Override // com.facebook.imagepipeline.producers.l0, o0.f
        protected void e(Exception exc) {
            super.e(exc);
            this.f10365r.c(this.f10366s, "LocalThumbnailBitmapSdk29Producer", false);
            this.f10366s.x("local", "thumbnail_bitmap");
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // o0.f
        /* renamed from: j, reason: merged with bridge method [inline-methods] */
        public void b(AbstractC1951a abstractC1951a) {
            AbstractC1951a.T(abstractC1951a);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.facebook.imagepipeline.producers.l0
        /* renamed from: k, reason: merged with bridge method [inline-methods] */
        public Map i(AbstractC1951a abstractC1951a) {
            return C1821g.of("createdThumbnail", String.valueOf(abstractC1951a != null));
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // o0.f
        /* renamed from: l, reason: merged with bridge method [inline-methods] */
        public AbstractC1951a c() throws IOException {
            String strE;
            Size size = new Size(this.f10367t.getPreferredWidth(), this.f10367t.getPreferredHeight());
            try {
                strE = Q.this.e(this.f10367t);
            } catch (IllegalArgumentException unused) {
                strE = null;
            }
            Bitmap bitmapCreateVideoThumbnail = strE != null ? C1883a.c(C1883a.b(strE)) ? ThumbnailUtils.createVideoThumbnail(new File(strE), size, this.f10368u) : ThumbnailUtils.createImageThumbnail(new File(strE), size, this.f10368u) : null;
            if (bitmapCreateVideoThumbnail == null) {
                bitmapCreateVideoThumbnail = Q.this.f10364b.loadThumbnail(this.f10367t.getSourceUri(), size, this.f10368u);
            }
            if (bitmapCreateVideoThumbnail == null) {
                return null;
            }
            InterfaceC1430e interfaceC1430eA = InterfaceC1430e.A(bitmapCreateVideoThumbnail, W0.d.a(), e1.n.f15282d, 0);
            this.f10366s.R("image_format", "thumbnail");
            interfaceC1430eA.y(this.f10366s.getExtras());
            return AbstractC1951a.e0(interfaceC1430eA);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.facebook.imagepipeline.producers.l0, o0.f
        /* renamed from: m, reason: merged with bridge method [inline-methods] */
        public void f(AbstractC1951a abstractC1951a) {
            super.f(abstractC1951a);
            this.f10365r.c(this.f10366s, "LocalThumbnailBitmapSdk29Producer", abstractC1951a != null);
            this.f10366s.x("local", "thumbnail_bitmap");
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class b extends AbstractC0783f {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ l0 f10370a;

        b(l0 l0Var) {
            this.f10370a = l0Var;
        }

        @Override // com.facebook.imagepipeline.producers.e0
        public void a() {
            this.f10370a.a();
        }
    }

    public Q(Executor executor, ContentResolver contentResolver) {
        this.f10363a = executor;
        this.f10364b = contentResolver;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String e(com.facebook.imagepipeline.request.b bVar) {
        return AbstractC2084e.e(this.f10364b, bVar.getSourceUri());
    }

    @Override // com.facebook.imagepipeline.producers.c0
    public void a(InterfaceC0791n interfaceC0791n, d0 d0Var) {
        f0 f0VarV = d0Var.V();
        com.facebook.imagepipeline.request.b bVarI = d0Var.i();
        d0Var.x("local", "thumbnail_bitmap");
        a aVar = new a(interfaceC0791n, f0VarV, d0Var, "LocalThumbnailBitmapSdk29Producer", f0VarV, d0Var, bVarI, new CancellationSignal());
        d0Var.k(new b(aVar));
        this.f10363a.execute(aVar);
    }
}
