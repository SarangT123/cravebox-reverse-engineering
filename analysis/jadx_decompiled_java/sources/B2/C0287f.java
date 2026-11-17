package B2;

import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.play.integrity.internal.af;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import y2.AbstractC2124j;
import y2.C2125k;
import y2.InterfaceC2119e;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: B2.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0287f {

    /* renamed from: o, reason: collision with root package name */
    private static final Map f135o = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    private final Context f136a;

    /* renamed from: b, reason: collision with root package name */
    private final z f137b;

    /* renamed from: c, reason: collision with root package name */
    private final String f138c;

    /* renamed from: g, reason: collision with root package name */
    private boolean f142g;

    /* renamed from: h, reason: collision with root package name */
    private final Intent f143h;

    /* renamed from: i, reason: collision with root package name */
    private final G f144i;

    /* renamed from: m, reason: collision with root package name */
    private ServiceConnection f148m;

    /* renamed from: n, reason: collision with root package name */
    private IInterface f149n;

    /* renamed from: d, reason: collision with root package name */
    private final List f139d = new ArrayList();

    /* renamed from: e, reason: collision with root package name */
    private final Set f140e = new HashSet();

    /* renamed from: f, reason: collision with root package name */
    private final Object f141f = new Object();

    /* renamed from: k, reason: collision with root package name */
    private final IBinder.DeathRecipient f146k = new IBinder.DeathRecipient() { // from class: B2.B
        @Override // android.os.IBinder.DeathRecipient
        public final void binderDied() {
            C0287f.k(this.f122a);
        }
    };

    /* renamed from: l, reason: collision with root package name */
    private final AtomicInteger f147l = new AtomicInteger(0);

    /* renamed from: j, reason: collision with root package name */
    private final WeakReference f145j = new WeakReference(null);

    public C0287f(Context context, z zVar, String str, Intent intent, G g6, F f6) {
        this.f136a = context;
        this.f137b = zVar;
        this.f138c = str;
        this.f143h = intent;
        this.f144i = g6;
    }

    public static /* synthetic */ void k(C0287f c0287f) {
        c0287f.f137b.c("reportBinderDeath", new Object[0]);
        androidx.appcompat.app.y.a(c0287f.f145j.get());
        c0287f.f137b.c("%s : Binder has died.", c0287f.f138c);
        Iterator it = c0287f.f139d.iterator();
        while (it.hasNext()) {
            ((A) it.next()).a(c0287f.w());
        }
        c0287f.f139d.clear();
        synchronized (c0287f.f141f) {
            c0287f.x();
        }
    }

    static /* bridge */ /* synthetic */ void o(final C0287f c0287f, final C2125k c2125k) {
        c0287f.f140e.add(c2125k);
        c2125k.a().c(new InterfaceC2119e() { // from class: B2.C
            @Override // y2.InterfaceC2119e
            public final void a(AbstractC2124j abstractC2124j) {
                this.f123a.u(c2125k, abstractC2124j);
            }
        });
    }

    static /* bridge */ /* synthetic */ void q(C0287f c0287f, A a6) {
        if (c0287f.f149n != null || c0287f.f142g) {
            if (!c0287f.f142g) {
                a6.run();
                return;
            } else {
                c0287f.f137b.c("Waiting to bind to the service.", new Object[0]);
                c0287f.f139d.add(a6);
                return;
            }
        }
        c0287f.f137b.c("Initiate binding to the service.", new Object[0]);
        c0287f.f139d.add(a6);
        ServiceConnectionC0286e serviceConnectionC0286e = new ServiceConnectionC0286e(c0287f, null);
        c0287f.f148m = serviceConnectionC0286e;
        c0287f.f142g = true;
        if (c0287f.f136a.bindService(c0287f.f143h, serviceConnectionC0286e, 1)) {
            return;
        }
        c0287f.f137b.c("Failed to bind to the service.", new Object[0]);
        c0287f.f142g = false;
        Iterator it = c0287f.f139d.iterator();
        while (it.hasNext()) {
            ((A) it.next()).a(new af());
        }
        c0287f.f139d.clear();
    }

    static /* bridge */ /* synthetic */ void r(C0287f c0287f) throws RemoteException {
        c0287f.f137b.c("linkToDeath", new Object[0]);
        try {
            c0287f.f149n.asBinder().linkToDeath(c0287f.f146k, 0);
        } catch (RemoteException e6) {
            c0287f.f137b.b(e6, "linkToDeath failed", new Object[0]);
        }
    }

    static /* bridge */ /* synthetic */ void s(C0287f c0287f) {
        c0287f.f137b.c("unlinkToDeath", new Object[0]);
        c0287f.f149n.asBinder().unlinkToDeath(c0287f.f146k, 0);
    }

    private final RemoteException w() {
        return new RemoteException(String.valueOf(this.f138c).concat(" : Binder has died."));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void x() {
        Iterator it = this.f140e.iterator();
        while (it.hasNext()) {
            ((C2125k) it.next()).d(w());
        }
        this.f140e.clear();
    }

    public final Handler c() {
        Handler handler;
        Map map = f135o;
        synchronized (map) {
            try {
                if (!map.containsKey(this.f138c)) {
                    HandlerThread handlerThread = new HandlerThread(this.f138c, 10);
                    handlerThread.start();
                    map.put(this.f138c, new Handler(handlerThread.getLooper()));
                }
                handler = (Handler) map.get(this.f138c);
            } catch (Throwable th) {
                throw th;
            }
        }
        return handler;
    }

    public final IInterface e() {
        return this.f149n;
    }

    public final void t(A a6, C2125k c2125k) {
        c().post(new D(this, a6.c(), c2125k, a6));
    }

    final /* synthetic */ void u(C2125k c2125k, AbstractC2124j abstractC2124j) {
        synchronized (this.f141f) {
            this.f140e.remove(c2125k);
        }
    }

    public final void v(C2125k c2125k) {
        synchronized (this.f141f) {
            this.f140e.remove(c2125k);
        }
        c().post(new E(this));
    }
}
