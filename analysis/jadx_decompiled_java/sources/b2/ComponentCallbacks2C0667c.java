package b2;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.content.ComponentCallbacks2;
import android.content.res.Configuration;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: b2.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class ComponentCallbacks2C0667c implements Application.ActivityLifecycleCallbacks, ComponentCallbacks2 {

    /* renamed from: q, reason: collision with root package name */
    private static final ComponentCallbacks2C0667c f9446q = new ComponentCallbacks2C0667c();

    /* renamed from: m, reason: collision with root package name */
    private final AtomicBoolean f9447m = new AtomicBoolean();

    /* renamed from: n, reason: collision with root package name */
    private final AtomicBoolean f9448n = new AtomicBoolean();

    /* renamed from: o, reason: collision with root package name */
    private final ArrayList f9449o = new ArrayList();

    /* renamed from: p, reason: collision with root package name */
    private boolean f9450p = false;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: b2.c$a */
    public interface a {
        void a(boolean z6);
    }

    private ComponentCallbacks2C0667c() {
    }

    public static ComponentCallbacks2C0667c b() {
        return f9446q;
    }

    public static void c(Application application) {
        ComponentCallbacks2C0667c componentCallbacks2C0667c = f9446q;
        synchronized (componentCallbacks2C0667c) {
            try {
                if (!componentCallbacks2C0667c.f9450p) {
                    application.registerActivityLifecycleCallbacks(componentCallbacks2C0667c);
                    application.registerComponentCallbacks(componentCallbacks2C0667c);
                    componentCallbacks2C0667c.f9450p = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private final void f(boolean z6) {
        synchronized (f9446q) {
            try {
                ArrayList arrayList = this.f9449o;
                int size = arrayList.size();
                int i6 = 0;
                while (i6 < size) {
                    Object obj = arrayList.get(i6);
                    i6++;
                    ((a) obj).a(z6);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void a(a aVar) {
        synchronized (f9446q) {
            this.f9449o.add(aVar);
        }
    }

    public boolean d() {
        return this.f9447m.get();
    }

    public boolean e(boolean z6) {
        AtomicBoolean atomicBoolean = this.f9448n;
        if (!atomicBoolean.get()) {
            if (com.google.android.gms.common.util.o.b()) {
                return z6;
            }
            ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
            ActivityManager.getMyMemoryState(runningAppProcessInfo);
            if (!atomicBoolean.getAndSet(true) && runningAppProcessInfo.importance > 100) {
                this.f9447m.set(true);
            }
        }
        return d();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        AtomicBoolean atomicBoolean = this.f9448n;
        boolean zCompareAndSet = this.f9447m.compareAndSet(true, false);
        atomicBoolean.set(true);
        if (zCompareAndSet) {
            f(false);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        AtomicBoolean atomicBoolean = this.f9448n;
        boolean zCompareAndSet = this.f9447m.compareAndSet(true, false);
        atomicBoolean.set(true);
        if (zCompareAndSet) {
            f(false);
        }
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i6) {
        if (i6 == 20 && this.f9447m.compareAndSet(false, true)) {
            this.f9448n.set(true);
            f(true);
        }
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }
}
