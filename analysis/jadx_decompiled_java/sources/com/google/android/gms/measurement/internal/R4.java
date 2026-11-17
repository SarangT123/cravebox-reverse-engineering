package com.google.android.gms.measurement.internal;

import android.os.RemoteException;
import c2.AbstractC0733p;
import java.util.Objects;
import u2.InterfaceC1967d;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class R4 implements Runnable {

    /* renamed from: m, reason: collision with root package name */
    final /* synthetic */ B6 f12575m;

    /* renamed from: n, reason: collision with root package name */
    final /* synthetic */ C1296w5 f12576n;

    R4(C1296w5 c1296w5, B6 b6) {
        this.f12575m = b6;
        Objects.requireNonNull(c1296w5);
        this.f12576n = c1296w5;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C1296w5 c1296w5 = this.f12576n;
        InterfaceC1967d interfaceC1967dN = c1296w5.N();
        if (interfaceC1967dN == null) {
            c1296w5.f12243a.a().o().a("Failed to reset data on the service: not connected to service");
            return;
        }
        try {
            B6 b6 = this.f12575m;
            AbstractC0733p.l(b6);
            interfaceC1967dN.t(b6);
        } catch (RemoteException e6) {
            this.f12576n.f12243a.a().o().b("Failed to reset data on the service: remote exception", e6);
        }
        this.f12576n.J();
    }
}
