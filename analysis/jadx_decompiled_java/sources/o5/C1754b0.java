package o5;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: o5.b0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
final class C1754b0 implements InterfaceC1771k {

    /* renamed from: a, reason: collision with root package name */
    private final InterfaceC1752a0 f16781a;

    public C1754b0(InterfaceC1752a0 interfaceC1752a0) {
        this.f16781a = interfaceC1752a0;
    }

    @Override // o5.InterfaceC1771k
    public void a(Throwable th) {
        this.f16781a.dispose();
    }

    public String toString() {
        return "DisposeOnCancel[" + this.f16781a + ']';
    }
}
