package com.google.android.gms.internal.measurement;

import android.app.Activity;
import c2.AbstractC0733p;
import java.util.Objects;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.google.android.gms.internal.measurement.q1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
final class C1050q1 extends AbstractRunnableC0984i1 {

    /* renamed from: q, reason: collision with root package name */
    final /* synthetic */ Activity f12141q;

    /* renamed from: r, reason: collision with root package name */
    final /* synthetic */ C1065s1 f12142r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    C1050q1(C1065s1 c1065s1, Activity activity) {
        super(c1065s1.f12165m, true);
        this.f12141q = activity;
        Objects.requireNonNull(c1065s1);
        this.f12142r = c1065s1;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractRunnableC0984i1
    final void a() {
        ((InterfaceC1088v0) AbstractC0733p.l(this.f12142r.f12165m.k())).onActivityDestroyedByScionActivityInfo(J0.d(this.f12141q), this.f11951n);
    }
}
