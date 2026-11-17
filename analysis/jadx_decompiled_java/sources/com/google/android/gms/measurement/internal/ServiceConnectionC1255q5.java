package com.google.android.gms.measurement.internal;

import Z1.C0460b;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.RemoteException;
import c2.AbstractC0720c;
import c2.AbstractC0733p;
import g2.C1482b;
import java.util.Objects;
import u2.InterfaceC1967d;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.google.android.gms.measurement.internal.q5, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class ServiceConnectionC1255q5 implements ServiceConnection, AbstractC0720c.a, AbstractC0720c.b {

    /* renamed from: a, reason: collision with root package name */
    private volatile boolean f13156a;

    /* renamed from: b, reason: collision with root package name */
    private volatile C1210k2 f13157b;

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ C1296w5 f13158c;

    protected ServiceConnectionC1255q5(C1296w5 c1296w5) {
        Objects.requireNonNull(c1296w5);
        this.f13158c = c1296w5;
    }

    @Override // c2.AbstractC0720c.b
    public final void a(C0460b c0460b) {
        C1296w5 c1296w5 = this.f13158c;
        c1296w5.f12243a.b().o();
        C1252q2 c1252q2Y = c1296w5.f12243a.y();
        if (c1252q2Y != null) {
            c1252q2Y.w().b("Service connection failed", c0460b);
        }
        synchronized (this) {
            this.f13156a = false;
            this.f13157b = null;
        }
        this.f13158c.f12243a.b().t(new RunnableC1248p5(this, c0460b));
    }

    public final void b(Intent intent) {
        C1296w5 c1296w5 = this.f13158c;
        c1296w5.h();
        Context contextE = c1296w5.f12243a.e();
        C1482b c1482bB = C1482b.b();
        synchronized (this) {
            try {
                if (this.f13156a) {
                    this.f13158c.f12243a.a().w().a("Connection attempt already in progress");
                    return;
                }
                C1296w5 c1296w52 = this.f13158c;
                c1296w52.f12243a.a().w().a("Using local app measurement service");
                this.f13156a = true;
                c1482bB.a(contextE, intent, c1296w52.M(), 129);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void c() {
        if (this.f13157b != null && (this.f13157b.h() || this.f13157b.e())) {
            this.f13157b.g();
        }
        this.f13157b = null;
    }

    public final void d() {
        C1296w5 c1296w5 = this.f13158c;
        c1296w5.h();
        Context contextE = c1296w5.f12243a.e();
        synchronized (this) {
            try {
                if (this.f13156a) {
                    this.f13158c.f12243a.a().w().a("Connection attempt already in progress");
                    return;
                }
                if (this.f13157b != null && (this.f13157b.e() || this.f13157b.h())) {
                    this.f13158c.f12243a.a().w().a("Already awaiting connection attempt");
                    return;
                }
                this.f13157b = new C1210k2(contextE, Looper.getMainLooper(), this, this);
                this.f13158c.f12243a.a().w().a("Connecting to remote service");
                this.f13156a = true;
                AbstractC0733p.l(this.f13157b);
                this.f13157b.q();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    final /* synthetic */ void e(boolean z6) {
        this.f13156a = false;
    }

    @Override // c2.AbstractC0720c.a
    public final void g(int i6) {
        X2 x22 = this.f13158c.f12243a;
        x22.b().o();
        x22.a().v().a("Service connection suspended");
        x22.b().t(new RunnableC1227m5(this));
    }

    @Override // c2.AbstractC0720c.a
    public final void h(Bundle bundle) {
        this.f13158c.f12243a.b().o();
        synchronized (this) {
            try {
                AbstractC0733p.l(this.f13157b);
                this.f13158c.f12243a.b().t(new RunnableC1220l5(this, (InterfaceC1967d) this.f13157b.D()));
            } catch (DeadObjectException | IllegalStateException unused) {
                this.f13157b = null;
                this.f13156a = false;
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        this.f13158c.f12243a.b().o();
        synchronized (this) {
            if (iBinder == null) {
                this.f13156a = false;
                this.f13158c.f12243a.a().o().a("Service connected with null binder");
                return;
            }
            InterfaceC1967d c1162e2 = null;
            try {
                String interfaceDescriptor = iBinder.getInterfaceDescriptor();
                if ("com.google.android.gms.measurement.internal.IMeasurementService".equals(interfaceDescriptor)) {
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.measurement.internal.IMeasurementService");
                    c1162e2 = iInterfaceQueryLocalInterface instanceof InterfaceC1967d ? (InterfaceC1967d) iInterfaceQueryLocalInterface : new C1162e2(iBinder);
                    this.f13158c.f12243a.a().w().a("Bound to IMeasurementService interface");
                } else {
                    this.f13158c.f12243a.a().o().b("Got binder with a wrong descriptor", interfaceDescriptor);
                }
            } catch (RemoteException unused) {
                this.f13158c.f12243a.a().o().a("Service connect failed to get IMeasurementService");
            }
            if (c1162e2 == null) {
                this.f13156a = false;
                try {
                    C1482b c1482bB = C1482b.b();
                    C1296w5 c1296w5 = this.f13158c;
                    c1482bB.c(c1296w5.f12243a.e(), c1296w5.M());
                } catch (IllegalArgumentException unused2) {
                }
            } else {
                this.f13158c.f12243a.b().t(new RunnableC1197i5(this, c1162e2));
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        X2 x22 = this.f13158c.f12243a;
        x22.b().o();
        x22.a().v().a("Service disconnected");
        x22.b().t(new RunnableC1205j5(this, componentName));
    }
}
