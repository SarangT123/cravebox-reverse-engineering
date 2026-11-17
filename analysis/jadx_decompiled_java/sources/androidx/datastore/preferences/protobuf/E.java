package androidx.datastore.preferences.protobuf;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
abstract class E {

    /* renamed from: a, reason: collision with root package name */
    private static final C f8323a = c();

    /* renamed from: b, reason: collision with root package name */
    private static final C f8324b = new D();

    static C a() {
        return f8323a;
    }

    static C b() {
        return f8324b;
    }

    private static C c() {
        if (S.f8358d) {
            return null;
        }
        try {
            return (C) Class.forName("androidx.datastore.preferences.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }
}
