package m4;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: m4.B, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1690B implements w {

    /* renamed from: a, reason: collision with root package name */
    private final l f16422a;

    /* renamed from: b, reason: collision with root package name */
    private final p f16423b;

    /* renamed from: c, reason: collision with root package name */
    private final boolean f16424c;

    /* renamed from: d, reason: collision with root package name */
    private final boolean f16425d;

    C1690B(l lVar, p pVar, boolean z6, boolean z7) {
        this.f16422a = lVar;
        this.f16423b = pVar;
        this.f16424c = z6;
        this.f16425d = z7;
    }

    private boolean c() {
        if (this.f16424c) {
            return false;
        }
        return !this.f16425d;
    }

    @Override // m4.w
    public boolean a() {
        return !c() || this.f16422a.a();
    }

    @Override // m4.w
    public boolean b() {
        return this.f16423b.a();
    }
}
