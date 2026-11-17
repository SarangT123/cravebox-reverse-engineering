package com.facebook.imagepipeline.producers;

import android.content.ContentResolver;
import android.graphics.Bitmap;
import android.media.MediaMetadataRetriever;
import android.media.ThumbnailUtils;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import e1.InterfaceC1430e;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Map;
import java.util.concurrent.Executor;
import q0.AbstractC1825k;
import q0.C1821g;
import u0.AbstractC1951a;
import y0.AbstractC2084e;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class S implements c0 {

    /* renamed from: a, reason: collision with root package name */
    private final Executor f10372a;

    /* renamed from: b, reason: collision with root package name */
    private final ContentResolver f10373b;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class a extends l0 {

        /* renamed from: r, reason: collision with root package name */
        final /* synthetic */ f0 f10374r;

        /* renamed from: s, reason: collision with root package name */
        final /* synthetic */ d0 f10375s;

        /* renamed from: t, reason: collision with root package name */
        final /* synthetic */ com.facebook.imagepipeline.request.b f10376t;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(InterfaceC0791n interfaceC0791n, f0 f0Var, d0 d0Var, String str, f0 f0Var2, d0 d0Var2, com.facebook.imagepipeline.request.b bVar) {
            super(interfaceC0791n, f0Var, d0Var, str);
            this.f10374r = f0Var2;
            this.f10375s = d0Var2;
            this.f10376t = bVar;
        }

        @Override // com.facebook.imagepipeline.producers.l0, o0.f
        protected void e(Exception exc) {
            super.e(exc);
            this.f10374r.c(this.f10375s, "VideoThumbnailProducer", false);
            this.f10375s.x("local", "video");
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
        public AbstractC1951a c() throws Throwable {
            String strI;
            try {
                strI = S.this.i(this.f10376t);
            } catch (IllegalArgumentException unused) {
                strI = null;
            }
            Bitmap bitmapCreateVideoThumbnail = strI != null ? ThumbnailUtils.createVideoThumbnail(strI, S.g(this.f10376t)) : null;
            if (bitmapCreateVideoThumbnail == null) {
                bitmapCreateVideoThumbnail = S.h(S.this.f10373b, this.f10376t.getSourceUri());
            }
            if (bitmapCreateVideoThumbnail == null) {
                return null;
            }
            InterfaceC1430e interfaceC1430eA = InterfaceC1430e.A(bitmapCreateVideoThumbnail, W0.d.a(), e1.n.f15282d, 0);
            this.f10375s.R("image_format", "thumbnail");
            interfaceC1430eA.y(this.f10375s.getExtras());
            return AbstractC1951a.e0(interfaceC1430eA);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.facebook.imagepipeline.producers.l0, o0.f
        /* renamed from: m, reason: merged with bridge method [inline-methods] */
        public void f(AbstractC1951a abstractC1951a) {
            super.f(abstractC1951a);
            this.f10374r.c(this.f10375s, "VideoThumbnailProducer", abstractC1951a != null);
            this.f10375s.x("local", "video");
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class b extends AbstractC0783f {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ l0 f10378a;

        b(l0 l0Var) {
            this.f10378a = l0Var;
        }

        @Override // com.facebook.imagepipeline.producers.e0
        public void a() {
            this.f10378a.a();
        }
    }

    public S(Executor executor, ContentResolver contentResolver) {
        this.f10372a = executor;
        this.f10373b = contentResolver;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int g(com.facebook.imagepipeline.request.b bVar) {
        return (bVar.getPreferredWidth() > 96 || bVar.getPreferredHeight() > 96) ? 1 : 3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Bitmap h(ContentResolver contentResolver, Uri uri) throws Throwable {
        MediaMetadataRetriever mediaMetadataRetriever;
        MediaMetadataRetriever mediaMetadataRetriever2 = null;
        try {
            ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = contentResolver.openFileDescriptor(uri, "r");
            AbstractC1825k.g(parcelFileDescriptorOpenFileDescriptor);
            mediaMetadataRetriever = new MediaMetadataRetriever();
            try {
                mediaMetadataRetriever.setDataSource(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
                Bitmap frameAtTime = mediaMetadataRetriever.getFrameAtTime(-1L);
                try {
                    mediaMetadataRetriever.release();
                } catch (IOException unused) {
                }
                return frameAtTime;
            } catch (FileNotFoundException unused2) {
                if (mediaMetadataRetriever != null) {
                    try {
                        mediaMetadataRetriever.release();
                    } catch (IOException unused3) {
                    }
                }
                return null;
            } catch (Throwable th) {
                th = th;
                mediaMetadataRetriever2 = mediaMetadataRetriever;
                if (mediaMetadataRetriever2 != null) {
                    try {
                        mediaMetadataRetriever2.release();
                    } catch (IOException unused4) {
                    }
                }
                throw th;
            }
        } catch (FileNotFoundException unused5) {
            mediaMetadataRetriever = null;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String i(com.facebook.imagepipeline.request.b bVar) {
        return AbstractC2084e.e(this.f10373b, bVar.getSourceUri());
    }

    @Override // com.facebook.imagepipeline.producers.c0
    public void a(InterfaceC0791n interfaceC0791n, d0 d0Var) {
        f0 f0VarV = d0Var.V();
        com.facebook.imagepipeline.request.b bVarI = d0Var.i();
        d0Var.x("local", "video");
        a aVar = new a(interfaceC0791n, f0VarV, d0Var, "VideoThumbnailProducer", f0VarV, d0Var, bVarI);
        d0Var.k(new b(aVar));
        this.f10372a.execute(aVar);
    }
}
