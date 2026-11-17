package E3;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class S {

    /* renamed from: a, reason: collision with root package name */
    private final String f702a;

    /* renamed from: b, reason: collision with root package name */
    private final String f703b;

    /* renamed from: c, reason: collision with root package name */
    private final int f704c;

    /* renamed from: d, reason: collision with root package name */
    private final long f705d;

    /* renamed from: e, reason: collision with root package name */
    private final C0294e f706e;

    /* renamed from: f, reason: collision with root package name */
    private final String f707f;

    /* renamed from: g, reason: collision with root package name */
    private final String f708g;

    public S(String sessionId, String firstSessionId, int i6, long j6, C0294e dataCollectionStatus, String firebaseInstallationId, String firebaseAuthenticationToken) {
        kotlin.jvm.internal.m.f(sessionId, "sessionId");
        kotlin.jvm.internal.m.f(firstSessionId, "firstSessionId");
        kotlin.jvm.internal.m.f(dataCollectionStatus, "dataCollectionStatus");
        kotlin.jvm.internal.m.f(firebaseInstallationId, "firebaseInstallationId");
        kotlin.jvm.internal.m.f(firebaseAuthenticationToken, "firebaseAuthenticationToken");
        this.f702a = sessionId;
        this.f703b = firstSessionId;
        this.f704c = i6;
        this.f705d = j6;
        this.f706e = dataCollectionStatus;
        this.f707f = firebaseInstallationId;
        this.f708g = firebaseAuthenticationToken;
    }

    public final C0294e a() {
        return this.f706e;
    }

    public final long b() {
        return this.f705d;
    }

    public final String c() {
        return this.f708g;
    }

    public final String d() {
        return this.f707f;
    }

    public final String e() {
        return this.f703b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof S)) {
            return false;
        }
        S s6 = (S) obj;
        return kotlin.jvm.internal.m.b(this.f702a, s6.f702a) && kotlin.jvm.internal.m.b(this.f703b, s6.f703b) && this.f704c == s6.f704c && this.f705d == s6.f705d && kotlin.jvm.internal.m.b(this.f706e, s6.f706e) && kotlin.jvm.internal.m.b(this.f707f, s6.f707f) && kotlin.jvm.internal.m.b(this.f708g, s6.f708g);
    }

    public final String f() {
        return this.f702a;
    }

    public final int g() {
        return this.f704c;
    }

    public int hashCode() {
        return (((((((((((this.f702a.hashCode() * 31) + this.f703b.hashCode()) * 31) + Integer.hashCode(this.f704c)) * 31) + Long.hashCode(this.f705d)) * 31) + this.f706e.hashCode()) * 31) + this.f707f.hashCode()) * 31) + this.f708g.hashCode();
    }

    public String toString() {
        return "SessionInfo(sessionId=" + this.f702a + ", firstSessionId=" + this.f703b + ", sessionIndex=" + this.f704c + ", eventTimestampUs=" + this.f705d + ", dataCollectionStatus=" + this.f706e + ", firebaseInstallationId=" + this.f707f + ", firebaseAuthenticationToken=" + this.f708g + ')';
    }
}
