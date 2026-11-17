package com.google.android.gms.internal.measurement;

import android.app.Activity;
import c2.AbstractC0733p;
import java.util.Objects;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.google.android.gms.internal.measurement.p1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
final class C1042p1 extends AbstractRunnableC0984i1 {

    /* renamed from: q, reason: collision with root package name */
    final /* synthetic */ Activity f12122q;

    /* renamed from: r, reason: collision with root package name */
    final /* synthetic */ BinderC1064s0 f12123r;

    /* renamed from: s, reason: collision with root package name */
    final /* synthetic */ C1065s1 f12124s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    C1042p1(C1065s1 c1065s1, Activity activity, BinderC1064s0 binderC1064s0) {
        super(c1065s1.f12165m, true);
        this.f12122q = activity;
        this.f12123r = binderC1064s0;
        Objects.requireNonNull(c1065s1);
        this.f12124s = c1065s1;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractRunnableC0984i1
    final void a() {
        ((InterfaceC1088v0) AbstractC0733p.l(this.f12124s.f12165m.k())).onActivitySaveInstanceStateByScionActivityInfo(J0.d(this.f12122q), this.f12123r, this.f11951n);
    }
}
