package d4;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: d4.C, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1384C {

    /* renamed from: a, reason: collision with root package name */
    private final Integer f15072a;

    /* renamed from: b, reason: collision with root package name */
    private final Integer f15073b;

    /* renamed from: c, reason: collision with root package name */
    private final Integer f15074c;

    /* renamed from: d, reason: collision with root package name */
    private final Boolean f15075d;

    /* renamed from: e, reason: collision with root package name */
    private final Boolean f15076e;

    /* renamed from: f, reason: collision with root package name */
    private final b f15077f;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: d4.C$a */
    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private Integer f15078a;

        /* renamed from: b, reason: collision with root package name */
        private Integer f15079b;

        /* renamed from: c, reason: collision with root package name */
        private Integer f15080c;

        /* renamed from: d, reason: collision with root package name */
        private Boolean f15081d;

        /* renamed from: e, reason: collision with root package name */
        private Boolean f15082e;

        /* renamed from: f, reason: collision with root package name */
        private b f15083f;

        public C1384C a() {
            return new C1384C(this.f15078a, this.f15079b, this.f15080c, this.f15081d, this.f15082e, this.f15083f);
        }

        public a b(Integer num) {
            this.f15078a = num;
            return this;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: d4.C$b */
    public interface b {
        void a(int i6, String str, String str2);
    }

    C1384C(Integer num, Integer num2, Integer num3, Boolean bool, Boolean bool2, b bVar) {
        this.f15072a = num;
        this.f15073b = num2;
        this.f15074c = num3;
        this.f15075d = bool;
        this.f15076e = bool2;
        this.f15077f = bVar;
    }

    public Integer a() {
        return this.f15072a;
    }

    public b b() {
        return this.f15077f;
    }

    public Integer c() {
        return this.f15073b;
    }

    public Boolean d() {
        return this.f15075d;
    }

    public Boolean e() {
        return this.f15076e;
    }

    public Integer f() {
        return this.f15074c;
    }

    public String toString() {
        return "LogOptions{logLevel=" + this.f15072a + ", macAddressLogSetting=" + this.f15073b + ", uuidLogSetting=" + this.f15074c + ", shouldLogAttributeValues=" + this.f15075d + ", shouldLogScannedPeripherals=" + this.f15076e + ", logger=" + this.f15077f + '}';
    }
}
