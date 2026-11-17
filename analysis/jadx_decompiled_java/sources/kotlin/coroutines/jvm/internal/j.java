package kotlin.coroutines.jvm.internal;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class j extends a {
    public j(X4.e eVar) {
        super(eVar);
        if (eVar != null && eVar.getContext() != X4.j.f5475m) {
            throw new IllegalArgumentException("Coroutines with restricted suspension must have EmptyCoroutineContext");
        }
    }

    @Override // X4.e
    public X4.i getContext() {
        return X4.j.f5475m;
    }
}
