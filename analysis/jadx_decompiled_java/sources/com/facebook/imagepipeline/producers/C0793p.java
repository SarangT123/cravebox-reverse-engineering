package com.facebook.imagepipeline.producers;

import Z0.C0437a;
import Z0.EnumC0450n;
import android.graphics.Bitmap;
import android.net.Uri;
import c1.InterfaceC0704b;
import com.facebook.common.util.ExceptionWithNoStacktrace;
import com.facebook.imagepipeline.decoder.DecodeException;
import com.facebook.imagepipeline.producers.C0793p;
import com.facebook.imagepipeline.producers.F;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.facebook.imagepipeline.request.b;
import com.facebook.imageutils.BitmapUtil;
import e1.C1435j;
import e1.InterfaceC1428c;
import e1.InterfaceC1429d;
import e1.InterfaceC1430e;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.DefaultConstructorMarker;
import l1.C1654a;
import q0.C1821g;
import q0.InterfaceC1828n;
import r0.AbstractC1855a;
import t0.InterfaceC1925a;
import u0.AbstractC1951a;
import y0.AbstractC2084e;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.facebook.imagepipeline.producers.p, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0793p implements c0 {

    /* renamed from: m, reason: collision with root package name */
    public static final a f10524m = new a(null);

    /* renamed from: a, reason: collision with root package name */
    private final InterfaceC1925a f10525a;

    /* renamed from: b, reason: collision with root package name */
    private final Executor f10526b;

    /* renamed from: c, reason: collision with root package name */
    private final InterfaceC0704b f10527c;

    /* renamed from: d, reason: collision with root package name */
    private final c1.d f10528d;

    /* renamed from: e, reason: collision with root package name */
    private final EnumC0450n f10529e;

    /* renamed from: f, reason: collision with root package name */
    private final boolean f10530f;

    /* renamed from: g, reason: collision with root package name */
    private final boolean f10531g;

    /* renamed from: h, reason: collision with root package name */
    private final c0 f10532h;

    /* renamed from: i, reason: collision with root package name */
    private final int f10533i;

    /* renamed from: j, reason: collision with root package name */
    private final C0437a f10534j;

    /* renamed from: k, reason: collision with root package name */
    private final Runnable f10535k;

    /* renamed from: l, reason: collision with root package name */
    private final InterfaceC1828n f10536l;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: com.facebook.imagepipeline.producers.p$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean b(C1435j c1435j, Y0.d dVar) {
            return (((long) c1435j.e()) * ((long) c1435j.b())) * ((long) BitmapUtil.getPixelSizeForBitmapConfig(dVar.f5497h)) > 104857600;
        }

        private a() {
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: com.facebook.imagepipeline.producers.p$b */
    private final class b extends d {

        /* renamed from: k, reason: collision with root package name */
        final /* synthetic */ C0793p f10537k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C0793p c0793p, InterfaceC0791n consumer, d0 producerContext, boolean z6, int i6) {
            super(c0793p, consumer, producerContext, z6, i6);
            kotlin.jvm.internal.m.f(consumer, "consumer");
            kotlin.jvm.internal.m.f(producerContext, "producerContext");
            this.f10537k = c0793p;
        }

        @Override // com.facebook.imagepipeline.producers.C0793p.d
        protected synchronized boolean J(C1435j c1435j, int i6) {
            return AbstractC0780c.f(i6) ? false : super.J(c1435j, i6);
        }

        @Override // com.facebook.imagepipeline.producers.C0793p.d
        protected int x(C1435j encodedImage) {
            kotlin.jvm.internal.m.f(encodedImage, "encodedImage");
            return encodedImage.V();
        }

        @Override // com.facebook.imagepipeline.producers.C0793p.d
        protected e1.o z() {
            e1.o oVarD = e1.n.d(0, false, false);
            kotlin.jvm.internal.m.e(oVarD, "of(...)");
            return oVarD;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: com.facebook.imagepipeline.producers.p$c */
    private final class c extends d {

        /* renamed from: k, reason: collision with root package name */
        private final c1.e f10538k;

        /* renamed from: l, reason: collision with root package name */
        private final c1.d f10539l;

        /* renamed from: m, reason: collision with root package name */
        final /* synthetic */ C0793p f10540m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(C0793p c0793p, InterfaceC0791n consumer, d0 producerContext, c1.e progressiveJpegParser, c1.d progressiveJpegConfig, boolean z6, int i6) {
            super(c0793p, consumer, producerContext, z6, i6);
            kotlin.jvm.internal.m.f(consumer, "consumer");
            kotlin.jvm.internal.m.f(producerContext, "producerContext");
            kotlin.jvm.internal.m.f(progressiveJpegParser, "progressiveJpegParser");
            kotlin.jvm.internal.m.f(progressiveJpegConfig, "progressiveJpegConfig");
            this.f10540m = c0793p;
            this.f10538k = progressiveJpegParser;
            this.f10539l = progressiveJpegConfig;
            I(0);
        }

        @Override // com.facebook.imagepipeline.producers.C0793p.d
        protected synchronized boolean J(C1435j c1435j, int i6) {
            if (c1435j == null) {
                return false;
            }
            try {
                boolean zJ = super.J(c1435j, i6);
                if (AbstractC0780c.f(i6) || AbstractC0780c.n(i6, 8)) {
                    if (!AbstractC0780c.n(i6, 4) && C1435j.i0(c1435j) && c1435j.F() == U0.b.f4623b) {
                        if (!this.f10538k.g(c1435j)) {
                            return false;
                        }
                        int iD = this.f10538k.d();
                        if (iD <= y()) {
                            return false;
                        }
                        if (iD < this.f10539l.b(y()) && !this.f10538k.e()) {
                            return false;
                        }
                        I(iD);
                    }
                }
                return zJ;
            } catch (Throwable th) {
                throw th;
            }
        }

        @Override // com.facebook.imagepipeline.producers.C0793p.d
        protected int x(C1435j encodedImage) {
            kotlin.jvm.internal.m.f(encodedImage, "encodedImage");
            return this.f10538k.c();
        }

        @Override // com.facebook.imagepipeline.producers.C0793p.d
        protected e1.o z() {
            e1.o oVarA = this.f10539l.a(this.f10538k.d());
            kotlin.jvm.internal.m.e(oVarA, "getQualityInfo(...)");
            return oVarA;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: com.facebook.imagepipeline.producers.p$d */
    abstract class d extends AbstractC0796t {

        /* renamed from: c, reason: collision with root package name */
        private final d0 f10541c;

        /* renamed from: d, reason: collision with root package name */
        private final String f10542d;

        /* renamed from: e, reason: collision with root package name */
        private final f0 f10543e;

        /* renamed from: f, reason: collision with root package name */
        private final Y0.d f10544f;

        /* renamed from: g, reason: collision with root package name */
        private boolean f10545g;

        /* renamed from: h, reason: collision with root package name */
        private final F f10546h;

        /* renamed from: i, reason: collision with root package name */
        private int f10547i;

        /* renamed from: j, reason: collision with root package name */
        final /* synthetic */ C0793p f10548j;

        /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
        /* renamed from: com.facebook.imagepipeline.producers.p$d$a */
        public static final class a extends AbstractC0783f {

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ boolean f10550b;

            a(boolean z6) {
                this.f10550b = z6;
            }

            @Override // com.facebook.imagepipeline.producers.e0
            public void a() {
                if (this.f10550b) {
                    d.this.A();
                }
            }

            @Override // com.facebook.imagepipeline.producers.AbstractC0783f, com.facebook.imagepipeline.producers.e0
            public void b() {
                if (d.this.f10541c.W()) {
                    d.this.f10546h.h();
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(final C0793p c0793p, InterfaceC0791n consumer, d0 producerContext, boolean z6, final int i6) {
            super(consumer);
            kotlin.jvm.internal.m.f(consumer, "consumer");
            kotlin.jvm.internal.m.f(producerContext, "producerContext");
            this.f10548j = c0793p;
            this.f10541c = producerContext;
            this.f10542d = "ProgressiveDecoder";
            this.f10543e = producerContext.V();
            Y0.d imageDecodeOptions = producerContext.i().getImageDecodeOptions();
            kotlin.jvm.internal.m.e(imageDecodeOptions, "getImageDecodeOptions(...)");
            this.f10544f = imageDecodeOptions;
            this.f10546h = new F(c0793p.f(), new F.d() { // from class: com.facebook.imagepipeline.producers.q
                @Override // com.facebook.imagepipeline.producers.F.d
                public final void a(C1435j c1435j, int i7) throws Throwable {
                    C0793p.d.r(this.f10554a, c0793p, i6, c1435j, i7);
                }
            }, imageDecodeOptions.f5490a);
            producerContext.k(new a(z6));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void A() {
            E(true);
            p().c();
        }

        private final void B(Throwable th) {
            E(true);
            p().b(th);
        }

        private final void C(InterfaceC1429d interfaceC1429d, int i6) {
            AbstractC1951a abstractC1951aB = this.f10548j.c().b(interfaceC1429d);
            try {
                E(AbstractC0780c.a(i6));
                p().e(abstractC1951aB, i6);
            } finally {
                AbstractC1951a.T(abstractC1951aB);
            }
        }

        private final InterfaceC1429d D(C1435j c1435j, int i6, e1.o oVar) {
            boolean z6 = this.f10548j.h() != null && ((Boolean) this.f10548j.i().get()).booleanValue();
            try {
                return this.f10548j.g().a(c1435j, i6, oVar, this.f10544f);
            } catch (OutOfMemoryError e6) {
                if (!z6) {
                    throw e6;
                }
                Runnable runnableH = this.f10548j.h();
                if (runnableH != null) {
                    runnableH.run();
                }
                System.gc();
                return this.f10548j.g().a(c1435j, i6, oVar, this.f10544f);
            }
        }

        private final void E(boolean z6) {
            synchronized (this) {
                if (z6) {
                    if (!this.f10545g) {
                        p().d(1.0f);
                        this.f10545g = true;
                        S4.v vVar = S4.v.f4429a;
                        this.f10546h.c();
                    }
                }
            }
        }

        private final void F(C1435j c1435j) {
            if (c1435j.F() != U0.b.f4623b) {
                return;
            }
            c1435j.C0(C1654a.c(c1435j, BitmapUtil.getPixelSizeForBitmapConfig(this.f10544f.f5497h), 104857600));
        }

        private final void H(C1435j c1435j, InterfaceC1429d interfaceC1429d, int i6) {
            this.f10541c.R("encoded_width", Integer.valueOf(c1435j.e()));
            this.f10541c.R("encoded_height", Integer.valueOf(c1435j.b()));
            this.f10541c.R("encoded_size", Integer.valueOf(c1435j.V()));
            this.f10541c.R("image_color_space", c1435j.y());
            if (interfaceC1429d instanceof InterfaceC1428c) {
                this.f10541c.R("bitmap_config", String.valueOf(((InterfaceC1428c) interfaceC1429d).S().getConfig()));
            }
            if (interfaceC1429d != null) {
                interfaceC1429d.y(this.f10541c.getExtras());
            }
            this.f10541c.R("last_scan_num", Integer.valueOf(i6));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void r(d this$0, C0793p this$1, int i6, C1435j c1435j, int i7) throws Throwable {
            kotlin.jvm.internal.m.f(this$0, "this$0");
            kotlin.jvm.internal.m.f(this$1, "this$1");
            if (c1435j != null) {
                com.facebook.imagepipeline.request.b bVarI = this$0.f10541c.i();
                this$0.f10541c.R("image_format", c1435j.F().a());
                Uri sourceUri = bVarI.getSourceUri();
                c1435j.D0(sourceUri != null ? sourceUri.toString() : null);
                EnumC0450n downsampleOverride = bVarI.getDownsampleOverride();
                if (downsampleOverride == null) {
                    downsampleOverride = this$1.e();
                }
                boolean zN = AbstractC0780c.n(i7, 16);
                if ((downsampleOverride == EnumC0450n.f5777m || (downsampleOverride == EnumC0450n.f5778n && !zN)) && (this$1.d() || !AbstractC2084e.o(bVarI.getSourceUri()))) {
                    Y0.h rotationOptions = bVarI.getRotationOptions();
                    kotlin.jvm.internal.m.e(rotationOptions, "getRotationOptions(...)");
                    c1435j.C0(C1654a.b(rotationOptions, bVarI.getResizeOptions(), c1435j, i6));
                }
                if (this$0.f10541c.t().F().i()) {
                    this$0.F(c1435j);
                }
                this$0.v(c1435j, i7, this$0.f10547i);
            }
        }

        private final void v(C1435j c1435j, int i6, int i7) throws Throwable {
            e1.o oVar;
            String str;
            long j6;
            InterfaceC1429d interfaceC1429dD;
            int i8 = i6;
            if ((c1435j.F() != U0.b.f4623b && AbstractC0780c.f(i8)) || this.f10545g || !C1435j.i0(c1435j)) {
                return;
            }
            if (kotlin.jvm.internal.m.b(c1435j.F(), U0.b.f4625d) && C0793p.f10524m.b(c1435j, this.f10544f)) {
                IllegalStateException illegalStateException = new IllegalStateException("Image is too big to attempt decoding: w = " + c1435j.e() + ", h = " + c1435j.b() + ", pixel config = " + this.f10544f.f5497h + ", max bitmap size = 104857600");
                this.f10543e.k(this.f10541c, "DecodeProducer", illegalStateException, null);
                B(illegalStateException);
                return;
            }
            U0.c cVarF = c1435j.F();
            kotlin.jvm.internal.m.e(cVarF, "getImageFormat(...)");
            String strA = cVarF.a();
            String str2 = "unknown";
            String str3 = strA == null ? "unknown" : strA;
            String str4 = c1435j.e() + "x" + c1435j.b();
            String strValueOf = String.valueOf(c1435j.T());
            boolean zA = AbstractC0780c.a(i8);
            boolean z6 = zA && !AbstractC0780c.n(i8, 8);
            boolean zN = AbstractC0780c.n(i8, 4);
            Y0.g resizeOptions = this.f10541c.i().getResizeOptions();
            if (resizeOptions != null) {
                str2 = resizeOptions.f5521a + "x" + resizeOptions.f5522b;
            }
            try {
                long jF = this.f10546h.f();
                String string = this.f10541c.i().getSourceUri().toString();
                kotlin.jvm.internal.m.e(string, "toString(...)");
                int iV = (z6 || zN) ? c1435j.V() : x(c1435j);
                e1.o oVarZ = (z6 || zN) ? e1.n.f15282d : z();
                this.f10543e.e(this.f10541c, "DecodeProducer");
                try {
                    kotlin.jvm.internal.m.c(oVarZ);
                    interfaceC1429dD = D(c1435j, iV, oVarZ);
                    try {
                        if (c1435j.T() != 1) {
                            i8 |= 16;
                        }
                        this.f10543e.j(this.f10541c, "DecodeProducer", w(interfaceC1429dD, jF, oVarZ, zA, str3, str4, str2, strValueOf));
                        H(c1435j, interfaceC1429dD, i7);
                        C(interfaceC1429dD, i8);
                        C1435j.i(c1435j);
                    } catch (Exception e6) {
                        e = e6;
                        oVar = oVarZ;
                        str = str2;
                        j6 = jF;
                        kotlin.jvm.internal.m.c(oVar);
                        this.f10543e.k(this.f10541c, "DecodeProducer", e, w(interfaceC1429dD, j6, oVar, zA, str3, str4, str, strValueOf));
                        B(e);
                        C1435j.i(c1435j);
                    }
                } catch (DecodeException e7) {
                    oVar = oVarZ;
                    str = str2;
                    j6 = jF;
                    try {
                        try {
                            C1435j c1435jA = e7.a();
                            AbstractC1855a.K(this.f10542d, "%s, {uri: %s, firstEncodedBytes: %s, length: %d}", e7.getMessage(), string, c1435jA.D(10), Integer.valueOf(c1435jA.V()));
                            throw e7;
                        } catch (Exception e8) {
                            e = e8;
                            interfaceC1429dD = null;
                            kotlin.jvm.internal.m.c(oVar);
                            this.f10543e.k(this.f10541c, "DecodeProducer", e, w(interfaceC1429dD, j6, oVar, zA, str3, str4, str, strValueOf));
                            B(e);
                            C1435j.i(c1435j);
                        }
                    } catch (Throwable th) {
                        th = th;
                        C1435j.i(c1435j);
                        throw th;
                    }
                } catch (Exception e9) {
                    e = e9;
                    oVar = oVarZ;
                    str = str2;
                    j6 = jF;
                    interfaceC1429dD = null;
                    kotlin.jvm.internal.m.c(oVar);
                    this.f10543e.k(this.f10541c, "DecodeProducer", e, w(interfaceC1429dD, j6, oVar, zA, str3, str4, str, strValueOf));
                    B(e);
                    C1435j.i(c1435j);
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }

        private final Map w(InterfaceC1429d interfaceC1429d, long j6, e1.o oVar, boolean z6, String str, String str2, String str3, String str4) {
            Map extras;
            Object obj;
            String string = null;
            if (!this.f10543e.g(this.f10541c, "DecodeProducer")) {
                return null;
            }
            String strValueOf = String.valueOf(j6);
            String strValueOf2 = String.valueOf(oVar.b());
            String strValueOf3 = String.valueOf(z6);
            if (interfaceC1429d != null && (extras = interfaceC1429d.getExtras()) != null && (obj = extras.get("non_fatal_decode_error")) != null) {
                string = obj.toString();
            }
            if (!(interfaceC1429d instanceof InterfaceC1430e)) {
                String str5 = string;
                HashMap map = new HashMap(7);
                map.put("queueTime", strValueOf);
                map.put("hasGoodQuality", strValueOf2);
                map.put("isFinal", strValueOf3);
                map.put("encodedImageSize", str2);
                map.put("imageFormat", str);
                map.put("requestedImageSize", str3);
                map.put("sampleSize", str4);
                if (str5 != null) {
                    map.put("non_fatal_decode_error", str5);
                }
                return C1821g.a(map);
            }
            String str6 = string;
            Bitmap bitmapS = ((InterfaceC1430e) interfaceC1429d).S();
            kotlin.jvm.internal.m.e(bitmapS, "getUnderlyingBitmap(...)");
            String str7 = bitmapS.getWidth() + "x" + bitmapS.getHeight();
            HashMap map2 = new HashMap(8);
            map2.put("bitmapSize", str7);
            map2.put("queueTime", strValueOf);
            map2.put("hasGoodQuality", strValueOf2);
            map2.put("isFinal", strValueOf3);
            map2.put("encodedImageSize", str2);
            map2.put("imageFormat", str);
            map2.put("requestedImageSize", str3);
            map2.put("sampleSize", str4);
            int byteCount = bitmapS.getByteCount();
            StringBuilder sb = new StringBuilder();
            sb.append(byteCount);
            map2.put("byteCount", sb.toString());
            if (str6 != null) {
                map2.put("non_fatal_decode_error", str6);
            }
            return C1821g.a(map2);
        }

        @Override // com.facebook.imagepipeline.producers.AbstractC0780c
        /* renamed from: G, reason: merged with bridge method [inline-methods] */
        public void i(C1435j c1435j, int i6) {
            if (!k1.b.d()) {
                boolean zA = AbstractC0780c.a(i6);
                if (zA) {
                    if (c1435j == null) {
                        boolean zB = kotlin.jvm.internal.m.b(this.f10541c.F("cached_value_found"), Boolean.TRUE);
                        if (!this.f10541c.t().F().h() || this.f10541c.Y() == b.c.FULL_FETCH || zB) {
                            B(new ExceptionWithNoStacktrace("Encoded image is null."));
                            return;
                        }
                    } else if (!c1435j.h0()) {
                        B(new ExceptionWithNoStacktrace("Encoded image is not valid."));
                        return;
                    }
                }
                if (J(c1435j, i6)) {
                    boolean zN = AbstractC0780c.n(i6, 4);
                    if (zA || zN || this.f10541c.W()) {
                        this.f10546h.h();
                        return;
                    }
                    return;
                }
                return;
            }
            k1.b.a("DecodeProducer#onNewResultImpl");
            try {
                boolean zA2 = AbstractC0780c.a(i6);
                if (zA2) {
                    if (c1435j == null) {
                        boolean zB2 = kotlin.jvm.internal.m.b(this.f10541c.F("cached_value_found"), Boolean.TRUE);
                        if (this.f10541c.t().F().h()) {
                            if (this.f10541c.Y() != b.c.FULL_FETCH) {
                                if (zB2) {
                                }
                            }
                        }
                        B(new ExceptionWithNoStacktrace("Encoded image is null."));
                        k1.b.b();
                        return;
                    }
                    if (!c1435j.h0()) {
                        B(new ExceptionWithNoStacktrace("Encoded image is not valid."));
                        k1.b.b();
                        return;
                    }
                }
                if (!J(c1435j, i6)) {
                    k1.b.b();
                    return;
                }
                boolean zN2 = AbstractC0780c.n(i6, 4);
                if (zA2 || zN2 || this.f10541c.W()) {
                    this.f10546h.h();
                }
                S4.v vVar = S4.v.f4429a;
                k1.b.b();
            } catch (Throwable th) {
                k1.b.b();
                throw th;
            }
        }

        protected final void I(int i6) {
            this.f10547i = i6;
        }

        protected boolean J(C1435j c1435j, int i6) {
            return this.f10546h.k(c1435j, i6);
        }

        @Override // com.facebook.imagepipeline.producers.AbstractC0796t, com.facebook.imagepipeline.producers.AbstractC0780c
        public void g() {
            A();
        }

        @Override // com.facebook.imagepipeline.producers.AbstractC0796t, com.facebook.imagepipeline.producers.AbstractC0780c
        public void h(Throwable t6) {
            kotlin.jvm.internal.m.f(t6, "t");
            B(t6);
        }

        @Override // com.facebook.imagepipeline.producers.AbstractC0796t, com.facebook.imagepipeline.producers.AbstractC0780c
        protected void j(float f6) {
            super.j(f6 * 0.99f);
        }

        protected abstract int x(C1435j c1435j);

        protected final int y() {
            return this.f10547i;
        }

        protected abstract e1.o z();
    }

    public C0793p(InterfaceC1925a byteArrayPool, Executor executor, InterfaceC0704b imageDecoder, c1.d progressiveJpegConfig, EnumC0450n downsampleMode, boolean z6, boolean z7, c0 inputProducer, int i6, C0437a closeableReferenceFactory, Runnable runnable, InterfaceC1828n recoverFromDecoderOOM) {
        kotlin.jvm.internal.m.f(byteArrayPool, "byteArrayPool");
        kotlin.jvm.internal.m.f(executor, "executor");
        kotlin.jvm.internal.m.f(imageDecoder, "imageDecoder");
        kotlin.jvm.internal.m.f(progressiveJpegConfig, "progressiveJpegConfig");
        kotlin.jvm.internal.m.f(downsampleMode, "downsampleMode");
        kotlin.jvm.internal.m.f(inputProducer, "inputProducer");
        kotlin.jvm.internal.m.f(closeableReferenceFactory, "closeableReferenceFactory");
        kotlin.jvm.internal.m.f(recoverFromDecoderOOM, "recoverFromDecoderOOM");
        this.f10525a = byteArrayPool;
        this.f10526b = executor;
        this.f10527c = imageDecoder;
        this.f10528d = progressiveJpegConfig;
        this.f10529e = downsampleMode;
        this.f10530f = z6;
        this.f10531g = z7;
        this.f10532h = inputProducer;
        this.f10533i = i6;
        this.f10534j = closeableReferenceFactory;
        this.f10535k = runnable;
        this.f10536l = recoverFromDecoderOOM;
    }

    @Override // com.facebook.imagepipeline.producers.c0
    public void a(InterfaceC0791n consumer, d0 context) {
        C0793p c0793p;
        d0 d0Var;
        InterfaceC0791n cVar;
        kotlin.jvm.internal.m.f(consumer, "consumer");
        kotlin.jvm.internal.m.f(context, "context");
        if (k1.b.d()) {
            k1.b.a("DecodeProducer#produceResults");
            try {
                com.facebook.imagepipeline.request.b bVarI = context.i();
                this.f10532h.a((AbstractC2084e.o(bVarI.getSourceUri()) || ImageRequestBuilder.s(bVarI.getSourceUri())) ? new c(this, consumer, context, new c1.e(this.f10525a), this.f10528d, this.f10531g, this.f10533i) : new b(this, consumer, context, this.f10531g, this.f10533i), context);
                S4.v vVar = S4.v.f4429a;
                k1.b.b();
                return;
            } catch (Throwable th) {
                k1.b.b();
                throw th;
            }
        }
        com.facebook.imagepipeline.request.b bVarI2 = context.i();
        if (AbstractC2084e.o(bVarI2.getSourceUri()) || ImageRequestBuilder.s(bVarI2.getSourceUri())) {
            c0793p = this;
            d0Var = context;
            cVar = new c(c0793p, consumer, d0Var, new c1.e(c0793p.f10525a), c0793p.f10528d, c0793p.f10531g, c0793p.f10533i);
        } else {
            cVar = new b(this, consumer, context, this.f10531g, this.f10533i);
            c0793p = this;
            d0Var = context;
        }
        c0793p.f10532h.a(cVar, d0Var);
    }

    public final C0437a c() {
        return this.f10534j;
    }

    public final boolean d() {
        return this.f10530f;
    }

    public final EnumC0450n e() {
        return this.f10529e;
    }

    public final Executor f() {
        return this.f10526b;
    }

    public final InterfaceC0704b g() {
        return this.f10527c;
    }

    public final Runnable h() {
        return this.f10535k;
    }

    public final InterfaceC1828n i() {
        return this.f10536l;
    }
}
