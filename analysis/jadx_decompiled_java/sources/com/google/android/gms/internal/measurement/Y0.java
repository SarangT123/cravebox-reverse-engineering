package com.google.android.gms.internal.measurement;

import c2.AbstractC0733p;
import java.util.Objects;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class Y0 extends AbstractRunnableC0984i1 {

    /* renamed from: q, reason: collision with root package name */
    final /* synthetic */ BinderC1064s0 f11798q;

    /* renamed from: r, reason: collision with root package name */
    final /* synthetic */ C1073t1 f11799r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    Y0(C1073t1 c1073t1, BinderC1064s0 binderC1064s0) {
        super(c1073t1, true);
        this.f11798q = binderC1064s0;
        Objects.requireNonNull(c1073t1);
        this.f11799r = c1073t1;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractRunnableC0984i1
    final void a() {
        ((InterfaceC1088v0) AbstractC0733p.l(this.f11799r.k())).getCurrentScreenName(this.f11798q);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractRunnableC0984i1
    protected final void b() {
        this.f11798q.R(null);
    }
}
