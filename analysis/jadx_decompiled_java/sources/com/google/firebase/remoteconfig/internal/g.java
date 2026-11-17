package com.google.firebase.remoteconfig.internal;

import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class g {

    /* renamed from: h, reason: collision with root package name */
    private static final Date f14006h = new Date(0);

    /* renamed from: a, reason: collision with root package name */
    private JSONObject f14007a;

    /* renamed from: b, reason: collision with root package name */
    private JSONObject f14008b;

    /* renamed from: c, reason: collision with root package name */
    private Date f14009c;

    /* renamed from: d, reason: collision with root package name */
    private JSONArray f14010d;

    /* renamed from: e, reason: collision with root package name */
    private JSONObject f14011e;

    /* renamed from: f, reason: collision with root package name */
    private long f14012f;

    /* renamed from: g, reason: collision with root package name */
    private JSONArray f14013g;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static class b {

        /* renamed from: a, reason: collision with root package name */
        private JSONObject f14014a;

        /* renamed from: b, reason: collision with root package name */
        private Date f14015b;

        /* renamed from: c, reason: collision with root package name */
        private JSONArray f14016c;

        /* renamed from: d, reason: collision with root package name */
        private JSONObject f14017d;

        /* renamed from: e, reason: collision with root package name */
        private long f14018e;

        /* renamed from: f, reason: collision with root package name */
        private JSONArray f14019f;

        public g a() {
            return new g(this.f14014a, this.f14015b, this.f14016c, this.f14017d, this.f14018e, this.f14019f);
        }

        public b b(Map map) {
            this.f14014a = new JSONObject(map);
            return this;
        }

        public b c(JSONObject jSONObject) {
            try {
                this.f14014a = new JSONObject(jSONObject.toString());
            } catch (JSONException unused) {
            }
            return this;
        }

        public b d(JSONArray jSONArray) {
            try {
                this.f14016c = new JSONArray(jSONArray.toString());
            } catch (JSONException unused) {
            }
            return this;
        }

        public b e(Date date) {
            this.f14015b = date;
            return this;
        }

        public b f(JSONObject jSONObject) {
            try {
                this.f14017d = new JSONObject(jSONObject.toString());
            } catch (JSONException unused) {
            }
            return this;
        }

        public b g(JSONArray jSONArray) {
            try {
                this.f14019f = new JSONArray(jSONArray.toString());
            } catch (JSONException unused) {
            }
            return this;
        }

        public b h(long j6) {
            this.f14018e = j6;
            return this;
        }

        private b() {
            this.f14014a = new JSONObject();
            this.f14015b = g.f14006h;
            this.f14016c = new JSONArray();
            this.f14017d = new JSONObject();
            this.f14018e = 0L;
            this.f14019f = new JSONArray();
        }
    }

    static g b(JSONObject jSONObject) throws JSONException {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("personalization_metadata_key");
        if (jSONObjectOptJSONObject == null) {
            jSONObjectOptJSONObject = new JSONObject();
        }
        JSONObject jSONObject2 = jSONObjectOptJSONObject;
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("rollout_metadata_key");
        if (jSONArrayOptJSONArray == null) {
            jSONArrayOptJSONArray = new JSONArray();
        }
        return new g(jSONObject.getJSONObject("configs_key"), new Date(jSONObject.getLong("fetch_time_key")), jSONObject.getJSONArray("abt_experiments_key"), jSONObject2, jSONObject.optLong("template_version_number_key"), jSONArrayOptJSONArray);
    }

    private Map c() throws JSONException {
        HashMap map = new HashMap();
        for (int i6 = 0; i6 < j().length(); i6++) {
            JSONObject jSONObject = j().getJSONObject(i6);
            String string = jSONObject.getString("rolloutId");
            String string2 = jSONObject.getString("variantId");
            JSONArray jSONArray = jSONObject.getJSONArray("affectedParameterKeys");
            for (int i7 = 0; i7 < jSONArray.length(); i7++) {
                String string3 = jSONArray.getString(i7);
                if (!map.containsKey(string3)) {
                    map.put(string3, new HashMap());
                }
                Map map2 = (Map) map.get(string3);
                if (map2 != null) {
                    map2.put(string, string2);
                }
            }
        }
        return map;
    }

    private static g d(JSONObject jSONObject) {
        return b(new JSONObject(jSONObject.toString()));
    }

    public static b l() {
        return new b();
    }

    public JSONArray e() {
        return this.f14010d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof g) {
            return this.f14007a.toString().equals(((g) obj).toString());
        }
        return false;
    }

    public Set f(g gVar) throws JSONException {
        JSONObject jSONObjectG = d(gVar.f14007a).g();
        Map mapC = c();
        Map mapC2 = gVar.c();
        HashSet hashSet = new HashSet();
        Iterator<String> itKeys = g().keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            if (!gVar.g().has(next)) {
                hashSet.add(next);
            } else if (!g().get(next).equals(gVar.g().get(next))) {
                hashSet.add(next);
            } else if ((i().has(next) && !gVar.i().has(next)) || (!i().has(next) && gVar.i().has(next))) {
                hashSet.add(next);
            } else if (i().has(next) && gVar.i().has(next) && !i().getJSONObject(next).toString().equals(gVar.i().getJSONObject(next).toString())) {
                hashSet.add(next);
            } else if (mapC.containsKey(next) != mapC2.containsKey(next)) {
                hashSet.add(next);
            } else if (mapC.containsKey(next) && mapC2.containsKey(next) && !((Map) mapC.get(next)).equals(mapC2.get(next))) {
                hashSet.add(next);
            } else {
                jSONObjectG.remove(next);
            }
        }
        Iterator<String> itKeys2 = jSONObjectG.keys();
        while (itKeys2.hasNext()) {
            hashSet.add(itKeys2.next());
        }
        return hashSet;
    }

    public JSONObject g() {
        return this.f14008b;
    }

    public Date h() {
        return this.f14009c;
    }

    public int hashCode() {
        return this.f14007a.hashCode();
    }

    public JSONObject i() {
        return this.f14011e;
    }

    public JSONArray j() {
        return this.f14013g;
    }

    public long k() {
        return this.f14012f;
    }

    public String toString() {
        return this.f14007a.toString();
    }

    private g(JSONObject jSONObject, Date date, JSONArray jSONArray, JSONObject jSONObject2, long j6, JSONArray jSONArray2) throws JSONException {
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("configs_key", jSONObject);
        jSONObject3.put("fetch_time_key", date.getTime());
        jSONObject3.put("abt_experiments_key", jSONArray);
        jSONObject3.put("personalization_metadata_key", jSONObject2);
        jSONObject3.put("template_version_number_key", j6);
        jSONObject3.put("rollout_metadata_key", jSONArray2);
        this.f14008b = jSONObject;
        this.f14009c = date;
        this.f14010d = jSONArray;
        this.f14011e = jSONObject2;
        this.f14012f = j6;
        this.f14013g = jSONArray2;
        this.f14007a = jSONObject3;
    }
}
