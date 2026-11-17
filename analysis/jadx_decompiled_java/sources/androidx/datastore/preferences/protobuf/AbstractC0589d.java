package androidx.datastore.preferences.protobuf;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: androidx.datastore.preferences.protobuf.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
abstract class AbstractC0589d {

    /* renamed from: a, reason: collision with root package name */
    private static boolean f8394a;

    /* renamed from: b, reason: collision with root package name */
    private static final Class f8395b = a("libcore.io.Memory");

    /* renamed from: c, reason: collision with root package name */
    private static final boolean f8396c;

    static {
        f8396c = (f8394a || a("org.robolectric.Robolectric") == null) ? false : true;
    }

    private static Class a(String str) {
        try {
            return Class.forName(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    static Class b() {
        return f8395b;
    }

    static boolean c() {
        if (f8394a) {
            return true;
        }
        return (f8395b == null || f8396c) ? false : true;
    }
}
