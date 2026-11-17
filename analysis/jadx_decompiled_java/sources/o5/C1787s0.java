package o5;

import kotlin.jvm.functions.Function1;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: o5.s0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
final class C1787s0 extends x0 {

    /* renamed from: q, reason: collision with root package name */
    private final Function1 f16818q;

    public C1787s0(Function1 function1) {
        this.f16818q = function1;
    }

    @Override // o5.x0
    public boolean v() {
        return false;
    }

    @Override // o5.x0
    public void w(Throwable th) {
        this.f16818q.d(th);
    }
}
