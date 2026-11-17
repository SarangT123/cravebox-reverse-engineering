package com.google.firebase;

import android.content.Context;
import android.text.TextUtils;
import c2.AbstractC0731n;
import c2.AbstractC0733p;
import c2.C0735s;
import com.google.android.gms.common.util.p;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class m {

    /* renamed from: a, reason: collision with root package name */
    private final String f13685a;

    /* renamed from: b, reason: collision with root package name */
    private final String f13686b;

    /* renamed from: c, reason: collision with root package name */
    private final String f13687c;

    /* renamed from: d, reason: collision with root package name */
    private final String f13688d;

    /* renamed from: e, reason: collision with root package name */
    private final String f13689e;

    /* renamed from: f, reason: collision with root package name */
    private final String f13690f;

    /* renamed from: g, reason: collision with root package name */
    private final String f13691g;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        private String f13692a;

        /* renamed from: b, reason: collision with root package name */
        private String f13693b;

        /* renamed from: c, reason: collision with root package name */
        private String f13694c;

        /* renamed from: d, reason: collision with root package name */
        private String f13695d;

        /* renamed from: e, reason: collision with root package name */
        private String f13696e;

        /* renamed from: f, reason: collision with root package name */
        private String f13697f;

        /* renamed from: g, reason: collision with root package name */
        private String f13698g;

        public m a() {
            return new m(this.f13693b, this.f13692a, this.f13694c, this.f13695d, this.f13696e, this.f13697f, this.f13698g);
        }

        public b b(String str) {
            this.f13692a = AbstractC0733p.g(str, "ApiKey must be set.");
            return this;
        }

        public b c(String str) {
            this.f13693b = AbstractC0733p.g(str, "ApplicationId must be set.");
            return this;
        }

        public b d(String str) {
            this.f13694c = str;
            return this;
        }

        public b e(String str) {
            this.f13695d = str;
            return this;
        }

        public b f(String str) {
            this.f13696e = str;
            return this;
        }

        public b g(String str) {
            this.f13698g = str;
            return this;
        }

        public b h(String str) {
            this.f13697f = str;
            return this;
        }
    }

    public static m a(Context context) {
        C0735s c0735s = new C0735s(context);
        String strA = c0735s.a("google_app_id");
        if (TextUtils.isEmpty(strA)) {
            return null;
        }
        return new m(strA, c0735s.a("google_api_key"), c0735s.a("firebase_database_url"), c0735s.a("ga_trackingId"), c0735s.a("gcm_defaultSenderId"), c0735s.a("google_storage_bucket"), c0735s.a("project_id"));
    }

    public String b() {
        return this.f13685a;
    }

    public String c() {
        return this.f13686b;
    }

    public String d() {
        return this.f13687c;
    }

    public String e() {
        return this.f13688d;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return AbstractC0731n.a(this.f13686b, mVar.f13686b) && AbstractC0731n.a(this.f13685a, mVar.f13685a) && AbstractC0731n.a(this.f13687c, mVar.f13687c) && AbstractC0731n.a(this.f13688d, mVar.f13688d) && AbstractC0731n.a(this.f13689e, mVar.f13689e) && AbstractC0731n.a(this.f13690f, mVar.f13690f) && AbstractC0731n.a(this.f13691g, mVar.f13691g);
    }

    public String f() {
        return this.f13689e;
    }

    public String g() {
        return this.f13691g;
    }

    public String h() {
        return this.f13690f;
    }

    public int hashCode() {
        return AbstractC0731n.b(this.f13686b, this.f13685a, this.f13687c, this.f13688d, this.f13689e, this.f13690f, this.f13691g);
    }

    public String toString() {
        return AbstractC0731n.c(this).a("applicationId", this.f13686b).a("apiKey", this.f13685a).a("databaseUrl", this.f13687c).a("gcmSenderId", this.f13689e).a("storageBucket", this.f13690f).a("projectId", this.f13691g).toString();
    }

    private m(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        AbstractC0733p.p(!p.b(str), "ApplicationId must be set.");
        this.f13686b = str;
        this.f13685a = str2;
        this.f13687c = str3;
        this.f13688d = str4;
        this.f13689e = str5;
        this.f13690f = str6;
        this.f13691g = str7;
    }
}
