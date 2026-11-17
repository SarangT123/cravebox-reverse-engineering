package B2;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class l implements k {

    /* renamed from: a, reason: collision with root package name */
    private final Object f154a;

    private l(Object obj) {
        this.f154a = obj;
    }

    public static k b(Object obj) {
        if (obj != null) {
            return new l(obj);
        }
        throw new NullPointerException("instance cannot be null");
    }

    @Override // B2.p
    public final Object a() {
        return this.f154a;
    }
}
