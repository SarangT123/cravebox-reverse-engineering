package Z0;

import a1.C0497b;
import android.net.Uri;
import android.os.StrictMode;
import com.facebook.imagepipeline.producers.c0;
import com.facebook.imagepipeline.producers.k0;
import com.facebook.imagepipeline.producers.o0;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.facebook.imagepipeline.request.b;
import g1.C1477b;
import g1.C1478c;
import g1.InterfaceC1479d;
import g1.InterfaceC1480e;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import m0.InterfaceC1682a;
import q0.InterfaceC1826l;
import q0.InterfaceC1828n;
import y0.AbstractC2084e;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: Z0.t, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0455t {

    /* renamed from: n, reason: collision with root package name */
    public static final a f5783n = new a(null);

    /* renamed from: o, reason: collision with root package name */
    private static final CancellationException f5784o = new CancellationException("Prefetching is not enabled");

    /* renamed from: p, reason: collision with root package name */
    private static final CancellationException f5785p = new CancellationException("ImageRequest is null");

    /* renamed from: q, reason: collision with root package name */
    private static final CancellationException f5786q = new CancellationException("Modified URL is null");

    /* renamed from: a, reason: collision with root package name */
    private final W f5787a;

    /* renamed from: b, reason: collision with root package name */
    private final InterfaceC1828n f5788b;

    /* renamed from: c, reason: collision with root package name */
    private final InterfaceC1828n f5789c;

    /* renamed from: d, reason: collision with root package name */
    private final InterfaceC1480e f5790d;

    /* renamed from: e, reason: collision with root package name */
    private final InterfaceC1479d f5791e;

    /* renamed from: f, reason: collision with root package name */
    private final X0.x f5792f;

    /* renamed from: g, reason: collision with root package name */
    private final X0.x f5793g;

    /* renamed from: h, reason: collision with root package name */
    private final X0.k f5794h;

    /* renamed from: i, reason: collision with root package name */
    private final o0 f5795i;

    /* renamed from: j, reason: collision with root package name */
    private final InterfaceC1828n f5796j;

    /* renamed from: k, reason: collision with root package name */
    private final AtomicLong f5797k;

    /* renamed from: l, reason: collision with root package name */
    private final InterfaceC1828n f5798l;

    /* renamed from: m, reason: collision with root package name */
    private final InterfaceC0457v f5799m;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: Z0.t$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: Z0.t$b */
    public /* synthetic */ class b {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f5800a;

        static {
            int[] iArr = new int[b.EnumC0208b.values().length];
            try {
                iArr[b.EnumC0208b.DEFAULT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[b.EnumC0208b.SMALL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[b.EnumC0208b.DYNAMIC.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f5800a = iArr;
        }
    }

    public C0455t(W producerSequenceFactory, Set requestListeners, Set requestListener2s, InterfaceC1828n isPrefetchEnabledSupplier, X0.x bitmapMemoryCache, X0.x encodedMemoryCache, InterfaceC1828n diskCachesStoreSupplier, X0.k cacheKeyFactory, o0 threadHandoffProducerQueue, InterfaceC1828n suppressBitmapPrefetchingSupplier, InterfaceC1828n lazyDataSource, InterfaceC1682a interfaceC1682a, InterfaceC0457v config) {
        kotlin.jvm.internal.m.f(producerSequenceFactory, "producerSequenceFactory");
        kotlin.jvm.internal.m.f(requestListeners, "requestListeners");
        kotlin.jvm.internal.m.f(requestListener2s, "requestListener2s");
        kotlin.jvm.internal.m.f(isPrefetchEnabledSupplier, "isPrefetchEnabledSupplier");
        kotlin.jvm.internal.m.f(bitmapMemoryCache, "bitmapMemoryCache");
        kotlin.jvm.internal.m.f(encodedMemoryCache, "encodedMemoryCache");
        kotlin.jvm.internal.m.f(diskCachesStoreSupplier, "diskCachesStoreSupplier");
        kotlin.jvm.internal.m.f(cacheKeyFactory, "cacheKeyFactory");
        kotlin.jvm.internal.m.f(threadHandoffProducerQueue, "threadHandoffProducerQueue");
        kotlin.jvm.internal.m.f(suppressBitmapPrefetchingSupplier, "suppressBitmapPrefetchingSupplier");
        kotlin.jvm.internal.m.f(lazyDataSource, "lazyDataSource");
        kotlin.jvm.internal.m.f(config, "config");
        this.f5787a = producerSequenceFactory;
        this.f5788b = isPrefetchEnabledSupplier;
        this.f5789c = diskCachesStoreSupplier;
        this.f5790d = new C1478c(requestListeners);
        this.f5791e = new C1477b(requestListener2s);
        this.f5797k = new AtomicLong();
        this.f5792f = bitmapMemoryCache;
        this.f5793g = encodedMemoryCache;
        this.f5794h = cacheKeyFactory;
        this.f5795i = threadHandoffProducerQueue;
        this.f5796j = suppressBitmapPrefetchingSupplier;
        this.f5798l = lazyDataSource;
        this.f5799m = config;
    }

    private final A0.c A(c0 c0Var, com.facebook.imagepipeline.request.b bVar, b.c cVar, Object obj, InterfaceC1480e interfaceC1480e, String str) {
        return B(c0Var, bVar, cVar, obj, interfaceC1480e, str, null);
    }

    private final A0.c B(c0 c0Var, com.facebook.imagepipeline.request.b bVar, b.c cVar, Object obj, InterfaceC1480e interfaceC1480e, String str, Map map) {
        A0.c cVarB;
        if (!k1.b.d()) {
            com.facebook.imagepipeline.producers.E e6 = new com.facebook.imagepipeline.producers.E(q(bVar, interfaceC1480e), this.f5791e);
            try {
                b.c cVarE = b.c.e(bVar.getLowestPermittedRequestLevel(), cVar);
                kotlin.jvm.internal.m.e(cVarE, "getMax(...)");
                k0 k0Var = new k0(bVar, n(), str, e6, obj, cVarE, false, bVar.getProgressiveRenderingEnabled() || !AbstractC2084e.o(bVar.getSourceUri()), bVar.getPriority(), this.f5799m);
                k0Var.y(map);
                return C0497b.G(c0Var, k0Var, e6);
            } catch (Exception e7) {
                return A0.d.b(e7);
            }
        }
        k1.b.a("ImagePipeline#submitFetchRequest");
        try {
            com.facebook.imagepipeline.producers.E e8 = new com.facebook.imagepipeline.producers.E(q(bVar, interfaceC1480e), this.f5791e);
            try {
                b.c cVarE2 = b.c.e(bVar.getLowestPermittedRequestLevel(), cVar);
                kotlin.jvm.internal.m.e(cVarE2, "getMax(...)");
                k0 k0Var2 = new k0(bVar, n(), str, e8, obj, cVarE2, false, bVar.getProgressiveRenderingEnabled() || !AbstractC2084e.o(bVar.getSourceUri()), bVar.getPriority(), this.f5799m);
                k0Var2.y(map);
                cVarB = C0497b.G(c0Var, k0Var2, e8);
            } catch (Exception e9) {
                cVarB = A0.d.b(e9);
            }
            k1.b.b();
            return cVarB;
        } catch (Throwable th) {
            k1.b.b();
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x006c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final A0.c C(com.facebook.imagepipeline.producers.c0 r11, com.facebook.imagepipeline.request.b r12, com.facebook.imagepipeline.request.b.c r13, java.lang.Object r14, Y0.f r15, g1.InterfaceC1480e r16) throws java.lang.NumberFormatException {
        /*
            r10 = this;
            com.facebook.imagepipeline.producers.E r3 = new com.facebook.imagepipeline.producers.E
            r0 = r16
            g1.e r0 = r10.q(r12, r0)
            g1.d r1 = r10.f5791e
            r3.<init>(r0, r1)
            android.net.Uri r0 = r12.getSourceUri()
            java.lang.String r1 = "getSourceUri(...)"
            kotlin.jvm.internal.m.e(r0, r1)
            R0.c r1 = R0.b.f4169b
            android.net.Uri r1 = r1.a(r0, r14)
            if (r1 != 0) goto L2a
            java.util.concurrent.CancellationException r11 = Z0.C0455t.f5786q
            A0.c r11 = A0.d.b(r11)
            java.lang.String r12 = "immediateFailedDataSource(...)"
            kotlin.jvm.internal.m.e(r11, r12)
            return r11
        L2a:
            boolean r0 = kotlin.jvm.internal.m.b(r0, r1)
            if (r0 == 0) goto L32
        L30:
            r1 = r12
            goto L3f
        L32:
            com.facebook.imagepipeline.request.ImageRequestBuilder r12 = com.facebook.imagepipeline.request.ImageRequestBuilder.b(r12)
            com.facebook.imagepipeline.request.ImageRequestBuilder r12 = r12.R(r1)
            com.facebook.imagepipeline.request.b r12 = r12.a()
            goto L30
        L3f:
            com.facebook.imagepipeline.request.b$c r12 = r1.getLowestPermittedRequestLevel()     // Catch: java.lang.Exception -> L69
            com.facebook.imagepipeline.request.b$c r5 = com.facebook.imagepipeline.request.b.c.e(r12, r13)     // Catch: java.lang.Exception -> L69
            java.lang.String r12 = "getMax(...)"
            kotlin.jvm.internal.m.e(r5, r12)     // Catch: java.lang.Exception -> L69
            com.facebook.imagepipeline.producers.k0 r0 = new com.facebook.imagepipeline.producers.k0     // Catch: java.lang.Exception -> L69
            java.lang.String r2 = r10.n()     // Catch: java.lang.Exception -> L69
            Z0.v r12 = r10.f5799m     // Catch: java.lang.Exception -> L69
            Z0.x r12 = r12.F()     // Catch: java.lang.Exception -> L69
            if (r12 == 0) goto L6c
            boolean r12 = r12.b()     // Catch: java.lang.Exception -> L69
            r13 = 1
            if (r12 != r13) goto L6c
            boolean r12 = r1.getProgressiveRenderingEnabled()     // Catch: java.lang.Exception -> L69
            if (r12 == 0) goto L6c
        L67:
            r7 = r13
            goto L6e
        L69:
            r0 = move-exception
            r11 = r0
            goto L7d
        L6c:
            r13 = 0
            goto L67
        L6e:
            Z0.v r9 = r10.f5799m     // Catch: java.lang.Exception -> L69
            r6 = 1
            r4 = r14
            r8 = r15
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9)     // Catch: java.lang.Exception -> L69
            a1.c$a r12 = a1.c.f6555j     // Catch: java.lang.Exception -> L69
            A0.c r11 = r12.a(r11, r0, r3)     // Catch: java.lang.Exception -> L69
            return r11
        L7d:
            A0.c r11 = A0.d.b(r11)
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: Z0.C0455t.C(com.facebook.imagepipeline.producers.c0, com.facebook.imagepipeline.request.b, com.facebook.imagepipeline.request.b$c, java.lang.Object, Y0.f, g1.e):A0.c");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean f(k0.d it) {
        kotlin.jvm.internal.m.f(it, "it");
        return true;
    }

    public static /* synthetic */ A0.c m(C0455t c0455t, com.facebook.imagepipeline.request.b bVar, Object obj, b.c cVar, InterfaceC1480e interfaceC1480e, String str, int i6, Object obj2) {
        if ((i6 & 4) != 0) {
            cVar = null;
        }
        if ((i6 & 8) != 0) {
            interfaceC1480e = null;
        }
        if ((i6 & 16) != 0) {
            str = null;
        }
        return c0455t.l(bVar, obj, cVar, interfaceC1480e, str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final boolean v(com.facebook.imagepipeline.request.b bVar) {
        Object obj = this.f5789c.get();
        kotlin.jvm.internal.m.e(obj, "get(...)");
        InterfaceC0439c interfaceC0439c = (InterfaceC0439c) obj;
        k0.d dVarD = this.f5794h.d(bVar, null);
        String diskCacheId = bVar.getDiskCacheId();
        if (diskCacheId != null) {
            X0.j jVar = (X0.j) interfaceC0439c.a().get(diskCacheId);
            if (jVar == null) {
                return false;
            }
            kotlin.jvm.internal.m.c(dVarD);
            return jVar.k(dVarD);
        }
        Iterator it = interfaceC0439c.a().entrySet().iterator();
        while (it.hasNext()) {
            X0.j jVar2 = (X0.j) ((Map.Entry) it.next()).getValue();
            kotlin.jvm.internal.m.c(dVarD);
            if (jVar2.k(dVarD)) {
                return true;
            }
        }
        return false;
    }

    private final InterfaceC1826l w(final Uri uri) {
        return new InterfaceC1826l() { // from class: Z0.r
            @Override // q0.InterfaceC1826l
            public final boolean apply(Object obj) {
                return C0455t.x(uri, (k0.d) obj);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean x(Uri uri, k0.d key) {
        kotlin.jvm.internal.m.f(uri, "$uri");
        kotlin.jvm.internal.m.f(key, "key");
        return key.a(uri);
    }

    public final void c() {
        e();
        d();
    }

    public final void d() {
        Object obj = this.f5789c.get();
        kotlin.jvm.internal.m.e(obj, "get(...)");
        InterfaceC0439c interfaceC0439c = (InterfaceC0439c) obj;
        interfaceC0439c.c().h();
        interfaceC0439c.b().h();
        Iterator it = interfaceC0439c.a().entrySet().iterator();
        while (it.hasNext()) {
            ((X0.j) ((Map.Entry) it.next()).getValue()).h();
        }
    }

    public final void e() {
        InterfaceC1826l interfaceC1826l = new InterfaceC1826l() { // from class: Z0.s
            @Override // q0.InterfaceC1826l
            public final boolean apply(Object obj) {
                return C0455t.f((k0.d) obj);
            }
        };
        this.f5792f.b(interfaceC1826l);
        this.f5793g.b(interfaceC1826l);
    }

    public final void g(Uri uri) {
        kotlin.jvm.internal.m.f(uri, "uri");
        j(uri);
        h(uri);
    }

    public final void h(Uri uri) {
        com.facebook.imagepipeline.request.b bVarFromUri = com.facebook.imagepipeline.request.b.fromUri(uri);
        if (bVarFromUri == null) {
            throw new IllegalStateException("Required value was null.");
        }
        i(bVarFromUri);
    }

    public final void i(com.facebook.imagepipeline.request.b bVar) {
        if (bVar == null) {
            return;
        }
        k0.d dVarD = this.f5794h.d(bVar, null);
        Object obj = this.f5789c.get();
        kotlin.jvm.internal.m.e(obj, "get(...)");
        InterfaceC0439c interfaceC0439c = (InterfaceC0439c) obj;
        X0.j jVarC = interfaceC0439c.c();
        kotlin.jvm.internal.m.c(dVarD);
        jVarC.s(dVarD);
        interfaceC0439c.b().s(dVarD);
        Iterator it = interfaceC0439c.a().entrySet().iterator();
        while (it.hasNext()) {
            ((X0.j) ((Map.Entry) it.next()).getValue()).s(dVarD);
        }
    }

    public final void j(Uri uri) {
        kotlin.jvm.internal.m.f(uri, "uri");
        InterfaceC1826l interfaceC1826lW = w(uri);
        this.f5792f.b(interfaceC1826lW);
        this.f5793g.b(interfaceC1826lW);
    }

    public final A0.c k(com.facebook.imagepipeline.request.b bVar, Object obj) {
        return m(this, bVar, obj, null, null, null, 24, null);
    }

    public final A0.c l(com.facebook.imagepipeline.request.b bVar, Object obj, b.c cVar, InterfaceC1480e interfaceC1480e, String str) {
        if (bVar == null) {
            A0.c cVarB = A0.d.b(new NullPointerException());
            kotlin.jvm.internal.m.e(cVarB, "immediateFailedDataSource(...)");
            return cVarB;
        }
        try {
            c0 c0VarE = this.f5787a.E(bVar);
            if (cVar == null) {
                cVar = b.c.FULL_FETCH;
            }
            return A(c0VarE, bVar, cVar, obj, interfaceC1480e, str);
        } catch (Exception e6) {
            return A0.d.b(e6);
        }
    }

    public final String n() {
        return String.valueOf(this.f5797k.getAndIncrement());
    }

    public final X0.x o() {
        return this.f5792f;
    }

    public final X0.k p() {
        return this.f5794h;
    }

    public final InterfaceC1480e q(com.facebook.imagepipeline.request.b bVar, InterfaceC1480e interfaceC1480e) {
        if (bVar != null) {
            return interfaceC1480e == null ? bVar.getRequestListener() == null ? this.f5790d : new C1478c(this.f5790d, bVar.getRequestListener()) : bVar.getRequestListener() == null ? new C1478c(this.f5790d, interfaceC1480e) : new C1478c(this.f5790d, interfaceC1480e, bVar.getRequestListener());
        }
        throw new IllegalStateException("Required value was null.");
    }

    public final boolean r(Uri uri) {
        if (uri == null) {
            return false;
        }
        return this.f5792f.c(w(uri));
    }

    public final boolean s(Uri uri) {
        return t(uri, b.EnumC0208b.SMALL) || t(uri, b.EnumC0208b.DEFAULT) || t(uri, b.EnumC0208b.DYNAMIC);
    }

    public final boolean t(Uri uri, b.EnumC0208b enumC0208b) throws NumberFormatException {
        com.facebook.imagepipeline.request.b bVarA = ImageRequestBuilder.x(uri).A(enumC0208b).a();
        kotlin.jvm.internal.m.c(bVarA);
        return u(bVarA);
    }

    public final boolean u(com.facebook.imagepipeline.request.b imageRequest) {
        boolean zK;
        kotlin.jvm.internal.m.f(imageRequest, "imageRequest");
        Object obj = this.f5789c.get();
        kotlin.jvm.internal.m.e(obj, "get(...)");
        InterfaceC0439c interfaceC0439c = (InterfaceC0439c) obj;
        k0.d dVarD = this.f5794h.d(imageRequest, null);
        b.EnumC0208b cacheChoice = imageRequest.getCacheChoice();
        kotlin.jvm.internal.m.e(cacheChoice, "getCacheChoice(...)");
        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
        try {
            int i6 = b.f5800a[cacheChoice.ordinal()];
            if (i6 == 1) {
                X0.j jVarC = interfaceC0439c.c();
                kotlin.jvm.internal.m.c(dVarD);
                zK = jVarC.k(dVarD);
            } else if (i6 == 2) {
                X0.j jVarB = interfaceC0439c.b();
                kotlin.jvm.internal.m.c(dVarD);
                zK = jVarB.k(dVarD);
            } else {
                if (i6 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                zK = v(imageRequest);
            }
            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
            return zK;
        } catch (Throwable th) {
            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
            throw th;
        }
    }

    public final A0.c y(com.facebook.imagepipeline.request.b bVar, Object obj) {
        return z(bVar, obj, Y0.f.f5516o, null);
    }

    public final A0.c z(com.facebook.imagepipeline.request.b bVar, Object obj, Y0.f priority, InterfaceC1480e interfaceC1480e) {
        kotlin.jvm.internal.m.f(priority, "priority");
        if (!((Boolean) this.f5788b.get()).booleanValue()) {
            A0.c cVarB = A0.d.b(f5784o);
            kotlin.jvm.internal.m.e(cVarB, "immediateFailedDataSource(...)");
            return cVarB;
        }
        if (bVar == null) {
            A0.c cVarB2 = A0.d.b(new NullPointerException("imageRequest is null"));
            kotlin.jvm.internal.m.c(cVarB2);
            return cVarB2;
        }
        try {
            return C(this.f5787a.G(bVar), bVar, b.c.FULL_FETCH, obj, priority, interfaceC1480e);
        } catch (Exception e6) {
            return A0.d.b(e6);
        }
    }
}
