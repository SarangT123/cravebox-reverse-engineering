package com.google.android.gms.internal.measurement;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'q' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:395)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:324)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class Z5 {

    /* renamed from: A, reason: collision with root package name */
    public static final Z5 f11803A;

    /* renamed from: B, reason: collision with root package name */
    public static final Z5 f11804B;

    /* renamed from: C, reason: collision with root package name */
    public static final Z5 f11805C;

    /* renamed from: D, reason: collision with root package name */
    public static final Z5 f11806D;

    /* renamed from: E, reason: collision with root package name */
    public static final Z5 f11807E;

    /* renamed from: F, reason: collision with root package name */
    public static final Z5 f11808F;

    /* renamed from: G, reason: collision with root package name */
    private static final /* synthetic */ Z5[] f11809G;

    /* renamed from: o, reason: collision with root package name */
    public static final Z5 f11810o;

    /* renamed from: p, reason: collision with root package name */
    public static final Z5 f11811p;

    /* renamed from: q, reason: collision with root package name */
    public static final Z5 f11812q;

    /* renamed from: r, reason: collision with root package name */
    public static final Z5 f11813r;

    /* renamed from: s, reason: collision with root package name */
    public static final Z5 f11814s;

    /* renamed from: t, reason: collision with root package name */
    public static final Z5 f11815t;

    /* renamed from: u, reason: collision with root package name */
    public static final Z5 f11816u;

    /* renamed from: v, reason: collision with root package name */
    public static final Z5 f11817v;

    /* renamed from: w, reason: collision with root package name */
    public static final Z5 f11818w;

    /* renamed from: x, reason: collision with root package name */
    public static final Z5 f11819x;

    /* renamed from: y, reason: collision with root package name */
    public static final Z5 f11820y;

    /* renamed from: z, reason: collision with root package name */
    public static final Z5 f11821z;

    /* renamed from: m, reason: collision with root package name */
    private final EnumC0917a6 f11822m;

    /* renamed from: n, reason: collision with root package name */
    private final int f11823n;

    static {
        Z5 z52 = new Z5("DOUBLE", 0, EnumC0917a6.DOUBLE, 1);
        f11810o = z52;
        Z5 z53 = new Z5("FLOAT", 1, EnumC0917a6.FLOAT, 5);
        f11811p = z53;
        EnumC0917a6 enumC0917a6 = EnumC0917a6.LONG;
        Z5 z54 = new Z5("INT64", 2, enumC0917a6, 0);
        f11812q = z54;
        Z5 z55 = new Z5("UINT64", 3, enumC0917a6, 0);
        f11813r = z55;
        EnumC0917a6 enumC0917a62 = EnumC0917a6.INT;
        Z5 z56 = new Z5("INT32", 4, enumC0917a62, 0);
        f11814s = z56;
        Z5 z57 = new Z5("FIXED64", 5, enumC0917a6, 1);
        f11815t = z57;
        Z5 z58 = new Z5("FIXED32", 6, enumC0917a62, 5);
        f11816u = z58;
        Z5 z59 = new Z5("BOOL", 7, EnumC0917a6.BOOLEAN, 0);
        f11817v = z59;
        Z5 z510 = new Z5("STRING", 8, EnumC0917a6.STRING, 2);
        f11818w = z510;
        EnumC0917a6 enumC0917a63 = EnumC0917a6.MESSAGE;
        Z5 z511 = new Z5("GROUP", 9, enumC0917a63, 3);
        f11819x = z511;
        Z5 z512 = new Z5("MESSAGE", 10, enumC0917a63, 2);
        f11820y = z512;
        Z5 z513 = new Z5("BYTES", 11, EnumC0917a6.BYTE_STRING, 2);
        f11821z = z513;
        Z5 z514 = new Z5("UINT32", 12, enumC0917a62, 0);
        f11803A = z514;
        Z5 z515 = new Z5("ENUM", 13, EnumC0917a6.ENUM, 0);
        f11804B = z515;
        Z5 z516 = new Z5("SFIXED32", 14, enumC0917a62, 5);
        f11805C = z516;
        Z5 z517 = new Z5("SFIXED64", 15, enumC0917a6, 1);
        f11806D = z517;
        Z5 z518 = new Z5("SINT32", 16, enumC0917a62, 0);
        f11807E = z518;
        Z5 z519 = new Z5("SINT64", 17, enumC0917a6, 0);
        f11808F = z519;
        f11809G = new Z5[]{z52, z53, z54, z55, z56, z57, z58, z59, z510, z511, z512, z513, z514, z515, z516, z517, z518, z519};
    }

    private Z5(String str, int i6, EnumC0917a6 enumC0917a6, int i7) {
        this.f11822m = enumC0917a6;
        this.f11823n = i7;
    }

    public static Z5[] values() {
        return (Z5[]) f11809G.clone();
    }

    public final EnumC0917a6 e() {
        return this.f11822m;
    }

    public final int i() {
        return this.f11823n;
    }
}
