package X4;

import X4.i;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.m;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class a implements i.b {

    /* renamed from: m, reason: collision with root package name */
    private final i.c f5468m;

    public a(i.c key) {
        m.f(key, "key");
        this.f5468m = key;
    }

    @Override // X4.i
    public i Z(i iVar) {
        return i.b.a.d(this, iVar);
    }

    @Override // X4.i.b, X4.i
    public i.b f(i.c cVar) {
        return i.b.a.b(this, cVar);
    }

    @Override // X4.i
    public i g0(i.c cVar) {
        return i.b.a.c(this, cVar);
    }

    @Override // X4.i.b
    public i.c getKey() {
        return this.f5468m;
    }

    @Override // X4.i
    public Object j0(Object obj, Function2 function2) {
        return i.b.a.a(this, obj, function2);
    }
}
