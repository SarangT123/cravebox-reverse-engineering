package e4;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: e4.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1452a {

    /* renamed from: b, reason: collision with root package name */
    public static final C1452a f15335b = new C1452a("CONNECTION_STATE");

    /* renamed from: c, reason: collision with root package name */
    public static final C1452a f15336c = new C1452a("SERVICE_DISCOVERY");

    /* renamed from: d, reason: collision with root package name */
    public static final C1452a f15337d = new C1452a("CHARACTERISTIC_READ");

    /* renamed from: e, reason: collision with root package name */
    public static final C1452a f15338e = new C1452a("CHARACTERISTIC_WRITE");

    /* renamed from: f, reason: collision with root package name */
    public static final C1452a f15339f = new C1452a("CHARACTERISTIC_LONG_WRITE");

    /* renamed from: g, reason: collision with root package name */
    public static final C1452a f15340g = new C1452a("CHARACTERISTIC_CHANGED");

    /* renamed from: h, reason: collision with root package name */
    public static final C1452a f15341h = new C1452a("DESCRIPTOR_READ");

    /* renamed from: i, reason: collision with root package name */
    public static final C1452a f15342i = new C1452a("DESCRIPTOR_WRITE");

    /* renamed from: j, reason: collision with root package name */
    public static final C1452a f15343j = new C1452a("RELIABLE_WRITE_COMPLETED");

    /* renamed from: k, reason: collision with root package name */
    public static final C1452a f15344k = new C1452a("READ_RSSI");

    /* renamed from: l, reason: collision with root package name */
    public static final C1452a f15345l = new C1452a("ON_MTU_CHANGED");

    /* renamed from: m, reason: collision with root package name */
    public static final C1452a f15346m = new C1452a("CONNECTION_PRIORITY_CHANGE");

    /* renamed from: a, reason: collision with root package name */
    private final String f15347a;

    private C1452a(String str) {
        this.f15347a = str;
    }

    public String toString() {
        return "BleGattOperation{description='" + this.f15347a + "'}";
    }
}
