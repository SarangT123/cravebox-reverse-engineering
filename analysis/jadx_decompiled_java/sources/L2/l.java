package L2;

import org.json.JSONObject;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class l {

    /* renamed from: a, reason: collision with root package name */
    private int f2989a;

    /* renamed from: b, reason: collision with root package name */
    private String f2990b;

    private l(int i6, String str) {
        this.f2989a = i6;
        this.f2990b = str;
    }

    public static l a(String str) {
        JSONObject jSONObject = new JSONObject(new JSONObject(str).optString("error"));
        return new l(jSONObject.optInt("code"), jSONObject.optString("message"));
    }

    public int b() {
        return this.f2989a;
    }

    public String c() {
        return this.f2990b;
    }
}
