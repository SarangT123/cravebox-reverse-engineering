package com.google.android.gms.measurement.internal;

import android.os.RemoteException;
import c2.AbstractC0733p;
import java.util.Objects;
import u2.InterfaceC1967d;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class U4 implements Runnable {

    /* renamed from: m, reason: collision with root package name */
    final /* synthetic */ B6 f12620m;

    /* renamed from: n, reason: collision with root package name */
    final /* synthetic */ C1296w5 f12621n;

    U4(C1296w5 c1296w5, B6 b6, boolean z6) {
        this.f12620m = b6;
        Objects.requireNonNull(c1296w5);
        this.f12621n = c1296w5;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C1296w5 c1296w5 = this.f12621n;
        InterfaceC1967d interfaceC1967dN = c1296w5.N();
        if (interfaceC1967dN == null) {
            c1296w5.f12243a.a().o().a("Discarding data. Failed to send app launch");
            return;
        }
        try {
            B6 b6 = this.f12620m;
            AbstractC0733p.l(b6);
            X2 x22 = c1296w5.f12243a;
            C1221m c1221mW = x22.w();
            C1146c2 c1146c2 = AbstractC1154d2.f12833c1;
            if (c1221mW.H(null, c1146c2)) {
                c1296w5.b0(interfaceC1967dN, null, b6);
            }
            interfaceC1967dN.U(b6);
            c1296w5.f12243a.E().v();
            x22.w().H(null, c1146c2);
            c1296w5.b0(interfaceC1967dN, null, b6);
            c1296w5.J();
        } catch (RemoteException e6) {
            this.f12621n.f12243a.a().o().b("Failed to send app launch to the service", e6);
        }
    }
}
