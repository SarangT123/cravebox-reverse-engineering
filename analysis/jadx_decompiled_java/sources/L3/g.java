package L3;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class g extends a {

    /* renamed from: A, reason: collision with root package name */
    public static final g f3063A;

    /* renamed from: B, reason: collision with root package name */
    public static final g f3064B;

    /* renamed from: C, reason: collision with root package name */
    public static final g f3065C;

    /* renamed from: p, reason: collision with root package name */
    public static final g f3066p = new g("HS256", l.REQUIRED);

    /* renamed from: q, reason: collision with root package name */
    public static final g f3067q;

    /* renamed from: r, reason: collision with root package name */
    public static final g f3068r;

    /* renamed from: s, reason: collision with root package name */
    public static final g f3069s;

    /* renamed from: t, reason: collision with root package name */
    public static final g f3070t;

    /* renamed from: u, reason: collision with root package name */
    public static final g f3071u;

    /* renamed from: v, reason: collision with root package name */
    public static final g f3072v;

    /* renamed from: w, reason: collision with root package name */
    public static final g f3073w;

    /* renamed from: x, reason: collision with root package name */
    public static final g f3074x;

    /* renamed from: y, reason: collision with root package name */
    public static final g f3075y;

    /* renamed from: z, reason: collision with root package name */
    public static final g f3076z;

    static {
        l lVar = l.OPTIONAL;
        f3067q = new g("HS384", lVar);
        f3068r = new g("HS512", lVar);
        l lVar2 = l.RECOMMENDED;
        f3069s = new g("RS256", lVar2);
        f3070t = new g("RS384", lVar);
        f3071u = new g("RS512", lVar);
        f3072v = new g("ES256", lVar2);
        f3073w = new g("ES256K", lVar);
        f3074x = new g("ES384", lVar);
        f3075y = new g("ES512", lVar);
        f3076z = new g("PS256", lVar);
        f3063A = new g("PS384", lVar);
        f3064B = new g("PS512", lVar);
        f3065C = new g("EdDSA", lVar);
    }

    public g(String str, l lVar) {
        super(str, lVar);
    }

    public static g c(String str) {
        g gVar = f3066p;
        if (str.equals(gVar.a())) {
            return gVar;
        }
        g gVar2 = f3067q;
        if (str.equals(gVar2.a())) {
            return gVar2;
        }
        g gVar3 = f3068r;
        if (str.equals(gVar3.a())) {
            return gVar3;
        }
        g gVar4 = f3069s;
        if (str.equals(gVar4.a())) {
            return gVar4;
        }
        g gVar5 = f3070t;
        if (str.equals(gVar5.a())) {
            return gVar5;
        }
        g gVar6 = f3071u;
        if (str.equals(gVar6.a())) {
            return gVar6;
        }
        g gVar7 = f3072v;
        if (str.equals(gVar7.a())) {
            return gVar7;
        }
        g gVar8 = f3073w;
        if (str.equals(gVar8.a())) {
            return gVar8;
        }
        g gVar9 = f3074x;
        if (str.equals(gVar9.a())) {
            return gVar9;
        }
        g gVar10 = f3075y;
        if (str.equals(gVar10.a())) {
            return gVar10;
        }
        g gVar11 = f3076z;
        if (str.equals(gVar11.a())) {
            return gVar11;
        }
        g gVar12 = f3063A;
        if (str.equals(gVar12.a())) {
            return gVar12;
        }
        g gVar13 = f3064B;
        if (str.equals(gVar13.a())) {
            return gVar13;
        }
        g gVar14 = f3065C;
        return str.equals(gVar14.a()) ? gVar14 : new g(str);
    }

    public g(String str) {
        super(str, null);
    }
}
