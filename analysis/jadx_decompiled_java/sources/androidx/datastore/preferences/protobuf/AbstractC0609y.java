package androidx.datastore.preferences.protobuf;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: androidx.datastore.preferences.protobuf.y, reason: case insensitive filesystem */
/* loaded from: classes.dex */
abstract class AbstractC0609y {

    /* renamed from: a, reason: collision with root package name */
    private static final InterfaceC0607w f8621a = c();

    /* renamed from: b, reason: collision with root package name */
    private static final InterfaceC0607w f8622b = new C0608x();

    static InterfaceC0607w a() {
        return f8621a;
    }

    static InterfaceC0607w b() {
        return f8622b;
    }

    private static InterfaceC0607w c() {
        if (S.f8358d) {
            return null;
        }
        try {
            return (InterfaceC0607w) Class.forName("androidx.datastore.preferences.protobuf.ListFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }
}
