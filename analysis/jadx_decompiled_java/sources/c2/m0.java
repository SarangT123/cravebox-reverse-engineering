package c2;

import Z1.C0460b;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.Looper;
import g2.C1482b;
import java.util.HashMap;
import java.util.concurrent.Executor;
import q2.HandlerC1845p;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class m0 extends AbstractC0725h {

    /* renamed from: g, reason: collision with root package name */
    private final HashMap f9699g = new HashMap();

    /* renamed from: h, reason: collision with root package name */
    private final Context f9700h;

    /* renamed from: i, reason: collision with root package name */
    private volatile Handler f9701i;

    /* renamed from: j, reason: collision with root package name */
    private final l0 f9702j;

    /* renamed from: k, reason: collision with root package name */
    private final C1482b f9703k;

    /* renamed from: l, reason: collision with root package name */
    private final long f9704l;

    /* renamed from: m, reason: collision with root package name */
    private final long f9705m;

    /* renamed from: n, reason: collision with root package name */
    private volatile Executor f9706n;

    m0(Context context, Looper looper, Executor executor) {
        l0 l0Var = new l0(this, null);
        this.f9702j = l0Var;
        this.f9700h = context.getApplicationContext();
        this.f9701i = new HandlerC1845p(looper, l0Var);
        this.f9703k = C1482b.b();
        this.f9704l = 5000L;
        this.f9705m = 300000L;
        this.f9706n = executor;
    }

    @Override // c2.AbstractC0725h
    protected final C0460b c(j0 j0Var, ServiceConnection serviceConnection, String str, Executor executor) {
        C0460b c0460bJ;
        AbstractC0733p.m(serviceConnection, "ServiceConnection must not be null");
        HashMap map = this.f9699g;
        synchronized (map) {
            try {
                k0 k0Var = (k0) map.get(j0Var);
                if (executor == null) {
                    executor = this.f9706n;
                }
                if (k0Var == null) {
                    k0Var = new k0(this, j0Var);
                    k0Var.b(serviceConnection, serviceConnection, str);
                    c0460bJ = k0Var.j(str, executor);
                    map.put(j0Var, k0Var);
                } else {
                    this.f9701i.removeMessages(0, j0Var);
                    if (k0Var.f(serviceConnection)) {
                        String string = j0Var.toString();
                        StringBuilder sb = new StringBuilder(string.length() + 81);
                        sb.append("Trying to bind a GmsServiceConnection that was already connected before.  config=");
                        sb.append(string);
                        throw new IllegalStateException(sb.toString());
                    }
                    k0Var.b(serviceConnection, serviceConnection, str);
                    int iE = k0Var.e();
                    if (iE == 1) {
                        serviceConnection.onServiceConnected(k0Var.i(), k0Var.h());
                    } else if (iE == 2) {
                        c0460bJ = k0Var.j(str, executor);
                    }
                    c0460bJ = null;
                }
                if (k0Var.d()) {
                    return C0460b.f6023r;
                }
                if (c0460bJ == null) {
                    c0460bJ = new C0460b(-1);
                }
                return c0460bJ;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // c2.AbstractC0725h
    protected final void e(j0 j0Var, ServiceConnection serviceConnection, String str) {
        AbstractC0733p.m(serviceConnection, "ServiceConnection must not be null");
        HashMap map = this.f9699g;
        synchronized (map) {
            try {
                k0 k0Var = (k0) map.get(j0Var);
                if (k0Var == null) {
                    String string = j0Var.toString();
                    StringBuilder sb = new StringBuilder(string.length() + 50);
                    sb.append("Nonexistent connection status for service config: ");
                    sb.append(string);
                    throw new IllegalStateException(sb.toString());
                }
                if (!k0Var.f(serviceConnection)) {
                    String string2 = j0Var.toString();
                    StringBuilder sb2 = new StringBuilder(string2.length() + 76);
                    sb2.append("Trying to unbind a GmsServiceConnection  that was not bound before.  config=");
                    sb2.append(string2);
                    throw new IllegalStateException(sb2.toString());
                }
                k0Var.c(serviceConnection, str);
                if (k0Var.g()) {
                    this.f9701i.sendMessageDelayed(this.f9701i.obtainMessage(0, j0Var), this.f9704l);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    final /* synthetic */ HashMap f() {
        return this.f9699g;
    }

    final /* synthetic */ Context g() {
        return this.f9700h;
    }

    final /* synthetic */ Handler h() {
        return this.f9701i;
    }

    final /* synthetic */ C1482b i() {
        return this.f9703k;
    }

    final /* synthetic */ long j() {
        return this.f9705m;
    }
}
