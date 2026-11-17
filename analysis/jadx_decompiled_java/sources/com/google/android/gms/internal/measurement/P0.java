package com.google.android.gms.internal.measurement;

import c2.AbstractC0733p;
import java.util.Objects;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class P0 extends AbstractRunnableC0984i1 {

    /* renamed from: q, reason: collision with root package name */
    final /* synthetic */ J0 f11658q;

    /* renamed from: r, reason: collision with root package name */
    final /* synthetic */ String f11659r;

    /* renamed from: s, reason: collision with root package name */
    final /* synthetic */ String f11660s;

    /* renamed from: t, reason: collision with root package name */
    final /* synthetic */ C1073t1 f11661t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    P0(C1073t1 c1073t1, J0 j02, String str, String str2) {
        super(c1073t1, true);
        this.f11658q = j02;
        this.f11659r = str;
        this.f11660s = str2;
        Objects.requireNonNull(c1073t1);
        this.f11661t = c1073t1;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractRunnableC0984i1
    final void a() {
        ((InterfaceC1088v0) AbstractC0733p.l(this.f11661t.k())).setCurrentScreenByScionActivityInfo(this.f11658q, this.f11659r, this.f11660s, this.f11950m);
    }
}
