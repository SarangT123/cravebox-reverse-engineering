package com.google.android.gms.measurement.internal;

import java.util.Objects;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class J3 implements Executor {

    /* renamed from: m, reason: collision with root package name */
    final /* synthetic */ C1302x4 f12448m;

    J3(C1302x4 c1302x4) {
        Objects.requireNonNull(c1302x4);
        this.f12448m = c1302x4;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.f12448m.f12243a.b().t(runnable);
    }
}
