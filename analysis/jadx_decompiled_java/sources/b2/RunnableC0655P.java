package b2;

import w2.C2030l;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: b2.P, reason: case insensitive filesystem */
/* loaded from: classes.dex */
final class RunnableC0655P implements Runnable {

    /* renamed from: m, reason: collision with root package name */
    final /* synthetic */ C2030l f9421m;

    /* renamed from: n, reason: collision with root package name */
    final /* synthetic */ BinderC0657S f9422n;

    RunnableC0655P(BinderC0657S binderC0657S, C2030l c2030l) {
        this.f9422n = binderC0657S;
        this.f9421m = c2030l;
    }

    @Override // java.lang.Runnable
    public final void run() {
        BinderC0657S.g0(this.f9422n, this.f9421m);
    }
}
