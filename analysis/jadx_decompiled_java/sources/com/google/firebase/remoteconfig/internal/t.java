package com.google.firebase.remoteconfig.internal;

import A3.q;
import android.content.SharedPreferences;
import android.util.Log;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class t {

    /* renamed from: f, reason: collision with root package name */
    static final Date f14102f = new Date(-1);

    /* renamed from: g, reason: collision with root package name */
    static final Date f14103g = new Date(-1);

    /* renamed from: a, reason: collision with root package name */
    private final SharedPreferences f14104a;

    /* renamed from: b, reason: collision with root package name */
    private final Object f14105b = new Object();

    /* renamed from: c, reason: collision with root package name */
    private final Object f14106c = new Object();

    /* renamed from: d, reason: collision with root package name */
    private final Object f14107d = new Object();

    /* renamed from: e, reason: collision with root package name */
    private final Object f14108e = new Object();

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static class a {

        /* renamed from: a, reason: collision with root package name */
        private int f14109a;

        /* renamed from: b, reason: collision with root package name */
        private Date f14110b;

        a(int i6, Date date) {
            this.f14109a = i6;
            this.f14110b = date;
        }

        Date a() {
            return this.f14110b;
        }

        int b() {
            return this.f14109a;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static class b {

        /* renamed from: a, reason: collision with root package name */
        private int f14111a;

        /* renamed from: b, reason: collision with root package name */
        private Date f14112b;

        public b(int i6, Date date) {
            this.f14111a = i6;
            this.f14112b = date;
        }

        Date a() {
            return this.f14112b;
        }

        int b() {
            return this.f14111a;
        }
    }

    public t(SharedPreferences sharedPreferences) {
        this.f14104a = sharedPreferences;
    }

    public void a() {
        synchronized (this.f14105b) {
            this.f14104a.edit().clear().commit();
        }
    }

    a b() {
        a aVar;
        synchronized (this.f14106c) {
            aVar = new a(this.f14104a.getInt("num_failed_fetches", 0), new Date(this.f14104a.getLong("backoff_end_time_in_millis", -1L)));
        }
        return aVar;
    }

    public Map c() {
        try {
            JSONObject jSONObject = new JSONObject(this.f14104a.getString("customSignals", "{}"));
            HashMap map = new HashMap();
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                map.put(next, jSONObject.optString(next));
            }
            return map;
        } catch (JSONException unused) {
            return new HashMap();
        }
    }

    public long d() {
        return this.f14104a.getLong("fetch_timeout_in_seconds", 60L);
    }

    public A3.p e() {
        w wVarA;
        synchronized (this.f14105b) {
            long j6 = this.f14104a.getLong("last_fetch_time_in_millis", -1L);
            int i6 = this.f14104a.getInt("last_fetch_status", 0);
            wVarA = w.d().c(i6).d(j6).b(new q.b().d(this.f14104a.getLong("fetch_timeout_in_seconds", 60L)).e(this.f14104a.getLong("minimum_fetch_interval_in_seconds", m.f14033j)).c()).a();
        }
        return wVarA;
    }

    String f() {
        return this.f14104a.getString("last_fetch_etag", null);
    }

    Date g() {
        return new Date(this.f14104a.getLong("last_fetch_time_in_millis", -1L));
    }

    long h() {
        return this.f14104a.getLong("last_template_version", 0L);
    }

    public long i() {
        return this.f14104a.getLong("minimum_fetch_interval_in_seconds", m.f14033j);
    }

    public b j() {
        b bVar;
        synchronized (this.f14107d) {
            bVar = new b(this.f14104a.getInt("num_failed_realtime_streams", 0), new Date(this.f14104a.getLong("realtime_backoff_end_time_in_millis", -1L)));
        }
        return bVar;
    }

    void k() {
        m(0, f14103g);
    }

    void l() {
        s(0, f14103g);
    }

    void m(int i6, Date date) {
        synchronized (this.f14106c) {
            this.f14104a.edit().putInt("num_failed_fetches", i6).putLong("backoff_end_time_in_millis", date.getTime()).apply();
        }
    }

    public void n(A3.q qVar) {
        synchronized (this.f14105b) {
            this.f14104a.edit().putLong("fetch_timeout_in_seconds", qVar.a()).putLong("minimum_fetch_interval_in_seconds", qVar.b()).commit();
        }
    }

    public void o(Map map) {
        synchronized (this.f14108e) {
            try {
                Map mapC = c();
                boolean z6 = false;
                for (Map.Entry entry : map.entrySet()) {
                    String str = (String) entry.getKey();
                    String str2 = (String) entry.getValue();
                    if (str.length() <= 250 && (str2 == null || str2.length() <= 500)) {
                        boolean z7 = true;
                        if (str2 != null) {
                            z6 |= !Objects.equals(mapC.put(str, str2), str2);
                        } else {
                            if (mapC.remove(str) == null) {
                                z7 = false;
                            }
                            z6 |= z7;
                        }
                    }
                    Log.w("FirebaseRemoteConfig", String.format("Invalid custom signal: Custom signal keys must be %d characters or less, and values must be %d characters or less.", 250, 500));
                    return;
                }
                if (z6) {
                    if (mapC.size() > 100) {
                        Log.w("FirebaseRemoteConfig", String.format("Invalid custom signal: Too many custom signals provided. The maximum allowed is %d.", 100));
                        return;
                    }
                    this.f14104a.edit().putString("customSignals", new JSONObject(mapC).toString()).commit();
                    Log.d("FirebaseRemoteConfig", "Keys of updated custom signals: " + c().keySet());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    void p(String str) {
        synchronized (this.f14105b) {
            this.f14104a.edit().putString("last_fetch_etag", str).apply();
        }
    }

    void q(long j6) {
        synchronized (this.f14105b) {
            this.f14104a.edit().putLong("last_template_version", j6).apply();
        }
    }

    public void r(Date date) {
        synchronized (this.f14107d) {
            this.f14104a.edit().putLong("realtime_backoff_end_time_in_millis", date.getTime()).apply();
        }
    }

    void s(int i6, Date date) {
        synchronized (this.f14107d) {
            this.f14104a.edit().putInt("num_failed_realtime_streams", i6).putLong("realtime_backoff_end_time_in_millis", date.getTime()).apply();
        }
    }

    void t() {
        synchronized (this.f14105b) {
            this.f14104a.edit().putInt("last_fetch_status", 1).apply();
        }
    }

    void u(Date date) {
        synchronized (this.f14105b) {
            this.f14104a.edit().putInt("last_fetch_status", -1).putLong("last_fetch_time_in_millis", date.getTime()).apply();
        }
    }

    void v() {
        synchronized (this.f14105b) {
            this.f14104a.edit().putInt("last_fetch_status", 2).apply();
        }
    }
}
