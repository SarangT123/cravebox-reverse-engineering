package com.google.android.gms.common.util;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Process;
import android.os.WorkSource;
import android.util.Log;
import com.facebook.react.uimanager.events.PointerEventHelper;
import i2.C1582e;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class r {

    /* renamed from: a, reason: collision with root package name */
    private static final int f11399a;

    /* renamed from: b, reason: collision with root package name */
    private static final Method f11400b;

    /* renamed from: c, reason: collision with root package name */
    private static final Method f11401c;

    /* renamed from: d, reason: collision with root package name */
    private static final Method f11402d;

    /* renamed from: e, reason: collision with root package name */
    private static final Method f11403e;

    /* renamed from: f, reason: collision with root package name */
    private static final Method f11404f;

    /* renamed from: g, reason: collision with root package name */
    private static final Method f11405g;

    /* renamed from: h, reason: collision with root package name */
    private static final Method f11406h;

    /* renamed from: i, reason: collision with root package name */
    private static final Method f11407i;

    /* renamed from: j, reason: collision with root package name */
    private static Boolean f11408j;

    static {
        Method method;
        Method method2;
        Method method3;
        Method method4;
        Method method5;
        Method method6;
        Method method7;
        Method method8;
        Class cls = Integer.TYPE;
        f11399a = Process.myUid();
        try {
            method = WorkSource.class.getMethod("add", cls);
        } catch (Exception unused) {
            method = null;
        }
        f11400b = method;
        try {
            method2 = WorkSource.class.getMethod("add", cls, String.class);
        } catch (Exception unused2) {
            method2 = null;
        }
        f11401c = method2;
        try {
            method3 = WorkSource.class.getMethod("size", null);
        } catch (Exception unused3) {
            method3 = null;
        }
        f11402d = method3;
        try {
            method4 = WorkSource.class.getMethod("get", cls);
        } catch (Exception unused4) {
            method4 = null;
        }
        f11403e = method4;
        try {
            method5 = WorkSource.class.getMethod("getName", cls);
        } catch (Exception unused5) {
            method5 = null;
        }
        f11404f = method5;
        if (l.f()) {
            try {
                method6 = WorkSource.class.getMethod("createWorkChain", null);
            } catch (Exception e6) {
                Log.w("WorkSourceUtil", "Missing WorkChain API createWorkChain", e6);
            }
        } else {
            method6 = null;
        }
        f11405g = method6;
        if (l.f()) {
            try {
                method7 = Class.forName("android.os.WorkSource$WorkChain").getMethod("addNode", cls, String.class);
            } catch (Exception e7) {
                Log.w("WorkSourceUtil", "Missing WorkChain class", e7);
            }
        } else {
            method7 = null;
        }
        f11406h = method7;
        if (l.f()) {
            try {
                method8 = WorkSource.class.getMethod("isEmpty", null);
                try {
                    method8.setAccessible(true);
                } catch (Exception unused6) {
                }
            } catch (Exception unused7) {
            }
        } else {
            method8 = null;
        }
        f11407i = method8;
        f11408j = null;
    }

    public static void a(WorkSource workSource, int i6, String str) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Method method = f11401c;
        if (method != null) {
            if (str == null) {
                str = PointerEventHelper.POINTER_TYPE_UNKNOWN;
            }
            try {
                method.invoke(workSource, Integer.valueOf(i6), str);
                return;
            } catch (Exception e6) {
                Log.wtf("WorkSourceUtil", "Unable to assign blame through WorkSource", e6);
                return;
            }
        }
        Method method2 = f11400b;
        if (method2 != null) {
            try {
                method2.invoke(workSource, Integer.valueOf(i6));
            } catch (Exception e7) {
                Log.wtf("WorkSourceUtil", "Unable to assign blame through WorkSource", e7);
            }
        }
    }

    public static WorkSource b(Context context, String str) {
        if (context != null && context.getPackageManager() != null && str != null) {
            try {
                ApplicationInfo applicationInfoC = C1582e.a(context).c(str, 0);
                if (applicationInfoC == null) {
                    Log.e("WorkSourceUtil", "Could not get applicationInfo from package: ".concat(str));
                    return null;
                }
                int i6 = applicationInfoC.uid;
                WorkSource workSource = new WorkSource();
                a(workSource, i6, str);
                return workSource;
            } catch (PackageManager.NameNotFoundException unused) {
                Log.e("WorkSourceUtil", "Could not find package: ".concat(str));
            }
        }
        return null;
    }

    public static synchronized boolean c(Context context) {
        Boolean bool = f11408j;
        if (bool != null) {
            return bool.booleanValue();
        }
        if (context == null) {
            return false;
        }
        boolean z6 = androidx.core.content.a.a(context, "android.permission.UPDATE_DEVICE_STATS") == 0;
        f11408j = Boolean.valueOf(z6);
        return z6;
    }
}
