package com.google.android.gms.measurement.internal;

import android.os.RemoteException;
import c2.AbstractC0733p;
import java.util.Objects;
import u2.InterfaceC1967d;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class V4 implements Runnable {

    /* renamed from: m, reason: collision with root package name */
    final /* synthetic */ B6 f12630m;

    /* renamed from: n, reason: collision with root package name */
    final /* synthetic */ C1296w5 f12631n;

    V4(C1296w5 c1296w5, B6 b6) {
        this.f12630m = b6;
        Objects.requireNonNull(c1296w5);
        this.f12631n = c1296w5;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C1296w5 c1296w5 = this.f12631n;
        InterfaceC1967d interfaceC1967dN = c1296w5.N();
        if (interfaceC1967dN == null) {
            c1296w5.f12243a.a().r().a("Failed to send app backgrounded");
            return;
        }
        try {
            B6 b6 = this.f12630m;
            AbstractC0733p.l(b6);
            interfaceC1967dN.W(b6);
            c1296w5.J();
        } catch (RemoteException e6) {
            this.f12631n.f12243a.a().o().b("Failed to send app backgrounded to the service", e6);
        }
    }
}
