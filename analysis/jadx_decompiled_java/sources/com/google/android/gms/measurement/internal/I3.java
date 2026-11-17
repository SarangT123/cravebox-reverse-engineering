package com.google.android.gms.measurement.internal;

import java.util.Objects;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class I3 extends AbstractC1297x {

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ C1302x4 f12431e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    I3(C1302x4 c1302x4, C3 c32) {
        super(c32);
        Objects.requireNonNull(c1302x4);
        this.f12431e = c1302x4;
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC1297x
    public final void a() {
        final C1302x4 c1302x4B = this.f12431e.f12243a.B();
        Objects.requireNonNull(c1302x4B);
        new Thread(new Runnable() { // from class: com.google.android.gms.measurement.internal.H3
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                c1302x4B.u0();
            }
        }).start();
    }
}
