package n4;

import d4.InterfaceC1397P;
import i4.AbstractC1587b;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class f {

    /* renamed from: a, reason: collision with root package name */
    private final InterfaceC1397P f16689a;

    /* renamed from: b, reason: collision with root package name */
    private final int f16690b;

    /* renamed from: c, reason: collision with root package name */
    private final long f16691c;

    /* renamed from: d, reason: collision with root package name */
    private final c f16692d;

    /* renamed from: e, reason: collision with root package name */
    private final e f16693e;

    /* renamed from: f, reason: collision with root package name */
    private final EnumC1730b f16694f;

    public f(InterfaceC1397P interfaceC1397P, int i6, long j6, c cVar, e eVar, EnumC1730b enumC1730b) {
        this.f16689a = interfaceC1397P;
        this.f16690b = i6;
        this.f16691c = j6;
        this.f16692d = cVar;
        this.f16693e = eVar;
        this.f16694f = enumC1730b;
    }

    public InterfaceC1397P a() {
        return this.f16689a;
    }

    public int b() {
        return this.f16690b;
    }

    public e c() {
        return this.f16693e;
    }

    public EnumC1730b d() {
        return this.f16694f;
    }

    public String toString() {
        return "ScanResult{bleDevice=" + this.f16689a + ", rssi=" + this.f16690b + ", timestampNanos=" + this.f16691c + ", callbackType=" + this.f16692d + ", scanRecord=" + AbstractC1587b.a(this.f16693e.b()) + ", isConnectable=" + this.f16694f + '}';
    }
}
