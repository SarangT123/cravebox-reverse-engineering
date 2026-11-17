package com.google.android.gms.measurement.internal;

import java.util.Objects;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.google.android.gms.measurement.internal.g4, reason: case insensitive filesystem */
/* loaded from: classes.dex */
final class RunnableC1180g4 implements Runnable {

    /* renamed from: m, reason: collision with root package name */
    final /* synthetic */ Boolean f12957m;

    /* renamed from: n, reason: collision with root package name */
    final /* synthetic */ C1302x4 f12958n;

    RunnableC1180g4(C1302x4 c1302x4, Boolean bool) {
        this.f12957m = bool;
        Objects.requireNonNull(c1302x4);
        this.f12958n = c1302x4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f12958n.W(this.f12957m, true);
    }
}
