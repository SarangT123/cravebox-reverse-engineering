package com.google.android.gms.internal.measurement;

import c2.AbstractC0733p;
import java.util.Objects;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.google.android.gms.internal.measurement.b1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
final class C0921b1 extends AbstractRunnableC0984i1 {

    /* renamed from: q, reason: collision with root package name */
    final /* synthetic */ String f11852q;

    /* renamed from: r, reason: collision with root package name */
    final /* synthetic */ String f11853r;

    /* renamed from: s, reason: collision with root package name */
    final /* synthetic */ boolean f11854s;

    /* renamed from: t, reason: collision with root package name */
    final /* synthetic */ BinderC1064s0 f11855t;

    /* renamed from: u, reason: collision with root package name */
    final /* synthetic */ C1073t1 f11856u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    C0921b1(C1073t1 c1073t1, String str, String str2, boolean z6, BinderC1064s0 binderC1064s0) {
        super(c1073t1, true);
        this.f11852q = str;
        this.f11853r = str2;
        this.f11854s = z6;
        this.f11855t = binderC1064s0;
        Objects.requireNonNull(c1073t1);
        this.f11856u = c1073t1;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractRunnableC0984i1
    final void a() {
        ((InterfaceC1088v0) AbstractC0733p.l(this.f11856u.k())).getUserProperties(this.f11852q, this.f11853r, this.f11854s, this.f11855t);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractRunnableC0984i1
    protected final void b() {
        this.f11855t.R(null);
    }
}
