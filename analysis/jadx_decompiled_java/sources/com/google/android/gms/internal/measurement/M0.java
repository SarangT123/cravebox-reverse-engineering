package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import c2.AbstractC0733p;
import java.util.Objects;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class M0 extends AbstractRunnableC0984i1 {

    /* renamed from: q, reason: collision with root package name */
    final /* synthetic */ Bundle f11552q;

    /* renamed from: r, reason: collision with root package name */
    final /* synthetic */ C1073t1 f11553r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    M0(C1073t1 c1073t1, Bundle bundle) {
        super(c1073t1, true);
        this.f11552q = bundle;
        Objects.requireNonNull(c1073t1);
        this.f11553r = c1073t1;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractRunnableC0984i1
    final void a() {
        ((InterfaceC1088v0) AbstractC0733p.l(this.f11553r.k())).setConditionalUserProperty(this.f11552q, this.f11950m);
    }
}
