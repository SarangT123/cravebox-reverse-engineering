package i4;

import d4.C1384C;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: i4.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1586a {

    /* renamed from: a, reason: collision with root package name */
    public final int f15782a;

    /* renamed from: b, reason: collision with root package name */
    public final int f15783b;

    /* renamed from: c, reason: collision with root package name */
    public final int f15784c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f15785d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f15786e;

    /* renamed from: f, reason: collision with root package name */
    public final C1384C.b f15787f;

    public C1586a(int i6, int i7, int i8, boolean z6, boolean z7, C1384C.b bVar) {
        this.f15782a = i6;
        this.f15783b = i7;
        this.f15784c = i8;
        this.f15785d = z6;
        this.f15786e = z7;
        this.f15787f = bVar;
    }

    public C1586a a(C1384C c1384c) {
        return new C1586a(c1384c.a() != null ? c1384c.a().intValue() : this.f15782a, c1384c.c() != null ? c1384c.c().intValue() : this.f15783b, c1384c.f() != null ? c1384c.f().intValue() : this.f15784c, c1384c.d() != null ? c1384c.d().booleanValue() : this.f15785d, c1384c.e() != null ? c1384c.e().booleanValue() : this.f15786e, c1384c.b() != null ? c1384c.b() : this.f15787f);
    }

    public String toString() {
        return "LoggerSetup{logLevel=" + this.f15782a + ", macAddressLogSetting=" + this.f15783b + ", uuidLogSetting=" + this.f15784c + ", shouldLogAttributeValues=" + this.f15785d + ", shouldLogScannedPeripherals=" + this.f15786e + ", logger=" + this.f15787f + '}';
    }
}
