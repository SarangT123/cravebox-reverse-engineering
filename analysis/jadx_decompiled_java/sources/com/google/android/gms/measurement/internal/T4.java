package com.google.android.gms.measurement.internal;

import android.os.RemoteException;
import c2.AbstractC0733p;
import com.google.android.gms.internal.measurement.InterfaceC1112y0;
import java.util.Objects;
import u2.InterfaceC1967d;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class T4 implements Runnable {

    /* renamed from: m, reason: collision with root package name */
    final /* synthetic */ B6 f12611m;

    /* renamed from: n, reason: collision with root package name */
    final /* synthetic */ InterfaceC1112y0 f12612n;

    /* renamed from: o, reason: collision with root package name */
    final /* synthetic */ C1296w5 f12613o;

    T4(C1296w5 c1296w5, B6 b6, InterfaceC1112y0 interfaceC1112y0) {
        this.f12611m = b6;
        this.f12612n = interfaceC1112y0;
        Objects.requireNonNull(c1296w5);
        this.f12613o = c1296w5;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceC1112y0 interfaceC1112y0;
        z6 z6VarC;
        C1296w5 c1296w5;
        X2 x22;
        String strA0 = null;
        try {
            try {
                c1296w5 = this.f12613o;
                x22 = c1296w5.f12243a;
            } catch (RemoteException e6) {
                this.f12613o.f12243a.a().o().b("Failed to get app instance id", e6);
            }
            if (x22.x().w().o(u2.v.ANALYTICS_STORAGE)) {
                InterfaceC1967d interfaceC1967dN = c1296w5.N();
                if (interfaceC1967dN != null) {
                    B6 b6 = this.f12611m;
                    AbstractC0733p.l(b6);
                    strA0 = interfaceC1967dN.a0(b6);
                    if (strA0 != null) {
                        c1296w5.f12243a.B().E(strA0);
                        x22.x().f12351h.b(strA0);
                    }
                    c1296w5.J();
                    C1296w5 c1296w52 = this.f12613o;
                    interfaceC1112y0 = this.f12612n;
                    z6VarC = c1296w52.f12243a.C();
                    z6VarC.a0(interfaceC1112y0, strA0);
                }
                x22.a().o().a("Failed to get app instance id");
            } else {
                x22.a().t().a("Analytics storage consent denied; will not get app instance id");
                c1296w5.f12243a.B().E(null);
                x22.x().f12351h.b(null);
            }
            z6VarC = x22.C();
            interfaceC1112y0 = this.f12612n;
            z6VarC.a0(interfaceC1112y0, strA0);
        } catch (Throwable th) {
            C1296w5 c1296w53 = this.f12613o;
            c1296w53.f12243a.C().a0(this.f12612n, null);
            throw th;
        }
    }
}
