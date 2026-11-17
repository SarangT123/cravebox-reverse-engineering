package com.facebook.imagepipeline.backends.okhttp3;

import H5.B;
import H5.C0345d;
import H5.D;
import H5.E;
import H5.InterfaceC0346e;
import H5.InterfaceC0347f;
import H5.z;
import S4.o;
import S4.v;
import android.net.Uri;
import android.os.Looper;
import android.os.SystemClock;
import com.facebook.imagepipeline.backends.okhttp3.b;
import com.facebook.imagepipeline.producers.AbstractC0781d;
import com.facebook.imagepipeline.producers.AbstractC0783f;
import com.facebook.imagepipeline.producers.B;
import com.facebook.imagepipeline.producers.InterfaceC0791n;
import com.facebook.imagepipeline.producers.W;
import com.facebook.imagepipeline.producers.d0;
import d5.AbstractC1418b;
import java.io.IOException;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.m;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class b extends AbstractC0781d {
    private static final a Companion = new a(null);
    private static final String FETCH_TIME = "fetch_time";
    private static final String IMAGE_SIZE = "image_size";
    private static final String QUEUE_TIME = "queue_time";
    private static final String TOTAL_TIME = "total_time";
    private final C0345d cacheControl;
    private final InterfaceC0346e.a callFactory;
    private final Executor cancellationExecutor;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: com.facebook.imagepipeline.backends.okhttp3.b$b, reason: collision with other inner class name */
    public static final class C0202b extends B {

        /* renamed from: f, reason: collision with root package name */
        public long f10240f;

        /* renamed from: g, reason: collision with root package name */
        public long f10241g;

        /* renamed from: h, reason: collision with root package name */
        public long f10242h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0202b(InterfaceC0791n consumer, d0 producerContext) {
            super(consumer, producerContext);
            m.f(consumer, "consumer");
            m.f(producerContext, "producerContext");
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class c extends AbstractC0783f {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ InterfaceC0346e f10243a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ b f10244b;

        c(InterfaceC0346e interfaceC0346e, b bVar) {
            this.f10243a = interfaceC0346e;
            this.f10244b = bVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void f(InterfaceC0346e interfaceC0346e) {
            interfaceC0346e.cancel();
        }

        @Override // com.facebook.imagepipeline.producers.e0
        public void a() {
            if (!m.b(Looper.myLooper(), Looper.getMainLooper())) {
                this.f10243a.cancel();
                return;
            }
            Executor executor = this.f10244b.cancellationExecutor;
            final InterfaceC0346e interfaceC0346e = this.f10243a;
            executor.execute(new Runnable() { // from class: com.facebook.imagepipeline.backends.okhttp3.c
                @Override // java.lang.Runnable
                public final void run() {
                    b.c.f(interfaceC0346e);
                }
            });
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class d implements InterfaceC0347f {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ C0202b f10245a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ b f10246b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ W.a f10247c;

        d(C0202b c0202b, b bVar, W.a aVar) {
            this.f10245a = c0202b;
            this.f10246b = bVar;
            this.f10247c = aVar;
        }

        @Override // H5.InterfaceC0347f
        public void onFailure(InterfaceC0346e call, IOException e6) {
            m.f(call, "call");
            m.f(e6, "e");
            this.f10246b.a(call, e6, this.f10247c);
        }

        @Override // H5.InterfaceC0347f
        public void onResponse(InterfaceC0346e call, D response) throws IOException {
            m.f(call, "call");
            m.f(response, "response");
            this.f10245a.f10241g = SystemClock.elapsedRealtime();
            E eT = response.t();
            if (eT == null) {
                b bVar = this.f10246b;
                bVar.a(call, bVar.b("Response body null: " + response, response), this.f10247c);
                return;
            }
            b bVar2 = this.f10246b;
            W.a aVar = this.f10247c;
            C0202b c0202b = this.f10245a;
            try {
                try {
                    if (response.Z()) {
                        Y0.b bVarC = Y0.b.f5485c.c(response.T("Content-Range"));
                        if (bVarC != null && (bVarC.f5487a != 0 || bVarC.f5488b != Integer.MAX_VALUE)) {
                            c0202b.j(bVarC);
                            c0202b.i(8);
                        }
                        aVar.a(eT.byteStream(), eT.contentLength() < 0 ? 0 : (int) eT.contentLength());
                    } else {
                        bVar2.a(call, bVar2.b("Unexpected HTTP code " + response, response), aVar);
                    }
                } catch (Exception e6) {
                    bVar2.a(call, e6, aVar);
                }
                v vVar = v.f4429a;
                AbstractC1418b.a(eT, null);
            } finally {
            }
        }
    }

    public /* synthetic */ b(InterfaceC0346e.a aVar, Executor executor, boolean z6, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this(aVar, executor, (i6 & 4) != 0 ? true : z6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(InterfaceC0346e interfaceC0346e, Exception exc, W.a aVar) {
        if (interfaceC0346e.t()) {
            aVar.c();
        } else {
            aVar.b(exc);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final IOException b(String str, D d6) {
        return new IOException(str, OkHttpNetworkFetcherException.f10236o.a(d6));
    }

    protected void fetchWithRequest(C0202b fetchState, W.a callback, H5.B request) {
        m.f(fetchState, "fetchState");
        m.f(callback, "callback");
        m.f(request, "request");
        InterfaceC0346e interfaceC0346eA = this.callFactory.a(request);
        fetchState.b().k(new c(interfaceC0346eA, this));
        interfaceC0346eA.i(new d(fetchState, this, callback));
    }

    public b(InterfaceC0346e.a callFactory, Executor cancellationExecutor, boolean z6) {
        m.f(callFactory, "callFactory");
        m.f(cancellationExecutor, "cancellationExecutor");
        this.callFactory = callFactory;
        this.cancellationExecutor = cancellationExecutor;
        this.cacheControl = z6 ? new C0345d.a().e().a() : null;
    }

    @Override // com.facebook.imagepipeline.producers.W
    public C0202b createFetchState(InterfaceC0791n consumer, d0 context) {
        m.f(consumer, "consumer");
        m.f(context, "context");
        return new C0202b(consumer, context);
    }

    @Override // com.facebook.imagepipeline.producers.W
    public void fetch(C0202b fetchState, W.a callback) {
        m.f(fetchState, "fetchState");
        m.f(callback, "callback");
        fetchState.f10240f = SystemClock.elapsedRealtime();
        Uri uriG = fetchState.g();
        m.e(uriG, "getUri(...)");
        try {
            B.a aVarD = new B.a().m(uriG.toString()).d();
            C0345d c0345d = this.cacheControl;
            if (c0345d != null) {
                aVarD.c(c0345d);
            }
            Y0.b bytesRange = fetchState.b().i().getBytesRange();
            if (bytesRange != null) {
                aVarD.a("Range", bytesRange.f());
            }
            H5.B b6 = aVarD.b();
            m.e(b6, "build(...)");
            fetchWithRequest(fetchState, callback, b6);
        } catch (Exception e6) {
            callback.b(e6);
        }
    }

    @Override // com.facebook.imagepipeline.producers.W
    public Map<String, String> getExtraMap(C0202b fetchState, int i6) {
        m.f(fetchState, "fetchState");
        return T4.E.j(o.a(QUEUE_TIME, String.valueOf(fetchState.f10241g - fetchState.f10240f)), o.a(FETCH_TIME, String.valueOf(fetchState.f10242h - fetchState.f10241g)), o.a(TOTAL_TIME, String.valueOf(fetchState.f10242h - fetchState.f10240f)), o.a(IMAGE_SIZE, String.valueOf(i6)));
    }

    @Override // com.facebook.imagepipeline.producers.W
    public void onFetchCompletion(C0202b fetchState, int i6) {
        m.f(fetchState, "fetchState");
        fetchState.f10242h = SystemClock.elapsedRealtime();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public b(z okHttpClient) {
        m.f(okHttpClient, "okHttpClient");
        ExecutorService executorServiceD = okHttpClient.s().d();
        m.e(executorServiceD, "executorService(...)");
        this(okHttpClient, executorServiceD, false, 4, null);
    }
}
