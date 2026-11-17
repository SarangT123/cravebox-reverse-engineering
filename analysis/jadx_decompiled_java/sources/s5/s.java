package s5;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class s implements X4.e, kotlin.coroutines.jvm.internal.e {

    /* renamed from: m, reason: collision with root package name */
    private final X4.e f17312m;

    /* renamed from: n, reason: collision with root package name */
    private final X4.i f17313n;

    public s(X4.e eVar, X4.i iVar) {
        this.f17312m = eVar;
        this.f17313n = iVar;
    }

    @Override // kotlin.coroutines.jvm.internal.e
    public kotlin.coroutines.jvm.internal.e getCallerFrame() {
        X4.e eVar = this.f17312m;
        if (eVar instanceof kotlin.coroutines.jvm.internal.e) {
            return (kotlin.coroutines.jvm.internal.e) eVar;
        }
        return null;
    }

    @Override // X4.e
    public X4.i getContext() {
        return this.f17313n;
    }

    @Override // X4.e
    public void resumeWith(Object obj) {
        this.f17312m.resumeWith(obj);
    }
}
