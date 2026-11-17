package com.google.android.gms.measurement.internal;

import Z1.C0460b;
import java.util.Objects;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.google.android.gms.measurement.internal.p5, reason: case insensitive filesystem */
/* loaded from: classes.dex */
final class RunnableC1248p5 implements Runnable {

    /* renamed from: m, reason: collision with root package name */
    final /* synthetic */ C0460b f13128m;

    /* renamed from: n, reason: collision with root package name */
    final /* synthetic */ ServiceConnectionC1255q5 f13129n;

    RunnableC1248p5(ServiceConnectionC1255q5 serviceConnectionC1255q5, C0460b c0460b) {
        this.f13128m = c0460b;
        Objects.requireNonNull(serviceConnectionC1255q5);
        this.f13129n = serviceConnectionC1255q5;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C1296w5 c1296w5 = this.f13129n.f13158c;
        c1296w5.O(null);
        if (this.f13128m.e() != 7777) {
            c1296w5.L();
            return;
        }
        if (c1296w5.P() == null) {
            c1296w5.Q(Executors.newScheduledThreadPool(1));
        }
        c1296w5.P().schedule(new Runnable() { // from class: com.google.android.gms.measurement.internal.n5
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                final C1296w5 c1296w52 = this.f13098m.f13129n.f13158c;
                c1296w52.f12243a.b().t(new Runnable() { // from class: com.google.android.gms.measurement.internal.o5
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        c1296w52.w();
                    }
                });
            }
        }, ((Long) AbstractC1154d2.f12826a0.b(null)).longValue(), TimeUnit.MILLISECONDS);
    }
}
