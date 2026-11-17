package com.google.android.gms.internal.measurement;

import c2.AbstractC0733p;
import java.util.Objects;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class R0 extends AbstractRunnableC0984i1 {

    /* renamed from: q, reason: collision with root package name */
    final /* synthetic */ String f11729q;

    /* renamed from: r, reason: collision with root package name */
    final /* synthetic */ C1073t1 f11730r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    R0(C1073t1 c1073t1, String str) {
        super(c1073t1, true);
        this.f11729q = str;
        Objects.requireNonNull(c1073t1);
        this.f11730r = c1073t1;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractRunnableC0984i1
    final void a() {
        ((InterfaceC1088v0) AbstractC0733p.l(this.f11730r.k())).beginAdUnitExposure(this.f11729q, this.f11951n);
    }
}
