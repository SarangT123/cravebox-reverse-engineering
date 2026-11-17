package L2;

import c2.AbstractC0733p;
import com.google.firebase.FirebaseException;
import org.json.JSONObject;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private String f2952a;

    /* renamed from: b, reason: collision with root package name */
    private String f2953b;

    private a(String str, String str2) {
        AbstractC0733p.l(str);
        AbstractC0733p.l(str2);
        this.f2952a = str;
        this.f2953b = str2;
    }

    public static a a(String str) throws FirebaseException {
        JSONObject jSONObject = new JSONObject(str);
        String strA = com.google.android.gms.common.util.p.a(jSONObject.optString("token"));
        String strA2 = com.google.android.gms.common.util.p.a(jSONObject.optString("ttl"));
        if (strA == null || strA2 == null) {
            throw new FirebaseException("Unexpected server response.");
        }
        return new a(strA, strA2);
    }

    public String b() {
        return this.f2953b;
    }

    public String c() {
        return this.f2952a;
    }
}
