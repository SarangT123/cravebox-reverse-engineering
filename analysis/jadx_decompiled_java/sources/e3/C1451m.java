package e3;

import W2.G;
import e3.C1442d;
import org.json.JSONObject;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: e3.m, reason: case insensitive filesystem */
/* loaded from: classes.dex */
class C1451m implements InterfaceC1447i {
    C1451m() {
    }

    private static C1442d.a b(JSONObject jSONObject) {
        return new C1442d.a(jSONObject.optBoolean("collect_reports", true), jSONObject.optBoolean("collect_anrs", false), jSONObject.optBoolean("collect_build_ids", false));
    }

    private static C1442d.b c(JSONObject jSONObject) {
        return new C1442d.b(jSONObject.optInt("max_custom_exception_events", 8), 4);
    }

    private static long d(G g6, long j6, JSONObject jSONObject) {
        return jSONObject.has("expires_at") ? jSONObject.optLong("expires_at") : g6.a() + (j6 * 1000);
    }

    @Override // e3.InterfaceC1447i
    public C1442d a(G g6, JSONObject jSONObject) {
        int iOptInt = jSONObject.optInt("settings_version", 0);
        int iOptInt2 = jSONObject.optInt("cache_duration", 3600);
        return new C1442d(d(g6, iOptInt2, jSONObject), jSONObject.has("session") ? c(jSONObject.getJSONObject("session")) : c(new JSONObject()), b(jSONObject.getJSONObject("features")), iOptInt, iOptInt2, jSONObject.optDouble("on_demand_upload_rate_per_minute", 10.0d), jSONObject.optDouble("on_demand_backoff_base", 1.2d), jSONObject.optInt("on_demand_backoff_step_duration_seconds", 60));
    }
}
