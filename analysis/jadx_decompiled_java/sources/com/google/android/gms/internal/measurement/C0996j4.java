package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.StrictMode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import m.C1679a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.google.android.gms.internal.measurement.j4, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0996j4 implements P3 {

    /* renamed from: f, reason: collision with root package name */
    private static final Map f11973f = new C1679a();

    /* renamed from: a, reason: collision with root package name */
    private final SharedPreferences f11974a;

    /* renamed from: b, reason: collision with root package name */
    private SharedPreferences.OnSharedPreferenceChangeListener f11975b;

    /* renamed from: d, reason: collision with root package name */
    private volatile Map f11977d;

    /* renamed from: c, reason: collision with root package name */
    private final Object f11976c = new Object();

    /* renamed from: e, reason: collision with root package name */
    private final List f11978e = new ArrayList();

    private C0996j4(SharedPreferences sharedPreferences, Runnable runnable) {
        this.f11974a = sharedPreferences;
    }

    static C0996j4 c(Context context, String str, Runnable runnable) {
        final C0996j4 c0996j4;
        SharedPreferences sharedPreferencesA;
        if (H3.a() && !str.startsWith("direct_boot:") && !H3.c(context)) {
            return null;
        }
        synchronized (C0996j4.class) {
            Map map = f11973f;
            c0996j4 = (C0996j4) map.get(str);
            if (c0996j4 == null) {
                StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
                try {
                    if (str.startsWith("direct_boot:")) {
                        if (H3.a()) {
                            context = context.createDeviceProtectedStorageContext();
                        }
                        sharedPreferencesA = AbstractC1001k0.a(context, str.substring(12), 0, AbstractC0965g0.f11914a);
                    } else {
                        sharedPreferencesA = AbstractC1001k0.a(context, str, 0, AbstractC0965g0.f11914a);
                    }
                    StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                    c0996j4 = new C0996j4(sharedPreferencesA, runnable);
                    SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener = new SharedPreferences.OnSharedPreferenceChangeListener() { // from class: com.google.android.gms.internal.measurement.i4
                        @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
                        public final /* synthetic */ void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str2) {
                            this.f11968a.e(sharedPreferences, str2);
                        }
                    };
                    c0996j4.f11975b = onSharedPreferenceChangeListener;
                    c0996j4.f11974a.registerOnSharedPreferenceChangeListener(onSharedPreferenceChangeListener);
                    map.put(str, c0996j4);
                } catch (Throwable th) {
                    StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                    throw th;
                }
            }
        }
        return c0996j4;
    }

    static synchronized void d() {
        try {
            Map map = f11973f;
            for (C0996j4 c0996j4 : map.values()) {
                c0996j4.f11974a.unregisterOnSharedPreferenceChangeListener((SharedPreferences.OnSharedPreferenceChangeListener) C2.h.h(c0996j4.f11975b));
            }
            map.clear();
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.google.android.gms.internal.measurement.P3
    public final Object a(String str) {
        Map<String, ?> map = this.f11977d;
        if (map == null) {
            synchronized (this.f11976c) {
                try {
                    map = this.f11977d;
                    if (map == null) {
                        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
                        try {
                            Map<String, ?> all = this.f11974a.getAll();
                            this.f11977d = all;
                            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                            map = all;
                        } catch (Throwable th) {
                            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                            throw th;
                        }
                    }
                } finally {
                }
            }
        }
        if (map != null) {
            return map.get(str);
        }
        return null;
    }

    final /* synthetic */ void e(SharedPreferences sharedPreferences, String str) {
        synchronized (this.f11976c) {
            this.f11977d = null;
            AbstractC0978h4.c();
        }
        synchronized (this) {
            try {
                Iterator it = this.f11978e.iterator();
                if (it.hasNext()) {
                    androidx.appcompat.app.y.a(it.next());
                    throw null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
