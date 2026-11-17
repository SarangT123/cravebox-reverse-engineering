package com.google.android.gms.measurement.internal;

import android.os.RemoteException;
import c2.AbstractC0733p;
import com.google.android.gms.internal.measurement.InterfaceC1112y0;
import java.util.ArrayList;
import java.util.Objects;
import u2.InterfaceC1967d;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.google.android.gms.measurement.internal.g5, reason: case insensitive filesystem */
/* loaded from: classes.dex */
final class RunnableC1181g5 implements Runnable {

    /* renamed from: m, reason: collision with root package name */
    final /* synthetic */ String f12959m;

    /* renamed from: n, reason: collision with root package name */
    final /* synthetic */ String f12960n;

    /* renamed from: o, reason: collision with root package name */
    final /* synthetic */ B6 f12961o;

    /* renamed from: p, reason: collision with root package name */
    final /* synthetic */ InterfaceC1112y0 f12962p;

    /* renamed from: q, reason: collision with root package name */
    final /* synthetic */ C1296w5 f12963q;

    RunnableC1181g5(C1296w5 c1296w5, String str, String str2, B6 b6, InterfaceC1112y0 interfaceC1112y0) {
        this.f12959m = str;
        this.f12960n = str2;
        this.f12961o = b6;
        this.f12962p = interfaceC1112y0;
        Objects.requireNonNull(c1296w5);
        this.f12963q = c1296w5;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceC1112y0 interfaceC1112y0;
        z6 z6VarC;
        C1296w5 c1296w5;
        InterfaceC1967d interfaceC1967dN;
        ArrayList arrayList = new ArrayList();
        try {
            try {
                c1296w5 = this.f12963q;
                interfaceC1967dN = c1296w5.N();
            } catch (RemoteException e6) {
                this.f12963q.f12243a.a().o().d("Failed to get conditional properties; remote exception", this.f12959m, this.f12960n, e6);
            }
            if (interfaceC1967dN == null) {
                X2 x22 = c1296w5.f12243a;
                x22.a().o().c("Failed to get conditional properties; not connected to service", this.f12959m, this.f12960n);
                z6VarC = x22.C();
                interfaceC1112y0 = this.f12962p;
                z6VarC.g0(interfaceC1112y0, arrayList);
            }
            B6 b6 = this.f12961o;
            AbstractC0733p.l(b6);
            arrayList = z6.h0(interfaceC1967dN.b0(this.f12959m, this.f12960n, b6));
            c1296w5.J();
            C1296w5 c1296w52 = this.f12963q;
            interfaceC1112y0 = this.f12962p;
            z6VarC = c1296w52.f12243a.C();
            z6VarC.g0(interfaceC1112y0, arrayList);
        } catch (Throwable th) {
            C1296w5 c1296w53 = this.f12963q;
            c1296w53.f12243a.C().g0(this.f12962p, arrayList);
            throw th;
        }
    }
}
