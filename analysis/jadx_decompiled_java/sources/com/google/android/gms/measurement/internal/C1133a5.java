package com.google.android.gms.measurement.internal;

import java.util.Objects;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.google.android.gms.measurement.internal.a5, reason: case insensitive filesystem */
/* loaded from: classes.dex */
final class C1133a5 extends AbstractC1297x {

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ C1296w5 f12727e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    C1133a5(C1296w5 c1296w5, C3 c32) {
        super(c32);
        Objects.requireNonNull(c1296w5);
        this.f12727e = c1296w5;
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC1297x
    public final void a() {
        this.f12727e.f12243a.a().r().a("Tasks have been queued for a long time");
    }
}
