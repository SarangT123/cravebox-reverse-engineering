package com.learnium.RNDeviceInfo;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import b0.AbstractC0637a;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class g {

    /* renamed from: f, reason: collision with root package name */
    private static Class f14180f;

    /* renamed from: g, reason: collision with root package name */
    private static Class f14181g;

    /* renamed from: h, reason: collision with root package name */
    private static Class f14182h;

    /* renamed from: a, reason: collision with root package name */
    private final SharedPreferences f14183a;

    /* renamed from: b, reason: collision with root package name */
    private Object f14184b;

    /* renamed from: c, reason: collision with root package name */
    private Object f14185c;

    /* renamed from: d, reason: collision with root package name */
    private final ExecutorService f14186d;

    /* renamed from: e, reason: collision with root package name */
    private final Handler f14187e;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class a implements InvocationHandler {

        /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
        /* renamed from: com.learnium.RNDeviceInfo.g$a$a, reason: collision with other inner class name */
        class RunnableC0218a implements Runnable {

            /* renamed from: m, reason: collision with root package name */
            final /* synthetic */ int f14189m;

            RunnableC0218a(int i6) {
                this.f14189m = i6;
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.d(this.f14189m);
            }
        }

        /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
        class b implements Runnable {
            b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.c();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void b() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            try {
                Log.d("InstallReferrerState", "OK");
                String str = (String) g.f14182h.getMethod("getInstallReferrer", null).invoke(g.f14180f.getMethod("getInstallReferrer", null).invoke(g.this.f14184b, null), null);
                SharedPreferences.Editor editorEdit = g.this.f14183a.edit();
                editorEdit.putString("installReferrer", str);
                editorEdit.apply();
                g.f14180f.getMethod("endConnection", null).invoke(g.this.f14184b, null);
            } catch (Exception e6) {
                System.err.println("RNInstallReferrerClient exception. getInstallReferrer will be unavailable: " + e6.getMessage());
                e6.printStackTrace(System.err);
            }
        }

        public void c() {
            Log.d("RNInstallReferrerClient", "InstallReferrerService disconnected");
        }

        public void d(int i6) {
            if (i6 == 0) {
                g.this.f14186d.execute(new Runnable() { // from class: com.learnium.RNDeviceInfo.f
                    @Override // java.lang.Runnable
                    public final void run() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
                        this.f14179m.b();
                    }
                });
            } else if (i6 == 1) {
                Log.d("InstallReferrerState", "SERVICE_UNAVAILABLE");
            } else {
                if (i6 != 2) {
                    return;
                }
                Log.d("InstallReferrerState", "FEATURE_NOT_SUPPORTED");
            }
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object obj, Method method, Object[] objArr) {
            String name = method.getName();
            try {
                if (name.equals("onInstallReferrerSetupFinished") && objArr != null) {
                    Object obj2 = objArr[0];
                    if (obj2 instanceof Integer) {
                        g.this.f14187e.post(new RunnableC0218a(((Integer) obj2).intValue()));
                        return null;
                    }
                }
                if (!name.equals("onInstallReferrerServiceDisconnected")) {
                    return null;
                }
                g.this.f14187e.post(new b());
                return null;
            } catch (Exception e6) {
                throw new RuntimeException("unexpected invocation exception: " + e6.getMessage());
            }
        }

        private a() {
        }
    }

    static {
        try {
            f14180f = AbstractC0637a.class;
            f14181g = b0.b.class;
            f14182h = b0.c.class;
        } catch (Exception unused) {
            System.err.println("RNInstallReferrerClient exception. 'installreferrer' APIs are unavailable.");
        }
    }

    g(final Context context) {
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
        this.f14186d = executorServiceNewSingleThreadExecutor;
        this.f14187e = new Handler(Looper.getMainLooper());
        this.f14183a = context.getSharedPreferences("react-native-device-info", 0);
        if (f14180f == null || f14181g == null || f14182h == null) {
            return;
        }
        executorServiceNewSingleThreadExecutor.execute(new Runnable() { // from class: com.learnium.RNDeviceInfo.e
            @Override // java.lang.Runnable
            public final void run() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
                this.f14177m.h(context);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void h(Context context) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        try {
            Object objInvoke = f14180f.getMethod("newBuilder", Context.class).invoke(null, context);
            this.f14184b = objInvoke.getClass().getMethod("build", null).invoke(objInvoke, null);
            this.f14185c = Proxy.newProxyInstance(f14181g.getClassLoader(), new Class[]{f14181g}, new a());
            f14180f.getMethod("startConnection", f14181g).invoke(this.f14184b, this.f14185c);
        } catch (Exception e6) {
            System.err.println("RNInstallReferrerClient exception. getInstallReferrer will be unavailable: " + e6.getMessage());
            e6.printStackTrace(System.err);
        }
    }
}
