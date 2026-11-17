package Y2;

import Z2.F;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import k3.InterfaceC1625a;
import org.json.JSONObject;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class j {

    /* renamed from: a, reason: collision with root package name */
    public static final InterfaceC1625a f5619a = new m3.d().j(a.f5570a).i();

    static j a(String str) {
        JSONObject jSONObject = new JSONObject(str);
        return b(jSONObject.getString("rolloutId"), jSONObject.getString("parameterKey"), jSONObject.getString("parameterValue"), jSONObject.getString("variantId"), jSONObject.getLong("templateVersion"));
    }

    public static j b(String str, String str2, String str3, String str4, long j6) {
        return new b(str, str2, i(str3), str4, j6);
    }

    private static String i(String str) {
        return str.length() > 256 ? str.substring(0, IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER) : str;
    }

    public abstract String c();

    public abstract String d();

    public abstract String e();

    public abstract long f();

    public abstract String g();

    public F.e.d.AbstractC0128e h() {
        return F.e.d.AbstractC0128e.a().d(F.e.d.AbstractC0128e.b.a().c(g()).b(e()).a()).b(c()).c(d()).e(f()).a();
    }
}
