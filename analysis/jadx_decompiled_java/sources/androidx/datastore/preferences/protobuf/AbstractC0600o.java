package androidx.datastore.preferences.protobuf;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: androidx.datastore.preferences.protobuf.o, reason: case insensitive filesystem */
/* loaded from: classes.dex */
abstract class AbstractC0600o {

    /* renamed from: a, reason: collision with root package name */
    private static final AbstractC0598m f8513a = new C0599n();

    /* renamed from: b, reason: collision with root package name */
    private static final AbstractC0598m f8514b = c();

    static AbstractC0598m a() {
        AbstractC0598m abstractC0598m = f8514b;
        if (abstractC0598m != null) {
            return abstractC0598m;
        }
        throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
    }

    static AbstractC0598m b() {
        return f8513a;
    }

    private static AbstractC0598m c() {
        if (S.f8358d) {
            return null;
        }
        try {
            return (AbstractC0598m) Class.forName("androidx.datastore.preferences.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }
}
