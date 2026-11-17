package E4;

import u4.i;
import u4.j;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class b extends i {

    /* renamed from: m, reason: collision with root package name */
    final Throwable f869m;

    public b(Throwable th) {
        this.f869m = th;
    }

    @Override // u4.i
    protected void f(j jVar) {
        jVar.c(v4.d.a());
        jVar.onError(this.f869m);
    }
}
