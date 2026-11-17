package X0;

import android.net.Uri;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class p implements k {

    /* renamed from: a, reason: collision with root package name */
    private static p f5398a = null;

    /* renamed from: b, reason: collision with root package name */
    private static boolean f5399b = false;

    protected p() {
    }

    public static synchronized p f() {
        try {
            if (f5398a == null) {
                f5398a = new p();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f5398a;
    }

    @Override // X0.k
    public k0.d a(com.facebook.imagepipeline.request.b bVar, Object obj) {
        C0434b c0434b = new C0434b(e(bVar.getSourceUri()).toString(), bVar.getResizeOptions(), bVar.getRotationOptions(), bVar.getImageDecodeOptions(), null, null);
        if (f5399b) {
            c0434b.d(null);
            return c0434b;
        }
        c0434b.d(obj);
        return c0434b;
    }

    @Override // X0.k
    public k0.d b(com.facebook.imagepipeline.request.b bVar, Uri uri, Object obj) {
        return new k0.i(e(uri).toString());
    }

    @Override // X0.k
    public k0.d c(com.facebook.imagepipeline.request.b bVar, Object obj) {
        k0.d dVar;
        String name;
        com.facebook.imagepipeline.request.c postprocessor = bVar.getPostprocessor();
        if (postprocessor != null) {
            k0.d postprocessorCacheKey = postprocessor.getPostprocessorCacheKey();
            name = postprocessor.getClass().getName();
            dVar = postprocessorCacheKey;
        } else {
            dVar = null;
            name = null;
        }
        C0434b c0434b = new C0434b(e(bVar.getSourceUri()).toString(), bVar.getResizeOptions(), bVar.getRotationOptions(), bVar.getImageDecodeOptions(), dVar, name);
        if (f5399b) {
            c0434b.d(null);
            return c0434b;
        }
        c0434b.d(obj);
        return c0434b;
    }

    @Override // X0.k
    public k0.d d(com.facebook.imagepipeline.request.b bVar, Object obj) {
        return b(bVar, bVar.getSourceUri(), obj);
    }

    protected Uri e(Uri uri) {
        return uri;
    }
}
