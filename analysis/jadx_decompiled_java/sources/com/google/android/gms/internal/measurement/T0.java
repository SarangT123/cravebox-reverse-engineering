package com.google.android.gms.internal.measurement;

import java.util.Objects;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class T0 extends A0 {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ Runnable f11748a;

    T0(U0 u02, Runnable runnable) {
        this.f11748a = runnable;
        Objects.requireNonNull(u02);
    }

    @Override // com.google.android.gms.internal.measurement.B0
    public final void e() {
        this.f11748a.run();
    }
}
