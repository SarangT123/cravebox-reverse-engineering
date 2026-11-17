package S1;

import Z1.C0469k;
import Z1.ServiceConnectionC0459a;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import c2.AbstractC0733p;
import com.facebook.react.uimanager.events.PointerEventHelper;
import com.google.android.gms.common.GooglePlayServicesNotAvailableException;
import g2.C1482b;
import java.io.IOException;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;
import l2.AbstractBinderC1661e;
import l2.InterfaceC1662f;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    ServiceConnectionC0459a f4378a;

    /* renamed from: b, reason: collision with root package name */
    InterfaceC1662f f4379b;

    /* renamed from: c, reason: collision with root package name */
    boolean f4380c;

    /* renamed from: d, reason: collision with root package name */
    final Object f4381d = new Object();

    /* renamed from: e, reason: collision with root package name */
    c f4382e;

    /* renamed from: f, reason: collision with root package name */
    private final Context f4383f;

    /* renamed from: g, reason: collision with root package name */
    final long f4384g;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: S1.a$a, reason: collision with other inner class name */
    public static final class C0089a {

        /* renamed from: a, reason: collision with root package name */
        private final String f4385a;

        /* renamed from: b, reason: collision with root package name */
        private final boolean f4386b;

        public C0089a(String str, boolean z6) {
            this.f4385a = str;
            this.f4386b = z6;
        }

        public String a() {
            return this.f4385a;
        }

        public boolean b() {
            return this.f4386b;
        }

        public String toString() {
            String str = this.f4385a;
            boolean z6 = this.f4386b;
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 7);
            sb.append("{");
            sb.append(str);
            sb.append("}");
            sb.append(z6);
            return sb.toString();
        }
    }

    public a(Context context, long j6, boolean z6, boolean z7) {
        Context applicationContext;
        AbstractC0733p.l(context);
        if (z6 && (applicationContext = context.getApplicationContext()) != null) {
            context = applicationContext;
        }
        this.f4383f = context;
        this.f4380c = false;
        this.f4384g = j6;
    }

    public static C0089a a(Context context) {
        a aVar = new a(context, -1L, true, false);
        try {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            aVar.d(false);
            C0089a c0089aF = aVar.f(-1);
            aVar.e(c0089aF, true, 0.0f, SystemClock.elapsedRealtime() - jElapsedRealtime, PointerEventHelper.POINTER_TYPE_UNKNOWN, null);
            return c0089aF;
        } finally {
        }
    }

    private final C0089a f(int i6) {
        C0089a c0089a;
        AbstractC0733p.k("Calling this from your main thread can lead to deadlock");
        synchronized (this) {
            try {
                if (!this.f4380c) {
                    synchronized (this.f4381d) {
                        c cVar = this.f4382e;
                        if (cVar == null || !cVar.f4391p) {
                            throw new IOException("AdvertisingIdClient is not connected.");
                        }
                    }
                    try {
                        d(false);
                        if (!this.f4380c) {
                            throw new IOException("AdvertisingIdClient cannot reconnect.");
                        }
                    } catch (Exception e6) {
                        throw new IOException("AdvertisingIdClient cannot reconnect.", e6);
                    }
                }
                AbstractC0733p.l(this.f4378a);
                AbstractC0733p.l(this.f4379b);
                try {
                    c0089a = new C0089a(this.f4379b.c(), this.f4379b.q(true));
                } catch (RemoteException e7) {
                    Log.i("AdvertisingIdClient", "GMS remote exception ", e7);
                    throw new IOException("Remote exception");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        g();
        return c0089a;
    }

    private final void g() {
        synchronized (this.f4381d) {
            c cVar = this.f4382e;
            if (cVar != null) {
                cVar.f4390o.countDown();
                try {
                    this.f4382e.join();
                } catch (InterruptedException unused) {
                }
            }
            long j6 = this.f4384g;
            if (j6 > 0) {
                this.f4382e = new c(this, j6);
            }
        }
    }

    public final void c() {
        AbstractC0733p.k("Calling this from your main thread can lead to deadlock");
        synchronized (this) {
            try {
                if (this.f4383f == null || this.f4378a == null) {
                    return;
                }
                try {
                    if (this.f4380c) {
                        C1482b.b().c(this.f4383f, this.f4378a);
                    }
                } catch (Throwable th) {
                    Log.i("AdvertisingIdClient", "AdvertisingIdClient unbindService failed.", th);
                }
                this.f4380c = false;
                this.f4379b = null;
                this.f4378a = null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    protected final void d(boolean z6) {
        AbstractC0733p.k("Calling this from your main thread can lead to deadlock");
        synchronized (this) {
            try {
                if (this.f4380c) {
                    c();
                }
                Context context = this.f4383f;
                try {
                    context.getPackageManager().getPackageInfo("com.android.vending", 0);
                    int iH = C0469k.f().h(context, 12451000);
                    if (iH != 0 && iH != 2) {
                        throw new IOException("Google Play services not available");
                    }
                    ServiceConnectionC0459a serviceConnectionC0459a = new ServiceConnectionC0459a();
                    Intent intent = new Intent("com.google.android.gms.ads.identifier.service.START");
                    intent.setPackage("com.google.android.gms");
                    try {
                        if (!C1482b.b().a(context, intent, serviceConnectionC0459a, 1)) {
                            throw new IOException("Connection failure");
                        }
                        this.f4378a = serviceConnectionC0459a;
                        try {
                            this.f4379b = AbstractBinderC1661e.a(serviceConnectionC0459a.a(10000L, TimeUnit.MILLISECONDS));
                            this.f4380c = true;
                            if (z6) {
                                g();
                            }
                        } catch (InterruptedException unused) {
                            throw new IOException("Interrupted exception");
                        } catch (Throwable th) {
                            throw new IOException(th);
                        }
                    } finally {
                        IOException iOException = new IOException(th);
                    }
                } catch (PackageManager.NameNotFoundException unused2) {
                    throw new GooglePlayServicesNotAvailableException(9);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    final boolean e(C0089a c0089a, boolean z6, float f6, long j6, String str, Throwable th) {
        if (Math.random() > 0.0d) {
            return false;
        }
        HashMap map = new HashMap();
        map.put("app_context", "1");
        if (c0089a != null) {
            map.put("limit_ad_tracking", true != c0089a.b() ? "0" : "1");
            String strA = c0089a.a();
            if (strA != null) {
                map.put("ad_id_size", Integer.toString(strA.length()));
            }
        }
        if (th != null) {
            map.put("error", th.getClass().getName());
        }
        map.put("tag", "AdvertisingIdClient");
        map.put("time_spent", Long.toString(j6));
        new b(this, map).start();
        return true;
    }

    protected final void finalize() throws Throwable {
        c();
        super.finalize();
    }

    public static void b(boolean z6) {
    }
}
