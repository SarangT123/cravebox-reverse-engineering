package Z0;

import android.content.ContentResolver;
import android.net.Uri;
import android.os.Build;
import com.facebook.imagepipeline.producers.C0778a;
import com.facebook.imagepipeline.producers.C0784g;
import com.facebook.imagepipeline.producers.C0785h;
import com.facebook.imagepipeline.producers.C0786i;
import com.facebook.imagepipeline.producers.C0788k;
import com.facebook.imagepipeline.producers.C0789l;
import com.facebook.imagepipeline.producers.C0792o;
import com.facebook.imagepipeline.producers.C0793p;
import com.facebook.imagepipeline.producers.C0795s;
import com.facebook.imagepipeline.producers.C0797u;
import com.facebook.imagepipeline.producers.C0798v;
import com.facebook.imagepipeline.producers.C0800x;
import com.facebook.imagepipeline.producers.C0802z;
import com.facebook.imagepipeline.producers.X;
import com.facebook.imagepipeline.producers.a0;
import com.facebook.imagepipeline.producers.c0;
import com.facebook.imagepipeline.producers.h0;
import com.facebook.imagepipeline.producers.i0;
import com.facebook.imagepipeline.producers.j0;
import com.facebook.imagepipeline.producers.m0;
import com.facebook.imagepipeline.producers.o0;
import com.facebook.imagepipeline.producers.q0;
import com.facebook.imagepipeline.producers.s0;
import com.facebook.imagepipeline.producers.t0;
import com.facebook.imagepipeline.request.b;
import g5.InterfaceC1490a;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.jvm.internal.DefaultConstructorMarker;
import q0.AbstractC1825k;
import s0.C1883a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class W {

    /* renamed from: K, reason: collision with root package name */
    public static final a f5704K = new a(null);

    /* renamed from: A, reason: collision with root package name */
    private final Lazy f5705A;

    /* renamed from: B, reason: collision with root package name */
    private final Lazy f5706B;

    /* renamed from: C, reason: collision with root package name */
    private final Lazy f5707C;

    /* renamed from: D, reason: collision with root package name */
    private final Lazy f5708D;

    /* renamed from: E, reason: collision with root package name */
    private final Lazy f5709E;

    /* renamed from: F, reason: collision with root package name */
    private final Lazy f5710F;

    /* renamed from: G, reason: collision with root package name */
    private final Lazy f5711G;

    /* renamed from: H, reason: collision with root package name */
    private final Lazy f5712H;

    /* renamed from: I, reason: collision with root package name */
    private final Lazy f5713I;

    /* renamed from: J, reason: collision with root package name */
    private final Lazy f5714J;

    /* renamed from: a, reason: collision with root package name */
    private final ContentResolver f5715a;

    /* renamed from: b, reason: collision with root package name */
    private final C f5716b;

    /* renamed from: c, reason: collision with root package name */
    private final com.facebook.imagepipeline.producers.W f5717c;

    /* renamed from: d, reason: collision with root package name */
    private final boolean f5718d;

    /* renamed from: e, reason: collision with root package name */
    private final boolean f5719e;

    /* renamed from: f, reason: collision with root package name */
    private final o0 f5720f;

    /* renamed from: g, reason: collision with root package name */
    private final EnumC0450n f5721g;

    /* renamed from: h, reason: collision with root package name */
    private final boolean f5722h;

    /* renamed from: i, reason: collision with root package name */
    private final boolean f5723i;

    /* renamed from: j, reason: collision with root package name */
    private final boolean f5724j;

    /* renamed from: k, reason: collision with root package name */
    private final l1.d f5725k;

    /* renamed from: l, reason: collision with root package name */
    private final boolean f5726l;

    /* renamed from: m, reason: collision with root package name */
    private final boolean f5727m;

    /* renamed from: n, reason: collision with root package name */
    private final boolean f5728n;

    /* renamed from: o, reason: collision with root package name */
    private final Set f5729o;

    /* renamed from: p, reason: collision with root package name */
    private Map f5730p;

    /* renamed from: q, reason: collision with root package name */
    private Map f5731q;

    /* renamed from: r, reason: collision with root package name */
    private Map f5732r;

    /* renamed from: s, reason: collision with root package name */
    private final Lazy f5733s;

    /* renamed from: t, reason: collision with root package name */
    private final Lazy f5734t;

    /* renamed from: u, reason: collision with root package name */
    private final Lazy f5735u;

    /* renamed from: v, reason: collision with root package name */
    private final Lazy f5736v;

    /* renamed from: w, reason: collision with root package name */
    private final Lazy f5737w;

    /* renamed from: x, reason: collision with root package name */
    private final Lazy f5738x;

    /* renamed from: y, reason: collision with root package name */
    private final Lazy f5739y;

    /* renamed from: z, reason: collision with root package name */
    private final Lazy f5740z;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String c(Uri uri) {
            String string = uri.toString();
            kotlin.jvm.internal.m.e(string, "toString(...)");
            if (string.length() <= 30) {
                return string;
            }
            String strSubstring = string.substring(0, 30);
            kotlin.jvm.internal.m.e(strSubstring, "substring(...)");
            return strSubstring + "...";
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void d(com.facebook.imagepipeline.request.b bVar) {
            AbstractC1825k.b(Boolean.valueOf(bVar.getLowestPermittedRequestLevel().i() <= b.c.ENCODED_MEMORY_CACHE.i()));
        }

        private a() {
        }
    }

    public W(ContentResolver contentResolver, C producerFactory, com.facebook.imagepipeline.producers.W networkFetcher, boolean z6, boolean z7, o0 threadHandoffProducerQueue, EnumC0450n downsampleMode, boolean z8, boolean z9, boolean z10, l1.d imageTranscoderFactory, boolean z11, boolean z12, boolean z13, Set set) {
        kotlin.jvm.internal.m.f(contentResolver, "contentResolver");
        kotlin.jvm.internal.m.f(producerFactory, "producerFactory");
        kotlin.jvm.internal.m.f(networkFetcher, "networkFetcher");
        kotlin.jvm.internal.m.f(threadHandoffProducerQueue, "threadHandoffProducerQueue");
        kotlin.jvm.internal.m.f(downsampleMode, "downsampleMode");
        kotlin.jvm.internal.m.f(imageTranscoderFactory, "imageTranscoderFactory");
        this.f5715a = contentResolver;
        this.f5716b = producerFactory;
        this.f5717c = networkFetcher;
        this.f5718d = z6;
        this.f5719e = z7;
        this.f5720f = threadHandoffProducerQueue;
        this.f5721g = downsampleMode;
        this.f5722h = z8;
        this.f5723i = z9;
        this.f5724j = z10;
        this.f5725k = imageTranscoderFactory;
        this.f5726l = z11;
        this.f5727m = z12;
        this.f5728n = z13;
        this.f5729o = set;
        this.f5730p = new LinkedHashMap();
        this.f5731q = new LinkedHashMap();
        this.f5732r = new LinkedHashMap();
        this.f5733s = S4.f.b(new InterfaceC1490a() { // from class: Z0.D
            @Override // g5.InterfaceC1490a
            public final Object invoke() {
                return W.b0(this.f5686m);
            }
        });
        this.f5734t = S4.f.b(new InterfaceC1490a() { // from class: Z0.V
            @Override // g5.InterfaceC1490a
            public final Object invoke() {
                return W.V(this.f5703m);
            }
        });
        this.f5735u = S4.f.b(new InterfaceC1490a() { // from class: Z0.E
            @Override // g5.InterfaceC1490a
            public final Object invoke() {
                return W.T(this.f5687m);
            }
        });
        this.f5736v = S4.f.b(new InterfaceC1490a() { // from class: Z0.F
            @Override // g5.InterfaceC1490a
            public final Object invoke() {
                return W.c0(this.f5688m);
            }
        });
        this.f5737w = S4.f.b(new InterfaceC1490a() { // from class: Z0.G
            @Override // g5.InterfaceC1490a
            public final Object invoke() {
                return W.u(this.f5689m);
            }
        });
        this.f5738x = S4.f.b(new InterfaceC1490a() { // from class: Z0.H
            @Override // g5.InterfaceC1490a
            public final Object invoke() {
                return W.d0(this.f5690m);
            }
        });
        this.f5739y = S4.f.b(new InterfaceC1490a() { // from class: Z0.I
            @Override // g5.InterfaceC1490a
            public final Object invoke() {
                return W.v(this.f5691m);
            }
        });
        this.f5740z = S4.f.b(new InterfaceC1490a() { // from class: Z0.J
            @Override // g5.InterfaceC1490a
            public final Object invoke() {
                return W.W(this.f5692m);
            }
        });
        this.f5705A = S4.f.b(new InterfaceC1490a() { // from class: Z0.K
            @Override // g5.InterfaceC1490a
            public final Object invoke() {
                return W.t(this.f5693m);
            }
        });
        this.f5706B = S4.f.b(new InterfaceC1490a() { // from class: Z0.L
            @Override // g5.InterfaceC1490a
            public final Object invoke() {
                return W.s(this.f5694m);
            }
        });
        this.f5707C = S4.f.b(new InterfaceC1490a() { // from class: Z0.M
            @Override // g5.InterfaceC1490a
            public final Object invoke() {
                return W.X(this.f5695m);
            }
        });
        this.f5708D = S4.f.b(new InterfaceC1490a() { // from class: Z0.N
            @Override // g5.InterfaceC1490a
            public final Object invoke() {
                return W.a0(this.f5696m);
            }
        });
        this.f5709E = S4.f.b(new InterfaceC1490a() { // from class: Z0.O
            @Override // g5.InterfaceC1490a
            public final Object invoke() {
                return W.U(this.f5697m);
            }
        });
        this.f5710F = S4.f.b(new InterfaceC1490a() { // from class: Z0.P
            @Override // g5.InterfaceC1490a
            public final Object invoke() {
                return W.Z(this.f5698m);
            }
        });
        this.f5711G = S4.f.b(new InterfaceC1490a() { // from class: Z0.Q
            @Override // g5.InterfaceC1490a
            public final Object invoke() {
                return W.n0(this.f5699m);
            }
        });
        this.f5712H = S4.f.b(new InterfaceC1490a() { // from class: Z0.S
            @Override // g5.InterfaceC1490a
            public final Object invoke() {
                return W.Y(this.f5700m);
            }
        });
        this.f5713I = S4.f.b(new InterfaceC1490a() { // from class: Z0.T
            @Override // g5.InterfaceC1490a
            public final Object invoke() {
                return W.S(this.f5701m);
            }
        });
        this.f5714J = S4.f.b(new InterfaceC1490a() { // from class: Z0.U
            @Override // g5.InterfaceC1490a
            public final Object invoke() {
                return W.w(this.f5702m);
            }
        });
    }

    private final c0 A(com.facebook.imagepipeline.request.b bVar) {
        c0 c0VarO;
        if (!k1.b.d()) {
            Uri sourceUri = bVar.getSourceUri();
            kotlin.jvm.internal.m.e(sourceUri, "getSourceUri(...)");
            if (sourceUri == null) {
                throw new IllegalStateException("Uri is null.");
            }
            int sourceUriType = bVar.getSourceUriType();
            if (sourceUriType == 0) {
                return O();
            }
            switch (sourceUriType) {
                case 2:
                    return bVar.getLoadThumbnailOnlyForAndroidSdkAboveQ() ? M() : N();
                case 3:
                    return bVar.getLoadThumbnailOnlyForAndroidSdkAboveQ() ? M() : K();
                case 4:
                    return bVar.getLoadThumbnailOnlyForAndroidSdkAboveQ() ? M() : C1883a.c(this.f5715a.getType(sourceUri)) ? N() : I();
                case 5:
                    return H();
                case 6:
                    return L();
                case 7:
                    return D();
                case 8:
                    return R();
                default:
                    Set set = this.f5729o;
                    if (set != null) {
                        Iterator it = set.iterator();
                        if (it.hasNext()) {
                            androidx.appcompat.app.y.a(it.next());
                            throw null;
                        }
                    }
                    throw new IllegalArgumentException("Unsupported uri scheme! Uri is: " + f5704K.c(sourceUri));
            }
        }
        k1.b.a("ProducerSequenceFactory#getBasicDecodedImageSequence");
        try {
            Uri sourceUri2 = bVar.getSourceUri();
            kotlin.jvm.internal.m.e(sourceUri2, "getSourceUri(...)");
            if (sourceUri2 == null) {
                throw new IllegalStateException("Uri is null.");
            }
            int sourceUriType2 = bVar.getSourceUriType();
            if (sourceUriType2 != 0) {
                switch (sourceUriType2) {
                    case 2:
                        if (!bVar.getLoadThumbnailOnlyForAndroidSdkAboveQ()) {
                            c0VarO = N();
                            break;
                        } else {
                            c0 c0VarM = M();
                            k1.b.b();
                            return c0VarM;
                        }
                    case 3:
                        if (!bVar.getLoadThumbnailOnlyForAndroidSdkAboveQ()) {
                            c0VarO = K();
                            break;
                        } else {
                            c0 c0VarM2 = M();
                            k1.b.b();
                            return c0VarM2;
                        }
                    case 4:
                        if (!bVar.getLoadThumbnailOnlyForAndroidSdkAboveQ()) {
                            if (!C1883a.c(this.f5715a.getType(sourceUri2))) {
                                c0VarO = I();
                                break;
                            } else {
                                c0 c0VarN = N();
                                k1.b.b();
                                return c0VarN;
                            }
                        } else {
                            c0 c0VarM3 = M();
                            k1.b.b();
                            return c0VarM3;
                        }
                    case 5:
                        c0VarO = H();
                        break;
                    case 6:
                        c0VarO = L();
                        break;
                    case 7:
                        c0VarO = D();
                        break;
                    case 8:
                        c0VarO = R();
                        break;
                    default:
                        Set set2 = this.f5729o;
                        if (set2 != null) {
                            Iterator it2 = set2.iterator();
                            if (it2.hasNext()) {
                                androidx.appcompat.app.y.a(it2.next());
                                throw null;
                            }
                        }
                        throw new IllegalArgumentException("Unsupported uri scheme! Uri is: " + f5704K.c(sourceUri2));
                }
            } else {
                c0VarO = O();
            }
            k1.b.b();
            return c0VarO;
        } catch (Throwable th) {
            k1.b.b();
            throw th;
        }
    }

    private final synchronized c0 B(c0 c0Var) {
        c0 c0VarF;
        c0VarF = (c0) this.f5732r.get(c0Var);
        if (c0VarF == null) {
            c0VarF = this.f5716b.f(c0Var);
            this.f5732r.put(c0Var, c0VarF);
        }
        return c0VarF;
    }

    private final synchronized c0 F(c0 c0Var) {
        C0795s c0795sK;
        c0795sK = this.f5716b.k(c0Var);
        kotlin.jvm.internal.m.e(c0795sK, "newDelayProducer(...)");
        return c0795sK;
    }

    private final synchronized c0 Q(c0 c0Var) {
        c0 c0VarA;
        c0VarA = (c0) this.f5730p.get(c0Var);
        if (c0VarA == null) {
            a0 a0VarB = this.f5716b.B(c0Var);
            kotlin.jvm.internal.m.e(a0VarB, "newPostprocessorProducer(...)");
            c0VarA = this.f5716b.A(a0VarB);
            this.f5730p.put(c0Var, c0VarA);
        }
        return c0VarA;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final c0 S(W this$0) {
        kotlin.jvm.internal.m.f(this$0, "this$0");
        com.facebook.imagepipeline.producers.G gQ = this$0.f5716b.q();
        kotlin.jvm.internal.m.e(gQ, "newLocalAssetFetchProducer(...)");
        return this$0.g0(gQ);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final i0 T(W this$0) {
        kotlin.jvm.internal.m.f(this$0, "this$0");
        if (!k1.b.d()) {
            return new i0(this$0.x());
        }
        k1.b.a("ProducerSequenceFactory#getLocalContentUriFetchEncodedImageProducerSequence:init");
        try {
            return new i0(this$0.x());
        } finally {
            k1.b.b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final c0 U(W this$0) {
        kotlin.jvm.internal.m.f(this$0, "this$0");
        com.facebook.imagepipeline.producers.H hR = this$0.f5716b.r();
        kotlin.jvm.internal.m.e(hR, "newLocalContentUriFetchProducer(...)");
        return this$0.h0(hR, new t0[]{this$0.f5716b.s(), this$0.f5716b.t()});
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final i0 V(W this$0) {
        kotlin.jvm.internal.m.f(this$0, "this$0");
        if (!k1.b.d()) {
            return new i0(this$0.y());
        }
        k1.b.a("ProducerSequenceFactory#getLocalFileFetchEncodedImageProducerSequence:init");
        try {
            return new i0(this$0.y());
        } finally {
            k1.b.b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final m0 W(W this$0) {
        kotlin.jvm.internal.m.f(this$0, "this$0");
        if (!k1.b.d()) {
            return this$0.f5716b.E(this$0.y());
        }
        k1.b.a("ProducerSequenceFactory#getLocalFileFetchToEncodedMemoryPrefetchSequence:init");
        try {
            return this$0.f5716b.E(this$0.y());
        } finally {
            k1.b.b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final c0 X(W this$0) {
        kotlin.jvm.internal.m.f(this$0, "this$0");
        com.facebook.imagepipeline.producers.L lU = this$0.f5716b.u();
        kotlin.jvm.internal.m.e(lU, "newLocalFileFetchProducer(...)");
        return this$0.g0(lU);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final c0 Y(W this$0) {
        kotlin.jvm.internal.m.f(this$0, "this$0");
        com.facebook.imagepipeline.producers.M mV = this$0.f5716b.v();
        kotlin.jvm.internal.m.e(mV, "newLocalResourceFetchProducer(...)");
        return this$0.g0(mV);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final c0 Z(W this$0) throws Throwable {
        kotlin.jvm.internal.m.f(this$0, "this$0");
        if (Build.VERSION.SDK_INT < 29) {
            throw new Throwable("Unreachable exception. Just to make linter happy for the lazy block.");
        }
        com.facebook.imagepipeline.producers.Q qW = this$0.f5716b.w();
        kotlin.jvm.internal.m.e(qW, "newLocalThumbnailBitmapSdk29Producer(...)");
        return this$0.e0(qW);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final c0 a0(W this$0) {
        kotlin.jvm.internal.m.f(this$0, "this$0");
        com.facebook.imagepipeline.producers.S sX = this$0.f5716b.x();
        kotlin.jvm.internal.m.e(sX, "newLocalVideoThumbnailProducer(...)");
        return this$0.e0(sX);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final i0 b0(W this$0) {
        kotlin.jvm.internal.m.f(this$0, "this$0");
        if (!k1.b.d()) {
            return new i0(this$0.z());
        }
        k1.b.a("ProducerSequenceFactory#getNetworkFetchEncodedImageProducerSequence:init");
        try {
            return new i0(this$0.z());
        } finally {
            k1.b.b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final c0 c0(W this$0) {
        kotlin.jvm.internal.m.f(this$0, "this$0");
        if (!k1.b.d()) {
            return this$0.f0(this$0.C());
        }
        k1.b.a("ProducerSequenceFactory#getNetworkFetchSequence:init");
        try {
            return this$0.f0(this$0.C());
        } finally {
            k1.b.b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final m0 d0(W this$0) {
        kotlin.jvm.internal.m.f(this$0, "this$0");
        if (!k1.b.d()) {
            return this$0.f5716b.E(this$0.z());
        }
        k1.b.a("ProducerSequenceFactory#getNetworkFetchToEncodedMemoryPrefetchSequence");
        try {
            return this$0.f5716b.E(this$0.z());
        } finally {
            k1.b.b();
        }
    }

    private final c0 e0(c0 c0Var) {
        C0786i c0786iE = this.f5716b.e(c0Var);
        kotlin.jvm.internal.m.e(c0786iE, "newBitmapMemoryCacheProducer(...)");
        C0785h c0785hD = this.f5716b.d(c0786iE);
        kotlin.jvm.internal.m.e(c0785hD, "newBitmapMemoryCacheKeyMultiplexProducer(...)");
        c0 c0VarB = this.f5716b.b(c0785hD, this.f5720f);
        kotlin.jvm.internal.m.e(c0VarB, "newBackgroundThreadHandoffProducer(...)");
        if (!this.f5726l && !this.f5727m) {
            C0784g c0784gC = this.f5716b.c(c0VarB);
            kotlin.jvm.internal.m.e(c0784gC, "newBitmapMemoryCacheGetProducer(...)");
            return c0784gC;
        }
        C0784g c0784gC2 = this.f5716b.c(c0VarB);
        kotlin.jvm.internal.m.e(c0784gC2, "newBitmapMemoryCacheGetProducer(...)");
        C0788k c0788kG = this.f5716b.g(c0784gC2);
        kotlin.jvm.internal.m.e(c0788kG, "newBitmapProbeProducer(...)");
        return c0788kG;
    }

    private final c0 g0(c0 c0Var) {
        return h0(c0Var, new t0[]{this.f5716b.t()});
    }

    private final c0 h0(c0 c0Var, t0[] t0VarArr) {
        return f0(m0(k0(c0Var), t0VarArr));
    }

    private final c0 j0(c0 c0Var) {
        C0798v c0798vM;
        C0798v c0798vM2;
        if (!k1.b.d()) {
            if (this.f5723i) {
                X xZ = this.f5716b.z(c0Var);
                kotlin.jvm.internal.m.e(xZ, "newPartialDiskCacheProducer(...)");
                c0798vM2 = this.f5716b.m(xZ);
            } else {
                c0798vM2 = this.f5716b.m(c0Var);
            }
            kotlin.jvm.internal.m.c(c0798vM2);
            C0797u c0797uL = this.f5716b.l(c0798vM2);
            kotlin.jvm.internal.m.e(c0797uL, "newDiskCacheReadProducer(...)");
            return c0797uL;
        }
        k1.b.a("ProducerSequenceFactory#newDiskCacheSequence");
        try {
            if (this.f5723i) {
                X xZ2 = this.f5716b.z(c0Var);
                kotlin.jvm.internal.m.e(xZ2, "newPartialDiskCacheProducer(...)");
                c0798vM = this.f5716b.m(xZ2);
            } else {
                c0798vM = this.f5716b.m(c0Var);
            }
            kotlin.jvm.internal.m.c(c0798vM);
            C0797u c0797uL2 = this.f5716b.l(c0798vM);
            kotlin.jvm.internal.m.e(c0797uL2, "newDiskCacheReadProducer(...)");
            k1.b.b();
            return c0797uL2;
        } catch (Throwable th) {
            k1.b.b();
            throw th;
        }
    }

    private final c0 k0(c0 c0Var) {
        if (this.f5724j) {
            c0Var = j0(c0Var);
        }
        c0 c0VarO = this.f5716b.o(c0Var);
        kotlin.jvm.internal.m.e(c0VarO, "newEncodedMemoryCacheProducer(...)");
        if (!this.f5727m) {
            C0800x c0800xN = this.f5716b.n(c0VarO);
            kotlin.jvm.internal.m.e(c0800xN, "newEncodedCacheKeyMultiplexProducer(...)");
            return c0800xN;
        }
        C0802z c0802zP = this.f5716b.p(c0VarO);
        kotlin.jvm.internal.m.e(c0802zP, "newEncodedProbeProducer(...)");
        C0800x c0800xN2 = this.f5716b.n(c0802zP);
        kotlin.jvm.internal.m.e(c0800xN2, "newEncodedCacheKeyMultiplexProducer(...)");
        return c0800xN2;
    }

    private final c0 l0(t0[] t0VarArr) {
        s0 s0VarG = this.f5716b.G(t0VarArr);
        kotlin.jvm.internal.m.e(s0VarG, "newThumbnailBranchProducer(...)");
        j0 j0VarD = this.f5716b.D(s0VarG, true, this.f5725k);
        kotlin.jvm.internal.m.e(j0VarD, "newResizeAndRotateProducer(...)");
        return j0VarD;
    }

    private final c0 m0(c0 c0Var, t0[] t0VarArr) {
        C0778a c0778aA = C.a(c0Var);
        kotlin.jvm.internal.m.e(c0778aA, "newAddImageTransformMetaDataProducer(...)");
        q0 q0VarF = this.f5716b.F(this.f5716b.D(c0778aA, true, this.f5725k));
        kotlin.jvm.internal.m.e(q0VarF, "newThrottlingProducer(...)");
        C0789l c0789lH = C.h(l0(t0VarArr), q0VarF);
        kotlin.jvm.internal.m.e(c0789lH, "newBranchOnSeparateImagesProducer(...)");
        return c0789lH;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final c0 n0(W this$0) {
        kotlin.jvm.internal.m.f(this$0, "this$0");
        h0 h0VarC = this$0.f5716b.C();
        kotlin.jvm.internal.m.e(h0VarC, "newQualifiedResourceFetchProducer(...)");
        return this$0.g0(h0VarC);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final c0 s(W this$0) {
        kotlin.jvm.internal.m.f(this$0, "this$0");
        if (!k1.b.d()) {
            com.facebook.imagepipeline.producers.H hR = this$0.f5716b.r();
            kotlin.jvm.internal.m.e(hR, "newLocalContentUriFetchProducer(...)");
            return this$0.f5716b.b(this$0.k0(hR), this$0.f5720f);
        }
        k1.b.a("ProducerSequenceFactory#getBackgroundLocalContentUriFetchToEncodeMemorySequence:init");
        try {
            com.facebook.imagepipeline.producers.H hR2 = this$0.f5716b.r();
            kotlin.jvm.internal.m.e(hR2, "newLocalContentUriFetchProducer(...)");
            return this$0.f5716b.b(this$0.k0(hR2), this$0.f5720f);
        } finally {
            k1.b.b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final c0 t(W this$0) {
        kotlin.jvm.internal.m.f(this$0, "this$0");
        if (!k1.b.d()) {
            com.facebook.imagepipeline.producers.L lU = this$0.f5716b.u();
            kotlin.jvm.internal.m.e(lU, "newLocalFileFetchProducer(...)");
            return this$0.f5716b.b(this$0.k0(lU), this$0.f5720f);
        }
        k1.b.a("ProducerSequenceFactory#getBackgroundLocalFileFetchToEncodeMemorySequence");
        try {
            com.facebook.imagepipeline.producers.L lU2 = this$0.f5716b.u();
            kotlin.jvm.internal.m.e(lU2, "newLocalFileFetchProducer(...)");
            return this$0.f5716b.b(this$0.k0(lU2), this$0.f5720f);
        } finally {
            k1.b.b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final c0 u(W this$0) {
        kotlin.jvm.internal.m.f(this$0, "this$0");
        if (!k1.b.d()) {
            return this$0.f5716b.b(this$0.C(), this$0.f5720f);
        }
        k1.b.a("ProducerSequenceFactory#getBackgroundNetworkFetchToEncodedMemorySequence:init");
        try {
            return this$0.f5716b.b(this$0.C(), this$0.f5720f);
        } finally {
            k1.b.b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final c0 v(W this$0) {
        kotlin.jvm.internal.m.f(this$0, "this$0");
        if (!k1.b.d()) {
            return this$0.i0(this$0.f5717c);
        }
        k1.b.a("ProducerSequenceFactory#getCommonNetworkFetchToEncodedMemorySequence");
        try {
            return this$0.i0(this$0.f5717c);
        } finally {
            k1.b.b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final c0 w(W this$0) {
        kotlin.jvm.internal.m.f(this$0, "this$0");
        C0792o c0792oI = this$0.f5716b.i();
        kotlin.jvm.internal.m.e(c0792oI, "newDataFetchProducer(...)");
        return this$0.f0(this$0.f5716b.D(C.a(c0792oI), true, this$0.f5725k));
    }

    public final c0 C() {
        return (c0) this.f5739y.getValue();
    }

    public final c0 D() {
        return (c0) this.f5714J.getValue();
    }

    public final c0 E(com.facebook.imagepipeline.request.b imageRequest) {
        kotlin.jvm.internal.m.f(imageRequest, "imageRequest");
        if (!k1.b.d()) {
            c0 c0VarA = A(imageRequest);
            if (imageRequest.getPostprocessor() != null) {
                c0VarA = Q(c0VarA);
            }
            if (this.f5722h) {
                c0VarA = B(c0VarA);
            }
            return (!this.f5728n || imageRequest.getDelayMs() <= 0) ? c0VarA : F(c0VarA);
        }
        k1.b.a("ProducerSequenceFactory#getDecodedImageProducerSequence");
        try {
            c0 c0VarA2 = A(imageRequest);
            if (imageRequest.getPostprocessor() != null) {
                c0VarA2 = Q(c0VarA2);
            }
            if (this.f5722h) {
                c0VarA2 = B(c0VarA2);
            }
            if (this.f5728n && imageRequest.getDelayMs() > 0) {
                c0VarA2 = F(c0VarA2);
            }
            k1.b.b();
            return c0VarA2;
        } catch (Throwable th) {
            k1.b.b();
            throw th;
        }
    }

    public final c0 G(com.facebook.imagepipeline.request.b imageRequest) {
        kotlin.jvm.internal.m.f(imageRequest, "imageRequest");
        a aVar = f5704K;
        aVar.d(imageRequest);
        int sourceUriType = imageRequest.getSourceUriType();
        if (sourceUriType == 0) {
            return P();
        }
        if (sourceUriType == 2 || sourceUriType == 3) {
            return J();
        }
        Uri sourceUri = imageRequest.getSourceUri();
        kotlin.jvm.internal.m.e(sourceUri, "getSourceUri(...)");
        throw new IllegalArgumentException("Unsupported uri scheme for encoded image fetch! Uri is: " + aVar.c(sourceUri));
    }

    public final c0 H() {
        return (c0) this.f5713I.getValue();
    }

    public final c0 I() {
        return (c0) this.f5709E.getValue();
    }

    public final c0 J() {
        Object value = this.f5740z.getValue();
        kotlin.jvm.internal.m.e(value, "getValue(...)");
        return (c0) value;
    }

    public final c0 K() {
        return (c0) this.f5707C.getValue();
    }

    public final c0 L() {
        return (c0) this.f5712H.getValue();
    }

    public final c0 M() {
        return (c0) this.f5710F.getValue();
    }

    public final c0 N() {
        return (c0) this.f5708D.getValue();
    }

    public final c0 O() {
        return (c0) this.f5736v.getValue();
    }

    public final c0 P() {
        Object value = this.f5738x.getValue();
        kotlin.jvm.internal.m.e(value, "getValue(...)");
        return (c0) value;
    }

    public final c0 R() {
        return (c0) this.f5711G.getValue();
    }

    public final c0 f0(c0 inputProducer) {
        kotlin.jvm.internal.m.f(inputProducer, "inputProducer");
        if (!k1.b.d()) {
            C0793p c0793pJ = this.f5716b.j(inputProducer);
            kotlin.jvm.internal.m.e(c0793pJ, "newDecodeProducer(...)");
            return e0(c0793pJ);
        }
        k1.b.a("ProducerSequenceFactory#newBitmapCacheGetToDecodeSequence");
        try {
            C0793p c0793pJ2 = this.f5716b.j(inputProducer);
            kotlin.jvm.internal.m.e(c0793pJ2, "newDecodeProducer(...)");
            return e0(c0793pJ2);
        } finally {
            k1.b.b();
        }
    }

    public final synchronized c0 i0(com.facebook.imagepipeline.producers.W networkFetcher) {
        try {
            kotlin.jvm.internal.m.f(networkFetcher, "networkFetcher");
            boolean z6 = false;
            if (!k1.b.d()) {
                c0 c0VarY = this.f5716b.y(networkFetcher);
                kotlin.jvm.internal.m.e(c0VarY, "newNetworkFetchProducer(...)");
                C0778a c0778aA = C.a(k0(c0VarY));
                kotlin.jvm.internal.m.e(c0778aA, "newAddImageTransformMetaDataProducer(...)");
                C c6 = this.f5716b;
                if (this.f5718d && this.f5721g != EnumC0450n.f5779o) {
                    z6 = true;
                }
                return c6.D(c0778aA, z6, this.f5725k);
            }
            k1.b.a("ProducerSequenceFactory#createCommonNetworkFetchToEncodedMemorySequence");
            try {
                c0 c0VarY2 = this.f5716b.y(networkFetcher);
                kotlin.jvm.internal.m.e(c0VarY2, "newNetworkFetchProducer(...)");
                C0778a c0778aA2 = C.a(k0(c0VarY2));
                kotlin.jvm.internal.m.e(c0778aA2, "newAddImageTransformMetaDataProducer(...)");
                C c7 = this.f5716b;
                if (this.f5718d && this.f5721g != EnumC0450n.f5779o) {
                    z6 = true;
                }
                j0 j0VarD = c7.D(c0778aA2, z6, this.f5725k);
                k1.b.b();
                return j0VarD;
            } catch (Throwable th) {
                k1.b.b();
                throw th;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final c0 x() {
        Object value = this.f5706B.getValue();
        kotlin.jvm.internal.m.e(value, "getValue(...)");
        return (c0) value;
    }

    public final c0 y() {
        Object value = this.f5705A.getValue();
        kotlin.jvm.internal.m.e(value, "getValue(...)");
        return (c0) value;
    }

    public final c0 z() {
        Object value = this.f5737w.getValue();
        kotlin.jvm.internal.m.e(value, "getValue(...)");
        return (c0) value;
    }
}
