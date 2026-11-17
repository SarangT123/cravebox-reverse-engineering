package com.google.android.gms.measurement.internal;

import android.os.RemoteException;
import c2.AbstractC0733p;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;
import u2.InterfaceC1967d;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class S4 implements Runnable {

    /* renamed from: m, reason: collision with root package name */
    final /* synthetic */ AtomicReference f12591m;

    /* renamed from: n, reason: collision with root package name */
    final /* synthetic */ B6 f12592n;

    /* renamed from: o, reason: collision with root package name */
    final /* synthetic */ C1296w5 f12593o;

    S4(C1296w5 c1296w5, AtomicReference atomicReference, B6 b6) {
        this.f12591m = atomicReference;
        this.f12592n = b6;
        Objects.requireNonNull(c1296w5);
        this.f12593o = c1296w5;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AtomicReference atomicReference;
        C1296w5 c1296w5;
        X2 x22;
        AtomicReference atomicReference2 = this.f12591m;
        synchronized (atomicReference2) {
            try {
                try {
                    c1296w5 = this.f12593o;
                    x22 = c1296w5.f12243a;
                } catch (RemoteException e6) {
                    this.f12593o.f12243a.a().o().b("Failed to get app instance id", e6);
                    atomicReference = this.f12591m;
                }
                if (x22.x().w().o(u2.v.ANALYTICS_STORAGE)) {
                    InterfaceC1967d interfaceC1967dN = c1296w5.N();
                    if (interfaceC1967dN != null) {
                        B6 b6 = this.f12592n;
                        AbstractC0733p.l(b6);
                        atomicReference2.set(interfaceC1967dN.a0(b6));
                        String str = (String) atomicReference2.get();
                        if (str != null) {
                            c1296w5.f12243a.B().E(str);
                            x22.x().f12351h.b(str);
                        }
                        c1296w5.J();
                        atomicReference = this.f12591m;
                        atomicReference.notify();
                        return;
                    }
                    x22.a().o().a("Failed to get app instance id");
                } else {
                    x22.a().t().a("Analytics storage consent denied; will not get app instance id");
                    c1296w5.f12243a.B().E(null);
                    x22.x().f12351h.b(null);
                    atomicReference2.set(null);
                }
                atomicReference2.notify();
            } catch (Throwable th) {
                this.f12591m.notify();
                throw th;
            }
        }
    }
}
