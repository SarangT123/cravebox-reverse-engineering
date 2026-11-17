package d0;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public enum i0 {
    ON_CONNECTED("OnConnected");


    /* renamed from: m, reason: collision with root package name */
    final String f14886m;

    i0(String str) {
        this.f14886m = str;
    }

    public static i0 i(String str) {
        for (i0 i0Var : values()) {
            if (i0Var.f14886m.equals(str)) {
                return i0Var;
            }
        }
        return null;
    }
}
