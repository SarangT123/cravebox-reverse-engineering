package m5;

import java.nio.charset.Charset;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: m5.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1711d {

    /* renamed from: a, reason: collision with root package name */
    public static final C1711d f16503a = new C1711d();

    /* renamed from: b, reason: collision with root package name */
    public static final Charset f16504b;

    /* renamed from: c, reason: collision with root package name */
    public static final Charset f16505c;

    /* renamed from: d, reason: collision with root package name */
    public static final Charset f16506d;

    /* renamed from: e, reason: collision with root package name */
    public static final Charset f16507e;

    /* renamed from: f, reason: collision with root package name */
    public static final Charset f16508f;

    /* renamed from: g, reason: collision with root package name */
    public static final Charset f16509g;

    /* renamed from: h, reason: collision with root package name */
    private static volatile Charset f16510h;

    /* renamed from: i, reason: collision with root package name */
    private static volatile Charset f16511i;

    static {
        Charset charsetForName = Charset.forName("UTF-8");
        kotlin.jvm.internal.m.e(charsetForName, "forName(...)");
        f16504b = charsetForName;
        Charset charsetForName2 = Charset.forName("UTF-16");
        kotlin.jvm.internal.m.e(charsetForName2, "forName(...)");
        f16505c = charsetForName2;
        Charset charsetForName3 = Charset.forName("UTF-16BE");
        kotlin.jvm.internal.m.e(charsetForName3, "forName(...)");
        f16506d = charsetForName3;
        Charset charsetForName4 = Charset.forName("UTF-16LE");
        kotlin.jvm.internal.m.e(charsetForName4, "forName(...)");
        f16507e = charsetForName4;
        Charset charsetForName5 = Charset.forName("US-ASCII");
        kotlin.jvm.internal.m.e(charsetForName5, "forName(...)");
        f16508f = charsetForName5;
        Charset charsetForName6 = Charset.forName("ISO-8859-1");
        kotlin.jvm.internal.m.e(charsetForName6, "forName(...)");
        f16509g = charsetForName6;
    }

    private C1711d() {
    }

    public final Charset a() {
        Charset charset = f16511i;
        if (charset != null) {
            return charset;
        }
        Charset charsetForName = Charset.forName("UTF-32BE");
        kotlin.jvm.internal.m.e(charsetForName, "forName(...)");
        f16511i = charsetForName;
        return charsetForName;
    }

    public final Charset b() {
        Charset charset = f16510h;
        if (charset != null) {
            return charset;
        }
        Charset charsetForName = Charset.forName("UTF-32LE");
        kotlin.jvm.internal.m.e(charsetForName, "forName(...)");
        f16510h = charsetForName;
        return charsetForName;
    }
}
