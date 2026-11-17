package u2;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public enum u {
    UNINITIALIZED("uninitialized"),
    POLICY("eu_consent_policy"),
    DENIED("denied"),
    GRANTED("granted");


    /* renamed from: m, reason: collision with root package name */
    private final String f17463m;

    u(String str) {
        this.f17463m = str;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.f17463m;
    }
}
