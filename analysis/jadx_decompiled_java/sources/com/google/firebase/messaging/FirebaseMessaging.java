package com.google.firebase.messaging;

import android.app.Application;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.Keep;
import c2.AbstractC0733p;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import com.facebook.react.uimanager.events.PointerEventHelper;
import com.google.firebase.messaging.FirebaseMessaging;
import com.google.firebase.messaging.Z;
import com.google.firebase.messaging.d0;
import h2.ThreadFactoryC1517a;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import o3.C1746a;
import q3.InterfaceC1851a;
import r3.InterfaceC1868b;
import s3.InterfaceC1894e;
import y2.AbstractC2124j;
import y2.AbstractC2127m;
import y2.C2125k;
import y2.InterfaceC2121g;
import y2.InterfaceC2123i;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class FirebaseMessaging {

    /* renamed from: m, reason: collision with root package name */
    private static d0 f13706m;

    /* renamed from: o, reason: collision with root package name */
    static ScheduledExecutorService f13708o;

    /* renamed from: a, reason: collision with root package name */
    private final com.google.firebase.f f13709a;

    /* renamed from: b, reason: collision with root package name */
    private final Context f13710b;

    /* renamed from: c, reason: collision with root package name */
    private final H f13711c;

    /* renamed from: d, reason: collision with root package name */
    private final Z f13712d;

    /* renamed from: e, reason: collision with root package name */
    private final a f13713e;

    /* renamed from: f, reason: collision with root package name */
    private final Executor f13714f;

    /* renamed from: g, reason: collision with root package name */
    private final Executor f13715g;

    /* renamed from: h, reason: collision with root package name */
    private final AbstractC2124j f13716h;

    /* renamed from: i, reason: collision with root package name */
    private final M f13717i;

    /* renamed from: j, reason: collision with root package name */
    private boolean f13718j;

    /* renamed from: k, reason: collision with root package name */
    private final Application.ActivityLifecycleCallbacks f13719k;

    /* renamed from: l, reason: collision with root package name */
    private static final long f13705l = TimeUnit.HOURS.toSeconds(8);

    /* renamed from: n, reason: collision with root package name */
    static InterfaceC1868b f13707n = new InterfaceC1868b() { // from class: com.google.firebase.messaging.r
        @Override // r3.InterfaceC1868b
        public final Object get() {
            return FirebaseMessaging.f();
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class a {

        /* renamed from: a, reason: collision with root package name */
        private final o3.d f13720a;

        /* renamed from: b, reason: collision with root package name */
        private boolean f13721b;

        /* renamed from: c, reason: collision with root package name */
        private o3.b f13722c;

        /* renamed from: d, reason: collision with root package name */
        private Boolean f13723d;

        a(o3.d dVar) {
            this.f13720a = dVar;
        }

        public static /* synthetic */ void a(a aVar, C1746a c1746a) {
            if (aVar.c()) {
                FirebaseMessaging.this.M();
            }
        }

        private Boolean d() {
            ApplicationInfo applicationInfo;
            Bundle bundle;
            Context contextM = FirebaseMessaging.this.f13709a.m();
            SharedPreferences sharedPreferences = contextM.getSharedPreferences("com.google.firebase.messaging", 0);
            if (sharedPreferences.contains("auto_init")) {
                return Boolean.valueOf(sharedPreferences.getBoolean("auto_init", false));
            }
            try {
                PackageManager packageManager = contextM.getPackageManager();
                if (packageManager == null || (applicationInfo = packageManager.getApplicationInfo(contextM.getPackageName(), IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT)) == null || (bundle = applicationInfo.metaData) == null || !bundle.containsKey("firebase_messaging_auto_init_enabled")) {
                    return null;
                }
                return Boolean.valueOf(applicationInfo.metaData.getBoolean("firebase_messaging_auto_init_enabled"));
            } catch (PackageManager.NameNotFoundException unused) {
                return null;
            }
        }

        synchronized void b() {
            try {
                if (this.f13721b) {
                    return;
                }
                Boolean boolD = d();
                this.f13723d = boolD;
                if (boolD == null) {
                    o3.b bVar = new o3.b() { // from class: com.google.firebase.messaging.E
                        @Override // o3.b
                        public final void a(C1746a c1746a) {
                            FirebaseMessaging.a.a(this.f13703a, c1746a);
                        }
                    };
                    this.f13722c = bVar;
                    this.f13720a.b(com.google.firebase.b.class, bVar);
                }
                this.f13721b = true;
            } catch (Throwable th) {
                throw th;
            }
        }

        synchronized boolean c() {
            Boolean bool;
            try {
                b();
                bool = this.f13723d;
            } catch (Throwable th) {
                throw th;
            }
            return bool != null ? bool.booleanValue() : FirebaseMessaging.this.f13709a.x();
        }

        synchronized void e(boolean z6) {
            try {
                b();
                o3.b bVar = this.f13722c;
                if (bVar != null) {
                    this.f13720a.c(com.google.firebase.b.class, bVar);
                    this.f13722c = null;
                }
                SharedPreferences.Editor editorEdit = FirebaseMessaging.this.f13709a.m().getSharedPreferences("com.google.firebase.messaging", 0).edit();
                editorEdit.putBoolean("auto_init", z6);
                editorEdit.apply();
                if (z6) {
                    FirebaseMessaging.this.M();
                }
                this.f13723d = Boolean.valueOf(z6);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    FirebaseMessaging(com.google.firebase.f fVar, InterfaceC1851a interfaceC1851a, InterfaceC1868b interfaceC1868b, InterfaceC1868b interfaceC1868b2, InterfaceC1894e interfaceC1894e, InterfaceC1868b interfaceC1868b3, o3.d dVar) {
        this(fVar, interfaceC1851a, interfaceC1868b, interfaceC1868b2, interfaceC1894e, interfaceC1868b3, dVar, new M(fVar.m()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A() {
        T.c(this.f13710b);
        V.f(this.f13710b, this.f13711c, K());
        if (K()) {
            z();
        }
    }

    private void B(String str) {
        if ("[DEFAULT]".equals(this.f13709a.q())) {
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "Invoking onNewToken for app: " + this.f13709a.q());
            }
            Intent intent = new Intent("com.google.firebase.messaging.NEW_TOKEN");
            intent.putExtra("token", str);
            new C1331n(this.f13710b).g(intent);
        }
    }

    private boolean K() {
        T.c(this.f13710b);
        if (!T.d(this.f13710b)) {
            return false;
        }
        if (this.f13709a.k(G2.a.class) != null) {
            return true;
        }
        return L.a() && f13707n != null;
    }

    private synchronized void L() {
        if (!this.f13718j) {
            O(0L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void M() {
        if (P(x())) {
            L();
        }
    }

    public static /* synthetic */ AbstractC2124j b(FirebaseMessaging firebaseMessaging, String str, d0.a aVar, String str2) {
        u(firebaseMessaging.f13710b).g(firebaseMessaging.v(), str, str2, firebaseMessaging.f13717i.a());
        if (aVar == null || !str2.equals(aVar.f13828a)) {
            firebaseMessaging.B(str2);
        }
        return AbstractC2127m.e(str2);
    }

    public static /* synthetic */ void c(FirebaseMessaging firebaseMessaging) {
        if (firebaseMessaging.C()) {
            firebaseMessaging.M();
        }
    }

    public static /* synthetic */ void d(FirebaseMessaging firebaseMessaging, C2125k c2125k) {
        firebaseMessaging.getClass();
        try {
            c2125k.c(firebaseMessaging.o());
        } catch (Exception e6) {
            c2125k.b(e6);
        }
    }

    public static /* synthetic */ E1.j f() {
        return null;
    }

    @Keep
    static synchronized FirebaseMessaging getInstance(com.google.firebase.f fVar) {
        FirebaseMessaging firebaseMessaging;
        firebaseMessaging = (FirebaseMessaging) fVar.k(FirebaseMessaging.class);
        AbstractC0733p.m(firebaseMessaging, "Firebase Messaging component is not present");
        return firebaseMessaging;
    }

    public static /* synthetic */ void h(FirebaseMessaging firebaseMessaging, Y1.a aVar) {
        firebaseMessaging.getClass();
        if (aVar != null) {
            L.y(aVar.d());
            firebaseMessaging.z();
        }
    }

    public static /* synthetic */ void j(FirebaseMessaging firebaseMessaging, i0 i0Var) {
        if (firebaseMessaging.C()) {
            i0Var.p();
        }
    }

    public static /* synthetic */ void l(FirebaseMessaging firebaseMessaging, C2125k c2125k) {
        firebaseMessaging.getClass();
        try {
            AbstractC2127m.a(firebaseMessaging.f13711c.c());
            u(firebaseMessaging.f13710b).d(firebaseMessaging.v(), M.c(firebaseMessaging.f13709a));
            c2125k.c(null);
        } catch (Exception e6) {
            c2125k.b(e6);
        }
    }

    public static synchronized FirebaseMessaging t() {
        return getInstance(com.google.firebase.f.o());
    }

    private static synchronized d0 u(Context context) {
        try {
            if (f13706m == null) {
                f13706m = new d0(context);
            }
        } catch (Throwable th) {
            throw th;
        }
        return f13706m;
    }

    private String v() {
        return "[DEFAULT]".equals(this.f13709a.q()) ? PointerEventHelper.POINTER_TYPE_UNKNOWN : this.f13709a.s();
    }

    public static E1.j y() {
        return (E1.j) f13707n.get();
    }

    private void z() {
        this.f13711c.f().f(this.f13714f, new InterfaceC2121g() { // from class: com.google.firebase.messaging.D
            @Override // y2.InterfaceC2121g
            public final void a(Object obj) {
                FirebaseMessaging.h(this.f13702a, (Y1.a) obj);
            }
        });
    }

    public boolean C() {
        return this.f13713e.c();
    }

    boolean D() {
        return this.f13717i.g();
    }

    public boolean E() {
        return T.d(this.f13710b);
    }

    public void F(W w6) {
        if (TextUtils.isEmpty(w6.t())) {
            throw new IllegalArgumentException("Missing 'to'");
        }
        Intent intent = new Intent("com.google.android.gcm.intent.SEND");
        Intent intent2 = new Intent();
        intent2.setPackage("com.google.example.invalidpackage");
        intent.putExtra("app", PendingIntent.getBroadcast(this.f13710b, 0, intent2, 67108864));
        intent.setPackage("com.google.android.gms");
        w6.w(intent);
        this.f13710b.sendOrderedBroadcast(intent, "com.google.android.gtalkservice.permission.GTALK_SERVICE");
    }

    public void G(boolean z6) {
        this.f13713e.e(z6);
    }

    public void H(boolean z6) {
        L.B(z6);
        V.f(this.f13710b, this.f13711c, K());
    }

    public AbstractC2124j I(boolean z6) {
        return T.e(this.f13714f, this.f13710b, z6).f(new androidx.privacysandbox.ads.adservices.measurement.k(), new InterfaceC2121g() { // from class: com.google.firebase.messaging.v
            @Override // y2.InterfaceC2121g
            public final void a(Object obj) {
                FirebaseMessaging firebaseMessaging = this.f13919a;
                V.f(firebaseMessaging.f13710b, firebaseMessaging.f13711c, firebaseMessaging.K());
            }
        });
    }

    synchronized void J(boolean z6) {
        this.f13718j = z6;
    }

    public AbstractC2124j N(final String str) {
        return this.f13716h.p(new InterfaceC2123i() { // from class: com.google.firebase.messaging.C
            @Override // y2.InterfaceC2123i
            public final AbstractC2124j a(Object obj) {
                return ((i0) obj).q(str);
            }
        });
    }

    synchronized void O(long j6) {
        r(new e0(this, Math.min(Math.max(30L, 2 * j6), f13705l)), j6);
        this.f13718j = true;
    }

    boolean P(d0.a aVar) {
        return aVar == null || aVar.b(this.f13717i.a());
    }

    public AbstractC2124j Q(final String str) {
        return this.f13716h.p(new InterfaceC2123i() { // from class: com.google.firebase.messaging.s
            @Override // y2.InterfaceC2123i
            public final AbstractC2124j a(Object obj) {
                return ((i0) obj).t(str);
            }
        });
    }

    String o() throws IOException {
        final d0.a aVarX = x();
        if (!P(aVarX)) {
            return aVarX.f13828a;
        }
        final String strC = M.c(this.f13709a);
        try {
            return (String) AbstractC2127m.a(this.f13712d.b(strC, new Z.a() { // from class: com.google.firebase.messaging.t
                @Override // com.google.firebase.messaging.Z.a
                public final AbstractC2124j start() {
                    FirebaseMessaging firebaseMessaging = this.f13913a;
                    return firebaseMessaging.f13711c.g().o(firebaseMessaging.f13715g, new InterfaceC2123i() { // from class: com.google.firebase.messaging.u
                        @Override // y2.InterfaceC2123i
                        public final AbstractC2124j a(Object obj) {
                            return FirebaseMessaging.b(firebaseMessaging, str, aVar, (String) obj);
                        }
                    });
                }
            }));
        } catch (InterruptedException | ExecutionException e6) {
            throw new IOException(e6);
        }
    }

    public AbstractC2124j p() {
        if (x() == null) {
            return AbstractC2127m.e(null);
        }
        final C2125k c2125k = new C2125k();
        AbstractC1332o.e().execute(new Runnable() { // from class: com.google.firebase.messaging.x
            @Override // java.lang.Runnable
            public final void run() {
                FirebaseMessaging.l(this.f13922m, c2125k);
            }
        });
        return c2125k.a();
    }

    public boolean q() {
        return L.a();
    }

    void r(Runnable runnable, long j6) {
        synchronized (FirebaseMessaging.class) {
            try {
                if (f13708o == null) {
                    f13708o = new ScheduledThreadPoolExecutor(1, new ThreadFactoryC1517a("TAG"));
                }
                f13708o.schedule(runnable, j6, TimeUnit.SECONDS);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    Context s() {
        return this.f13710b;
    }

    public AbstractC2124j w() {
        final C2125k c2125k = new C2125k();
        this.f13714f.execute(new Runnable() { // from class: com.google.firebase.messaging.w
            @Override // java.lang.Runnable
            public final void run() {
                FirebaseMessaging.d(this.f13920m, c2125k);
            }
        });
        return c2125k.a();
    }

    d0.a x() {
        return u(this.f13710b).e(v(), M.c(this.f13709a));
    }

    FirebaseMessaging(com.google.firebase.f fVar, InterfaceC1851a interfaceC1851a, InterfaceC1868b interfaceC1868b, InterfaceC1868b interfaceC1868b2, InterfaceC1894e interfaceC1894e, InterfaceC1868b interfaceC1868b3, o3.d dVar, M m6) {
        this(fVar, interfaceC1851a, interfaceC1868b3, dVar, m6, new H(fVar, m6, interfaceC1868b, interfaceC1868b2, interfaceC1894e), AbstractC1332o.f(), AbstractC1332o.c(), AbstractC1332o.b());
    }

    FirebaseMessaging(com.google.firebase.f fVar, InterfaceC1851a interfaceC1851a, InterfaceC1868b interfaceC1868b, o3.d dVar, M m6, H h6, Executor executor, Executor executor2, Executor executor3) {
        this.f13718j = false;
        f13707n = interfaceC1868b;
        this.f13709a = fVar;
        this.f13713e = new a(dVar);
        Context contextM = fVar.m();
        this.f13710b = contextM;
        C1334q c1334q = new C1334q();
        this.f13719k = c1334q;
        this.f13717i = m6;
        this.f13711c = h6;
        this.f13712d = new Z(executor);
        this.f13714f = executor2;
        this.f13715g = executor3;
        Context contextM2 = fVar.m();
        if (contextM2 instanceof Application) {
            ((Application) contextM2).registerActivityLifecycleCallbacks(c1334q);
        } else {
            Log.w("FirebaseMessaging", "Context " + contextM2 + " was not an application, can't register for lifecycle callbacks. Some notification events may be dropped as a result.");
        }
        if (interfaceC1851a != null) {
            interfaceC1851a.a(new InterfaceC1851a.InterfaceC0254a() { // from class: com.google.firebase.messaging.y
            });
        }
        executor2.execute(new Runnable() { // from class: com.google.firebase.messaging.z
            @Override // java.lang.Runnable
            public final void run() {
                FirebaseMessaging.c(this.f13925m);
            }
        });
        AbstractC2124j abstractC2124jF = i0.f(this, m6, h6, contextM, AbstractC1332o.g());
        this.f13716h = abstractC2124jF;
        abstractC2124jF.f(executor2, new InterfaceC2121g() { // from class: com.google.firebase.messaging.A
            @Override // y2.InterfaceC2121g
            public final void a(Object obj) {
                FirebaseMessaging.j(this.f13699a, (i0) obj);
            }
        });
        executor2.execute(new Runnable() { // from class: com.google.firebase.messaging.B
            @Override // java.lang.Runnable
            public final void run() {
                this.f13700m.A();
            }
        });
    }
}
