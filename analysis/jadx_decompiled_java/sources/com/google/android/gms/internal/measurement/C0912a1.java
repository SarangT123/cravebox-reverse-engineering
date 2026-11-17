package com.google.android.gms.internal.measurement;

import c2.AbstractC0733p;
import java.util.Objects;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.google.android.gms.internal.measurement.a1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
final class C0912a1 extends AbstractRunnableC0984i1 {

    /* renamed from: q, reason: collision with root package name */
    final /* synthetic */ BinderC1064s0 f11833q;

    /* renamed from: r, reason: collision with root package name */
    final /* synthetic */ C1073t1 f11834r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    C0912a1(C1073t1 c1073t1, BinderC1064s0 binderC1064s0) {
        super(c1073t1, true);
        this.f11833q = binderC1064s0;
        Objects.requireNonNull(c1073t1);
        this.f11834r = c1073t1;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractRunnableC0984i1
    final void a() {
        ((InterfaceC1088v0) AbstractC0733p.l(this.f11834r.k())).getCurrentScreenClass(this.f11833q);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractRunnableC0984i1
    protected final void b() {
        this.f11833q.R(null);
    }
}
