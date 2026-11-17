package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.RemoteException;
import c2.AbstractC0733p;
import com.google.android.gms.internal.measurement.InterfaceC1112y0;
import java.util.List;
import java.util.Objects;
import u2.InterfaceC1967d;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class N4 implements Runnable {

    /* renamed from: m, reason: collision with root package name */
    final /* synthetic */ String f12503m;

    /* renamed from: n, reason: collision with root package name */
    final /* synthetic */ String f12504n;

    /* renamed from: o, reason: collision with root package name */
    final /* synthetic */ B6 f12505o;

    /* renamed from: p, reason: collision with root package name */
    final /* synthetic */ boolean f12506p;

    /* renamed from: q, reason: collision with root package name */
    final /* synthetic */ InterfaceC1112y0 f12507q;

    /* renamed from: r, reason: collision with root package name */
    final /* synthetic */ C1296w5 f12508r;

    N4(C1296w5 c1296w5, String str, String str2, B6 b6, boolean z6, InterfaceC1112y0 interfaceC1112y0) {
        this.f12503m = str;
        this.f12504n = str2;
        this.f12505o = b6;
        this.f12506p = z6;
        this.f12507q = interfaceC1112y0;
        Objects.requireNonNull(c1296w5);
        this.f12508r = c1296w5;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        Bundle bundle;
        RemoteException e6;
        Bundle bundle2 = new Bundle();
        try {
            C1296w5 c1296w5 = this.f12508r;
            InterfaceC1967d interfaceC1967dN = c1296w5.N();
            if (interfaceC1967dN == null) {
                X2 x22 = c1296w5.f12243a;
                x22.a().o().c("Failed to get user properties; not connected to service", this.f12503m, this.f12504n);
                x22.C().f0(this.f12507q, bundle2);
                return;
            }
            B6 b6 = this.f12505o;
            AbstractC0733p.l(b6);
            List<v6> listZ = interfaceC1967dN.Z(this.f12503m, this.f12504n, this.f12506p, b6);
            int i6 = z6.f13452k;
            bundle = new Bundle();
            if (listZ != null) {
                for (v6 v6Var : listZ) {
                    String str = v6Var.f13304q;
                    if (str != null) {
                        bundle.putString(v6Var.f13301n, str);
                    } else {
                        Long l6 = v6Var.f13303p;
                        if (l6 != null) {
                            bundle.putLong(v6Var.f13301n, l6.longValue());
                        } else {
                            Double d6 = v6Var.f13306s;
                            if (d6 != null) {
                                bundle.putDouble(v6Var.f13301n, d6.doubleValue());
                            }
                        }
                    }
                }
            }
            try {
                try {
                    c1296w5.J();
                    X2 x23 = c1296w5.f12243a;
                    x23.C().f0(this.f12507q, bundle);
                } catch (RemoteException e7) {
                    e6 = e7;
                    this.f12508r.f12243a.a().o().c("Failed to get user properties; remote exception", this.f12503m, e6);
                    C1296w5 c1296w52 = this.f12508r;
                    c1296w52.f12243a.C().f0(this.f12507q, bundle);
                }
            } catch (Throwable th) {
                th = th;
                bundle2 = bundle;
                C1296w5 c1296w53 = this.f12508r;
                c1296w53.f12243a.C().f0(this.f12507q, bundle2);
                throw th;
            }
        } catch (RemoteException e8) {
            bundle = bundle2;
            e6 = e8;
        } catch (Throwable th2) {
            th = th2;
            C1296w5 c1296w532 = this.f12508r;
            c1296w532.f12243a.C().f0(this.f12507q, bundle2);
            throw th;
        }
    }
}
