package d0;

import java.util.Arrays;
import java.util.Objects;
import java.util.UUID;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class j0 {

    /* renamed from: a, reason: collision with root package name */
    private String f14888a;

    /* renamed from: b, reason: collision with root package name */
    private String f14889b;

    /* renamed from: c, reason: collision with root package name */
    private int f14890c;

    /* renamed from: d, reason: collision with root package name */
    private int f14891d;

    /* renamed from: e, reason: collision with root package name */
    private boolean f14892e;

    /* renamed from: f, reason: collision with root package name */
    private UUID[] f14893f;

    /* renamed from: g, reason: collision with root package name */
    private C1349a f14894g;

    public j0(String str, String str2, int i6, int i7, boolean z6, UUID[] uuidArr, C1349a c1349a) {
        this.f14888a = str;
        this.f14889b = str2;
        this.f14890c = i6;
        this.f14891d = i7;
        this.f14892e = z6;
        this.f14893f = uuidArr;
        this.f14894g = c1349a;
    }

    public C1349a a() {
        return this.f14894g;
    }

    public String b() {
        return this.f14888a;
    }

    public String c() {
        return this.f14889b;
    }

    public int d() {
        return this.f14891d;
    }

    public int e() {
        return this.f14890c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        j0 j0Var = (j0) obj;
        if (this.f14890c == j0Var.f14890c && this.f14891d == j0Var.f14891d && this.f14892e == j0Var.f14892e && this.f14888a.equals(j0Var.f14888a) && Objects.equals(this.f14889b, j0Var.f14889b) && Arrays.equals(this.f14893f, j0Var.f14893f)) {
            return Objects.equals(this.f14894g, j0Var.f14894g);
        }
        return false;
    }

    public boolean f() {
        return this.f14892e;
    }

    public int hashCode() {
        int iHashCode = this.f14888a.hashCode() * 31;
        String str = this.f14889b;
        int iHashCode2 = (((((((((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + this.f14890c) * 31) + this.f14891d) * 31) + (this.f14892e ? 1 : 0)) * 31) + Arrays.hashCode(this.f14893f)) * 31;
        C1349a c1349a = this.f14894g;
        return iHashCode2 + (c1349a != null ? c1349a.hashCode() : 0);
    }

    public String toString() {
        return "ScanResult{deviceId='" + this.f14888a + "', deviceName='" + this.f14889b + "', rssi=" + this.f14890c + ", mtu=" + this.f14891d + ", isConnectable=" + this.f14892e + ", overflowServiceUUIDs=" + Arrays.toString(this.f14893f) + ", advertisementData=" + this.f14894g + '}';
    }
}
