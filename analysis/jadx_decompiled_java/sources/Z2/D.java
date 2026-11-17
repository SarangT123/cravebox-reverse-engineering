package Z2;

import Z2.G;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class D extends G.b {

    /* renamed from: a, reason: collision with root package name */
    private final int f6068a;

    /* renamed from: b, reason: collision with root package name */
    private final String f6069b;

    /* renamed from: c, reason: collision with root package name */
    private final int f6070c;

    /* renamed from: d, reason: collision with root package name */
    private final long f6071d;

    /* renamed from: e, reason: collision with root package name */
    private final long f6072e;

    /* renamed from: f, reason: collision with root package name */
    private final boolean f6073f;

    /* renamed from: g, reason: collision with root package name */
    private final int f6074g;

    /* renamed from: h, reason: collision with root package name */
    private final String f6075h;

    /* renamed from: i, reason: collision with root package name */
    private final String f6076i;

    D(int i6, String str, int i7, long j6, long j7, boolean z6, int i8, String str2, String str3) {
        this.f6068a = i6;
        if (str == null) {
            throw new NullPointerException("Null model");
        }
        this.f6069b = str;
        this.f6070c = i7;
        this.f6071d = j6;
        this.f6072e = j7;
        this.f6073f = z6;
        this.f6074g = i8;
        if (str2 == null) {
            throw new NullPointerException("Null manufacturer");
        }
        this.f6075h = str2;
        if (str3 == null) {
            throw new NullPointerException("Null modelClass");
        }
        this.f6076i = str3;
    }

    @Override // Z2.G.b
    public int a() {
        return this.f6068a;
    }

    @Override // Z2.G.b
    public int b() {
        return this.f6070c;
    }

    @Override // Z2.G.b
    public long d() {
        return this.f6072e;
    }

    @Override // Z2.G.b
    public boolean e() {
        return this.f6073f;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof G.b) {
            G.b bVar = (G.b) obj;
            if (this.f6068a == bVar.a() && this.f6069b.equals(bVar.g()) && this.f6070c == bVar.b() && this.f6071d == bVar.j() && this.f6072e == bVar.d() && this.f6073f == bVar.e() && this.f6074g == bVar.i() && this.f6075h.equals(bVar.f()) && this.f6076i.equals(bVar.h())) {
                return true;
            }
        }
        return false;
    }

    @Override // Z2.G.b
    public String f() {
        return this.f6075h;
    }

    @Override // Z2.G.b
    public String g() {
        return this.f6069b;
    }

    @Override // Z2.G.b
    public String h() {
        return this.f6076i;
    }

    public int hashCode() {
        int iHashCode = (((((this.f6068a ^ 1000003) * 1000003) ^ this.f6069b.hashCode()) * 1000003) ^ this.f6070c) * 1000003;
        long j6 = this.f6071d;
        int i6 = (iHashCode ^ ((int) (j6 ^ (j6 >>> 32)))) * 1000003;
        long j7 = this.f6072e;
        return ((((((((i6 ^ ((int) (j7 ^ (j7 >>> 32)))) * 1000003) ^ (this.f6073f ? 1231 : 1237)) * 1000003) ^ this.f6074g) * 1000003) ^ this.f6075h.hashCode()) * 1000003) ^ this.f6076i.hashCode();
    }

    @Override // Z2.G.b
    public int i() {
        return this.f6074g;
    }

    @Override // Z2.G.b
    public long j() {
        return this.f6071d;
    }

    public String toString() {
        return "DeviceData{arch=" + this.f6068a + ", model=" + this.f6069b + ", availableProcessors=" + this.f6070c + ", totalRam=" + this.f6071d + ", diskSpace=" + this.f6072e + ", isEmulator=" + this.f6073f + ", state=" + this.f6074g + ", manufacturer=" + this.f6075h + ", modelClass=" + this.f6076i + "}";
    }
}
