package androidx.datastore.preferences.protobuf;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
class r implements G {

    /* renamed from: a, reason: collision with root package name */
    private static final r f8588a = new r();

    private r() {
    }

    public static r c() {
        return f8588a;
    }

    @Override // androidx.datastore.preferences.protobuf.G
    public F a(Class cls) {
        if (!AbstractC0603s.class.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Unsupported message type: " + cls.getName());
        }
        try {
            return (F) AbstractC0603s.t(cls.asSubclass(AbstractC0603s.class)).i();
        } catch (Exception e6) {
            throw new RuntimeException("Unable to get message info for " + cls.getName(), e6);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.G
    public boolean b(Class cls) {
        return AbstractC0603s.class.isAssignableFrom(cls);
    }
}
