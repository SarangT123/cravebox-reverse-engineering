package e0;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: e0.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1425a extends Throwable {

    /* renamed from: m, reason: collision with root package name */
    public b f15203m;

    /* renamed from: n, reason: collision with root package name */
    public Integer f15204n;

    /* renamed from: o, reason: collision with root package name */
    public String f15205o;

    /* renamed from: p, reason: collision with root package name */
    public String f15206p;

    /* renamed from: q, reason: collision with root package name */
    public String f15207q;

    /* renamed from: r, reason: collision with root package name */
    public String f15208r;

    /* renamed from: s, reason: collision with root package name */
    public String f15209s;

    /* renamed from: t, reason: collision with root package name */
    public String f15210t;

    public C1425a(b bVar, String str, Integer num) {
        this.f15203m = bVar;
        this.f15205o = str;
        this.f15204n = num;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return "Error code: " + this.f15203m + ", android code: " + this.f15204n + ", reason" + this.f15205o + ", deviceId" + this.f15206p + ", serviceUuid" + this.f15207q + ", characteristicUuid" + this.f15208r + ", descriptorUuid" + this.f15209s + ", internalMessage" + this.f15210t;
    }
}
