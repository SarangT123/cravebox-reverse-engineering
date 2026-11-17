package com.google.android.gms.measurement.internal;

import java.util.Objects;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class U5 extends AbstractC1297x {

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ V5 f12622e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    U5(V5 v52, C3 c32) {
        super(c32);
        Objects.requireNonNull(v52);
        this.f12622e = v52;
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC1297x
    public final void a() {
        V5 v52 = this.f12622e;
        v52.n();
        v52.f12243a.a().w().a("Starting upload from DelayedRunnable");
        v52.f12642b.r();
    }
}
