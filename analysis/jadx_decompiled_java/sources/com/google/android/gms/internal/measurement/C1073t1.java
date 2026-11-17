package com.google.android.gms.internal.measurement;

import android.app.Application;
import android.content.Context;
import android.os.BadParcelableException;
import android.os.Bundle;
import android.os.NetworkOnMainThreadException;
import android.os.RemoteException;
import android.util.Log;
import android.util.Pair;
import c2.AbstractC0733p;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import t2.C1929a;
import u2.InterfaceC1958A;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.google.android.gms.internal.measurement.t1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1073t1 {

    /* renamed from: j, reason: collision with root package name */
    private static volatile C1073t1 f12172j;

    /* renamed from: a, reason: collision with root package name */
    private final String f12173a = "FA";

    /* renamed from: b, reason: collision with root package name */
    protected final com.google.android.gms.common.util.e f12174b = com.google.android.gms.common.util.h.d();

    /* renamed from: c, reason: collision with root package name */
    protected final ExecutorService f12175c;

    /* renamed from: d, reason: collision with root package name */
    private final C1929a f12176d;

    /* renamed from: e, reason: collision with root package name */
    private final List f12177e;

    /* renamed from: f, reason: collision with root package name */
    private int f12178f;

    /* renamed from: g, reason: collision with root package name */
    private boolean f12179g;

    /* renamed from: h, reason: collision with root package name */
    private final String f12180h;

    /* renamed from: i, reason: collision with root package name */
    private volatile InterfaceC1088v0 f12181i;

    protected C1073t1(Context context, Bundle bundle) throws ClassNotFoundException {
        AbstractC1049q0.a();
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(1, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new ThreadFactoryC0939d1(this));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        this.f12175c = Executors.unconfigurableExecutorService(threadPoolExecutor);
        this.f12176d = new C1929a(this);
        this.f12177e = new ArrayList();
        try {
            if (u2.H.a(context, "google_app_id", u2.o.a(context)) != null) {
                try {
                    Class.forName("com.google.firebase.analytics.FirebaseAnalytics", false, C1073t1.class.getClassLoader());
                } catch (ClassNotFoundException unused) {
                    this.f12180h = null;
                    this.f12179g = true;
                    Log.w(this.f12173a, "Disabling data collection. Found google_app_id in strings.xml but Google Analytics for Firebase is missing. Add Google Analytics for Firebase to resume data collection.");
                    return;
                }
            }
        } catch (IllegalStateException unused2) {
        }
        this.f12180h = "fa";
        g(new Q0(this, context, bundle));
        Application application = (Application) context.getApplicationContext();
        if (application == null) {
            Log.w(this.f12173a, "Unable to register lifecycle notifications. Application null.");
        } else {
            application.registerActivityLifecycleCallbacks(new C1065s1(this));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public final void g(AbstractRunnableC0984i1 abstractRunnableC0984i1) {
        this.f12175c.execute(abstractRunnableC0984i1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    public final void h(Exception exc, boolean z6, boolean z7) {
        C1073t1 c1073t1;
        Exception exc2;
        this.f12179g |= z6;
        if (z6) {
            Log.w(this.f12173a, "Data collection startup failed. No data will be collected.", exc);
            return;
        }
        if (z7) {
            c1073t1 = this;
            exc2 = exc;
            c1073t1.d(5, "Error with data collection. Data lost.", exc2, null, null);
        } else {
            c1073t1 = this;
            exc2 = exc;
        }
        Log.w(c1073t1.f12173a, "Error with data collection. Data lost.", exc2);
    }

    private final void o(String str, String str2, Bundle bundle, boolean z6, boolean z7, Long l6) {
        g(new C0975h1(this, l6, str, str2, bundle, z6, z7));
    }

    public static C1073t1 p(Context context, Bundle bundle) {
        AbstractC0733p.l(context);
        if (f12172j == null) {
            synchronized (C1073t1.class) {
                try {
                    if (f12172j == null) {
                        f12172j = new C1073t1(context, bundle);
                    }
                } finally {
                }
            }
        }
        return f12172j;
    }

    public final void A(String str) {
        g(new S0(this, str));
    }

    public final void B(Runnable runnable) {
        g(new U0(this, runnable));
    }

    public final String C() {
        BinderC1064s0 binderC1064s0 = new BinderC1064s0();
        g(new V0(this, binderC1064s0));
        return binderC1064s0.g(500L);
    }

    public final String D() {
        BinderC1064s0 binderC1064s0 = new BinderC1064s0();
        g(new W0(this, binderC1064s0));
        return binderC1064s0.g(50L);
    }

    public final long E() {
        BinderC1064s0 binderC1064s0 = new BinderC1064s0();
        g(new X0(this, binderC1064s0));
        Long lH = binderC1064s0.h(500L);
        if (lH != null) {
            return lH.longValue();
        }
        long jNextLong = new Random(System.nanoTime() ^ this.f12174b.a()).nextLong();
        int i6 = this.f12178f + 1;
        this.f12178f = i6;
        return jNextLong + i6;
    }

    public final String a() {
        BinderC1064s0 binderC1064s0 = new BinderC1064s0();
        g(new Y0(this, binderC1064s0));
        return binderC1064s0.g(500L);
    }

    public final String b() {
        BinderC1064s0 binderC1064s0 = new BinderC1064s0();
        g(new C0912a1(this, binderC1064s0));
        return binderC1064s0.g(500L);
    }

    public final Map c(String str, String str2, boolean z6) {
        BinderC1064s0 binderC1064s0 = new BinderC1064s0();
        g(new C0921b1(this, str, str2, z6, binderC1064s0));
        Bundle bundleE0 = binderC1064s0.e0(5000L);
        if (bundleE0 == null || bundleE0.size() == 0) {
            return Collections.EMPTY_MAP;
        }
        HashMap map = new HashMap(bundleE0.size());
        for (String str3 : bundleE0.keySet()) {
            Object obj = bundleE0.get(str3);
            if ((obj instanceof Double) || (obj instanceof Long) || (obj instanceof String)) {
                map.put(str3, obj);
            }
        }
        return map;
    }

    public final void d(int i6, String str, Object obj, Object obj2, Object obj3) {
        g(new C0930c1(this, false, 5, str, obj, null, null));
    }

    public final int e(String str) {
        BinderC1064s0 binderC1064s0 = new BinderC1064s0();
        g(new C0948e1(this, str, binderC1064s0));
        Integer num = (Integer) BinderC1064s0.f0(binderC1064s0.e0(10000L), Integer.class);
        if (num == null) {
            return 25;
        }
        return num.intValue();
    }

    public final void f(boolean z6) {
        g(new C0957f1(this, z6));
    }

    final /* synthetic */ String i() {
        return this.f12173a;
    }

    final /* synthetic */ boolean j() {
        return this.f12179g;
    }

    final /* synthetic */ InterfaceC1088v0 k() {
        return this.f12181i;
    }

    final /* synthetic */ void l(InterfaceC1088v0 interfaceC1088v0) {
        this.f12181i = interfaceC1088v0;
    }

    public final C1929a q() {
        return this.f12176d;
    }

    protected final InterfaceC1088v0 r(Context context, boolean z6) {
        try {
            return AbstractBinderC1080u0.asInterface(DynamiteModule.d(context, z6 ? DynamiteModule.f11412e : DynamiteModule.f11410c, ModuleDescriptor.MODULE_ID).c("com.google.android.gms.measurement.internal.AppMeasurementDynamiteService"));
        } catch (DynamiteModule.LoadingException e6) {
            h(e6, true, false);
            return null;
        }
    }

    public final void s(InterfaceC1958A interfaceC1958A) {
        AbstractC0733p.l(interfaceC1958A);
        List list = this.f12177e;
        synchronized (list) {
            for (int i6 = 0; i6 < list.size(); i6++) {
                try {
                    if (interfaceC1958A.equals(((Pair) list.get(i6)).first)) {
                        Log.w(this.f12173a, "OnEventListener already registered.");
                        return;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            BinderC0993j1 binderC0993j1 = new BinderC0993j1(interfaceC1958A);
            list.add(new Pair(interfaceC1958A, binderC0993j1));
            if (this.f12181i != null) {
                try {
                    this.f12181i.registerOnMeasurementEventListener(binderC0993j1);
                    return;
                } catch (BadParcelableException | NetworkOnMainThreadException | RemoteException | IllegalArgumentException | IllegalStateException | NullPointerException | SecurityException | UnsupportedOperationException unused) {
                    Log.w(this.f12173a, "Failed to register event listener on calling thread. Trying again on the dynamite thread.");
                }
            }
            g(new C0966g1(this, binderC0993j1));
        }
    }

    public final void t(String str, String str2, Bundle bundle) {
        o(str, str2, bundle, true, true, null);
    }

    public final void u(String str, String str2, Object obj, boolean z6) {
        g(new L0(this, str, str2, obj, z6));
    }

    public final void v(Bundle bundle) {
        g(new M0(this, bundle));
    }

    public final void w(String str, String str2, Bundle bundle) {
        g(new N0(this, str, str2, bundle));
    }

    public final List x(String str, String str2) {
        BinderC1064s0 binderC1064s0 = new BinderC1064s0();
        g(new O0(this, str, str2, binderC1064s0));
        List list = (List) BinderC1064s0.f0(binderC1064s0.e0(5000L), List.class);
        return list == null ? Collections.EMPTY_LIST : list;
    }

    public final void y(J0 j02, String str, String str2) {
        g(new P0(this, j02, str, str2));
    }

    public final void z(String str) {
        g(new R0(this, str));
    }
}
