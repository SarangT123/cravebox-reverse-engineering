package com.google.android.gms.measurement.internal;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.os.Bundle;
import android.os.RemoteException;
import android.util.Pair;
import c2.AbstractC0733p;
import com.google.android.gms.internal.measurement.InterfaceC1112y0;
import g2.C1482b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicReference;
import u2.C1964a;
import u2.InterfaceC1967d;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.google.android.gms.measurement.internal.w5, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1296w5 extends AbstractC1170f2 {

    /* renamed from: c, reason: collision with root package name */
    private final ServiceConnectionC1255q5 f13361c;

    /* renamed from: d, reason: collision with root package name */
    private InterfaceC1967d f13362d;

    /* renamed from: e, reason: collision with root package name */
    private volatile Boolean f13363e;

    /* renamed from: f, reason: collision with root package name */
    private final AbstractC1297x f13364f;

    /* renamed from: g, reason: collision with root package name */
    private ScheduledExecutorService f13365g;

    /* renamed from: h, reason: collision with root package name */
    private final R5 f13366h;

    /* renamed from: i, reason: collision with root package name */
    private final List f13367i;

    /* renamed from: j, reason: collision with root package name */
    private final AbstractC1297x f13368j;

    protected C1296w5(X2 x22) {
        super(x22);
        this.f13367i = new ArrayList();
        this.f13366h = new R5(x22.f());
        this.f13361c = new ServiceConnectionC1255q5(this);
        this.f13364f = new W4(this, x22);
        this.f13368j = new C1133a5(this, x22);
    }

    private final boolean R() {
        this.f12243a.c();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: S, reason: merged with bridge method [inline-methods] */
    public final void J() {
        h();
        this.f13366h.a();
        this.f12243a.w();
        this.f13364f.b(((Long) AbstractC1154d2.f12823Z.b(null)).longValue());
    }

    private final void T(Runnable runnable) {
        h();
        if (W()) {
            runnable.run();
            return;
        }
        List list = this.f13367i;
        long size = list.size();
        X2 x22 = this.f12243a;
        x22.w();
        if (size >= 1000) {
            x22.a().o().a("Discarding data. Max runnable queue size reached");
            return;
        }
        list.add(runnable);
        this.f13368j.b(60000L);
        w();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: U, reason: merged with bridge method [inline-methods] */
    public final void L() {
        h();
        C1238o2 c1238o2W = this.f12243a.a().w();
        List list = this.f13367i;
        c1238o2W.b("Processing queued up service tasks", Integer.valueOf(list.size()));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            try {
                ((Runnable) it.next()).run();
            } catch (RuntimeException e6) {
                this.f12243a.a().o().b("Task exception while flushing queue", e6);
            }
        }
        this.f13367i.clear();
        this.f13368j.d();
    }

    private final B6 V(boolean z6) {
        Pair pairB;
        X2 x22 = this.f12243a;
        x22.c();
        C1178g2 c1178g2L = this.f12243a.L();
        String string = null;
        if (z6) {
            X2 x23 = x22.a().f12243a;
            if (x23.x().f12348e != null && (pairB = x23.x().f12348e.b()) != null && pairB != E2.f12345A) {
                String strValueOf = String.valueOf(pairB.second);
                String str = (String) pairB.first;
                StringBuilder sb = new StringBuilder(strValueOf.length() + 1 + String.valueOf(str).length());
                sb.append(strValueOf);
                sb.append(":");
                sb.append(str);
                string = sb.toString();
            }
        }
        return c1178g2L.o(string);
    }

    public final void A() {
        h();
        j();
        ServiceConnectionC1255q5 serviceConnectionC1255q5 = this.f13361c;
        serviceConnectionC1255q5.c();
        try {
            C1482b.b().c(this.f12243a.e(), serviceConnectionC1255q5);
        } catch (IllegalArgumentException | IllegalStateException unused) {
        }
        this.f13362d = null;
    }

    public final void B(InterfaceC1112y0 interfaceC1112y0, G g6, String str) {
        h();
        j();
        X2 x22 = this.f12243a;
        if (x22.C().X(12451000) == 0) {
            T(new Z4(this, g6, str, interfaceC1112y0));
        } else {
            x22.a().r().a("Not bundling data. Service unavailable or out of date");
            x22.C().d0(interfaceC1112y0, new byte[0]);
        }
    }

    final boolean C() {
        h();
        j();
        return !y() || this.f12243a.C().W() >= ((Integer) AbstractC1154d2.f12794K0.b(null)).intValue();
    }

    final boolean D() {
        h();
        j();
        return !y() || this.f12243a.C().W() >= 241200;
    }

    final /* synthetic */ void E() {
        InterfaceC1967d interfaceC1967d = this.f13362d;
        if (interfaceC1967d == null) {
            this.f12243a.a().o().a("Failed to send storage consent settings to service");
            return;
        }
        try {
            B6 b6V = V(false);
            AbstractC0733p.l(b6V);
            interfaceC1967d.A(b6V);
            J();
        } catch (RemoteException e6) {
            this.f12243a.a().o().b("Failed to send storage consent settings to the service", e6);
        }
    }

    final /* synthetic */ void F() {
        InterfaceC1967d interfaceC1967d = this.f13362d;
        if (interfaceC1967d == null) {
            this.f12243a.a().o().a("Failed to send Dma consent settings to service");
            return;
        }
        try {
            B6 b6V = V(false);
            AbstractC0733p.l(b6V);
            interfaceC1967d.F(b6V);
            J();
        } catch (RemoteException e6) {
            this.f12243a.a().o().b("Failed to send Dma consent settings to the service", e6);
        }
    }

    final /* synthetic */ void G(AtomicReference atomicReference, B6 b6, Bundle bundle) {
        InterfaceC1967d interfaceC1967d;
        synchronized (atomicReference) {
            try {
                interfaceC1967d = this.f13362d;
            } catch (RemoteException e6) {
                this.f12243a.a().o().b("Failed to request trigger URIs; remote exception", e6);
                atomicReference.notifyAll();
            }
            if (interfaceC1967d == null) {
                this.f12243a.a().o().a("Failed to request trigger URIs; not connected to service");
                return;
            }
            AbstractC0733p.l(b6);
            interfaceC1967d.H(b6, bundle, new O4(this, atomicReference));
            J();
        }
    }

    final /* synthetic */ void H(AtomicReference atomicReference, B6 b6, u2.J j6) {
        InterfaceC1967d interfaceC1967d;
        synchronized (atomicReference) {
            try {
                interfaceC1967d = this.f13362d;
            } catch (RemoteException e6) {
                this.f12243a.a().o().b("[sgtm] Failed to get upload batches; remote exception", e6);
                atomicReference.notifyAll();
            }
            if (interfaceC1967d == null) {
                this.f12243a.a().o().a("[sgtm] Failed to get upload batches; not connected to service");
                return;
            }
            AbstractC0733p.l(b6);
            interfaceC1967d.S(b6, j6, new P4(this, atomicReference));
            J();
        }
    }

    final /* synthetic */ void I(B6 b6, C1175g c1175g) {
        InterfaceC1967d interfaceC1967d = this.f13362d;
        if (interfaceC1967d == null) {
            this.f12243a.a().o().a("[sgtm] Discarding data. Failed to update batch upload status.");
            return;
        }
        try {
            interfaceC1967d.I(b6, c1175g);
            J();
        } catch (RemoteException e6) {
            this.f12243a.a().o().c("[sgtm] Failed to update batch upload status, rowId, exception", Long.valueOf(c1175g.f12933m), e6);
        }
    }

    final /* synthetic */ void K(ComponentName componentName) {
        h();
        if (this.f13362d != null) {
            this.f13362d = null;
            this.f12243a.a().w().b("Disconnected from device MeasurementService", componentName);
            h();
            w();
        }
    }

    final /* synthetic */ ServiceConnectionC1255q5 M() {
        return this.f13361c;
    }

    final /* synthetic */ InterfaceC1967d N() {
        return this.f13362d;
    }

    final /* synthetic */ void O(InterfaceC1967d interfaceC1967d) {
        this.f13362d = null;
    }

    final /* synthetic */ ScheduledExecutorService P() {
        return this.f13365g;
    }

    final /* synthetic */ void Q(ScheduledExecutorService scheduledExecutorService) {
        this.f13365g = scheduledExecutorService;
    }

    public final boolean W() {
        h();
        j();
        return this.f13362d != null;
    }

    protected final void X() {
        h();
        j();
        T(new RunnableC1141b5(this, V(true)));
    }

    protected final void Y(boolean z6) {
        h();
        j();
        if (C()) {
            T(new RunnableC1149c5(this, V(false)));
        }
    }

    protected final void Z(boolean z6) {
        h();
        j();
        T(new Runnable() { // from class: com.google.android.gms.measurement.internal.v5
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f13299m.E();
            }
        });
    }

    protected final void a0() {
        h();
        j();
        T(new Runnable() { // from class: com.google.android.gms.measurement.internal.r5
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f13210m.F();
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x00fe  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    final void b0(u2.InterfaceC1967d r59, d2.AbstractC1375a r60, com.google.android.gms.measurement.internal.B6 r61) {
        /*
            Method dump skipped, instructions count: 551
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.C1296w5.b0(u2.d, d2.a, com.google.android.gms.measurement.internal.B6):void");
    }

    protected final void c0(G g6, String str) {
        AbstractC0733p.l(g6);
        h();
        j();
        R();
        T(new RunnableC1157d5(this, true, V(true), this.f12243a.E().p(g6), g6, str));
    }

    protected final void d0(C1191i c1191i) {
        AbstractC0733p.l(c1191i);
        h();
        j();
        this.f12243a.c();
        T(new RunnableC1165e5(this, true, V(true), this.f12243a.E().r(c1191i), new C1191i(c1191i), c1191i));
    }

    protected final void e0(AtomicReference atomicReference, String str, String str2, String str3) {
        h();
        j();
        T(new RunnableC1173f5(this, atomicReference, null, str2, str3, V(false)));
    }

    protected final void f0(InterfaceC1112y0 interfaceC1112y0, String str, String str2) {
        h();
        j();
        T(new RunnableC1181g5(this, str, str2, V(false), interfaceC1112y0));
    }

    protected final void g0(AtomicReference atomicReference, String str, String str2, String str3, boolean z6) {
        h();
        j();
        T(new RunnableC1189h5(this, atomicReference, null, str2, str3, V(false), z6));
    }

    protected final void h0(InterfaceC1112y0 interfaceC1112y0, String str, String str2, boolean z6) {
        h();
        j();
        T(new N4(this, str, str2, V(false), z6, interfaceC1112y0));
    }

    protected final void i0(final AtomicReference atomicReference, final Bundle bundle) {
        h();
        j();
        final B6 b6V = V(false);
        T(new Runnable() { // from class: com.google.android.gms.measurement.internal.s5
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f13220m.G(atomicReference, b6V, bundle);
            }
        });
    }

    protected final void j0(final AtomicReference atomicReference, final u2.J j6) {
        h();
        j();
        final B6 b6V = V(false);
        T(new Runnable() { // from class: com.google.android.gms.measurement.internal.t5
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f13249m.H(atomicReference, b6V, j6);
            }
        });
    }

    protected final void k0(final C1175g c1175g) {
        h();
        j();
        final B6 b6V = V(true);
        AbstractC0733p.l(b6V);
        T(new Runnable() { // from class: com.google.android.gms.measurement.internal.u5
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f13289m.I(b6V, c1175g);
            }
        });
    }

    protected final C1964a l0() {
        h();
        j();
        InterfaceC1967d interfaceC1967d = this.f13362d;
        if (interfaceC1967d == null) {
            w();
            this.f12243a.a().v().a("Failed to get consents; not connected to service yet.");
            return null;
        }
        B6 b6V = V(false);
        AbstractC0733p.l(b6V);
        try {
            C1964a c1964aP = interfaceC1967d.P(b6V);
            J();
            return c1964aP;
        } catch (RemoteException e6) {
            this.f12243a.a().o().b("Failed to get consents; remote exception", e6);
            return null;
        }
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC1170f2
    protected final boolean m() {
        return false;
    }

    protected final void o(v6 v6Var) {
        h();
        j();
        R();
        T(new Q4(this, V(true), this.f12243a.E().q(v6Var), v6Var));
    }

    protected final void p() {
        h();
        j();
        B6 b6V = V(false);
        R();
        this.f12243a.E().o();
        T(new R4(this, b6V));
    }

    public final void q(AtomicReference atomicReference) {
        h();
        j();
        T(new S4(this, atomicReference, V(false)));
    }

    public final void r(InterfaceC1112y0 interfaceC1112y0) {
        h();
        j();
        T(new T4(this, V(false), interfaceC1112y0));
    }

    protected final void s() {
        h();
        j();
        B6 b6V = V(true);
        R();
        this.f12243a.w().H(null, AbstractC1154d2.f12833c1);
        this.f12243a.E().u();
        T(new U4(this, b6V, true));
    }

    protected final void t() {
        h();
        j();
        T(new V4(this, V(true)));
    }

    protected final void u(E4 e42) {
        h();
        j();
        T(new X4(this, e42));
    }

    public final void v(Bundle bundle) {
        h();
        j();
        E e6 = new E(bundle);
        R();
        T(new Y4(this, true, V(false), this.f12243a.w().H(null, AbstractC1154d2.f12833c1) && this.f12243a.E().s(e6), e6, bundle));
    }

    final void w() {
        h();
        j();
        if (W()) {
            return;
        }
        if (y()) {
            this.f13361c.d();
            return;
        }
        X2 x22 = this.f12243a;
        if (x22.w().m()) {
            return;
        }
        x22.c();
        List<ResolveInfo> listQueryIntentServices = x22.e().getPackageManager().queryIntentServices(new Intent().setClassName(x22.e(), "com.google.android.gms.measurement.AppMeasurementService"), 65536);
        if (listQueryIntentServices == null || listQueryIntentServices.isEmpty()) {
            x22.a().o().a("Unable to use remote or local measurement implementation. Please register the AppMeasurementService service in the app manifest");
            return;
        }
        Intent intent = new Intent("com.google.android.gms.measurement.START");
        Context contextE = x22.e();
        x22.c();
        intent.setComponent(new ComponentName(contextE, "com.google.android.gms.measurement.AppMeasurementService"));
        this.f13361c.b(intent);
    }

    final Boolean x() {
        return this.f13363e;
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0114  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    final boolean y() {
        /*
            Method dump skipped, instructions count: 311
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.C1296w5.y():boolean");
    }

    protected final void z(InterfaceC1967d interfaceC1967d) {
        h();
        AbstractC0733p.l(interfaceC1967d);
        this.f13362d = interfaceC1967d;
        J();
        L();
    }
}
