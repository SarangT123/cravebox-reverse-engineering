package e3;

import W2.G;
import e3.C1442d;
import org.json.JSONObject;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: e3.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
class C1440b implements InterfaceC1447i {
    C1440b() {
    }

    static C1442d b(G g6) {
        return new C1442d(g6.a() + 3600000, new C1442d.b(8, 4), new C1442d.a(true, false, false), 0, 3600, 10.0d, 1.2d, 60);
    }

    @Override // e3.InterfaceC1447i
    public C1442d a(G g6, JSONObject jSONObject) {
        return b(g6);
    }
}
