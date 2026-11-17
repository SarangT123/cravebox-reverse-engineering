package com.google.android.gms.measurement.internal;

import java.util.Objects;
import u2.InterfaceC1967d;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.google.android.gms.measurement.internal.l5, reason: case insensitive filesystem */
/* loaded from: classes.dex */
final class RunnableC1220l5 implements Runnable {

    /* renamed from: m, reason: collision with root package name */
    final /* synthetic */ InterfaceC1967d f13048m;

    /* renamed from: n, reason: collision with root package name */
    final /* synthetic */ ServiceConnectionC1255q5 f13049n;

    RunnableC1220l5(ServiceConnectionC1255q5 serviceConnectionC1255q5, InterfaceC1967d interfaceC1967d) {
        this.f13048m = interfaceC1967d;
        Objects.requireNonNull(serviceConnectionC1255q5);
        this.f13049n = serviceConnectionC1255q5;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ServiceConnectionC1255q5 serviceConnectionC1255q5 = this.f13049n;
        synchronized (serviceConnectionC1255q5) {
            try {
                serviceConnectionC1255q5.e(false);
                C1296w5 c1296w5 = serviceConnectionC1255q5.f13158c;
                if (!c1296w5.W()) {
                    c1296w5.f12243a.a().v().a("Connected to remote service");
                    c1296w5.z(this.f13048m);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        C1296w5 c1296w52 = this.f13049n.f13158c;
        if (c1296w52.P() != null) {
            c1296w52.P().shutdownNow();
            c1296w52.Q(null);
        }
    }
}
