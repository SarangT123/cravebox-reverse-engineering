package g2;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageManager;
import android.util.Log;
import c2.AbstractC0733p;
import c2.n0;
import com.google.android.gms.common.util.l;
import i2.C1582e;
import java.util.NoSuchElementException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: g2.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1482b {

    /* renamed from: b, reason: collision with root package name */
    private static final Object f15417b = new Object();

    /* renamed from: c, reason: collision with root package name */
    private static volatile C1482b f15418c;

    /* renamed from: a, reason: collision with root package name */
    public final ConcurrentHashMap f15419a = new ConcurrentHashMap();

    private C1482b() {
    }

    public static C1482b b() {
        if (f15418c == null) {
            synchronized (f15417b) {
                try {
                    if (f15418c == null) {
                        f15418c = new C1482b();
                    }
                } finally {
                }
            }
        }
        C1482b c1482b = f15418c;
        AbstractC0733p.l(c1482b);
        return c1482b;
    }

    private final boolean e(Context context, String str, Intent intent, ServiceConnection serviceConnection, int i6, boolean z6, Executor executor) {
        ComponentName component = intent.getComponent();
        if (component != null) {
            String packageName = component.getPackageName();
            "com.google.android.gms".equals(packageName);
            try {
                if ((C1582e.a(context).c(packageName, 0).flags & 2097152) != 0) {
                    Log.w("ConnectionTracker", "Attempted to bind to a service in a STOPPED package.");
                    return false;
                }
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        if (!f(serviceConnection)) {
            return h(context, intent, serviceConnection, i6, executor);
        }
        ServiceConnection serviceConnection2 = (ServiceConnection) this.f15419a.putIfAbsent(serviceConnection, serviceConnection);
        if (serviceConnection2 != null && serviceConnection != serviceConnection2) {
            Log.w("ConnectionTracker", String.format("Duplicate binding with the same ServiceConnection: %s, %s, %s.", serviceConnection, str, intent.getAction()));
        }
        try {
            boolean zH = h(context, intent, serviceConnection, i6, executor);
            if (zH) {
                return zH;
            }
            return false;
        } finally {
            this.f15419a.remove(serviceConnection, serviceConnection);
        }
    }

    private static boolean f(ServiceConnection serviceConnection) {
        return !(serviceConnection instanceof n0);
    }

    private static void g(Context context, ServiceConnection serviceConnection) {
        try {
            context.unbindService(serviceConnection);
        } catch (IllegalArgumentException | IllegalStateException | NoSuchElementException unused) {
        }
    }

    private static final boolean h(Context context, Intent intent, ServiceConnection serviceConnection, int i6, Executor executor) {
        if (executor == null) {
            executor = null;
        }
        return (!l.g() || executor == null) ? context.bindService(intent, serviceConnection, i6) : context.bindService(intent, i6, executor, serviceConnection);
    }

    public boolean a(Context context, Intent intent, ServiceConnection serviceConnection, int i6) {
        return e(context, context.getClass().getName(), intent, serviceConnection, i6, true, null);
    }

    public void c(Context context, ServiceConnection serviceConnection) {
        if (f(serviceConnection)) {
            ConcurrentHashMap concurrentHashMap = this.f15419a;
            if (concurrentHashMap.containsKey(serviceConnection)) {
                try {
                    g(context, (ServiceConnection) concurrentHashMap.get(serviceConnection));
                    return;
                } finally {
                    this.f15419a.remove(serviceConnection);
                }
            }
        }
        g(context, serviceConnection);
    }

    public final boolean d(Context context, String str, Intent intent, ServiceConnection serviceConnection, int i6, Executor executor) {
        return e(context, str, intent, serviceConnection, 4225, true, executor);
    }
}
