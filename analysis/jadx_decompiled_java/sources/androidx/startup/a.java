package androidx.startup;

import Q.b;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: d, reason: collision with root package name */
    private static volatile a f9309d;

    /* renamed from: e, reason: collision with root package name */
    private static final Object f9310e = new Object();

    /* renamed from: c, reason: collision with root package name */
    final Context f9313c;

    /* renamed from: b, reason: collision with root package name */
    final Set f9312b = new HashSet();

    /* renamed from: a, reason: collision with root package name */
    final Map f9311a = new HashMap();

    a(Context context) {
        this.f9313c = context.getApplicationContext();
    }

    private Object d(Class cls, Set set) {
        Object objB;
        if (S.a.h()) {
            try {
                S.a.c(cls.getSimpleName());
            } catch (Throwable th) {
                S.a.f();
                throw th;
            }
        }
        if (set.contains(cls)) {
            throw new IllegalStateException(String.format("Cannot initialize %s. Cycle detected.", cls.getName()));
        }
        if (this.f9311a.containsKey(cls)) {
            objB = this.f9311a.get(cls);
        } else {
            set.add(cls);
            try {
                Q.a aVar = (Q.a) cls.getDeclaredConstructor(null).newInstance(null);
                List<Class> listA = aVar.a();
                if (!listA.isEmpty()) {
                    for (Class cls2 : listA) {
                        if (!this.f9311a.containsKey(cls2)) {
                            d(cls2, set);
                        }
                    }
                }
                objB = aVar.b(this.f9313c);
                set.remove(cls);
                this.f9311a.put(cls, objB);
            } catch (Throwable th2) {
                throw new StartupException(th2);
            }
        }
        S.a.f();
        return objB;
    }

    public static a e(Context context) {
        if (f9309d == null) {
            synchronized (f9310e) {
                try {
                    if (f9309d == null) {
                        f9309d = new a(context);
                    }
                } finally {
                }
            }
        }
        return f9309d;
    }

    void a() {
        try {
            try {
                S.a.c("Startup");
                b(this.f9313c.getPackageManager().getProviderInfo(new ComponentName(this.f9313c.getPackageName(), InitializationProvider.class.getName()), IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT).metaData);
            } catch (PackageManager.NameNotFoundException e6) {
                throw new StartupException(e6);
            }
        } finally {
            S.a.f();
        }
    }

    void b(Bundle bundle) throws ClassNotFoundException {
        String string = this.f9313c.getString(b.f3871a);
        if (bundle != null) {
            try {
                HashSet hashSet = new HashSet();
                for (String str : bundle.keySet()) {
                    if (string.equals(bundle.getString(str, null))) {
                        Class<?> cls = Class.forName(str);
                        if (Q.a.class.isAssignableFrom(cls)) {
                            this.f9312b.add(cls);
                        }
                    }
                }
                Iterator it = this.f9312b.iterator();
                while (it.hasNext()) {
                    d((Class) it.next(), hashSet);
                }
            } catch (ClassNotFoundException e6) {
                throw new StartupException(e6);
            }
        }
    }

    Object c(Class cls) {
        Object objD;
        synchronized (f9310e) {
            try {
                objD = this.f9311a.get(cls);
                if (objD == null) {
                    objD = d(cls, new HashSet());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return objD;
    }

    public Object f(Class cls) {
        return c(cls);
    }

    public boolean g(Class cls) {
        return this.f9312b.contains(cls);
    }
}
