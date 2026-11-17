package com.google.firebase.messaging;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import com.google.firebase.messaging.AbstractC1322e;
import d2.AbstractC1375a;
import java.util.Map;
import m.C1679a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class W extends AbstractC1375a {
    public static final Parcelable.Creator<W> CREATOR = new X();

    /* renamed from: m, reason: collision with root package name */
    Bundle f13752m;

    /* renamed from: n, reason: collision with root package name */
    private Map f13753n;

    /* renamed from: o, reason: collision with root package name */
    private c f13754o;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static class b {

        /* renamed from: a, reason: collision with root package name */
        private final Bundle f13755a;

        /* renamed from: b, reason: collision with root package name */
        private final Map f13756b;

        public b(String str) {
            Bundle bundle = new Bundle();
            this.f13755a = bundle;
            this.f13756b = new C1679a();
            if (!TextUtils.isEmpty(str)) {
                bundle.putString("google.to", str);
                return;
            }
            throw new IllegalArgumentException("Invalid to: " + str);
        }

        public b a(String str, String str2) {
            this.f13756b.put(str, str2);
            return this;
        }

        public W b() {
            Bundle bundle = new Bundle();
            for (Map.Entry entry : this.f13756b.entrySet()) {
                bundle.putString((String) entry.getKey(), (String) entry.getValue());
            }
            bundle.putAll(this.f13755a);
            this.f13755a.remove("from");
            return new W(bundle);
        }

        public b c(String str) {
            this.f13755a.putString("collapse_key", str);
            return this;
        }

        public b d(String str) {
            this.f13755a.putString("google.message_id", str);
            return this;
        }

        public b e(String str) {
            this.f13755a.putString("message_type", str);
            return this;
        }

        public b f(int i6) {
            this.f13755a.putString("google.ttl", String.valueOf(i6));
            return this;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static class c {

        /* renamed from: a, reason: collision with root package name */
        private final String f13757a;

        /* renamed from: b, reason: collision with root package name */
        private final String f13758b;

        /* renamed from: c, reason: collision with root package name */
        private final String[] f13759c;

        /* renamed from: d, reason: collision with root package name */
        private final String f13760d;

        /* renamed from: e, reason: collision with root package name */
        private final String f13761e;

        /* renamed from: f, reason: collision with root package name */
        private final String[] f13762f;

        /* renamed from: g, reason: collision with root package name */
        private final String f13763g;

        /* renamed from: h, reason: collision with root package name */
        private final String f13764h;

        /* renamed from: i, reason: collision with root package name */
        private final String f13765i;

        /* renamed from: j, reason: collision with root package name */
        private final String f13766j;

        /* renamed from: k, reason: collision with root package name */
        private final String f13767k;

        /* renamed from: l, reason: collision with root package name */
        private final String f13768l;

        /* renamed from: m, reason: collision with root package name */
        private final String f13769m;

        /* renamed from: n, reason: collision with root package name */
        private final Uri f13770n;

        /* renamed from: o, reason: collision with root package name */
        private final String f13771o;

        /* renamed from: p, reason: collision with root package name */
        private final Integer f13772p;

        /* renamed from: q, reason: collision with root package name */
        private final Integer f13773q;

        /* renamed from: r, reason: collision with root package name */
        private final Integer f13774r;

        /* renamed from: s, reason: collision with root package name */
        private final int[] f13775s;

        /* renamed from: t, reason: collision with root package name */
        private final Long f13776t;

        /* renamed from: u, reason: collision with root package name */
        private final boolean f13777u;

        /* renamed from: v, reason: collision with root package name */
        private final boolean f13778v;

        /* renamed from: w, reason: collision with root package name */
        private final boolean f13779w;

        /* renamed from: x, reason: collision with root package name */
        private final boolean f13780x;

        /* renamed from: y, reason: collision with root package name */
        private final boolean f13781y;

        /* renamed from: z, reason: collision with root package name */
        private final long[] f13782z;

        private static String[] j(N n6, String str) {
            Object[] objArrG = n6.g(str);
            if (objArrG == null) {
                return null;
            }
            String[] strArr = new String[objArrG.length];
            for (int i6 = 0; i6 < objArrG.length; i6++) {
                strArr[i6] = String.valueOf(objArrG[i6]);
            }
            return strArr;
        }

        public String a() {
            return this.f13760d;
        }

        public String[] b() {
            return this.f13762f;
        }

        public String c() {
            return this.f13761e;
        }

        public String d() {
            return this.f13769m;
        }

        public String e() {
            return this.f13768l;
        }

        public String f() {
            return this.f13767k;
        }

        public String g() {
            return this.f13763g;
        }

        public Uri h() {
            String str = this.f13764h;
            if (str != null) {
                return Uri.parse(str);
            }
            return null;
        }

        public Uri i() {
            return this.f13770n;
        }

        public Integer k() {
            return this.f13774r;
        }

        public Integer l() {
            return this.f13772p;
        }

        public String m() {
            return this.f13765i;
        }

        public String n() {
            return this.f13771o;
        }

        public String o() {
            return this.f13757a;
        }

        public String[] p() {
            return this.f13759c;
        }

        public String q() {
            return this.f13758b;
        }

        public Integer r() {
            return this.f13773q;
        }

        private c(N n6) {
            this.f13757a = n6.p("gcm.n.title");
            this.f13758b = n6.h("gcm.n.title");
            this.f13759c = j(n6, "gcm.n.title");
            this.f13760d = n6.p("gcm.n.body");
            this.f13761e = n6.h("gcm.n.body");
            this.f13762f = j(n6, "gcm.n.body");
            this.f13763g = n6.p("gcm.n.icon");
            this.f13765i = n6.o();
            this.f13766j = n6.p("gcm.n.tag");
            this.f13767k = n6.p("gcm.n.color");
            this.f13768l = n6.p("gcm.n.click_action");
            this.f13769m = n6.p("gcm.n.android_channel_id");
            this.f13770n = n6.f();
            this.f13764h = n6.p("gcm.n.image");
            this.f13771o = n6.p("gcm.n.ticker");
            this.f13772p = n6.b("gcm.n.notification_priority");
            this.f13773q = n6.b("gcm.n.visibility");
            this.f13774r = n6.b("gcm.n.notification_count");
            this.f13777u = n6.a("gcm.n.sticky");
            this.f13778v = n6.a("gcm.n.local_only");
            this.f13779w = n6.a("gcm.n.default_sound");
            this.f13780x = n6.a("gcm.n.default_vibrate_timings");
            this.f13781y = n6.a("gcm.n.default_light_settings");
            this.f13776t = n6.j("gcm.n.event_time");
            this.f13775s = n6.e();
            this.f13782z = n6.q();
        }
    }

    public W(Bundle bundle) {
        this.f13752m = bundle;
    }

    private int l(String str) {
        if ("high".equals(str)) {
            return 1;
        }
        return "normal".equals(str) ? 2 : 0;
    }

    public String d() {
        return this.f13752m.getString("collapse_key");
    }

    public Map e() {
        if (this.f13753n == null) {
            this.f13753n = AbstractC1322e.a.a(this.f13752m);
        }
        return this.f13753n;
    }

    public String f() {
        return this.f13752m.getString("from");
    }

    public String i() {
        String string = this.f13752m.getString("google.message_id");
        return string == null ? this.f13752m.getString("message_id") : string;
    }

    public String m() {
        return this.f13752m.getString("message_type");
    }

    public c n() {
        if (this.f13754o == null && N.t(this.f13752m)) {
            this.f13754o = new c(new N(this.f13752m));
        }
        return this.f13754o;
    }

    public int o() {
        String string = this.f13752m.getString("google.original_priority");
        if (string == null) {
            string = this.f13752m.getString("google.priority");
        }
        return l(string);
    }

    public int q() {
        String string = this.f13752m.getString("google.delivered_priority");
        if (string == null) {
            if ("1".equals(this.f13752m.getString("google.priority_reduced"))) {
                return 2;
            }
            string = this.f13752m.getString("google.priority");
        }
        return l(string);
    }

    public long r() {
        Object obj = this.f13752m.get("google.sent_time");
        if (obj instanceof Long) {
            return ((Long) obj).longValue();
        }
        if (!(obj instanceof String)) {
            return 0L;
        }
        try {
            return Long.parseLong((String) obj);
        } catch (NumberFormatException unused) {
            Log.w("FirebaseMessaging", "Invalid sent time: " + obj);
            return 0L;
        }
    }

    public String t() {
        return this.f13752m.getString("google.to");
    }

    public int v() {
        Object obj = this.f13752m.get("google.ttl");
        if (obj instanceof Integer) {
            return ((Integer) obj).intValue();
        }
        if (!(obj instanceof String)) {
            return 0;
        }
        try {
            return Integer.parseInt((String) obj);
        } catch (NumberFormatException unused) {
            Log.w("FirebaseMessaging", "Invalid TTL: " + obj);
            return 0;
        }
    }

    void w(Intent intent) {
        intent.putExtras(this.f13752m);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i6) {
        X.c(this, parcel, i6);
    }
}
