package com.google.android.gms.measurement.internal;

import android.os.RemoteException;
import c2.AbstractC0733p;
import java.util.Objects;
import u2.InterfaceC1967d;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.google.android.gms.measurement.internal.c5, reason: case insensitive filesystem */
/* loaded from: classes.dex */
final class RunnableC1149c5 implements Runnable {

    /* renamed from: m, reason: collision with root package name */
    final /* synthetic */ B6 f12763m;

    /* renamed from: n, reason: collision with root package name */
    final /* synthetic */ C1296w5 f12764n;

    RunnableC1149c5(C1296w5 c1296w5, B6 b6) {
        this.f12763m = b6;
        Objects.requireNonNull(c1296w5);
        this.f12764n = c1296w5;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C1296w5 c1296w5 = this.f12764n;
        InterfaceC1967d interfaceC1967dN = c1296w5.N();
        if (interfaceC1967dN == null) {
            c1296w5.f12243a.a().o().a("Failed to send consent settings to service");
            return;
        }
        try {
            B6 b6 = this.f12763m;
            AbstractC0733p.l(b6);
            interfaceC1967dN.c0(b6);
            c1296w5.J();
        } catch (RemoteException e6) {
            this.f12764n.f12243a.a().o().b("Failed to send consent settings to the service", e6);
        }
    }
}
