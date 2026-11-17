package com.google.android.gms.measurement.internal;

import android.os.RemoteException;
import com.google.android.gms.internal.measurement.InterfaceC1112y0;
import java.util.Objects;
import u2.InterfaceC1967d;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class Z4 implements Runnable {

    /* renamed from: m, reason: collision with root package name */
    final /* synthetic */ G f12712m;

    /* renamed from: n, reason: collision with root package name */
    final /* synthetic */ String f12713n;

    /* renamed from: o, reason: collision with root package name */
    final /* synthetic */ InterfaceC1112y0 f12714o;

    /* renamed from: p, reason: collision with root package name */
    final /* synthetic */ C1296w5 f12715p;

    Z4(C1296w5 c1296w5, G g6, String str, InterfaceC1112y0 interfaceC1112y0) {
        this.f12712m = g6;
        this.f12713n = str;
        this.f12714o = interfaceC1112y0;
        Objects.requireNonNull(c1296w5);
        this.f12715p = c1296w5;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceC1112y0 interfaceC1112y0;
        z6 z6VarC;
        C1296w5 c1296w5;
        InterfaceC1967d interfaceC1967dN;
        byte[] bArrJ = null;
        try {
            try {
                c1296w5 = this.f12715p;
                interfaceC1967dN = c1296w5.N();
            } catch (RemoteException e6) {
                this.f12715p.f12243a.a().o().b("Failed to send event to the service to bundle", e6);
            }
            if (interfaceC1967dN == null) {
                X2 x22 = c1296w5.f12243a;
                x22.a().o().a("Discarding data. Failed to send event to service to bundle");
                z6VarC = x22.C();
                interfaceC1112y0 = this.f12714o;
                z6VarC.d0(interfaceC1112y0, bArrJ);
            }
            bArrJ = interfaceC1967dN.J(this.f12712m, this.f12713n);
            c1296w5.J();
            C1296w5 c1296w52 = this.f12715p;
            interfaceC1112y0 = this.f12714o;
            z6VarC = c1296w52.f12243a.C();
            z6VarC.d0(interfaceC1112y0, bArrJ);
        } catch (Throwable th) {
            C1296w5 c1296w53 = this.f12715p;
            c1296w53.f12243a.C().d0(this.f12714o, null);
            throw th;
        }
    }
}
