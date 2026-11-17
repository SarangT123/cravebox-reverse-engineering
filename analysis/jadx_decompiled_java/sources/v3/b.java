package v3;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class b implements InterfaceC2002a {

    /* renamed from: a, reason: collision with root package name */
    private static b f17579a;

    private b() {
    }

    public static b b() {
        if (f17579a == null) {
            f17579a = new b();
        }
        return f17579a;
    }

    @Override // v3.InterfaceC2002a
    public long a() {
        return System.currentTimeMillis();
    }
}
