package x3;

import com.facebook.react.uimanager.events.PointerEventHelper;
import n3.InterfaceC1726c;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: x3.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2047a {

    /* renamed from: p, reason: collision with root package name */
    private static final C2047a f17691p = new C0266a().a();

    /* renamed from: a, reason: collision with root package name */
    private final long f17692a;

    /* renamed from: b, reason: collision with root package name */
    private final String f17693b;

    /* renamed from: c, reason: collision with root package name */
    private final String f17694c;

    /* renamed from: d, reason: collision with root package name */
    private final c f17695d;

    /* renamed from: e, reason: collision with root package name */
    private final d f17696e;

    /* renamed from: f, reason: collision with root package name */
    private final String f17697f;

    /* renamed from: g, reason: collision with root package name */
    private final String f17698g;

    /* renamed from: h, reason: collision with root package name */
    private final int f17699h;

    /* renamed from: i, reason: collision with root package name */
    private final int f17700i;

    /* renamed from: j, reason: collision with root package name */
    private final String f17701j;

    /* renamed from: k, reason: collision with root package name */
    private final long f17702k;

    /* renamed from: l, reason: collision with root package name */
    private final b f17703l;

    /* renamed from: m, reason: collision with root package name */
    private final String f17704m;

    /* renamed from: n, reason: collision with root package name */
    private final long f17705n;

    /* renamed from: o, reason: collision with root package name */
    private final String f17706o;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: x3.a$a, reason: collision with other inner class name */
    public static final class C0266a {

        /* renamed from: a, reason: collision with root package name */
        private long f17707a = 0;

        /* renamed from: b, reason: collision with root package name */
        private String f17708b = PointerEventHelper.POINTER_TYPE_UNKNOWN;

        /* renamed from: c, reason: collision with root package name */
        private String f17709c = PointerEventHelper.POINTER_TYPE_UNKNOWN;

        /* renamed from: d, reason: collision with root package name */
        private c f17710d = c.UNKNOWN;

        /* renamed from: e, reason: collision with root package name */
        private d f17711e = d.UNKNOWN_OS;

        /* renamed from: f, reason: collision with root package name */
        private String f17712f = PointerEventHelper.POINTER_TYPE_UNKNOWN;

        /* renamed from: g, reason: collision with root package name */
        private String f17713g = PointerEventHelper.POINTER_TYPE_UNKNOWN;

        /* renamed from: h, reason: collision with root package name */
        private int f17714h = 0;

        /* renamed from: i, reason: collision with root package name */
        private int f17715i = 0;

        /* renamed from: j, reason: collision with root package name */
        private String f17716j = PointerEventHelper.POINTER_TYPE_UNKNOWN;

        /* renamed from: k, reason: collision with root package name */
        private long f17717k = 0;

        /* renamed from: l, reason: collision with root package name */
        private b f17718l = b.UNKNOWN_EVENT;

        /* renamed from: m, reason: collision with root package name */
        private String f17719m = PointerEventHelper.POINTER_TYPE_UNKNOWN;

        /* renamed from: n, reason: collision with root package name */
        private long f17720n = 0;

        /* renamed from: o, reason: collision with root package name */
        private String f17721o = PointerEventHelper.POINTER_TYPE_UNKNOWN;

        C0266a() {
        }

        public C2047a a() {
            return new C2047a(this.f17707a, this.f17708b, this.f17709c, this.f17710d, this.f17711e, this.f17712f, this.f17713g, this.f17714h, this.f17715i, this.f17716j, this.f17717k, this.f17718l, this.f17719m, this.f17720n, this.f17721o);
        }

        public C0266a b(String str) {
            this.f17719m = str;
            return this;
        }

        public C0266a c(String str) {
            this.f17713g = str;
            return this;
        }

        public C0266a d(String str) {
            this.f17721o = str;
            return this;
        }

        public C0266a e(b bVar) {
            this.f17718l = bVar;
            return this;
        }

        public C0266a f(String str) {
            this.f17709c = str;
            return this;
        }

        public C0266a g(String str) {
            this.f17708b = str;
            return this;
        }

        public C0266a h(c cVar) {
            this.f17710d = cVar;
            return this;
        }

        public C0266a i(String str) {
            this.f17712f = str;
            return this;
        }

        public C0266a j(int i6) {
            this.f17714h = i6;
            return this;
        }

        public C0266a k(long j6) {
            this.f17707a = j6;
            return this;
        }

        public C0266a l(d dVar) {
            this.f17711e = dVar;
            return this;
        }

        public C0266a m(String str) {
            this.f17716j = str;
            return this;
        }

        public C0266a n(int i6) {
            this.f17715i = i6;
            return this;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: x3.a$b */
    public enum b implements InterfaceC1726c {
        UNKNOWN_EVENT(0),
        MESSAGE_DELIVERED(1),
        MESSAGE_OPEN(2);


        /* renamed from: m, reason: collision with root package name */
        private final int f17726m;

        b(int i6) {
            this.f17726m = i6;
        }

        @Override // n3.InterfaceC1726c
        public int c() {
            return this.f17726m;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: x3.a$c */
    public enum c implements InterfaceC1726c {
        UNKNOWN(0),
        DATA_MESSAGE(1),
        TOPIC(2),
        DISPLAY_NOTIFICATION(3);


        /* renamed from: m, reason: collision with root package name */
        private final int f17732m;

        c(int i6) {
            this.f17732m = i6;
        }

        @Override // n3.InterfaceC1726c
        public int c() {
            return this.f17732m;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: x3.a$d */
    public enum d implements InterfaceC1726c {
        UNKNOWN_OS(0),
        ANDROID(1),
        IOS(2),
        WEB(3);


        /* renamed from: m, reason: collision with root package name */
        private final int f17738m;

        d(int i6) {
            this.f17738m = i6;
        }

        @Override // n3.InterfaceC1726c
        public int c() {
            return this.f17738m;
        }
    }

    C2047a(long j6, String str, String str2, c cVar, d dVar, String str3, String str4, int i6, int i7, String str5, long j7, b bVar, String str6, long j8, String str7) {
        this.f17692a = j6;
        this.f17693b = str;
        this.f17694c = str2;
        this.f17695d = cVar;
        this.f17696e = dVar;
        this.f17697f = str3;
        this.f17698g = str4;
        this.f17699h = i6;
        this.f17700i = i7;
        this.f17701j = str5;
        this.f17702k = j7;
        this.f17703l = bVar;
        this.f17704m = str6;
        this.f17705n = j8;
        this.f17706o = str7;
    }

    public static C0266a p() {
        return new C0266a();
    }

    public String a() {
        return this.f17704m;
    }

    public long b() {
        return this.f17702k;
    }

    public long c() {
        return this.f17705n;
    }

    public String d() {
        return this.f17698g;
    }

    public String e() {
        return this.f17706o;
    }

    public b f() {
        return this.f17703l;
    }

    public String g() {
        return this.f17694c;
    }

    public String h() {
        return this.f17693b;
    }

    public c i() {
        return this.f17695d;
    }

    public String j() {
        return this.f17697f;
    }

    public int k() {
        return this.f17699h;
    }

    public long l() {
        return this.f17692a;
    }

    public d m() {
        return this.f17696e;
    }

    public String n() {
        return this.f17701j;
    }

    public int o() {
        return this.f17700i;
    }
}
