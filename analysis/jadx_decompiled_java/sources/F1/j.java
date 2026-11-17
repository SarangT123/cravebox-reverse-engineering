package F1;

import F1.t;
import com.facebook.react.uimanager.events.PointerEventHelper;
import java.util.Arrays;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class j extends t {

    /* renamed from: a, reason: collision with root package name */
    private final long f1067a;

    /* renamed from: b, reason: collision with root package name */
    private final Integer f1068b;

    /* renamed from: c, reason: collision with root package name */
    private final p f1069c;

    /* renamed from: d, reason: collision with root package name */
    private final long f1070d;

    /* renamed from: e, reason: collision with root package name */
    private final byte[] f1071e;

    /* renamed from: f, reason: collision with root package name */
    private final String f1072f;

    /* renamed from: g, reason: collision with root package name */
    private final long f1073g;

    /* renamed from: h, reason: collision with root package name */
    private final w f1074h;

    /* renamed from: i, reason: collision with root package name */
    private final q f1075i;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class b extends t.a {

        /* renamed from: a, reason: collision with root package name */
        private Long f1076a;

        /* renamed from: b, reason: collision with root package name */
        private Integer f1077b;

        /* renamed from: c, reason: collision with root package name */
        private p f1078c;

        /* renamed from: d, reason: collision with root package name */
        private Long f1079d;

        /* renamed from: e, reason: collision with root package name */
        private byte[] f1080e;

        /* renamed from: f, reason: collision with root package name */
        private String f1081f;

        /* renamed from: g, reason: collision with root package name */
        private Long f1082g;

        /* renamed from: h, reason: collision with root package name */
        private w f1083h;

        /* renamed from: i, reason: collision with root package name */
        private q f1084i;

        b() {
        }

        @Override // F1.t.a
        public t a() {
            Long l6 = this.f1076a;
            String str = PointerEventHelper.POINTER_TYPE_UNKNOWN;
            if (l6 == null) {
                str = PointerEventHelper.POINTER_TYPE_UNKNOWN + " eventTimeMs";
            }
            if (this.f1079d == null) {
                str = str + " eventUptimeMs";
            }
            if (this.f1082g == null) {
                str = str + " timezoneOffsetSeconds";
            }
            if (str.isEmpty()) {
                return new j(this.f1076a.longValue(), this.f1077b, this.f1078c, this.f1079d.longValue(), this.f1080e, this.f1081f, this.f1082g.longValue(), this.f1083h, this.f1084i);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // F1.t.a
        public t.a b(p pVar) {
            this.f1078c = pVar;
            return this;
        }

        @Override // F1.t.a
        public t.a c(Integer num) {
            this.f1077b = num;
            return this;
        }

        @Override // F1.t.a
        public t.a d(long j6) {
            this.f1076a = Long.valueOf(j6);
            return this;
        }

        @Override // F1.t.a
        public t.a e(long j6) {
            this.f1079d = Long.valueOf(j6);
            return this;
        }

        @Override // F1.t.a
        public t.a f(q qVar) {
            this.f1084i = qVar;
            return this;
        }

        @Override // F1.t.a
        public t.a g(w wVar) {
            this.f1083h = wVar;
            return this;
        }

        @Override // F1.t.a
        t.a h(byte[] bArr) {
            this.f1080e = bArr;
            return this;
        }

        @Override // F1.t.a
        t.a i(String str) {
            this.f1081f = str;
            return this;
        }

        @Override // F1.t.a
        public t.a j(long j6) {
            this.f1082g = Long.valueOf(j6);
            return this;
        }
    }

    @Override // F1.t
    public p b() {
        return this.f1069c;
    }

    @Override // F1.t
    public Integer c() {
        return this.f1068b;
    }

    @Override // F1.t
    public long d() {
        return this.f1067a;
    }

    @Override // F1.t
    public long e() {
        return this.f1070d;
    }

    public boolean equals(Object obj) {
        Integer num;
        p pVar;
        String str;
        w wVar;
        q qVar;
        if (obj == this) {
            return true;
        }
        if (obj instanceof t) {
            t tVar = (t) obj;
            if (this.f1067a == tVar.d() && ((num = this.f1068b) != null ? num.equals(tVar.c()) : tVar.c() == null) && ((pVar = this.f1069c) != null ? pVar.equals(tVar.b()) : tVar.b() == null) && this.f1070d == tVar.e()) {
                if (Arrays.equals(this.f1071e, tVar instanceof j ? ((j) tVar).f1071e : tVar.h()) && ((str = this.f1072f) != null ? str.equals(tVar.i()) : tVar.i() == null) && this.f1073g == tVar.j() && ((wVar = this.f1074h) != null ? wVar.equals(tVar.g()) : tVar.g() == null) && ((qVar = this.f1075i) != null ? qVar.equals(tVar.f()) : tVar.f() == null)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // F1.t
    public q f() {
        return this.f1075i;
    }

    @Override // F1.t
    public w g() {
        return this.f1074h;
    }

    @Override // F1.t
    public byte[] h() {
        return this.f1071e;
    }

    public int hashCode() {
        long j6 = this.f1067a;
        int i6 = (((int) (j6 ^ (j6 >>> 32))) ^ 1000003) * 1000003;
        Integer num = this.f1068b;
        int iHashCode = (i6 ^ (num == null ? 0 : num.hashCode())) * 1000003;
        p pVar = this.f1069c;
        int iHashCode2 = pVar == null ? 0 : pVar.hashCode();
        long j7 = this.f1070d;
        int iHashCode3 = (((((iHashCode ^ iHashCode2) * 1000003) ^ ((int) (j7 ^ (j7 >>> 32)))) * 1000003) ^ Arrays.hashCode(this.f1071e)) * 1000003;
        String str = this.f1072f;
        int iHashCode4 = str == null ? 0 : str.hashCode();
        long j8 = this.f1073g;
        int i7 = (((iHashCode3 ^ iHashCode4) * 1000003) ^ ((int) ((j8 >>> 32) ^ j8))) * 1000003;
        w wVar = this.f1074h;
        int iHashCode5 = (i7 ^ (wVar == null ? 0 : wVar.hashCode())) * 1000003;
        q qVar = this.f1075i;
        return iHashCode5 ^ (qVar != null ? qVar.hashCode() : 0);
    }

    @Override // F1.t
    public String i() {
        return this.f1072f;
    }

    @Override // F1.t
    public long j() {
        return this.f1073g;
    }

    public String toString() {
        return "LogEvent{eventTimeMs=" + this.f1067a + ", eventCode=" + this.f1068b + ", complianceData=" + this.f1069c + ", eventUptimeMs=" + this.f1070d + ", sourceExtension=" + Arrays.toString(this.f1071e) + ", sourceExtensionJsonProto3=" + this.f1072f + ", timezoneOffsetSeconds=" + this.f1073g + ", networkConnectionInfo=" + this.f1074h + ", experimentIds=" + this.f1075i + "}";
    }

    private j(long j6, Integer num, p pVar, long j7, byte[] bArr, String str, long j8, w wVar, q qVar) {
        this.f1067a = j6;
        this.f1068b = num;
        this.f1069c = pVar;
        this.f1070d = j7;
        this.f1071e = bArr;
        this.f1072f = str;
        this.f1073g = j8;
        this.f1074h = wVar;
        this.f1075i = qVar;
    }
}
