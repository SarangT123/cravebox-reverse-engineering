package androidx.datastore.preferences.protobuf;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
abstract class O {

    /* renamed from: a, reason: collision with root package name */
    private static final M f8351a = c();

    /* renamed from: b, reason: collision with root package name */
    private static final M f8352b = new N();

    static M a() {
        return f8351a;
    }

    static M b() {
        return f8352b;
    }

    private static M c() {
        if (S.f8358d) {
            return null;
        }
        try {
            return (M) Class.forName("androidx.datastore.preferences.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }
}
