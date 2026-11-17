package W2;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public enum I {
    DEVELOPER(1),
    USER_SIDELOAD(2),
    TEST_DISTRIBUTION(3),
    APP_STORE(4);


    /* renamed from: m, reason: collision with root package name */
    private final int f5113m;

    I(int i6) {
        this.f5113m = i6;
    }

    public static I i(String str) {
        return str != null ? APP_STORE : DEVELOPER;
    }

    public int j() {
        return this.f5113m;
    }

    @Override // java.lang.Enum
    public String toString() {
        return Integer.toString(this.f5113m);
    }
}
