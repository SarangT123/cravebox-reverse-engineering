package U0;

import T4.AbstractC0390o;
import java.util.List;
import kotlin.jvm.internal.m;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public static final b f4622a = new b();

    /* renamed from: b, reason: collision with root package name */
    public static final c f4623b;

    /* renamed from: c, reason: collision with root package name */
    public static final c f4624c;

    /* renamed from: d, reason: collision with root package name */
    public static final c f4625d;

    /* renamed from: e, reason: collision with root package name */
    public static final c f4626e;

    /* renamed from: f, reason: collision with root package name */
    public static final c f4627f;

    /* renamed from: g, reason: collision with root package name */
    public static final c f4628g;

    /* renamed from: h, reason: collision with root package name */
    public static final c f4629h;

    /* renamed from: i, reason: collision with root package name */
    public static final c f4630i;

    /* renamed from: j, reason: collision with root package name */
    public static final c f4631j;

    /* renamed from: k, reason: collision with root package name */
    public static final c f4632k;

    /* renamed from: l, reason: collision with root package name */
    public static final c f4633l;

    /* renamed from: m, reason: collision with root package name */
    public static final c f4634m;

    /* renamed from: n, reason: collision with root package name */
    public static final c f4635n;

    /* renamed from: o, reason: collision with root package name */
    public static final c f4636o;

    /* renamed from: p, reason: collision with root package name */
    public static final List f4637p;

    static {
        c cVar = new c("JPEG", "jpeg");
        f4623b = cVar;
        c cVar2 = new c("PNG", "png");
        f4624c = cVar2;
        c cVar3 = new c("GIF", "gif");
        f4625d = cVar3;
        c cVar4 = new c("BMP", "bmp");
        f4626e = cVar4;
        c cVar5 = new c("ICO", "ico");
        f4627f = cVar5;
        c cVar6 = new c("WEBP_SIMPLE", "webp");
        f4628g = cVar6;
        c cVar7 = new c("WEBP_LOSSLESS", "webp");
        f4629h = cVar7;
        c cVar8 = new c("WEBP_EXTENDED", "webp");
        f4630i = cVar8;
        c cVar9 = new c("WEBP_EXTENDED_WITH_ALPHA", "webp");
        f4631j = cVar9;
        c cVar10 = new c("WEBP_ANIMATED", "webp");
        f4632k = cVar10;
        c cVar11 = new c("HEIF", "heif");
        f4633l = cVar11;
        f4634m = new c("DNG", "dng");
        c cVar12 = new c("BINARY_XML", "xml");
        f4635n = cVar12;
        c cVar13 = new c("AVIF", "avif");
        f4636o = cVar13;
        f4637p = AbstractC0390o.k(cVar, cVar2, cVar3, cVar4, cVar5, cVar6, cVar7, cVar8, cVar9, cVar10, cVar11, cVar12, cVar13);
    }

    private b() {
    }

    public static final boolean a(c imageFormat) {
        m.f(imageFormat, "imageFormat");
        return imageFormat == f4628g || imageFormat == f4629h || imageFormat == f4630i || imageFormat == f4631j;
    }

    public static final boolean b(c imageFormat) {
        m.f(imageFormat, "imageFormat");
        return a(imageFormat) || imageFormat == f4632k;
    }
}
