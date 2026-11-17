package androidx.datastore.preferences.protobuf;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: androidx.datastore.preferences.protobuf.k, reason: case insensitive filesystem */
/* loaded from: classes.dex */
abstract class AbstractC0596k {

    /* renamed from: a, reason: collision with root package name */
    static final Class f8507a = c();

    public static C0597l a() {
        C0597l c0597lB = b("getEmptyRegistry");
        return c0597lB != null ? c0597lB : C0597l.f8509c;
    }

    private static final C0597l b(String str) {
        Class cls = f8507a;
        if (cls == null) {
            return null;
        }
        try {
            return (C0597l) cls.getDeclaredMethod(str, null).invoke(null, null);
        } catch (Exception unused) {
            return null;
        }
    }

    static Class c() {
        try {
            return Class.forName("androidx.datastore.preferences.protobuf.ExtensionRegistry");
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }
}
