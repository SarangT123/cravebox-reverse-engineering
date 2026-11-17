package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import c2.AbstractC0733p;
import java.util.Objects;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.google.android.gms.internal.measurement.h1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
final class C0975h1 extends AbstractRunnableC0984i1 {

    /* renamed from: q, reason: collision with root package name */
    final /* synthetic */ Long f11926q;

    /* renamed from: r, reason: collision with root package name */
    final /* synthetic */ String f11927r;

    /* renamed from: s, reason: collision with root package name */
    final /* synthetic */ String f11928s;

    /* renamed from: t, reason: collision with root package name */
    final /* synthetic */ Bundle f11929t;

    /* renamed from: u, reason: collision with root package name */
    final /* synthetic */ boolean f11930u;

    /* renamed from: v, reason: collision with root package name */
    final /* synthetic */ boolean f11931v;

    /* renamed from: w, reason: collision with root package name */
    final /* synthetic */ C1073t1 f11932w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    C0975h1(C1073t1 c1073t1, Long l6, String str, String str2, Bundle bundle, boolean z6, boolean z7) {
        super(c1073t1, true);
        this.f11926q = l6;
        this.f11927r = str;
        this.f11928s = str2;
        this.f11929t = bundle;
        this.f11930u = z6;
        this.f11931v = z7;
        Objects.requireNonNull(c1073t1);
        this.f11932w = c1073t1;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractRunnableC0984i1
    final void a() {
        Long l6 = this.f11926q;
        ((InterfaceC1088v0) AbstractC0733p.l(this.f11932w.k())).logEvent(this.f11927r, this.f11928s, this.f11929t, this.f11930u, this.f11931v, l6 == null ? this.f11950m : l6.longValue());
    }
}
