package t5;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
abstract /* synthetic */ class E {

    /* renamed from: a, reason: collision with root package name */
    private static final int f17374a = Runtime.getRuntime().availableProcessors();

    public static final int a() {
        return f17374a;
    }

    public static final String b(String str) {
        try {
            return System.getProperty(str);
        } catch (SecurityException unused) {
            return null;
        }
    }
}
