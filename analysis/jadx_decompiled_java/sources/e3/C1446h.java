package e3;

import W2.G;
import org.json.JSONObject;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: e3.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1446h {

    /* renamed from: a, reason: collision with root package name */
    private final G f15325a;

    C1446h(G g6) {
        this.f15325a = g6;
    }

    private static InterfaceC1447i a(int i6) {
        if (i6 == 3) {
            return new C1451m();
        }
        T2.g.f().d("Could not determine SettingsJsonTransform for settings version " + i6 + ". Using default settings values.");
        return new C1440b();
    }

    public C1442d b(JSONObject jSONObject) {
        return a(jSONObject.getInt("settings_version")).a(this.f15325a, jSONObject);
    }
}
