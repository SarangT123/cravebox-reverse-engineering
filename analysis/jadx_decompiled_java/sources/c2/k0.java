package c2;

import Z1.C0460b;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.StrictMode;
import com.google.android.gms.common.internal.zzaf;
import g2.C1482b;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class k0 implements ServiceConnection, n0 {

    /* renamed from: a, reason: collision with root package name */
    private final Map f9682a;

    /* renamed from: b, reason: collision with root package name */
    private int f9683b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f9684c;

    /* renamed from: d, reason: collision with root package name */
    private IBinder f9685d;

    /* renamed from: e, reason: collision with root package name */
    private final j0 f9686e;

    /* renamed from: f, reason: collision with root package name */
    private ComponentName f9687f;

    /* renamed from: g, reason: collision with root package name */
    final /* synthetic */ m0 f9688g;

    public k0(m0 m0Var, j0 j0Var) {
        Objects.requireNonNull(m0Var);
        this.f9688g = m0Var;
        this.f9686e = j0Var;
        this.f9682a = new HashMap();
        this.f9683b = 2;
    }

    public final void a(String str) {
        j0 j0Var = this.f9686e;
        m0 m0Var = this.f9688g;
        m0Var.h().removeMessages(1, j0Var);
        m0Var.i().c(m0Var.g(), this);
        this.f9684c = false;
        this.f9683b = 2;
    }

    public final void b(ServiceConnection serviceConnection, ServiceConnection serviceConnection2, String str) {
        this.f9682a.put(serviceConnection, serviceConnection2);
    }

    public final void c(ServiceConnection serviceConnection, String str) {
        this.f9682a.remove(serviceConnection);
    }

    public final boolean d() {
        return this.f9684c;
    }

    public final int e() {
        return this.f9683b;
    }

    public final boolean f(ServiceConnection serviceConnection) {
        return this.f9682a.containsKey(serviceConnection);
    }

    public final boolean g() {
        return this.f9682a.isEmpty();
    }

    public final IBinder h() {
        return this.f9685d;
    }

    public final ComponentName i() {
        return this.f9687f;
    }

    final /* synthetic */ C0460b j(String str, Executor executor) throws Throwable {
        m0 m0Var;
        C1482b c1482bI;
        Context contextG;
        j0 j0Var;
        try {
            Intent intentA = Y.a(this.f9688g.g(), this.f9686e);
            this.f9683b = 3;
            StrictMode.VmPolicy vmPolicyA = com.google.android.gms.common.util.v.a();
            try {
                m0Var = this.f9688g;
                c1482bI = m0Var.i();
                contextG = m0Var.g();
                j0Var = this.f9686e;
            } catch (Throwable th) {
                th = th;
            }
            try {
                boolean zD = c1482bI.d(contextG, str, intentA, this, 4225, executor);
                this.f9684c = zD;
                if (zD) {
                    m0Var.h().sendMessageDelayed(m0Var.h().obtainMessage(1, j0Var), m0Var.j());
                    C0460b c0460b = C0460b.f6023r;
                    StrictMode.setVmPolicy(vmPolicyA);
                    return c0460b;
                }
                this.f9683b = 2;
                try {
                    m0Var.i().c(m0Var.g(), this);
                } catch (IllegalArgumentException unused) {
                }
                C0460b c0460b2 = new C0460b(16);
                StrictMode.setVmPolicy(vmPolicyA);
                return c0460b2;
            } catch (Throwable th2) {
                th = th2;
                Throwable th3 = th;
                StrictMode.setVmPolicy(vmPolicyA);
                throw th3;
            }
        } catch (zzaf e6) {
            return e6.f11384m;
        }
    }

    @Override // android.content.ServiceConnection
    public final void onBindingDied(ComponentName componentName) {
        onServiceDisconnected(componentName);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        m0 m0Var = this.f9688g;
        synchronized (m0Var.f()) {
            try {
                m0Var.h().removeMessages(1, this.f9686e);
                this.f9685d = iBinder;
                this.f9687f = componentName;
                Iterator it = this.f9682a.values().iterator();
                while (it.hasNext()) {
                    ((ServiceConnection) it.next()).onServiceConnected(componentName, iBinder);
                }
                this.f9683b = 1;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        m0 m0Var = this.f9688g;
        synchronized (m0Var.f()) {
            try {
                m0Var.h().removeMessages(1, this.f9686e);
                this.f9685d = null;
                this.f9687f = componentName;
                Iterator it = this.f9682a.values().iterator();
                while (it.hasNext()) {
                    ((ServiceConnection) it.next()).onServiceDisconnected(componentName);
                }
                this.f9683b = 2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
