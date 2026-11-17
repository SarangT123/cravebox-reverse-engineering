package com.google.android.gms.measurement.internal;

import java.util.Objects;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class W4 extends AbstractC1297x {

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ C1296w5 f12641e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    W4(C1296w5 c1296w5, C3 c32) {
        super(c32);
        Objects.requireNonNull(c1296w5);
        this.f12641e = c1296w5;
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC1297x
    public final void a() {
        C1296w5 c1296w5 = this.f12641e;
        c1296w5.h();
        if (c1296w5.W()) {
            c1296w5.f12243a.a().w().a("Inactivity, disconnecting from the service");
            c1296w5.A();
        }
    }
}
