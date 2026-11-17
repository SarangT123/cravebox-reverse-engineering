package com.facebook.soloader;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Bundle;
import android.os.StrictMode;
import android.text.TextUtils;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import com.facebook.react.uimanager.events.PointerEventHelper;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import z1.AbstractC2140a;
import z1.C2142c;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class SoLoader {

    /* renamed from: b, reason: collision with root package name */
    static w f11039b;

    /* renamed from: m, reason: collision with root package name */
    private static int f11050m;

    /* renamed from: c, reason: collision with root package name */
    private static final ReentrantReadWriteLock f11040c = new ReentrantReadWriteLock();

    /* renamed from: d, reason: collision with root package name */
    static Context f11041d = null;

    /* renamed from: e, reason: collision with root package name */
    private static volatile D[] f11042e = null;

    /* renamed from: f, reason: collision with root package name */
    private static final AtomicInteger f11043f = new AtomicInteger(0);

    /* renamed from: g, reason: collision with root package name */
    private static B1.i f11044g = null;

    /* renamed from: h, reason: collision with root package name */
    private static final Set f11045h = Collections.newSetFromMap(new ConcurrentHashMap());

    /* renamed from: i, reason: collision with root package name */
    private static final Map f11046i = new HashMap();

    /* renamed from: j, reason: collision with root package name */
    private static final Set f11047j = Collections.newSetFromMap(new ConcurrentHashMap());

    /* renamed from: k, reason: collision with root package name */
    private static final Map f11048k = new HashMap();

    /* renamed from: l, reason: collision with root package name */
    private static boolean f11049l = true;

    /* renamed from: n, reason: collision with root package name */
    private static int f11051n = 0;

    /* renamed from: o, reason: collision with root package name */
    private static l f11052o = null;

    /* renamed from: a, reason: collision with root package name */
    static final boolean f11038a = true;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class a extends UnsatisfiedLinkError {
        a(Throwable th, String str) {
            super("APK was built for a different platform. Supported ABIs: " + Arrays.toString(SysUtil.j()) + " error: " + str);
            initCause(th);
        }
    }

    private static int A() {
        ReentrantReadWriteLock reentrantReadWriteLock = f11040c;
        reentrantReadWriteLock.writeLock().lock();
        try {
            int i6 = f11050m;
            int i7 = (i6 & 2) != 0 ? 1 : 0;
            if ((i6 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER) != 0) {
                i7 |= 4;
            }
            if ((i6 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) == 0) {
                i7 |= 8;
            }
            reentrantReadWriteLock.writeLock().unlock();
            return i7;
        } catch (Throwable th) {
            f11040c.writeLock().unlock();
            throw th;
        }
    }

    private static int B(int i6) {
        return (i6 & 2048) != 0 ? 1 : 0;
    }

    private static B1.h C(String str, UnsatisfiedLinkError unsatisfiedLinkError, B1.h hVar) {
        p.g("SoLoader", "Running a recovery step for " + str + " due to " + unsatisfiedLinkError.toString());
        ReentrantReadWriteLock reentrantReadWriteLock = f11040c;
        reentrantReadWriteLock.writeLock().lock();
        try {
            if (hVar == null) {
                try {
                    hVar = j();
                    if (hVar == null) {
                        p.g("SoLoader", "No recovery strategy");
                        throw unsatisfiedLinkError;
                    }
                } catch (NoBaseApkException e6) {
                    p.c("SoLoader", "Base APK not found during recovery", e6);
                    throw e6;
                } catch (Exception e7) {
                    p.c("SoLoader", "Got an exception during recovery, will throw the initial error instead", e7);
                    throw unsatisfiedLinkError;
                }
            }
            if (D(unsatisfiedLinkError, hVar)) {
                f11043f.getAndIncrement();
                reentrantReadWriteLock.writeLock().unlock();
                return hVar;
            }
            reentrantReadWriteLock.writeLock().unlock();
            p.g("SoLoader", "Failed to recover");
            throw unsatisfiedLinkError;
        } catch (Throwable th) {
            f11040c.writeLock().unlock();
            throw th;
        }
    }

    private static boolean D(UnsatisfiedLinkError unsatisfiedLinkError, B1.h hVar) {
        A1.b.h(hVar);
        try {
            boolean zA = hVar.a(unsatisfiedLinkError, f11042e);
            A1.b.g(null);
            return zA;
        } finally {
        }
    }

    private static void a(ArrayList arrayList, int i6) {
        C0904a c0904a = new C0904a(f11041d, i6);
        p.a("SoLoader", "Adding application source: " + c0904a.toString());
        arrayList.add(0, c0904a);
    }

    private static void b(Context context, ArrayList arrayList, boolean z6) {
        if ((f11050m & 8) != 0) {
            return;
        }
        arrayList.add(0, new C0906c(context, "lib-main", !z6));
    }

    private static void c(Context context, ArrayList arrayList) {
        C0907d c0907d = new C0907d(context);
        p.a("SoLoader", "validating/adding directApk source: " + c0907d.toString());
        if (c0907d.o()) {
            arrayList.add(0, c0907d);
        }
    }

    private static void d(ArrayList arrayList) {
        String str = SysUtil.k() ? "/system/lib64:/vendor/lib64" : "/system/lib:/vendor/lib";
        String str2 = System.getenv("LD_LIBRARY_PATH");
        if (str2 != null && !str2.equals(PointerEventHelper.POINTER_TYPE_UNKNOWN)) {
            str = str2 + ":" + str;
        }
        for (String str3 : new HashSet(Arrays.asList(str.split(":")))) {
            p.a("SoLoader", "adding system library source: " + str3);
            arrayList.add(new C0909f(new File(str3), 2));
        }
    }

    private static void e(Context context, ArrayList arrayList) {
        E e6 = new E();
        p.a("SoLoader", "adding systemLoadWrapper source: " + e6);
        arrayList.add(0, e6);
    }

    private static void f() {
        if (!r()) {
            throw new IllegalStateException("SoLoader.init() not yet called");
        }
    }

    private static void g(String str, String str2, int i6, StrictMode.ThreadPolicy threadPolicy) {
        boolean z6;
        ReentrantReadWriteLock reentrantReadWriteLock = f11040c;
        reentrantReadWriteLock.readLock().lock();
        try {
            if (f11042e == null) {
                p.b("SoLoader", "Could not load: " + str + " because SoLoader is not initialized");
                throw new UnsatisfiedLinkError("SoLoader not initialized, couldn't find DSO to load: " + str);
            }
            reentrantReadWriteLock.readLock().unlock();
            if (threadPolicy == null) {
                threadPolicy = StrictMode.allowThreadDiskReads();
                z6 = true;
            } else {
                z6 = false;
            }
            if (f11038a) {
                if (str2 != null) {
                    Api18TraceUtils.a("SoLoader.loadLibrary[", str2, "]");
                }
                Api18TraceUtils.a("SoLoader.loadLibrary[", str, "]");
            }
            try {
                reentrantReadWriteLock.readLock().lock();
                try {
                    try {
                        for (D d6 : f11042e) {
                            if (x(d6, str, i6, threadPolicy)) {
                                if (z6) {
                                    return;
                                } else {
                                    return;
                                }
                            }
                        }
                        throw A.b(str, f11041d, f11042e);
                    } catch (IOException e6) {
                        B b6 = new B(str, e6.toString());
                        b6.initCause(e6);
                        throw b6;
                    }
                } finally {
                }
            } finally {
                if (f11038a) {
                    if (str2 != null) {
                        Api18TraceUtils.b();
                    }
                    Api18TraceUtils.b();
                }
                if (z6) {
                    StrictMode.setThreadPolicy(threadPolicy);
                }
            }
        } finally {
        }
    }

    private static int h(Context context) {
        int i6 = f11051n;
        if (i6 != 0) {
            return i6;
        }
        if (context == null) {
            p.a("SoLoader", "context is null, fallback to THIRD_PARTY_APP appType");
            return 1;
        }
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        int i7 = applicationInfo.flags;
        int i8 = (i7 & 1) != 0 ? (i7 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) != 0 ? 3 : 2 : 1;
        p.a("SoLoader", "ApplicationInfo.flags is: " + applicationInfo.flags + " appType is: " + i8);
        return i8;
    }

    private static int i() {
        int i6 = f11051n;
        if (i6 == 1) {
            return 0;
        }
        if (i6 == 2 || i6 == 3) {
            return 1;
        }
        throw new RuntimeException("Unsupported app type, we should not reach here");
    }

    public static void init(Context context, int i6) {
        k(context, i6, null);
    }

    private static synchronized B1.h j() {
        B1.i iVar;
        iVar = f11044g;
        return iVar == null ? null : iVar.get();
    }

    public static void k(Context context, int i6, w wVar) {
        if (r()) {
            p.g("SoLoader", "SoLoader already initialized");
            return;
        }
        p.g("SoLoader", "Initializing SoLoader: " + i6);
        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskWrites = StrictMode.allowThreadDiskWrites();
        try {
            boolean zO = o(context);
            f11049l = zO;
            if (zO) {
                int iH = h(context);
                f11051n = iH;
                if ((i6 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) == 0 && SysUtil.l(context, iH)) {
                    i6 |= 8;
                }
                p(context, wVar, i6);
                q(context, i6);
                p.f("SoLoader", "Init SoLoader delegate");
                AbstractC2140a.b(new u());
            } else {
                n();
                p.f("SoLoader", "Init System Loader delegate");
                AbstractC2140a.b(new C2142c());
            }
            p.g("SoLoader", "SoLoader initialized: " + i6);
            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskWrites);
        } catch (Throwable th) {
            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskWrites);
            throw th;
        }
    }

    public static void l(Context context, l lVar) {
        synchronized (SoLoader.class) {
            f11052o = lVar;
        }
        init(context, 0);
    }

    public static void m(Context context, boolean z6) {
        try {
            k(context, z6 ? 1 : 0, null);
        } catch (IOException e6) {
            throw new RuntimeException(e6);
        }
    }

    private static void n() {
        if (f11042e != null) {
            return;
        }
        ReentrantReadWriteLock reentrantReadWriteLock = f11040c;
        reentrantReadWriteLock.writeLock().lock();
        try {
            if (f11042e == null) {
                f11042e = new D[0];
            }
            reentrantReadWriteLock.writeLock().unlock();
        } catch (Throwable th) {
            f11040c.writeLock().unlock();
            throw th;
        }
    }

    private static boolean o(Context context) {
        String packageName;
        if (f11052o != null) {
            return true;
        }
        Bundle bundle = null;
        try {
            packageName = context.getPackageName();
        } catch (Exception e6) {
            e = e6;
            packageName = null;
        }
        try {
            bundle = context.getPackageManager().getApplicationInfo(packageName, IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT).metaData;
        } catch (Exception e7) {
            e = e7;
            p.h("SoLoader", "Unexpected issue with package manager (" + packageName + ")", e);
            return bundle == null ? true : true;
        }
        if (bundle == null && !bundle.getBoolean("com.facebook.soloader.enabled", true)) {
            return false;
        }
    }

    private static synchronized void p(Context context, w wVar, int i6) {
        if (context != null) {
            try {
                Context applicationContext = context.getApplicationContext();
                if (applicationContext == null) {
                    p.g("SoLoader", "context.getApplicationContext returned null, holding reference to original context.ApplicationSoSource fallbacks to: " + context.getApplicationInfo().nativeLibraryDir);
                } else {
                    context = applicationContext;
                }
                f11041d = context;
                f11044g = new B1.f(context, B(i6));
            } catch (Throwable th) {
                throw th;
            }
        }
        if (wVar != null || f11039b == null) {
            if (wVar != null) {
                f11039b = wVar;
            } else {
                f11039b = new o(new x());
            }
        }
    }

    private static void q(Context context, int i6) {
        ReentrantReadWriteLock.WriteLock writeLock;
        if (f11042e != null) {
            return;
        }
        ReentrantReadWriteLock reentrantReadWriteLock = f11040c;
        reentrantReadWriteLock.writeLock().lock();
        try {
            if (f11042e != null) {
                writeLock = reentrantReadWriteLock.writeLock();
            } else {
                f11050m = i6;
                ArrayList arrayList = new ArrayList();
                boolean z6 = true;
                boolean z7 = (i6 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_PADDING) != 0;
                boolean z8 = (i6 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET) != 0;
                if (z7) {
                    e(context, arrayList);
                } else if (z8) {
                    d(arrayList);
                    arrayList.add(0, new C0908e("base"));
                } else {
                    d(arrayList);
                    if (context != null) {
                        if ((i6 & 1) != 0) {
                            a(arrayList, i());
                            p.a("SoLoader", "Adding exo package source: lib-main");
                            arrayList.add(0, new k(context, "lib-main"));
                        } else {
                            if (SysUtil.l(context, f11051n)) {
                                c(context, arrayList);
                            }
                            a(arrayList, i());
                            if ((i6 & 4096) == 0) {
                                z6 = false;
                            }
                            b(context, arrayList, z6);
                        }
                    }
                }
                D[] dArr = (D[]) arrayList.toArray(new D[arrayList.size()]);
                int iA = A();
                int length = dArr.length;
                while (true) {
                    int i7 = length - 1;
                    if (length <= 0) {
                        break;
                    }
                    p.d("SoLoader", "Preparing SO source: " + dArr[i7]);
                    boolean z9 = f11038a;
                    if (z9) {
                        Api18TraceUtils.a("SoLoader", "_", dArr[i7].getClass().getSimpleName());
                    }
                    dArr[i7].e(iA);
                    if (z9) {
                        Api18TraceUtils.b();
                    }
                    length = i7;
                }
                f11042e = dArr;
                f11043f.getAndIncrement();
                p.d("SoLoader", "init finish: " + f11042e.length + " SO sources prepared");
                writeLock = f11040c.writeLock();
            }
            writeLock.unlock();
        } catch (Throwable th) {
            f11040c.writeLock().unlock();
            throw th;
        }
    }

    public static boolean r() {
        if (f11042e != null) {
            return true;
        }
        ReentrantReadWriteLock reentrantReadWriteLock = f11040c;
        reentrantReadWriteLock.readLock().lock();
        try {
            boolean z6 = f11042e != null;
            reentrantReadWriteLock.readLock().unlock();
            return z6;
        } catch (Throwable th) {
            f11040c.readLock().unlock();
            throw th;
        }
    }

    static void s(String str, int i6, StrictMode.ThreadPolicy threadPolicy) {
        A1.b.d(str, i6);
        try {
            A1.b.c(null, w(str, null, null, i6 | 1, threadPolicy));
        } finally {
        }
    }

    public static boolean t(String str) {
        return f11049l ? u(str, 0) : AbstractC2140a.d(str);
    }

    public static boolean u(String str, int i6) {
        Boolean boolZ = z(str);
        if (boolZ != null) {
            return boolZ.booleanValue();
        }
        if (!f11049l) {
            return AbstractC2140a.d(str);
        }
        if (f11051n != 2) {
        }
        return y(str, i6);
    }

    private static boolean v(String str, String str2, String str3, int i6, StrictMode.ThreadPolicy threadPolicy) {
        B1.h hVarC = null;
        while (true) {
            try {
                return w(str, str2, str3, i6, threadPolicy);
            } catch (UnsatisfiedLinkError e6) {
                hVarC = C(str, e6, hVarC);
            }
        }
    }

    private static boolean w(String str, String str2, String str3, int i6, StrictMode.ThreadPolicy threadPolicy) {
        boolean z6;
        Object obj;
        Object obj2;
        if (!TextUtils.isEmpty(str2) && f11047j.contains(str2)) {
            return false;
        }
        Set set = f11045h;
        if (set.contains(str) && str3 == null) {
            return false;
        }
        synchronized (SoLoader.class) {
            try {
                if (!set.contains(str)) {
                    z6 = false;
                } else {
                    if (str3 == null) {
                        return false;
                    }
                    z6 = true;
                }
                Map map = f11046i;
                if (map.containsKey(str)) {
                    obj = map.get(str);
                } else {
                    Object obj3 = new Object();
                    map.put(str, obj3);
                    obj = obj3;
                }
                Map map2 = f11048k;
                if (map2.containsKey(str2)) {
                    obj2 = map2.get(str2);
                } else {
                    Object obj4 = new Object();
                    map2.put(str2, obj4);
                    obj2 = obj4;
                }
                ReentrantReadWriteLock reentrantReadWriteLock = f11040c;
                reentrantReadWriteLock.readLock().lock();
                try {
                    synchronized (obj) {
                        if (!z6) {
                            if (set.contains(str)) {
                                if (str3 == null) {
                                    reentrantReadWriteLock.readLock().unlock();
                                    return false;
                                }
                                z6 = true;
                            }
                            if (!z6) {
                                try {
                                    p.a("SoLoader", "About to load: " + str);
                                    g(str, str2, i6, threadPolicy);
                                    p.a("SoLoader", "Loaded: " + str);
                                    set.add(str);
                                } catch (UnsatisfiedLinkError e6) {
                                    String message = e6.getMessage();
                                    if (message == null || !message.contains("unexpected e_machine:")) {
                                        throw e6;
                                    }
                                    throw new a(e6, message.substring(message.lastIndexOf("unexpected e_machine:")));
                                }
                            }
                        }
                        synchronized (obj2) {
                            if ((i6 & 16) == 0 && str3 != null) {
                                try {
                                    if (TextUtils.isEmpty(str2) || !f11047j.contains(str2)) {
                                        boolean z7 = f11038a;
                                        if (z7 && f11052o == null) {
                                            Api18TraceUtils.a("MergedSoMapping.invokeJniOnload[", str2, "]");
                                        }
                                        try {
                                            p.a("SoLoader", "About to invoke JNI_OnLoad for merged library " + str2 + ", which was merged into " + str);
                                            l lVar = f11052o;
                                            if (lVar != null) {
                                                lVar.invokeJniOnload(str2);
                                            } else {
                                                r.a(str2);
                                            }
                                            f11047j.add(str2);
                                            if (z7 && f11052o == null) {
                                                Api18TraceUtils.b();
                                            }
                                        } catch (UnsatisfiedLinkError e7) {
                                            throw new RuntimeException("Failed to call JNI_OnLoad from '" + str2 + "', which has been merged into '" + str + "'.  See comment for details.", e7);
                                        }
                                    }
                                } catch (Throwable th) {
                                    if (f11038a && f11052o == null) {
                                        Api18TraceUtils.b();
                                    }
                                    throw th;
                                } finally {
                                }
                            }
                        }
                        reentrantReadWriteLock.readLock().unlock();
                        return !z6;
                    }
                } catch (Throwable th2) {
                    f11040c.readLock().unlock();
                    throw th2;
                }
            } finally {
            }
        }
    }

    private static boolean x(D d6, String str, int i6, StrictMode.ThreadPolicy threadPolicy) {
        A1.b.l(d6);
        try {
            boolean z6 = d6.d(str, i6, threadPolicy) != 0;
            A1.b.k(null);
            return z6;
        } finally {
        }
    }

    private static boolean y(String str, int i6) {
        l lVar = f11052o;
        String strMapLibName = lVar != null ? lVar.mapLibName(str) : r.b(str);
        String str2 = strMapLibName != null ? strMapLibName : str;
        A1.b.f(str, strMapLibName, i6);
        try {
            boolean zV = v(System.mapLibraryName(str2), str, strMapLibName, i6, null);
            A1.b.e(null, zV);
            return zV;
        } finally {
        }
    }

    private static Boolean z(String str) {
        Boolean boolValueOf;
        if (f11042e != null) {
            return null;
        }
        ReentrantReadWriteLock reentrantReadWriteLock = f11040c;
        reentrantReadWriteLock.readLock().lock();
        try {
            if (f11042e == null) {
                if (!"http://www.android.com/".equals(System.getProperty("java.vendor.url"))) {
                    synchronized (SoLoader.class) {
                        try {
                            boolean zContains = f11045h.contains(str);
                            boolean z6 = !zContains;
                            if (!zContains) {
                                System.loadLibrary(str);
                            }
                            boolValueOf = Boolean.valueOf(z6);
                        } finally {
                        }
                    }
                    reentrantReadWriteLock.readLock().unlock();
                    return boolValueOf;
                }
                f();
            }
            reentrantReadWriteLock.readLock().unlock();
            return null;
        } catch (Throwable th) {
            f11040c.readLock().unlock();
            throw th;
        }
    }
}
