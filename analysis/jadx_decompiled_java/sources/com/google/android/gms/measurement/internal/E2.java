package com.google.android.gms.measurement.internal;

import S1.a;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Pair;
import android.util.SparseArray;
import c2.AbstractC0733p;
import com.facebook.react.uimanager.events.PointerEventHelper;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class E2 extends B3 {

    /* renamed from: A, reason: collision with root package name */
    static final Pair f12345A = new Pair(PointerEventHelper.POINTER_TYPE_UNKNOWN, 0L);

    /* renamed from: c, reason: collision with root package name */
    private SharedPreferences f12346c;

    /* renamed from: d, reason: collision with root package name */
    private SharedPreferences f12347d;

    /* renamed from: e, reason: collision with root package name */
    public C2 f12348e;

    /* renamed from: f, reason: collision with root package name */
    public final B2 f12349f;

    /* renamed from: g, reason: collision with root package name */
    public final B2 f12350g;

    /* renamed from: h, reason: collision with root package name */
    public final D2 f12351h;

    /* renamed from: i, reason: collision with root package name */
    private String f12352i;

    /* renamed from: j, reason: collision with root package name */
    private boolean f12353j;

    /* renamed from: k, reason: collision with root package name */
    private long f12354k;

    /* renamed from: l, reason: collision with root package name */
    public final B2 f12355l;

    /* renamed from: m, reason: collision with root package name */
    public final C1314z2 f12356m;

    /* renamed from: n, reason: collision with root package name */
    public final D2 f12357n;

    /* renamed from: o, reason: collision with root package name */
    public final A2 f12358o;

    /* renamed from: p, reason: collision with root package name */
    public final C1314z2 f12359p;

    /* renamed from: q, reason: collision with root package name */
    public final B2 f12360q;

    /* renamed from: r, reason: collision with root package name */
    public final B2 f12361r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f12362s;

    /* renamed from: t, reason: collision with root package name */
    public final C1314z2 f12363t;

    /* renamed from: u, reason: collision with root package name */
    public final C1314z2 f12364u;

    /* renamed from: v, reason: collision with root package name */
    public final B2 f12365v;

    /* renamed from: w, reason: collision with root package name */
    public final D2 f12366w;

    /* renamed from: x, reason: collision with root package name */
    public final D2 f12367x;

    /* renamed from: y, reason: collision with root package name */
    public final B2 f12368y;

    /* renamed from: z, reason: collision with root package name */
    public final A2 f12369z;

    E2(X2 x22) {
        super(x22);
        this.f12355l = new B2(this, "session_timeout", 1800000L);
        this.f12356m = new C1314z2(this, "start_new_session", true);
        this.f12360q = new B2(this, "last_pause_time", 0L);
        this.f12361r = new B2(this, "session_id", 0L);
        this.f12357n = new D2(this, "non_personalized_ads", null);
        this.f12358o = new A2(this, "last_received_uri_timestamps_by_source", null);
        this.f12359p = new C1314z2(this, "allow_remote_dynamite", false);
        this.f12349f = new B2(this, "first_open_time", 0L);
        this.f12350g = new B2(this, "app_install_time", 0L);
        this.f12351h = new D2(this, "app_instance_id", null);
        this.f12363t = new C1314z2(this, "app_backgrounded", false);
        this.f12364u = new C1314z2(this, "deep_link_retrieval_complete", false);
        this.f12365v = new B2(this, "deep_link_retrieval_attempts", 0L);
        this.f12366w = new D2(this, "firebase_feature_rollouts", null);
        this.f12367x = new D2(this, "deferred_attribution_cache", null);
        this.f12368y = new B2(this, "deferred_attribution_cache_timestamp", 0L);
        this.f12369z = new A2(this, "default_event_parameters", null);
    }

    final boolean A(long j6) {
        return j6 - this.f12355l.a() > this.f12360q.a();
    }

    @Override // com.google.android.gms.measurement.internal.B3
    protected final boolean i() {
        return true;
    }

    @Override // com.google.android.gms.measurement.internal.B3
    protected final void j() {
        X2 x22 = this.f12243a;
        SharedPreferences sharedPreferences = x22.e().getSharedPreferences("com.google.android.gms.measurement.prefs", 0);
        this.f12346c = sharedPreferences;
        boolean z6 = sharedPreferences.getBoolean("has_been_opened", false);
        this.f12362s = z6;
        if (!z6) {
            SharedPreferences.Editor editorEdit = this.f12346c.edit();
            editorEdit.putBoolean("has_been_opened", true);
            editorEdit.apply();
        }
        x22.w();
        this.f12348e = new C2(this, "health_monitor", Math.max(0L, ((Long) AbstractC1154d2.f12834d.b(null)).longValue()), null);
    }

    final Pair o(String str) {
        h();
        if (!w().o(u2.v.AD_STORAGE)) {
            return new Pair(PointerEventHelper.POINTER_TYPE_UNKNOWN, Boolean.FALSE);
        }
        X2 x22 = this.f12243a;
        long jC = x22.f().c();
        String str2 = this.f12352i;
        if (str2 != null && jC < this.f12354k) {
            return new Pair(str2, Boolean.valueOf(this.f12353j));
        }
        this.f12354k = jC + x22.w().D(str, AbstractC1154d2.f12828b);
        S1.a.b(true);
        try {
            a.C0089a c0089aA = S1.a.a(x22.e());
            this.f12352i = PointerEventHelper.POINTER_TYPE_UNKNOWN;
            String strA = c0089aA.a();
            if (strA != null) {
                this.f12352i = strA;
            }
            this.f12353j = c0089aA.b();
        } catch (Exception e6) {
            this.f12243a.a().v().b("Unable to get advertising id", e6);
            this.f12352i = PointerEventHelper.POINTER_TYPE_UNKNOWN;
        }
        S1.a.b(false);
        return new Pair(this.f12352i, Boolean.valueOf(this.f12353j));
    }

    protected final SharedPreferences p() {
        h();
        l();
        AbstractC0733p.l(this.f12346c);
        return this.f12346c;
    }

    protected final SharedPreferences q() {
        h();
        l();
        if (this.f12347d == null) {
            X2 x22 = this.f12243a;
            String strValueOf = String.valueOf(x22.e().getPackageName());
            C1238o2 c1238o2W = x22.a().w();
            String strConcat = strValueOf.concat("_preferences");
            c1238o2W.b("Default prefs file", strConcat);
            this.f12347d = x22.e().getSharedPreferences(strConcat, 0);
        }
        return this.f12347d;
    }

    final SparseArray r() {
        Bundle bundleA = this.f12358o.a();
        int[] intArray = bundleA.getIntArray("uriSources");
        long[] longArray = bundleA.getLongArray("uriTimestamps");
        if (intArray == null || longArray == null) {
            return new SparseArray();
        }
        if (intArray.length != longArray.length) {
            this.f12243a.a().o().a("Trigger URI source and timestamp array lengths do not match");
            return new SparseArray();
        }
        SparseArray sparseArray = new SparseArray();
        for (int i6 = 0; i6 < intArray.length; i6++) {
            sparseArray.put(intArray[i6], Long.valueOf(longArray[i6]));
        }
        return sparseArray;
    }

    final void s(Boolean bool) {
        h();
        SharedPreferences.Editor editorEdit = p().edit();
        if (bool != null) {
            editorEdit.putBoolean("measurement_enabled", bool.booleanValue());
        } else {
            editorEdit.remove("measurement_enabled");
        }
        editorEdit.apply();
    }

    final Boolean t() {
        h();
        if (p().contains("measurement_enabled")) {
            return Boolean.valueOf(p().getBoolean("measurement_enabled", true));
        }
        return null;
    }

    final C1304y u() {
        h();
        return C1304y.g(p().getString("dma_consent_settings", null));
    }

    final boolean v(int i6) {
        return E3.u(i6, p().getInt("consent_source", 100));
    }

    final E3 w() {
        h();
        return E3.f(p().getString("consent_settings", "G1"), p().getInt("consent_source", 100));
    }

    protected final boolean x(O5 o52) {
        h();
        String string = p().getString("stored_tcf_param", PointerEventHelper.POINTER_TYPE_UNKNOWN);
        String strA = o52.a();
        if (strA.equals(string)) {
            return false;
        }
        SharedPreferences.Editor editorEdit = p().edit();
        editorEdit.putString("stored_tcf_param", strA);
        editorEdit.apply();
        return true;
    }

    final void y(boolean z6) {
        h();
        this.f12243a.a().w().b("App measurement setting deferred collection", Boolean.valueOf(z6));
        SharedPreferences.Editor editorEdit = p().edit();
        editorEdit.putBoolean("deferred_analytics_collection", z6);
        editorEdit.apply();
    }

    final boolean z() {
        SharedPreferences sharedPreferences = this.f12346c;
        if (sharedPreferences == null) {
            return false;
        }
        return sharedPreferences.contains("deferred_analytics_collection");
    }
}
