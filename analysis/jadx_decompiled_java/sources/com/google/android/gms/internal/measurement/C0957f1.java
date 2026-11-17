package com.google.android.gms.internal.measurement;

import c2.AbstractC0733p;
import java.util.Objects;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.google.android.gms.internal.measurement.f1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
final class C0957f1 extends AbstractRunnableC0984i1 {

    /* renamed from: q, reason: collision with root package name */
    final /* synthetic */ boolean f11906q;

    /* renamed from: r, reason: collision with root package name */
    final /* synthetic */ C1073t1 f11907r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    C0957f1(C1073t1 c1073t1, boolean z6) {
        super(c1073t1, true);
        this.f11906q = z6;
        Objects.requireNonNull(c1073t1);
        this.f11907r = c1073t1;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractRunnableC0984i1
    final void a() {
        ((InterfaceC1088v0) AbstractC0733p.l(this.f11907r.k())).setDataCollectionEnabled(this.f11906q);
    }
}
