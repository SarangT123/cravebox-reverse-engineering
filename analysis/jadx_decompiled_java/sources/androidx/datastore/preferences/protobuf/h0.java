package androidx.datastore.preferences.protobuf;

import com.facebook.react.uimanager.events.PointerEventHelper;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class h0 {

    /* renamed from: a, reason: collision with root package name */
    static final int f8466a = c(1, 3);

    /* renamed from: b, reason: collision with root package name */
    static final int f8467b = c(1, 4);

    /* renamed from: c, reason: collision with root package name */
    static final int f8468c = c(2, 0);

    /* renamed from: d, reason: collision with root package name */
    static final int f8469d = c(3, 2);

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
    public static class b {

        /* renamed from: A, reason: collision with root package name */
        public static final b f8470A;

        /* renamed from: B, reason: collision with root package name */
        public static final b f8471B;

        /* renamed from: C, reason: collision with root package name */
        public static final b f8472C;

        /* renamed from: D, reason: collision with root package name */
        public static final b f8473D;

        /* renamed from: E, reason: collision with root package name */
        public static final b f8474E;

        /* renamed from: F, reason: collision with root package name */
        public static final b f8475F;

        /* renamed from: G, reason: collision with root package name */
        private static final /* synthetic */ b[] f8476G;

        /* renamed from: o, reason: collision with root package name */
        public static final b f8477o;

        /* renamed from: p, reason: collision with root package name */
        public static final b f8478p;

        /* renamed from: q, reason: collision with root package name */
        public static final b f8479q;

        /* renamed from: r, reason: collision with root package name */
        public static final b f8480r;

        /* renamed from: s, reason: collision with root package name */
        public static final b f8481s;

        /* renamed from: t, reason: collision with root package name */
        public static final b f8482t;

        /* renamed from: u, reason: collision with root package name */
        public static final b f8483u;

        /* renamed from: v, reason: collision with root package name */
        public static final b f8484v;

        /* renamed from: w, reason: collision with root package name */
        public static final b f8485w;

        /* renamed from: x, reason: collision with root package name */
        public static final b f8486x;

        /* renamed from: y, reason: collision with root package name */
        public static final b f8487y;

        /* renamed from: z, reason: collision with root package name */
        public static final b f8488z;

        /* renamed from: m, reason: collision with root package name */
        private final c f8489m;

        /* renamed from: n, reason: collision with root package name */
        private final int f8490n;

        /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
        enum a extends b {
            a(String str, int i6, c cVar, int i7) {
                super(str, i6, cVar, i7);
            }
        }

        /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
        /* renamed from: androidx.datastore.preferences.protobuf.h0$b$b, reason: collision with other inner class name */
        enum C0169b extends b {
            C0169b(String str, int i6, c cVar, int i7) {
                super(str, i6, cVar, i7);
            }
        }

        /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
        enum c extends b {
            c(String str, int i6, c cVar, int i7) {
                super(str, i6, cVar, i7);
            }
        }

        /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
        enum d extends b {
            d(String str, int i6, c cVar, int i7) {
                super(str, i6, cVar, i7);
            }
        }

        static {
            b bVar = new b("DOUBLE", 0, c.DOUBLE, 1);
            f8477o = bVar;
            b bVar2 = new b("FLOAT", 1, c.FLOAT, 5);
            f8478p = bVar2;
            c cVar = c.LONG;
            b bVar3 = new b("INT64", 2, cVar, 0);
            f8479q = bVar3;
            b bVar4 = new b("UINT64", 3, cVar, 0);
            f8480r = bVar4;
            c cVar2 = c.INT;
            b bVar5 = new b("INT32", 4, cVar2, 0);
            f8481s = bVar5;
            b bVar6 = new b("FIXED64", 5, cVar, 1);
            f8482t = bVar6;
            b bVar7 = new b("FIXED32", 6, cVar2, 5);
            f8483u = bVar7;
            b bVar8 = new b("BOOL", 7, c.BOOLEAN, 0);
            f8484v = bVar8;
            a aVar = new a("STRING", 8, c.STRING, 2);
            f8485w = aVar;
            c cVar3 = c.MESSAGE;
            C0169b c0169b = new C0169b("GROUP", 9, cVar3, 3);
            f8486x = c0169b;
            c cVar4 = new c("MESSAGE", 10, cVar3, 2);
            f8487y = cVar4;
            d dVar = new d("BYTES", 11, c.BYTE_STRING, 2);
            f8488z = dVar;
            b bVar9 = new b("UINT32", 12, cVar2, 0);
            f8470A = bVar9;
            b bVar10 = new b("ENUM", 13, c.ENUM, 0);
            f8471B = bVar10;
            b bVar11 = new b("SFIXED32", 14, cVar2, 5);
            f8472C = bVar11;
            b bVar12 = new b("SFIXED64", 15, cVar, 1);
            f8473D = bVar12;
            b bVar13 = new b("SINT32", 16, cVar2, 0);
            f8474E = bVar13;
            b bVar14 = new b("SINT64", 17, cVar, 0);
            f8475F = bVar14;
            f8476G = new b[]{bVar, bVar2, bVar3, bVar4, bVar5, bVar6, bVar7, bVar8, aVar, c0169b, cVar4, dVar, bVar9, bVar10, bVar11, bVar12, bVar13, bVar14};
        }

        public static b valueOf(String str) {
            return (b) Enum.valueOf(b.class, str);
        }

        public static b[] values() {
            return (b[]) f8476G.clone();
        }

        public c e() {
            return this.f8489m;
        }

        public int i() {
            return this.f8490n;
        }

        private b(String str, int i6, c cVar, int i7) {
            this.f8489m = cVar;
            this.f8490n = i7;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public enum c {
        INT(0),
        LONG(0L),
        FLOAT(Float.valueOf(0.0f)),
        DOUBLE(Double.valueOf(0.0d)),
        BOOLEAN(Boolean.FALSE),
        STRING(PointerEventHelper.POINTER_TYPE_UNKNOWN),
        BYTE_STRING(AbstractC0591f.f8403n),
        ENUM(null),
        MESSAGE(null);


        /* renamed from: m, reason: collision with root package name */
        private final Object f8501m;

        c(Object obj) {
            this.f8501m = obj;
        }
    }

    public static int a(int i6) {
        return i6 >>> 3;
    }

    public static int b(int i6) {
        return i6 & 7;
    }

    static int c(int i6, int i7) {
        return (i6 << 3) | i7;
    }
}
