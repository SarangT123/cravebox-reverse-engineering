package L3;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class f extends a {

    /* renamed from: A, reason: collision with root package name */
    public static final f f3040A;

    /* renamed from: B, reason: collision with root package name */
    public static final f f3041B;

    /* renamed from: C, reason: collision with root package name */
    public static final f f3042C;

    /* renamed from: D, reason: collision with root package name */
    public static final f f3043D;

    /* renamed from: E, reason: collision with root package name */
    public static final f f3044E;

    /* renamed from: F, reason: collision with root package name */
    public static final f f3045F;

    /* renamed from: G, reason: collision with root package name */
    public static final f f3046G;

    /* renamed from: H, reason: collision with root package name */
    public static final f f3047H;

    /* renamed from: I, reason: collision with root package name */
    public static final f f3048I;

    /* renamed from: J, reason: collision with root package name */
    public static final f f3049J;

    /* renamed from: K, reason: collision with root package name */
    public static final f f3050K;

    /* renamed from: L, reason: collision with root package name */
    public static final f f3051L;

    /* renamed from: p, reason: collision with root package name */
    public static final f f3052p = new f("RSA1_5", l.REQUIRED);

    /* renamed from: q, reason: collision with root package name */
    public static final f f3053q;

    /* renamed from: r, reason: collision with root package name */
    public static final f f3054r;

    /* renamed from: s, reason: collision with root package name */
    public static final f f3055s;

    /* renamed from: t, reason: collision with root package name */
    public static final f f3056t;

    /* renamed from: u, reason: collision with root package name */
    public static final f f3057u;

    /* renamed from: v, reason: collision with root package name */
    public static final f f3058v;

    /* renamed from: w, reason: collision with root package name */
    public static final f f3059w;

    /* renamed from: x, reason: collision with root package name */
    public static final f f3060x;

    /* renamed from: y, reason: collision with root package name */
    public static final f f3061y;

    /* renamed from: z, reason: collision with root package name */
    public static final f f3062z;

    static {
        l lVar = l.OPTIONAL;
        f3053q = new f("RSA-OAEP", lVar);
        f3054r = new f("RSA-OAEP-256", lVar);
        f3055s = new f("RSA-OAEP-384", lVar);
        f3056t = new f("RSA-OAEP-512", lVar);
        l lVar2 = l.RECOMMENDED;
        f3057u = new f("A128KW", lVar2);
        f3058v = new f("A192KW", lVar);
        f3059w = new f("A256KW", lVar2);
        f3060x = new f("dir", lVar2);
        f3061y = new f("ECDH-ES", lVar2);
        f3062z = new f("ECDH-ES+A128KW", lVar2);
        f3040A = new f("ECDH-ES+A192KW", lVar);
        f3041B = new f("ECDH-ES+A256KW", lVar2);
        f3042C = new f("ECDH-1PU", lVar);
        f3043D = new f("ECDH-1PU+A128KW", lVar);
        f3044E = new f("ECDH-1PU+A192KW", lVar);
        f3045F = new f("ECDH-1PU+A256KW", lVar);
        f3046G = new f("A128GCMKW", lVar);
        f3047H = new f("A192GCMKW", lVar);
        f3048I = new f("A256GCMKW", lVar);
        f3049J = new f("PBES2-HS256+A128KW", lVar);
        f3050K = new f("PBES2-HS384+A192KW", lVar);
        f3051L = new f("PBES2-HS512+A256KW", lVar);
    }

    public f(String str, l lVar) {
        super(str, lVar);
    }

    public static f c(String str) {
        f fVar = f3052p;
        if (str.equals(fVar.a())) {
            return fVar;
        }
        f fVar2 = f3053q;
        if (str.equals(fVar2.a())) {
            return fVar2;
        }
        f fVar3 = f3054r;
        if (str.equals(fVar3.a())) {
            return fVar3;
        }
        f fVar4 = f3055s;
        if (str.equals(fVar4.a())) {
            return fVar4;
        }
        f fVar5 = f3056t;
        if (str.equals(fVar5.a())) {
            return fVar5;
        }
        f fVar6 = f3057u;
        if (str.equals(fVar6.a())) {
            return fVar6;
        }
        f fVar7 = f3058v;
        if (str.equals(fVar7.a())) {
            return fVar7;
        }
        f fVar8 = f3059w;
        if (str.equals(fVar8.a())) {
            return fVar8;
        }
        f fVar9 = f3060x;
        if (str.equals(fVar9.a())) {
            return fVar9;
        }
        f fVar10 = f3061y;
        if (str.equals(fVar10.a())) {
            return fVar10;
        }
        f fVar11 = f3062z;
        if (str.equals(fVar11.a())) {
            return fVar11;
        }
        f fVar12 = f3040A;
        if (str.equals(fVar12.a())) {
            return fVar12;
        }
        f fVar13 = f3041B;
        if (str.equals(fVar13.a())) {
            return fVar13;
        }
        f fVar14 = f3042C;
        if (str.equals(fVar14.a())) {
            return fVar14;
        }
        f fVar15 = f3043D;
        if (str.equals(fVar15.a())) {
            return fVar15;
        }
        f fVar16 = f3044E;
        if (str.equals(fVar16.a())) {
            return fVar16;
        }
        f fVar17 = f3045F;
        if (str.equals(fVar17.a())) {
            return fVar17;
        }
        f fVar18 = f3046G;
        if (str.equals(fVar18.a())) {
            return fVar18;
        }
        f fVar19 = f3047H;
        if (str.equals(fVar19.a())) {
            return fVar19;
        }
        f fVar20 = f3048I;
        if (str.equals(fVar20.a())) {
            return fVar20;
        }
        f fVar21 = f3049J;
        if (str.equals(fVar21.a())) {
            return fVar21;
        }
        f fVar22 = f3050K;
        if (str.equals(fVar22.a())) {
            return fVar22;
        }
        f fVar23 = f3051L;
        return str.equals(fVar23.a()) ? fVar23 : new f(str);
    }

    public f(String str) {
        super(str, null);
    }
}
