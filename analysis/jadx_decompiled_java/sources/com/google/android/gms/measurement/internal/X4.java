package com.google.android.gms.measurement.internal;

import android.os.RemoteException;
import java.util.Objects;
import u2.InterfaceC1967d;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class X4 implements Runnable {

    /* renamed from: m, reason: collision with root package name */
    final /* synthetic */ E4 f12679m;

    /* renamed from: n, reason: collision with root package name */
    final /* synthetic */ C1296w5 f12680n;

    X4(C1296w5 c1296w5, E4 e42) {
        this.f12679m = e42;
        Objects.requireNonNull(c1296w5);
        this.f12680n = c1296w5;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C1296w5 c1296w5 = this.f12680n;
        InterfaceC1967d interfaceC1967dN = c1296w5.N();
        if (interfaceC1967dN == null) {
            c1296w5.f12243a.a().o().a("Failed to send current screen to service");
            return;
        }
        try {
            E4 e42 = this.f12679m;
            if (e42 == null) {
                interfaceC1967dN.r(0L, null, null, c1296w5.f12243a.e().getPackageName());
            } else {
                interfaceC1967dN.r(e42.f12375c, e42.f12373a, e42.f12374b, c1296w5.f12243a.e().getPackageName());
            }
            c1296w5.J();
        } catch (RemoteException e6) {
            this.f12680n.f12243a.a().o().b("Failed to send current screen to the service", e6);
        }
    }
}
