package com.google.android.gms.measurement.internal;

import android.content.ComponentName;
import java.util.Objects;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.google.android.gms.measurement.internal.j5, reason: case insensitive filesystem */
/* loaded from: classes.dex */
final class RunnableC1205j5 implements Runnable {

    /* renamed from: m, reason: collision with root package name */
    final /* synthetic */ ComponentName f13021m;

    /* renamed from: n, reason: collision with root package name */
    final /* synthetic */ ServiceConnectionC1255q5 f13022n;

    RunnableC1205j5(ServiceConnectionC1255q5 serviceConnectionC1255q5, ComponentName componentName) {
        this.f13021m = componentName;
        Objects.requireNonNull(serviceConnectionC1255q5);
        this.f13022n = serviceConnectionC1255q5;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f13022n.f13158c.K(this.f13021m);
    }
}
