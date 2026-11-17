package com.google.android.gms.measurement.internal;

import java.util.Objects;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class J5 extends AbstractC1297x {

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ L5 f12452e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    J5(L5 l52, C3 c32) {
        super(c32);
        Objects.requireNonNull(l52);
        this.f12452e = l52;
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC1297x
    public final void a() {
        L5 l52 = this.f12452e;
        N5 n52 = l52.f12480d;
        n52.h();
        X2 x22 = n52.f12243a;
        l52.d(false, false, x22.f().c());
        n52.f12243a.M().k(x22.f().c());
    }
}
