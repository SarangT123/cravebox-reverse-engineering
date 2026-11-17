package m4;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class z implements w {

    /* renamed from: a, reason: collision with root package name */
    private final l f16498a;

    /* renamed from: b, reason: collision with root package name */
    private final p f16499b;

    /* renamed from: c, reason: collision with root package name */
    private final boolean f16500c;

    /* renamed from: d, reason: collision with root package name */
    private final int f16501d;

    /* renamed from: e, reason: collision with root package name */
    private final int f16502e;

    z(l lVar, p pVar, int i6, int i7, boolean z6) {
        this.f16498a = lVar;
        this.f16499b = pVar;
        this.f16501d = i6;
        this.f16502e = i7;
        this.f16500c = z6;
    }

    private boolean c() {
        if (this.f16500c) {
            return false;
        }
        return this.f16502e >= 29 || this.f16501d >= 23;
    }

    @Override // m4.w
    public boolean a() {
        return !c() || this.f16498a.a();
    }

    @Override // m4.w
    public boolean b() {
        return this.f16499b.a();
    }
}
