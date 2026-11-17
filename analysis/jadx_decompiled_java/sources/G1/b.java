package G1;

import G1.i;
import com.facebook.react.uimanager.events.PointerEventHelper;
import java.util.Arrays;
import java.util.Map;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class b extends i {

    /* renamed from: a, reason: collision with root package name */
    private final String f1304a;

    /* renamed from: b, reason: collision with root package name */
    private final Integer f1305b;

    /* renamed from: c, reason: collision with root package name */
    private final h f1306c;

    /* renamed from: d, reason: collision with root package name */
    private final long f1307d;

    /* renamed from: e, reason: collision with root package name */
    private final long f1308e;

    /* renamed from: f, reason: collision with root package name */
    private final Map f1309f;

    /* renamed from: g, reason: collision with root package name */
    private final Integer f1310g;

    /* renamed from: h, reason: collision with root package name */
    private final String f1311h;

    /* renamed from: i, reason: collision with root package name */
    private final byte[] f1312i;

    /* renamed from: j, reason: collision with root package name */
    private final byte[] f1313j;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: G1.b$b, reason: collision with other inner class name */
    static final class C0029b extends i.a {

        /* renamed from: a, reason: collision with root package name */
        private String f1314a;

        /* renamed from: b, reason: collision with root package name */
        private Integer f1315b;

        /* renamed from: c, reason: collision with root package name */
        private h f1316c;

        /* renamed from: d, reason: collision with root package name */
        private Long f1317d;

        /* renamed from: e, reason: collision with root package name */
        private Long f1318e;

        /* renamed from: f, reason: collision with root package name */
        private Map f1319f;

        /* renamed from: g, reason: collision with root package name */
        private Integer f1320g;

        /* renamed from: h, reason: collision with root package name */
        private String f1321h;

        /* renamed from: i, reason: collision with root package name */
        private byte[] f1322i;

        /* renamed from: j, reason: collision with root package name */
        private byte[] f1323j;

        C0029b() {
        }

        @Override // G1.i.a
        public i d() {
            String str = this.f1314a;
            String str2 = PointerEventHelper.POINTER_TYPE_UNKNOWN;
            if (str == null) {
                str2 = PointerEventHelper.POINTER_TYPE_UNKNOWN + " transportName";
            }
            if (this.f1316c == null) {
                str2 = str2 + " encodedPayload";
            }
            if (this.f1317d == null) {
                str2 = str2 + " eventMillis";
            }
            if (this.f1318e == null) {
                str2 = str2 + " uptimeMillis";
            }
            if (this.f1319f == null) {
                str2 = str2 + " autoMetadata";
            }
            if (str2.isEmpty()) {
                return new b(this.f1314a, this.f1315b, this.f1316c, this.f1317d.longValue(), this.f1318e.longValue(), this.f1319f, this.f1320g, this.f1321h, this.f1322i, this.f1323j);
            }
            throw new IllegalStateException("Missing required properties:" + str2);
        }

        @Override // G1.i.a
        protected Map e() {
            Map map = this.f1319f;
            if (map != null) {
                return map;
            }
            throw new IllegalStateException("Property \"autoMetadata\" has not been set");
        }

        @Override // G1.i.a
        protected i.a f(Map map) {
            if (map == null) {
                throw new NullPointerException("Null autoMetadata");
            }
            this.f1319f = map;
            return this;
        }

        @Override // G1.i.a
        public i.a g(Integer num) {
            this.f1315b = num;
            return this;
        }

        @Override // G1.i.a
        public i.a h(h hVar) {
            if (hVar == null) {
                throw new NullPointerException("Null encodedPayload");
            }
            this.f1316c = hVar;
            return this;
        }

        @Override // G1.i.a
        public i.a i(long j6) {
            this.f1317d = Long.valueOf(j6);
            return this;
        }

        @Override // G1.i.a
        public i.a j(byte[] bArr) {
            this.f1322i = bArr;
            return this;
        }

        @Override // G1.i.a
        public i.a k(byte[] bArr) {
            this.f1323j = bArr;
            return this;
        }

        @Override // G1.i.a
        public i.a l(Integer num) {
            this.f1320g = num;
            return this;
        }

        @Override // G1.i.a
        public i.a m(String str) {
            this.f1321h = str;
            return this;
        }

        @Override // G1.i.a
        public i.a n(String str) {
            if (str == null) {
                throw new NullPointerException("Null transportName");
            }
            this.f1314a = str;
            return this;
        }

        @Override // G1.i.a
        public i.a o(long j6) {
            this.f1318e = Long.valueOf(j6);
            return this;
        }
    }

    @Override // G1.i
    protected Map c() {
        return this.f1309f;
    }

    @Override // G1.i
    public Integer d() {
        return this.f1305b;
    }

    @Override // G1.i
    public h e() {
        return this.f1306c;
    }

    public boolean equals(Object obj) {
        Integer num;
        Integer num2;
        String str;
        if (obj == this) {
            return true;
        }
        if (obj instanceof i) {
            i iVar = (i) obj;
            if (this.f1304a.equals(iVar.n()) && ((num = this.f1305b) != null ? num.equals(iVar.d()) : iVar.d() == null) && this.f1306c.equals(iVar.e()) && this.f1307d == iVar.f() && this.f1308e == iVar.o() && this.f1309f.equals(iVar.c()) && ((num2 = this.f1310g) != null ? num2.equals(iVar.l()) : iVar.l() == null) && ((str = this.f1311h) != null ? str.equals(iVar.m()) : iVar.m() == null)) {
                boolean z6 = iVar instanceof b;
                if (Arrays.equals(this.f1312i, z6 ? ((b) iVar).f1312i : iVar.g())) {
                    if (Arrays.equals(this.f1313j, z6 ? ((b) iVar).f1313j : iVar.h())) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // G1.i
    public long f() {
        return this.f1307d;
    }

    @Override // G1.i
    public byte[] g() {
        return this.f1312i;
    }

    @Override // G1.i
    public byte[] h() {
        return this.f1313j;
    }

    public int hashCode() {
        int iHashCode = (this.f1304a.hashCode() ^ 1000003) * 1000003;
        Integer num = this.f1305b;
        int iHashCode2 = (((iHashCode ^ (num == null ? 0 : num.hashCode())) * 1000003) ^ this.f1306c.hashCode()) * 1000003;
        long j6 = this.f1307d;
        int i6 = (iHashCode2 ^ ((int) (j6 ^ (j6 >>> 32)))) * 1000003;
        long j7 = this.f1308e;
        int iHashCode3 = (((i6 ^ ((int) (j7 ^ (j7 >>> 32)))) * 1000003) ^ this.f1309f.hashCode()) * 1000003;
        Integer num2 = this.f1310g;
        int iHashCode4 = (iHashCode3 ^ (num2 == null ? 0 : num2.hashCode())) * 1000003;
        String str = this.f1311h;
        return ((((iHashCode4 ^ (str != null ? str.hashCode() : 0)) * 1000003) ^ Arrays.hashCode(this.f1312i)) * 1000003) ^ Arrays.hashCode(this.f1313j);
    }

    @Override // G1.i
    public Integer l() {
        return this.f1310g;
    }

    @Override // G1.i
    public String m() {
        return this.f1311h;
    }

    @Override // G1.i
    public String n() {
        return this.f1304a;
    }

    @Override // G1.i
    public long o() {
        return this.f1308e;
    }

    public String toString() {
        return "EventInternal{transportName=" + this.f1304a + ", code=" + this.f1305b + ", encodedPayload=" + this.f1306c + ", eventMillis=" + this.f1307d + ", uptimeMillis=" + this.f1308e + ", autoMetadata=" + this.f1309f + ", productId=" + this.f1310g + ", pseudonymousId=" + this.f1311h + ", experimentIdsClear=" + Arrays.toString(this.f1312i) + ", experimentIdsEncrypted=" + Arrays.toString(this.f1313j) + "}";
    }

    private b(String str, Integer num, h hVar, long j6, long j7, Map map, Integer num2, String str2, byte[] bArr, byte[] bArr2) {
        this.f1304a = str;
        this.f1305b = num;
        this.f1306c = hVar;
        this.f1307d = j6;
        this.f1308e = j7;
        this.f1309f = map;
        this.f1310g = num2;
        this.f1311h = str2;
        this.f1312i = bArr;
        this.f1313j = bArr2;
    }
}
