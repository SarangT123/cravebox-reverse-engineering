package com.google.android.gms.internal.measurement;

import c2.AbstractC0733p;
import java.util.Objects;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class O0 extends AbstractRunnableC0984i1 {

    /* renamed from: q, reason: collision with root package name */
    final /* synthetic */ String f11648q;

    /* renamed from: r, reason: collision with root package name */
    final /* synthetic */ String f11649r;

    /* renamed from: s, reason: collision with root package name */
    final /* synthetic */ BinderC1064s0 f11650s;

    /* renamed from: t, reason: collision with root package name */
    final /* synthetic */ C1073t1 f11651t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    O0(C1073t1 c1073t1, String str, String str2, BinderC1064s0 binderC1064s0) {
        super(c1073t1, true);
        this.f11648q = str;
        this.f11649r = str2;
        this.f11650s = binderC1064s0;
        Objects.requireNonNull(c1073t1);
        this.f11651t = c1073t1;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractRunnableC0984i1
    final void a() {
        ((InterfaceC1088v0) AbstractC0733p.l(this.f11651t.k())).getConditionalUserProperties(this.f11648q, this.f11649r, this.f11650s);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractRunnableC0984i1
    protected final void b() {
        this.f11650s.R(null);
    }
}
