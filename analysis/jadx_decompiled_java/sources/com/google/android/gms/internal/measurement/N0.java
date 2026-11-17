package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import c2.AbstractC0733p;
import java.util.Objects;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class N0 extends AbstractRunnableC0984i1 {

    /* renamed from: q, reason: collision with root package name */
    final /* synthetic */ String f11640q;

    /* renamed from: r, reason: collision with root package name */
    final /* synthetic */ String f11641r;

    /* renamed from: s, reason: collision with root package name */
    final /* synthetic */ Bundle f11642s;

    /* renamed from: t, reason: collision with root package name */
    final /* synthetic */ C1073t1 f11643t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    N0(C1073t1 c1073t1, String str, String str2, Bundle bundle) {
        super(c1073t1, true);
        this.f11640q = str;
        this.f11641r = str2;
        this.f11642s = bundle;
        Objects.requireNonNull(c1073t1);
        this.f11643t = c1073t1;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractRunnableC0984i1
    final void a() {
        ((InterfaceC1088v0) AbstractC0733p.l(this.f11643t.k())).clearConditionalUserProperty(this.f11640q, this.f11641r, this.f11642s);
    }
}
