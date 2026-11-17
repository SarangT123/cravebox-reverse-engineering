package s4;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: s4.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1903i {

    /* renamed from: b, reason: collision with root package name */
    private static C1903i f17270b = new C1903i();

    /* renamed from: a, reason: collision with root package name */
    private JSONObject f17271a;

    private C1903i() {
        try {
            this.f17271a = new JSONObject("{}");
        } catch (JSONException unused) {
        }
    }

    public static C1903i h() {
        return f17270b;
    }

    public boolean a(String str) {
        JSONObject jSONObject = this.f17271a;
        if (jSONObject == null) {
            return false;
        }
        return jSONObject.has(str);
    }

    public WritableMap b() throws JSONException {
        WritableMap writableMapCreateMap = Arguments.createMap();
        JSONArray jSONArrayNames = this.f17271a.names();
        for (int i6 = 0; i6 < jSONArrayNames.length(); i6++) {
            try {
                String string = jSONArrayNames.getString(i6);
                AbstractC1907m.g(string, this.f17271a.get(string), writableMapCreateMap);
            } catch (JSONException unused) {
            }
        }
        return writableMapCreateMap;
    }

    public ArrayList c(String str) {
        ArrayList arrayList = new ArrayList();
        JSONObject jSONObject = this.f17271a;
        if (jSONObject != null) {
            try {
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(str);
                if (jSONArrayOptJSONArray != null) {
                    for (int i6 = 0; i6 < jSONArrayOptJSONArray.length(); i6++) {
                        arrayList.add(jSONArrayOptJSONArray.getString(i6));
                    }
                }
            } catch (JSONException unused) {
            }
        }
        return arrayList;
    }

    public boolean d(String str, boolean z6) {
        JSONObject jSONObject = this.f17271a;
        return jSONObject == null ? z6 : jSONObject.optBoolean(str, z6);
    }

    public int e(String str, int i6) {
        JSONObject jSONObject = this.f17271a;
        return jSONObject == null ? i6 : jSONObject.optInt(str, i6);
    }

    public long f(String str, long j6) {
        JSONObject jSONObject = this.f17271a;
        return jSONObject == null ? j6 : jSONObject.optLong(str, j6);
    }

    public String g() {
        return "{}";
    }
}
