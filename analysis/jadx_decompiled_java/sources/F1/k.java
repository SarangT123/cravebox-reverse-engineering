package F1;

import F1.u;
import com.facebook.react.uimanager.events.PointerEventHelper;
import java.util.List;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class k extends u {

    /* renamed from: a, reason: collision with root package name */
    private final long f1085a;

    /* renamed from: b, reason: collision with root package name */
    private final long f1086b;

    /* renamed from: c, reason: collision with root package name */
    private final o f1087c;

    /* renamed from: d, reason: collision with root package name */
    private final Integer f1088d;

    /* renamed from: e, reason: collision with root package name */
    private final String f1089e;

    /* renamed from: f, reason: collision with root package name */
    private final List f1090f;

    /* renamed from: g, reason: collision with root package name */
    private final x f1091g;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class b extends u.a {

        /* renamed from: a, reason: collision with root package name */
        private Long f1092a;

        /* renamed from: b, reason: collision with root package name */
        private Long f1093b;

        /* renamed from: c, reason: collision with root package name */
        private o f1094c;

        /* renamed from: d, reason: collision with root package name */
        private Integer f1095d;

        /* renamed from: e, reason: collision with root package name */
        private String f1096e;

        /* renamed from: f, reason: collision with root package name */
        private List f1097f;

        /* renamed from: g, reason: collision with root package name */
        private x f1098g;

        b() {
        }

        @Override // F1.u.a
        public u a() {
            Long l6 = this.f1092a;
            String str = PointerEventHelper.POINTER_TYPE_UNKNOWN;
            if (l6 == null) {
                str = PointerEventHelper.POINTER_TYPE_UNKNOWN + " requestTimeMs";
            }
            if (this.f1093b == null) {
                str = str + " requestUptimeMs";
            }
            if (str.isEmpty()) {
                return new k(this.f1092a.longValue(), this.f1093b.longValue(), this.f1094c, this.f1095d, this.f1096e, this.f1097f, this.f1098g);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // F1.u.a
        public u.a b(o oVar) {
            this.f1094c = oVar;
            return this;
        }

        @Override // F1.u.a
        public u.a c(List list) {
            this.f1097f = list;
            return this;
        }

        @Override // F1.u.a
        u.a d(Integer num) {
            this.f1095d = num;
            return this;
        }

        @Override // F1.u.a
        u.a e(String str) {
            this.f1096e = str;
            return this;
        }

        @Override // F1.u.a
        public u.a f(x xVar) {
            this.f1098g = xVar;
            return this;
        }

        @Override // F1.u.a
        public u.a g(long j6) {
            this.f1092a = Long.valueOf(j6);
            return this;
        }

        @Override // F1.u.a
        public u.a h(long j6) {
            this.f1093b = Long.valueOf(j6);
            return this;
        }
    }

    @Override // F1.u
    public o b() {
        return this.f1087c;
    }

    @Override // F1.u
    public List c() {
        return this.f1090f;
    }

    @Override // F1.u
    public Integer d() {
        return this.f1088d;
    }

    @Override // F1.u
    public String e() {
        return this.f1089e;
    }

    public boolean equals(Object obj) {
        o oVar;
        Integer num;
        String str;
        List list;
        x xVar;
        if (obj == this) {
            return true;
        }
        if (obj instanceof u) {
            u uVar = (u) obj;
            if (this.f1085a == uVar.g() && this.f1086b == uVar.h() && ((oVar = this.f1087c) != null ? oVar.equals(uVar.b()) : uVar.b() == null) && ((num = this.f1088d) != null ? num.equals(uVar.d()) : uVar.d() == null) && ((str = this.f1089e) != null ? str.equals(uVar.e()) : uVar.e() == null) && ((list = this.f1090f) != null ? list.equals(uVar.c()) : uVar.c() == null) && ((xVar = this.f1091g) != null ? xVar.equals(uVar.f()) : uVar.f() == null)) {
                return true;
            }
        }
        return false;
    }

    @Override // F1.u
    public x f() {
        return this.f1091g;
    }

    @Override // F1.u
    public long g() {
        return this.f1085a;
    }

    @Override // F1.u
    public long h() {
        return this.f1086b;
    }

    public int hashCode() {
        long j6 = this.f1085a;
        long j7 = this.f1086b;
        int i6 = (((((int) (j6 ^ (j6 >>> 32))) ^ 1000003) * 1000003) ^ ((int) ((j7 >>> 32) ^ j7))) * 1000003;
        o oVar = this.f1087c;
        int iHashCode = (i6 ^ (oVar == null ? 0 : oVar.hashCode())) * 1000003;
        Integer num = this.f1088d;
        int iHashCode2 = (iHashCode ^ (num == null ? 0 : num.hashCode())) * 1000003;
        String str = this.f1089e;
        int iHashCode3 = (iHashCode2 ^ (str == null ? 0 : str.hashCode())) * 1000003;
        List list = this.f1090f;
        int iHashCode4 = (iHashCode3 ^ (list == null ? 0 : list.hashCode())) * 1000003;
        x xVar = this.f1091g;
        return iHashCode4 ^ (xVar != null ? xVar.hashCode() : 0);
    }

    public String toString() {
        return "LogRequest{requestTimeMs=" + this.f1085a + ", requestUptimeMs=" + this.f1086b + ", clientInfo=" + this.f1087c + ", logSource=" + this.f1088d + ", logSourceName=" + this.f1089e + ", logEvents=" + this.f1090f + ", qosTier=" + this.f1091g + "}";
    }

    private k(long j6, long j7, o oVar, Integer num, String str, List list, x xVar) {
        this.f1085a = j6;
        this.f1086b = j7;
        this.f1087c = oVar;
        this.f1088d = num;
        this.f1089e = str;
        this.f1090f = list;
        this.f1091g = xVar;
    }
}
