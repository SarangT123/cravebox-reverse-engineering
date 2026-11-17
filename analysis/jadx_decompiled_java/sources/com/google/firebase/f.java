package com.google.firebase;

import Q2.n;
import Q2.t;
import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.text.TextUtils;
import android.util.Log;
import b2.ComponentCallbacks2C0667c;
import c2.AbstractC0731n;
import c2.AbstractC0733p;
import com.facebook.react.devsupport.StackTraceHelper;
import com.facebook.react.uimanager.events.PointerEventHelper;
import com.google.android.gms.common.util.o;
import com.google.firebase.components.ComponentDiscoveryService;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import com.google.firebase.provider.FirebaseInitProvider;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import m.C1679a;
import r3.InterfaceC1868b;
import w3.C2032a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class f {

    /* renamed from: k, reason: collision with root package name */
    private static final Object f13633k = new Object();

    /* renamed from: l, reason: collision with root package name */
    static final Map f13634l = new C1679a();

    /* renamed from: a, reason: collision with root package name */
    private final Context f13635a;

    /* renamed from: b, reason: collision with root package name */
    private final String f13636b;

    /* renamed from: c, reason: collision with root package name */
    private final m f13637c;

    /* renamed from: d, reason: collision with root package name */
    private final Q2.n f13638d;

    /* renamed from: g, reason: collision with root package name */
    private final t f13641g;

    /* renamed from: h, reason: collision with root package name */
    private final InterfaceC1868b f13642h;

    /* renamed from: e, reason: collision with root package name */
    private final AtomicBoolean f13639e = new AtomicBoolean(false);

    /* renamed from: f, reason: collision with root package name */
    private final AtomicBoolean f13640f = new AtomicBoolean();

    /* renamed from: i, reason: collision with root package name */
    private final List f13643i = new CopyOnWriteArrayList();

    /* renamed from: j, reason: collision with root package name */
    private final List f13644j = new CopyOnWriteArrayList();

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public interface a {
        void a(boolean z6);
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private static class b implements ComponentCallbacks2C0667c.a {

        /* renamed from: a, reason: collision with root package name */
        private static AtomicReference f13645a = new AtomicReference();

        private b() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void c(Context context) {
            if (com.google.android.gms.common.util.l.a() && (context.getApplicationContext() instanceof Application)) {
                Application application = (Application) context.getApplicationContext();
                if (f13645a.get() == null) {
                    b bVar = new b();
                    if (com.facebook.jni.a.a(f13645a, null, bVar)) {
                        ComponentCallbacks2C0667c.c(application);
                        ComponentCallbacks2C0667c.b().a(bVar);
                    }
                }
            }
        }

        @Override // b2.ComponentCallbacks2C0667c.a
        public void a(boolean z6) {
            synchronized (f.f13633k) {
                try {
                    ArrayList arrayList = new ArrayList(f.f13634l.values());
                    int size = arrayList.size();
                    int i6 = 0;
                    while (i6 < size) {
                        Object obj = arrayList.get(i6);
                        i6++;
                        f fVar = (f) obj;
                        if (fVar.f13639e.get()) {
                            fVar.A(z6);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private static class c extends BroadcastReceiver {

        /* renamed from: b, reason: collision with root package name */
        private static AtomicReference f13646b = new AtomicReference();

        /* renamed from: a, reason: collision with root package name */
        private final Context f13647a;

        public c(Context context) {
            this.f13647a = context;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void b(Context context) {
            if (f13646b.get() == null) {
                c cVar = new c(context);
                if (com.facebook.jni.a.a(f13646b, null, cVar)) {
                    context.registerReceiver(cVar, new IntentFilter("android.intent.action.USER_UNLOCKED"));
                }
            }
        }

        public void c() {
            this.f13647a.unregisterReceiver(this);
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            synchronized (f.f13633k) {
                try {
                    Iterator it = f.f13634l.values().iterator();
                    while (it.hasNext()) {
                        ((f) it.next()).t();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            c();
        }
    }

    protected f(final Context context, String str, m mVar) {
        this.f13635a = (Context) AbstractC0733p.l(context);
        this.f13636b = AbstractC0733p.f(str);
        this.f13637c = (m) AbstractC0733p.l(mVar);
        n nVarB = FirebaseInitProvider.b();
        I3.c.b("Firebase");
        I3.c.b("ComponentDiscovery");
        List listB = Q2.f.c(context, ComponentDiscoveryService.class).b();
        I3.c.a();
        I3.c.b("Runtime");
        n.b bVarF = Q2.n.m(R2.l.INSTANCE).d(listB).c(new FirebaseCommonRegistrar()).c(new ExecutorsRegistrar()).b(Q2.c.q(context, Context.class, new Class[0])).b(Q2.c.q(this, f.class, new Class[0])).b(Q2.c.q(mVar, m.class, new Class[0])).f(new I3.b());
        if (androidx.core.os.m.a(context) && FirebaseInitProvider.c()) {
            bVarF.b(Q2.c.q(nVarB, n.class, new Class[0]));
        }
        Q2.n nVarE = bVarF.e();
        this.f13638d = nVarE;
        I3.c.a();
        this.f13641g = new t(new InterfaceC1868b() { // from class: com.google.firebase.d
            @Override // r3.InterfaceC1868b
            public final Object get() {
                return f.b(this.f13630a, context);
            }
        });
        this.f13642h = nVarE.c(p3.f.class);
        g(new a() { // from class: com.google.firebase.e
            @Override // com.google.firebase.f.a
            public final void a(boolean z6) {
                f.a(this.f13632a, z6);
            }
        });
        I3.c.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A(boolean z6) {
        Log.d("FirebaseApp", "Notifying background state change listeners.");
        Iterator it = this.f13643i.iterator();
        while (it.hasNext()) {
            ((a) it.next()).a(z6);
        }
    }

    private void B() {
        Iterator it = this.f13644j.iterator();
        while (it.hasNext()) {
            ((g) it.next()).a(this.f13636b, this.f13637c);
        }
    }

    public static /* synthetic */ void a(f fVar, boolean z6) {
        if (z6) {
            fVar.getClass();
        } else {
            ((p3.f) fVar.f13642h.get()).h();
        }
    }

    public static /* synthetic */ C2032a b(f fVar, Context context) {
        return new C2032a(context, fVar.s(), (o3.c) fVar.f13638d.a(o3.c.class));
    }

    private void i() {
        AbstractC0733p.p(!this.f13640f.get(), "FirebaseApp was deleted");
    }

    private static List l() {
        ArrayList arrayList = new ArrayList();
        synchronized (f13633k) {
            try {
                Iterator it = f13634l.values().iterator();
                while (it.hasNext()) {
                    arrayList.add(((f) it.next()).q());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    public static List n(Context context) {
        ArrayList arrayList;
        synchronized (f13633k) {
            arrayList = new ArrayList(f13634l.values());
        }
        return arrayList;
    }

    public static f o() {
        f fVar;
        synchronized (f13633k) {
            try {
                fVar = (f) f13634l.get("[DEFAULT]");
                if (fVar == null) {
                    throw new IllegalStateException("Default FirebaseApp is not initialized in this process " + o.a() + ". Make sure to call FirebaseApp.initializeApp(Context) first.");
                }
                ((p3.f) fVar.f13642h.get()).h();
            } catch (Throwable th) {
                throw th;
            }
        }
        return fVar;
    }

    public static f p(String str) {
        f fVar;
        String str2;
        synchronized (f13633k) {
            try {
                fVar = (f) f13634l.get(z(str));
                if (fVar == null) {
                    List listL = l();
                    if (listL.isEmpty()) {
                        str2 = PointerEventHelper.POINTER_TYPE_UNKNOWN;
                    } else {
                        str2 = "Available app names: " + TextUtils.join(", ", listL);
                    }
                    throw new IllegalStateException(String.format("FirebaseApp with name %s doesn't exist. %s", str, str2));
                }
                ((p3.f) fVar.f13642h.get()).h();
            } finally {
            }
        }
        return fVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void t() {
        if (!androidx.core.os.m.a(this.f13635a)) {
            Log.i("FirebaseApp", "Device in Direct Boot Mode: postponing initialization of Firebase APIs for app " + q());
            c.b(this.f13635a);
            return;
        }
        Log.i("FirebaseApp", "Device unlocked: initializing all Firebase APIs for app " + q());
        this.f13638d.p(y());
        ((p3.f) this.f13642h.get()).h();
    }

    public static f u(Context context) {
        synchronized (f13633k) {
            try {
                if (f13634l.containsKey("[DEFAULT]")) {
                    return o();
                }
                m mVarA = m.a(context);
                if (mVarA == null) {
                    Log.w("FirebaseApp", "Default FirebaseApp failed to initialize because no default options were found. This usually means that com.google.gms:google-services was not applied to your gradle project.");
                    return null;
                }
                return v(context, mVarA);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static f v(Context context, m mVar) {
        return w(context, mVar, "[DEFAULT]");
    }

    public static f w(Context context, m mVar, String str) {
        f fVar;
        b.c(context);
        String strZ = z(str);
        if (context.getApplicationContext() != null) {
            context = context.getApplicationContext();
        }
        synchronized (f13633k) {
            Map map = f13634l;
            AbstractC0733p.p(!map.containsKey(strZ), "FirebaseApp name " + strZ + " already exists!");
            AbstractC0733p.m(context, "Application context cannot be null.");
            fVar = new f(context, strZ, mVar);
            map.put(strZ, fVar);
        }
        fVar.t();
        return fVar;
    }

    private static String z(String str) {
        return str.trim();
    }

    public void C(boolean z6) {
        i();
        if (this.f13639e.compareAndSet(!z6, z6)) {
            boolean zD = ComponentCallbacks2C0667c.b().d();
            if (z6 && zD) {
                A(true);
            } else {
                if (z6 || !zD) {
                    return;
                }
                A(false);
            }
        }
    }

    public void D(Boolean bool) {
        i();
        ((C2032a) this.f13641g.get()).e(bool);
    }

    public boolean equals(Object obj) {
        if (obj instanceof f) {
            return this.f13636b.equals(((f) obj).q());
        }
        return false;
    }

    public void g(a aVar) {
        i();
        if (this.f13639e.get() && ComponentCallbacks2C0667c.b().d()) {
            aVar.a(true);
        }
        this.f13643i.add(aVar);
    }

    public void h(g gVar) {
        i();
        AbstractC0733p.l(gVar);
        this.f13644j.add(gVar);
    }

    public int hashCode() {
        return this.f13636b.hashCode();
    }

    public void j() {
        if (this.f13640f.compareAndSet(false, true)) {
            synchronized (f13633k) {
                f13634l.remove(this.f13636b);
            }
            B();
        }
    }

    public Object k(Class cls) {
        i();
        return this.f13638d.a(cls);
    }

    public Context m() {
        i();
        return this.f13635a;
    }

    public String q() {
        i();
        return this.f13636b;
    }

    public m r() {
        i();
        return this.f13637c;
    }

    public String s() {
        return com.google.android.gms.common.util.c.a(q().getBytes(Charset.defaultCharset())) + "+" + com.google.android.gms.common.util.c.a(r().c().getBytes(Charset.defaultCharset()));
    }

    public String toString() {
        return AbstractC0731n.c(this).a(StackTraceHelper.NAME_KEY, this.f13636b).a("options", this.f13637c).toString();
    }

    public boolean x() {
        i();
        return ((C2032a) this.f13641g.get()).b();
    }

    public boolean y() {
        return "[DEFAULT]".equals(q());
    }
}
