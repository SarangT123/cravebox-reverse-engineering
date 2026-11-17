package androidx.appcompat.app;

import android.app.Activity;
import android.app.Dialog;
import android.app.LocaleManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.LocaleList;
import android.util.Log;
import android.view.MenuInflater;
import android.view.View;
import android.view.ViewGroup;
import android.window.OnBackInvokedDispatcher;
import androidx.appcompat.app.g;
import androidx.appcompat.view.b;
import androidx.appcompat.widget.Toolbar;
import java.lang.ref.WeakReference;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.Queue;
import java.util.concurrent.Executor;
import m.C1680b;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class g {

    /* renamed from: m, reason: collision with root package name */
    static c f6815m = new c(new d());

    /* renamed from: n, reason: collision with root package name */
    private static int f6816n = -100;

    /* renamed from: o, reason: collision with root package name */
    private static androidx.core.os.g f6817o = null;

    /* renamed from: p, reason: collision with root package name */
    private static androidx.core.os.g f6818p = null;

    /* renamed from: q, reason: collision with root package name */
    private static Boolean f6819q = null;

    /* renamed from: r, reason: collision with root package name */
    private static boolean f6820r = false;

    /* renamed from: s, reason: collision with root package name */
    private static final C1680b f6821s = new C1680b();

    /* renamed from: t, reason: collision with root package name */
    private static final Object f6822t = new Object();

    /* renamed from: u, reason: collision with root package name */
    private static final Object f6823u = new Object();

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static class a {
        static LocaleList a(String str) {
            return LocaleList.forLanguageTags(str);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static class b {
        static LocaleList a(Object obj) {
            return ((LocaleManager) obj).getApplicationLocales();
        }

        static void b(Object obj, LocaleList localeList) {
            ((LocaleManager) obj).setApplicationLocales(localeList);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static class c implements Executor {

        /* renamed from: m, reason: collision with root package name */
        private final Object f6824m = new Object();

        /* renamed from: n, reason: collision with root package name */
        final Queue f6825n = new ArrayDeque();

        /* renamed from: o, reason: collision with root package name */
        final Executor f6826o;

        /* renamed from: p, reason: collision with root package name */
        Runnable f6827p;

        c(Executor executor) {
            this.f6826o = executor;
        }

        public static /* synthetic */ void a(c cVar, Runnable runnable) {
            cVar.getClass();
            try {
                runnable.run();
            } finally {
                cVar.b();
            }
        }

        protected void b() {
            synchronized (this.f6824m) {
                try {
                    Runnable runnable = (Runnable) this.f6825n.poll();
                    this.f6827p = runnable;
                    if (runnable != null) {
                        this.f6826o.execute(runnable);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // java.util.concurrent.Executor
        public void execute(final Runnable runnable) {
            synchronized (this.f6824m) {
                try {
                    this.f6825n.add(new Runnable() { // from class: androidx.appcompat.app.h
                        @Override // java.lang.Runnable
                        public final void run() {
                            g.c.a(this.f6828m, runnable);
                        }
                    });
                    if (this.f6827p == null) {
                        b();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static class d implements Executor {
        d() {
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            new Thread(runnable).start();
        }
    }

    g() {
    }

    static void G(g gVar) {
        synchronized (f6822t) {
            H(gVar);
        }
    }

    private static void H(g gVar) {
        synchronized (f6822t) {
            try {
                Iterator it = f6821s.iterator();
                while (it.hasNext()) {
                    g gVar2 = (g) ((WeakReference) it.next()).get();
                    if (gVar2 == gVar || gVar2 == null) {
                        it.remove();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void M(int i6) {
        if (i6 != -1 && i6 != 0 && i6 != 1 && i6 != 2 && i6 != 3) {
            Log.d("AppCompatDelegate", "setDefaultNightMode() called with an unknown mode");
        } else if (f6816n != i6) {
            f6816n = i6;
            g();
        }
    }

    static void S(Context context) {
        if (Build.VERSION.SDK_INT >= 33) {
            ComponentName componentName = new ComponentName(context, "androidx.appcompat.app.AppLocalesMetadataHolderService");
            if (context.getPackageManager().getComponentEnabledSetting(componentName) != 1) {
                if (m().e()) {
                    String strB = androidx.core.app.e.b(context);
                    Object systemService = context.getSystemService("locale");
                    if (systemService != null) {
                        b.b(systemService, a.a(strB));
                    }
                }
                context.getPackageManager().setComponentEnabledSetting(componentName, 1, 1);
            }
        }
    }

    static void T(final Context context) {
        if (x(context)) {
            if (Build.VERSION.SDK_INT >= 33) {
                if (f6820r) {
                    return;
                }
                f6815m.execute(new Runnable() { // from class: androidx.appcompat.app.f
                    @Override // java.lang.Runnable
                    public final void run() {
                        g.c(context);
                    }
                });
                return;
            }
            synchronized (f6823u) {
                try {
                    androidx.core.os.g gVar = f6817o;
                    if (gVar == null) {
                        if (f6818p == null) {
                            f6818p = androidx.core.os.g.b(androidx.core.app.e.b(context));
                        }
                        if (f6818p.e()) {
                        } else {
                            f6817o = f6818p;
                        }
                    } else if (!gVar.equals(f6818p)) {
                        androidx.core.os.g gVar2 = f6817o;
                        f6818p = gVar2;
                        androidx.core.app.e.a(context, gVar2.g());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public static /* synthetic */ void c(Context context) {
        S(context);
        f6820r = true;
    }

    static void d(g gVar) {
        synchronized (f6822t) {
            H(gVar);
            f6821s.add(new WeakReference(gVar));
        }
    }

    private static void g() {
        synchronized (f6822t) {
            try {
                Iterator it = f6821s.iterator();
                while (it.hasNext()) {
                    g gVar = (g) ((WeakReference) it.next()).get();
                    if (gVar != null) {
                        gVar.f();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static g j(Activity activity, e eVar) {
        return new i(activity, eVar);
    }

    public static g k(Dialog dialog, e eVar) {
        return new i(dialog, eVar);
    }

    public static androidx.core.os.g m() {
        if (Build.VERSION.SDK_INT >= 33) {
            Object objR = r();
            if (objR != null) {
                return androidx.core.os.g.i(b.a(objR));
            }
        } else {
            androidx.core.os.g gVar = f6817o;
            if (gVar != null) {
                return gVar;
            }
        }
        return androidx.core.os.g.d();
    }

    public static int o() {
        return f6816n;
    }

    static Object r() {
        Context contextN;
        Iterator it = f6821s.iterator();
        while (it.hasNext()) {
            g gVar = (g) ((WeakReference) it.next()).get();
            if (gVar != null && (contextN = gVar.n()) != null) {
                return contextN.getSystemService("locale");
            }
        }
        return null;
    }

    static androidx.core.os.g t() {
        return f6817o;
    }

    static boolean x(Context context) {
        if (f6819q == null) {
            try {
                Bundle bundle = u.a(context).metaData;
                if (bundle != null) {
                    f6819q = Boolean.valueOf(bundle.getBoolean("autoStoreLocales"));
                }
            } catch (PackageManager.NameNotFoundException unused) {
                Log.d("AppCompatDelegate", "Checking for metadata for AppLocalesMetadataHolderService : Service not found");
                f6819q = Boolean.FALSE;
            }
        }
        return f6819q.booleanValue();
    }

    public abstract void A();

    public abstract void B(Bundle bundle);

    public abstract void C();

    public abstract void D(Bundle bundle);

    public abstract void E();

    public abstract void F();

    public abstract boolean I(int i6);

    public abstract void J(int i6);

    public abstract void K(View view);

    public abstract void L(View view, ViewGroup.LayoutParams layoutParams);

    public abstract void O(Toolbar toolbar);

    public abstract void P(int i6);

    public abstract void Q(CharSequence charSequence);

    public abstract androidx.appcompat.view.b R(b.a aVar);

    public abstract void e(View view, ViewGroup.LayoutParams layoutParams);

    public abstract boolean f();

    public Context i(Context context) {
        h(context);
        return context;
    }

    public abstract View l(int i6);

    public abstract Context n();

    public abstract InterfaceC0519b p();

    public abstract int q();

    public abstract MenuInflater s();

    public abstract AbstractC0518a u();

    public abstract void v();

    public abstract void w();

    public abstract void y(Configuration configuration);

    public abstract void z(Bundle bundle);

    public void N(OnBackInvokedDispatcher onBackInvokedDispatcher) {
    }

    public void h(Context context) {
    }
}
