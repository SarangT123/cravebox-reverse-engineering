package androidx.core.app;

import android.app.Activity;
import android.app.Application;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.util.Log;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
abstract class d {

    /* renamed from: a, reason: collision with root package name */
    protected static final Class f7825a;

    /* renamed from: b, reason: collision with root package name */
    protected static final Field f7826b;

    /* renamed from: c, reason: collision with root package name */
    protected static final Field f7827c;

    /* renamed from: d, reason: collision with root package name */
    protected static final Method f7828d;

    /* renamed from: e, reason: collision with root package name */
    protected static final Method f7829e;

    /* renamed from: f, reason: collision with root package name */
    protected static final Method f7830f;

    /* renamed from: g, reason: collision with root package name */
    private static final Handler f7831g = new Handler(Looper.getMainLooper());

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class a implements Runnable {

        /* renamed from: m, reason: collision with root package name */
        final /* synthetic */ C0149d f7832m;

        /* renamed from: n, reason: collision with root package name */
        final /* synthetic */ Object f7833n;

        a(C0149d c0149d, Object obj) {
            this.f7832m = c0149d;
            this.f7833n = obj;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f7832m.f7838m = this.f7833n;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class b implements Runnable {

        /* renamed from: m, reason: collision with root package name */
        final /* synthetic */ Application f7834m;

        /* renamed from: n, reason: collision with root package name */
        final /* synthetic */ C0149d f7835n;

        b(Application application, C0149d c0149d) {
            this.f7834m = application;
            this.f7835n = c0149d;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f7834m.unregisterActivityLifecycleCallbacks(this.f7835n);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class c implements Runnable {

        /* renamed from: m, reason: collision with root package name */
        final /* synthetic */ Object f7836m;

        /* renamed from: n, reason: collision with root package name */
        final /* synthetic */ Object f7837n;

        c(Object obj, Object obj2) {
            this.f7836m = obj;
            this.f7837n = obj2;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                Method method = d.f7828d;
                if (method != null) {
                    method.invoke(this.f7836m, this.f7837n, Boolean.FALSE, "AppCompat recreation");
                } else {
                    d.f7829e.invoke(this.f7836m, this.f7837n, Boolean.FALSE);
                }
            } catch (RuntimeException e6) {
                if (e6.getClass() == RuntimeException.class && e6.getMessage() != null && e6.getMessage().startsWith("Unable to stop")) {
                    throw e6;
                }
            } catch (Throwable th) {
                Log.e("ActivityRecreator", "Exception while invoking performStopActivity", th);
            }
        }
    }

    static {
        Class clsA = a();
        f7825a = clsA;
        f7826b = b();
        f7827c = f();
        f7828d = d(clsA);
        f7829e = c(clsA);
        f7830f = e(clsA);
    }

    private static Class a() {
        try {
            return Class.forName("android.app.ActivityThread");
        } catch (Throwable unused) {
            return null;
        }
    }

    private static Field b() {
        try {
            Field declaredField = Activity.class.getDeclaredField("mMainThread");
            declaredField.setAccessible(true);
            return declaredField;
        } catch (Throwable unused) {
            return null;
        }
    }

    private static Method c(Class cls) {
        if (cls == null) {
            return null;
        }
        try {
            Method declaredMethod = cls.getDeclaredMethod("performStopActivity", IBinder.class, Boolean.TYPE);
            declaredMethod.setAccessible(true);
            return declaredMethod;
        } catch (Throwable unused) {
            return null;
        }
    }

    private static Method d(Class cls) {
        if (cls == null) {
            return null;
        }
        try {
            Method declaredMethod = cls.getDeclaredMethod("performStopActivity", IBinder.class, Boolean.TYPE, String.class);
            declaredMethod.setAccessible(true);
            return declaredMethod;
        } catch (Throwable unused) {
            return null;
        }
    }

    private static Method e(Class cls) {
        if (g() && cls != null) {
            try {
                Class cls2 = Integer.TYPE;
                Class cls3 = Boolean.TYPE;
                Method declaredMethod = cls.getDeclaredMethod("requestRelaunchActivity", IBinder.class, List.class, List.class, cls2, cls3, Configuration.class, Configuration.class, cls3, cls3);
                declaredMethod.setAccessible(true);
                return declaredMethod;
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    private static Field f() {
        try {
            Field declaredField = Activity.class.getDeclaredField("mToken");
            declaredField.setAccessible(true);
            return declaredField;
        } catch (Throwable unused) {
            return null;
        }
    }

    private static boolean g() {
        int i6 = Build.VERSION.SDK_INT;
        return i6 == 26 || i6 == 27;
    }

    protected static boolean h(Object obj, int i6, Activity activity) {
        try {
            Object obj2 = f7827c.get(activity);
            if (obj2 == obj && activity.hashCode() == i6) {
                f7831g.postAtFrontOfQueue(new c(f7826b.get(activity), obj2));
                return true;
            }
            return false;
        } catch (Throwable th) {
            Log.e("ActivityRecreator", "Exception while fetching field values", th);
            return false;
        }
    }

    static boolean i(Activity activity) {
        Object obj;
        if (Build.VERSION.SDK_INT >= 28) {
            activity.recreate();
            return true;
        }
        if (g() && f7830f == null) {
            return false;
        }
        if (f7829e == null && f7828d == null) {
            return false;
        }
        try {
            Object obj2 = f7827c.get(activity);
            if (obj2 == null || (obj = f7826b.get(activity)) == null) {
                return false;
            }
            Application application = activity.getApplication();
            C0149d c0149d = new C0149d(activity);
            application.registerActivityLifecycleCallbacks(c0149d);
            Handler handler = f7831g;
            handler.post(new a(c0149d, obj2));
            try {
                if (g()) {
                    Method method = f7830f;
                    Boolean bool = Boolean.FALSE;
                    method.invoke(obj, obj2, null, null, 0, bool, null, null, bool, bool);
                } else {
                    activity.recreate();
                }
                handler.post(new b(application, c0149d));
                return true;
            } catch (Throwable th) {
                f7831g.post(new b(application, c0149d));
                throw th;
            }
        } catch (Throwable unused) {
            return false;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: androidx.core.app.d$d, reason: collision with other inner class name */
    private static final class C0149d implements Application.ActivityLifecycleCallbacks {

        /* renamed from: m, reason: collision with root package name */
        Object f7838m;

        /* renamed from: n, reason: collision with root package name */
        private Activity f7839n;

        /* renamed from: o, reason: collision with root package name */
        private final int f7840o;

        /* renamed from: p, reason: collision with root package name */
        private boolean f7841p = false;

        /* renamed from: q, reason: collision with root package name */
        private boolean f7842q = false;

        /* renamed from: r, reason: collision with root package name */
        private boolean f7843r = false;

        C0149d(Activity activity) {
            this.f7839n = activity;
            this.f7840o = activity.hashCode();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            if (this.f7839n == activity) {
                this.f7839n = null;
                this.f7842q = true;
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            if (!this.f7842q || this.f7843r || this.f7841p || !d.h(this.f7838m, this.f7840o, activity)) {
                return;
            }
            this.f7843r = true;
            this.f7838m = null;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
            if (this.f7839n == activity) {
                this.f7841p = true;
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }
    }
}
