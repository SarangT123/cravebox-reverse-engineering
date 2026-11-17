package B3;

import android.util.Log;
import com.facebook.react.uimanager.events.PointerEventHelper;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigClientException;
import com.google.firebase.remoteconfig.internal.f;
import com.google.firebase.remoteconfig.internal.g;
import java.util.HashSet;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    f f158a;

    /* renamed from: b, reason: collision with root package name */
    f f159b;

    a(f fVar, f fVar2) {
        this.f158a = fVar;
        this.f159b = fVar2;
    }

    public static a a(f fVar, f fVar2) {
        return new a(fVar, fVar2);
    }

    private String c(String str) {
        String strD = d(this.f158a, str);
        if (strD != null) {
            return strD;
        }
        String strD2 = d(this.f159b, str);
        return strD2 != null ? strD2 : PointerEventHelper.POINTER_TYPE_UNKNOWN;
    }

    private static String d(f fVar, String str) {
        g gVarF = fVar.f();
        if (gVarF == null) {
            return null;
        }
        try {
            return gVarF.g().getString(str);
        } catch (JSONException unused) {
            return null;
        }
    }

    D3.e b(g gVar) throws JSONException, FirebaseRemoteConfigClientException {
        JSONArray jSONArrayJ = gVar.j();
        long jK = gVar.k();
        HashSet hashSet = new HashSet();
        for (int i6 = 0; i6 < jSONArrayJ.length(); i6++) {
            try {
                JSONObject jSONObject = jSONArrayJ.getJSONObject(i6);
                String string = jSONObject.getString("rolloutId");
                JSONArray jSONArray = jSONObject.getJSONArray("affectedParameterKeys");
                if (jSONArray.length() > 1) {
                    Log.w("FirebaseRemoteConfig", String.format("Rollout has multiple affected parameter keys.Only the first key will be included in RolloutsState. rolloutId: %s, affectedParameterKeys: %s", string, jSONArray));
                }
                String strOptString = jSONArray.optString(0, PointerEventHelper.POINTER_TYPE_UNKNOWN);
                hashSet.add(D3.d.a().d(string).f(jSONObject.getString("variantId")).b(strOptString).c(c(strOptString)).e(jK).a());
            } catch (JSONException e6) {
                throw new FirebaseRemoteConfigClientException("Exception parsing rollouts metadata to create RolloutsState.", e6);
            }
        }
        return D3.e.a(hashSet);
    }
}
