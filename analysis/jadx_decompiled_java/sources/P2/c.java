package P2;

import c2.AbstractC0733p;
import com.google.android.gms.common.util.p;
import com.google.firebase.FirebaseException;
import org.json.JSONObject;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
class c {

    /* renamed from: a, reason: collision with root package name */
    private String f3610a;

    /* renamed from: b, reason: collision with root package name */
    private String f3611b;

    private c(String str, String str2) {
        AbstractC0733p.l(str);
        AbstractC0733p.l(str2);
        this.f3610a = str;
        this.f3611b = str2;
    }

    public static c a(String str) throws FirebaseException {
        JSONObject jSONObject = new JSONObject(str);
        String strA = p.a(jSONObject.optString("challenge"));
        String strA2 = p.a(jSONObject.optString("ttl"));
        if (strA == null || strA2 == null) {
            throw new FirebaseException("Unexpected server response.");
        }
        return new c(strA, strA2);
    }

    public String b() {
        return this.f3610a;
    }
}
