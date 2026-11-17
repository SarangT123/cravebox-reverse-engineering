package com.google.android.gms.internal.measurement;

import c2.AbstractC0733p;
import j2.BinderC1597b;
import java.util.Objects;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.google.android.gms.internal.measurement.c1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
final class C0930c1 extends AbstractRunnableC0984i1 {

    /* renamed from: q, reason: collision with root package name */
    final /* synthetic */ String f11865q;

    /* renamed from: r, reason: collision with root package name */
    final /* synthetic */ Object f11866r;

    /* renamed from: s, reason: collision with root package name */
    final /* synthetic */ C1073t1 f11867s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    C0930c1(C1073t1 c1073t1, boolean z6, int i6, String str, Object obj, Object obj2, Object obj3) {
        super(c1073t1, false);
        this.f11865q = str;
        this.f11866r = obj;
        Objects.requireNonNull(c1073t1);
        this.f11867s = c1073t1;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractRunnableC0984i1
    final void a() {
        ((InterfaceC1088v0) AbstractC0733p.l(this.f11867s.k())).logHealthData(5, this.f11865q, BinderC1597b.e0(this.f11866r), BinderC1597b.e0(null), BinderC1597b.e0(null));
    }
}
