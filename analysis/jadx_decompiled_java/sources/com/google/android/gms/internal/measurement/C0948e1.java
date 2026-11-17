package com.google.android.gms.internal.measurement;

import c2.AbstractC0733p;
import java.util.Objects;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.google.android.gms.internal.measurement.e1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
final class C0948e1 extends AbstractRunnableC0984i1 {

    /* renamed from: q, reason: collision with root package name */
    final /* synthetic */ String f11897q;

    /* renamed from: r, reason: collision with root package name */
    final /* synthetic */ BinderC1064s0 f11898r;

    /* renamed from: s, reason: collision with root package name */
    final /* synthetic */ C1073t1 f11899s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    C0948e1(C1073t1 c1073t1, String str, BinderC1064s0 binderC1064s0) {
        super(c1073t1, true);
        this.f11897q = str;
        this.f11898r = binderC1064s0;
        Objects.requireNonNull(c1073t1);
        this.f11899s = c1073t1;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractRunnableC0984i1
    final void a() {
        ((InterfaceC1088v0) AbstractC0733p.l(this.f11899s.k())).getMaxUserProperties(this.f11897q, this.f11898r);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractRunnableC0984i1
    protected final void b() {
        this.f11898r.R(null);
    }
}
