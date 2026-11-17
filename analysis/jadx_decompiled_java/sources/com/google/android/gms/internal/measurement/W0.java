package com.google.android.gms.internal.measurement;

import c2.AbstractC0733p;
import java.util.Objects;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class W0 extends AbstractRunnableC0984i1 {

    /* renamed from: q, reason: collision with root package name */
    final /* synthetic */ BinderC1064s0 f11772q;

    /* renamed from: r, reason: collision with root package name */
    final /* synthetic */ C1073t1 f11773r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    W0(C1073t1 c1073t1, BinderC1064s0 binderC1064s0) {
        super(c1073t1, true);
        this.f11772q = binderC1064s0;
        Objects.requireNonNull(c1073t1);
        this.f11773r = c1073t1;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractRunnableC0984i1
    final void a() {
        ((InterfaceC1088v0) AbstractC0733p.l(this.f11773r.k())).getCachedAppInstanceId(this.f11772q);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractRunnableC0984i1
    protected final void b() {
        this.f11772q.R(null);
    }
}
