package Y;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class a implements c {

    /* renamed from: a, reason: collision with root package name */
    private Z.a f5478a;

    public static void a(Z.a aVar, Z.a aVar2) {
        e.b(aVar2);
        a aVar3 = (a) aVar;
        if (aVar3.f5478a != null) {
            throw new IllegalStateException();
        }
        aVar3.f5478a = aVar2;
    }

    @Override // Z.a
    public Object get() {
        Z.a aVar = this.f5478a;
        if (aVar != null) {
            return aVar.get();
        }
        throw new IllegalStateException();
    }
}
