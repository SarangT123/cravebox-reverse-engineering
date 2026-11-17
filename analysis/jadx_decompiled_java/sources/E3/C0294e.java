package E3;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: E3.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0294e {

    /* renamed from: a, reason: collision with root package name */
    private final EnumC0293d f824a;

    /* renamed from: b, reason: collision with root package name */
    private final EnumC0293d f825b;

    /* renamed from: c, reason: collision with root package name */
    private final double f826c;

    public C0294e(EnumC0293d performance, EnumC0293d crashlytics, double d6) {
        kotlin.jvm.internal.m.f(performance, "performance");
        kotlin.jvm.internal.m.f(crashlytics, "crashlytics");
        this.f824a = performance;
        this.f825b = crashlytics;
        this.f826c = d6;
    }

    public final EnumC0293d a() {
        return this.f825b;
    }

    public final EnumC0293d b() {
        return this.f824a;
    }

    public final double c() {
        return this.f826c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0294e)) {
            return false;
        }
        C0294e c0294e = (C0294e) obj;
        return this.f824a == c0294e.f824a && this.f825b == c0294e.f825b && Double.compare(this.f826c, c0294e.f826c) == 0;
    }

    public int hashCode() {
        return (((this.f824a.hashCode() * 31) + this.f825b.hashCode()) * 31) + Double.hashCode(this.f826c);
    }

    public String toString() {
        return "DataCollectionStatus(performance=" + this.f824a + ", crashlytics=" + this.f825b + ", sessionSamplingRate=" + this.f826c + ')';
    }
}
