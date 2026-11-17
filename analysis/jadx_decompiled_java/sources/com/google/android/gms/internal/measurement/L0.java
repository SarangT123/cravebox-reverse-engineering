package com.google.android.gms.internal.measurement;

import c2.AbstractC0733p;
import j2.BinderC1597b;
import java.util.Objects;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class L0 extends AbstractRunnableC0984i1 {

    /* renamed from: q, reason: collision with root package name */
    final /* synthetic */ String f11541q;

    /* renamed from: r, reason: collision with root package name */
    final /* synthetic */ String f11542r;

    /* renamed from: s, reason: collision with root package name */
    final /* synthetic */ Object f11543s;

    /* renamed from: t, reason: collision with root package name */
    final /* synthetic */ boolean f11544t;

    /* renamed from: u, reason: collision with root package name */
    final /* synthetic */ C1073t1 f11545u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    L0(C1073t1 c1073t1, String str, String str2, Object obj, boolean z6) {
        super(c1073t1, true);
        this.f11541q = str;
        this.f11542r = str2;
        this.f11543s = obj;
        this.f11544t = z6;
        Objects.requireNonNull(c1073t1);
        this.f11545u = c1073t1;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractRunnableC0984i1
    final void a() {
        ((InterfaceC1088v0) AbstractC0733p.l(this.f11545u.k())).setUserProperty(this.f11541q, this.f11542r, BinderC1597b.e0(this.f11543s), this.f11544t, this.f11950m);
    }
}
