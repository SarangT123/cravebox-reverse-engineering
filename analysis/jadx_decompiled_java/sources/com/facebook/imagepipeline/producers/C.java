package com.facebook.imagepipeline.producers;

import android.net.Uri;
import com.facebook.common.time.RealtimeSinceBootClock;
import com.facebook.imagepipeline.producers.W;
import com.facebook.react.views.image.ReactImageView;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import q0.AbstractC1823i;
import x0.InterfaceC2037b;
import y0.AbstractC2084e;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class C extends AbstractC0781d {

    /* renamed from: a, reason: collision with root package name */
    private int f10295a;

    /* renamed from: b, reason: collision with root package name */
    private String f10296b;

    /* renamed from: c, reason: collision with root package name */
    private final Map f10297c;

    /* renamed from: d, reason: collision with root package name */
    private final ExecutorService f10298d;

    /* renamed from: e, reason: collision with root package name */
    private final InterfaceC2037b f10299e;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class a implements Runnable {

        /* renamed from: m, reason: collision with root package name */
        final /* synthetic */ c f10300m;

        /* renamed from: n, reason: collision with root package name */
        final /* synthetic */ W.a f10301n;

        a(c cVar, W.a aVar) {
            this.f10300m = cVar;
            this.f10301n = aVar;
        }

        @Override // java.lang.Runnable
        public void run() throws Throwable {
            C.this.e(this.f10300m, this.f10301n);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class b extends AbstractC0783f {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Future f10303a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ W.a f10304b;

        b(Future future, W.a aVar) {
            this.f10303a = future;
            this.f10304b = aVar;
        }

        @Override // com.facebook.imagepipeline.producers.e0
        public void a() {
            if (this.f10303a.cancel(false)) {
                this.f10304b.c();
            }
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static class c extends B {

        /* renamed from: f, reason: collision with root package name */
        private long f10306f;

        /* renamed from: g, reason: collision with root package name */
        private long f10307g;

        /* renamed from: h, reason: collision with root package name */
        private long f10308h;

        public c(InterfaceC0791n interfaceC0791n, d0 d0Var) {
            super(interfaceC0791n, d0Var);
        }
    }

    public C(int i6) {
        this(null, null, RealtimeSinceBootClock.get());
        this.f10295a = i6;
    }

    private HttpURLConnection b(Uri uri, int i6) throws IOException {
        HttpURLConnection httpURLConnectionJ = j(uri);
        String str = this.f10296b;
        if (str != null) {
            httpURLConnectionJ.setRequestProperty("User-Agent", str);
        }
        Map map = this.f10297c;
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                httpURLConnectionJ.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
            }
        }
        httpURLConnectionJ.setConnectTimeout(this.f10295a);
        int responseCode = httpURLConnectionJ.getResponseCode();
        if (h(responseCode)) {
            return httpURLConnectionJ;
        }
        if (!g(responseCode)) {
            httpURLConnectionJ.disconnect();
            throw new IOException(String.format("Image URL %s returned HTTP code %d", uri.toString(), Integer.valueOf(responseCode)));
        }
        String headerField = httpURLConnectionJ.getHeaderField("Location");
        httpURLConnectionJ.disconnect();
        Uri uri2 = headerField == null ? null : Uri.parse(headerField);
        String scheme = uri.getScheme();
        if (i6 <= 0 || uri2 == null || AbstractC1823i.a(uri2.getScheme(), scheme)) {
            throw new IOException(i6 == 0 ? c("URL %s follows too many redirects", uri.toString()) : c("URL %s returned %d without a valid redirect", uri.toString(), Integer.valueOf(responseCode)));
        }
        return b(uri2, i6 - 1);
    }

    private static String c(String str, Object... objArr) {
        return String.format(Locale.getDefault(), str, objArr);
    }

    private static boolean g(int i6) {
        if (i6 == 307 || i6 == 308) {
            return true;
        }
        switch (i6) {
            case ReactImageView.REMOTE_IMAGE_FADE_DURATION_MS /* 300 */:
            case 301:
            case 302:
            case 303:
                return true;
            default:
                return false;
        }
    }

    private static boolean h(int i6) {
        return i6 >= 200 && i6 < 300;
    }

    static HttpURLConnection j(Uri uri) {
        return (HttpURLConnection) AbstractC2084e.q(uri).openConnection();
    }

    @Override // com.facebook.imagepipeline.producers.W
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public c createFetchState(InterfaceC0791n interfaceC0791n, d0 d0Var) {
        return new c(interfaceC0791n, d0Var);
    }

    @Override // com.facebook.imagepipeline.producers.W
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public void fetch(c cVar, W.a aVar) {
        cVar.f10306f = this.f10299e.now();
        cVar.b().k(new b(this.f10298d.submit(new a(cVar, aVar)), aVar));
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0040 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:47:? A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    void e(com.facebook.imagepipeline.producers.C.c r5, com.facebook.imagepipeline.producers.W.a r6) throws java.lang.Throwable {
        /*
            r4 = this;
            r0 = 0
            android.net.Uri r1 = r5.g()     // Catch: java.lang.Throwable -> L2d java.io.IOException -> L30
            r2 = 5
            java.net.HttpURLConnection r1 = r4.b(r1, r2)     // Catch: java.lang.Throwable -> L2d java.io.IOException -> L30
            x0.b r2 = r4.f10299e     // Catch: java.lang.Throwable -> L1e java.io.IOException -> L20
            long r2 = r2.now()     // Catch: java.lang.Throwable -> L1e java.io.IOException -> L20
            com.facebook.imagepipeline.producers.C.c.o(r5, r2)     // Catch: java.lang.Throwable -> L1e java.io.IOException -> L20
            if (r1 == 0) goto L22
            java.io.InputStream r0 = r1.getInputStream()     // Catch: java.lang.Throwable -> L1e java.io.IOException -> L20
            r5 = -1
            r6.a(r0, r5)     // Catch: java.lang.Throwable -> L1e java.io.IOException -> L20
            goto L22
        L1e:
            r5 = move-exception
            goto L3e
        L20:
            r5 = move-exception
            goto L32
        L22:
            if (r0 == 0) goto L27
            r0.close()     // Catch: java.io.IOException -> L27
        L27:
            if (r1 == 0) goto L3d
        L29:
            r1.disconnect()
            goto L3d
        L2d:
            r5 = move-exception
            r1 = r0
            goto L3e
        L30:
            r5 = move-exception
            r1 = r0
        L32:
            r6.b(r5)     // Catch: java.lang.Throwable -> L1e
            if (r0 == 0) goto L3a
            r0.close()     // Catch: java.io.IOException -> L3a
        L3a:
            if (r1 == 0) goto L3d
            goto L29
        L3d:
            return
        L3e:
            if (r0 == 0) goto L43
            r0.close()     // Catch: java.io.IOException -> L43
        L43:
            if (r1 == 0) goto L48
            r1.disconnect()
        L48:
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.imagepipeline.producers.C.e(com.facebook.imagepipeline.producers.C$c, com.facebook.imagepipeline.producers.W$a):void");
    }

    @Override // com.facebook.imagepipeline.producers.W
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public Map getExtraMap(c cVar, int i6) {
        HashMap map = new HashMap(4);
        map.put("queue_time", Long.toString(cVar.f10307g - cVar.f10306f));
        map.put("fetch_time", Long.toString(cVar.f10308h - cVar.f10307g));
        map.put("total_time", Long.toString(cVar.f10308h - cVar.f10306f));
        map.put("image_size", Integer.toString(i6));
        return map;
    }

    @Override // com.facebook.imagepipeline.producers.W
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public void onFetchCompletion(c cVar, int i6) {
        cVar.f10308h = this.f10299e.now();
    }

    C(String str, Map map, InterfaceC2037b interfaceC2037b) {
        this.f10298d = Executors.newFixedThreadPool(3);
        this.f10299e = interfaceC2037b;
        this.f10297c = map;
        this.f10296b = str;
    }
}
