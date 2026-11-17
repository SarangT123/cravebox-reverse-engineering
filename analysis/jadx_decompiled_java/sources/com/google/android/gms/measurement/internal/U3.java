package com.google.android.gms.measurement.internal;

import java.util.Objects;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class U3 extends AbstractC1297x {

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ C1302x4 f12619e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    U3(C1302x4 c1302x4, C3 c32) {
        super(c32);
        Objects.requireNonNull(c1302x4);
        this.f12619e = c1302x4;
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC1297x
    public final void a() {
        C1302x4 c1302x4 = this.f12619e;
        if (c1302x4.f12243a.n()) {
            c1302x4.c0().b(2000L);
        }
    }
}
