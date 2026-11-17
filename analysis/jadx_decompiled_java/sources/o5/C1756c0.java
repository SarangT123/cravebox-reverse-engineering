package o5;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: o5.c0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
final class C1756c0 implements InterfaceC1782p0 {

    /* renamed from: m, reason: collision with root package name */
    private final boolean f16782m;

    public C1756c0(boolean z6) {
        this.f16782m = z6;
    }

    @Override // o5.InterfaceC1782p0
    public boolean h() {
        return this.f16782m;
    }

    @Override // o5.InterfaceC1782p0
    public D0 i() {
        return null;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Empty{");
        sb.append(h() ? "Active" : "New");
        sb.append('}');
        return sb.toString();
    }
}
