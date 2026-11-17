package com.google.android.gms.measurement.internal;

import java.util.Objects;
import u2.InterfaceC1967d;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.google.android.gms.measurement.internal.i5, reason: case insensitive filesystem */
/* loaded from: classes.dex */
final class RunnableC1197i5 implements Runnable {

    /* renamed from: m, reason: collision with root package name */
    final /* synthetic */ InterfaceC1967d f13005m;

    /* renamed from: n, reason: collision with root package name */
    final /* synthetic */ ServiceConnectionC1255q5 f13006n;

    RunnableC1197i5(ServiceConnectionC1255q5 serviceConnectionC1255q5, InterfaceC1967d interfaceC1967d) {
        this.f13005m = interfaceC1967d;
        Objects.requireNonNull(serviceConnectionC1255q5);
        this.f13006n = serviceConnectionC1255q5;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ServiceConnectionC1255q5 serviceConnectionC1255q5 = this.f13006n;
        synchronized (serviceConnectionC1255q5) {
            try {
                serviceConnectionC1255q5.e(false);
                C1296w5 c1296w5 = serviceConnectionC1255q5.f13158c;
                if (!c1296w5.W()) {
                    c1296w5.f12243a.a().w().a("Connected to service");
                    c1296w5.z(this.f13005m);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
