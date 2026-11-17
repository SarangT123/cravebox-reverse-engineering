package L2;

import M2.a;
import android.util.Log;
import c2.AbstractC0733p;
import com.facebook.react.uimanager.events.PointerEventHelper;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class b extends I2.c {

    /* renamed from: d, reason: collision with root package name */
    private static final String f2954d = "L2.b";

    /* renamed from: a, reason: collision with root package name */
    private final String f2955a;

    /* renamed from: b, reason: collision with root package name */
    private final long f2956b;

    /* renamed from: c, reason: collision with root package name */
    private final long f2957c;

    b(String str, long j6) {
        this(str, j6, new a.C0067a().a());
    }

    public static b c(a aVar) {
        long jG;
        AbstractC0733p.l(aVar);
        try {
            jG = (long) (Double.parseDouble(aVar.b().replace("s", PointerEventHelper.POINTER_TYPE_UNKNOWN)) * 1000.0d);
        } catch (NumberFormatException unused) {
            Map mapB = M2.c.b(aVar.c());
            jG = 1000 * (g(mapB, "exp") - g(mapB, "iat"));
        }
        return new b(aVar.c(), jG);
    }

    public static b d(String str) {
        AbstractC0733p.l(str);
        Map mapB = M2.c.b(str);
        long jG = g(mapB, "iat");
        return new b(str, (g(mapB, "exp") - jG) * 1000, jG * 1000);
    }

    static b e(String str) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject(str);
            return new b(jSONObject.getString("token"), jSONObject.getLong("expiresIn"), jSONObject.getLong("receivedAt"));
        } catch (JSONException e6) {
            Log.e(f2954d, "Could not deserialize token: " + e6.getMessage());
            return null;
        }
    }

    private static long g(Map map, String str) {
        AbstractC0733p.l(map);
        AbstractC0733p.f(str);
        Integer num = (Integer) map.get(str);
        if (num == null) {
            return 0L;
        }
        return num.longValue();
    }

    @Override // I2.c
    public long a() {
        return this.f2956b + this.f2957c;
    }

    @Override // I2.c
    public String b() {
        return this.f2955a;
    }

    long f() {
        return this.f2957c;
    }

    long h() {
        return this.f2956b;
    }

    String i() throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("token", this.f2955a);
            jSONObject.put("receivedAt", this.f2956b);
            jSONObject.put("expiresIn", this.f2957c);
            return jSONObject.toString();
        } catch (JSONException e6) {
            Log.e(f2954d, "Could not serialize token: " + e6.getMessage());
            return null;
        }
    }

    b(String str, long j6, long j7) {
        AbstractC0733p.f(str);
        this.f2955a = str;
        this.f2957c = j6;
        this.f2956b = j7;
    }
}
