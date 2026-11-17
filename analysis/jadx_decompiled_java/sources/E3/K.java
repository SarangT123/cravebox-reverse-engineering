package E3;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class K {

    /* renamed from: a, reason: collision with root package name */
    private final EnumC0299j f668a;

    /* renamed from: b, reason: collision with root package name */
    private final S f669b;

    /* renamed from: c, reason: collision with root package name */
    private final C0291b f670c;

    public K(EnumC0299j eventType, S sessionData, C0291b applicationInfo) {
        kotlin.jvm.internal.m.f(eventType, "eventType");
        kotlin.jvm.internal.m.f(sessionData, "sessionData");
        kotlin.jvm.internal.m.f(applicationInfo, "applicationInfo");
        this.f668a = eventType;
        this.f669b = sessionData;
        this.f670c = applicationInfo;
    }

    public final C0291b a() {
        return this.f670c;
    }

    public final EnumC0299j b() {
        return this.f668a;
    }

    public final S c() {
        return this.f669b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof K)) {
            return false;
        }
        K k6 = (K) obj;
        return this.f668a == k6.f668a && kotlin.jvm.internal.m.b(this.f669b, k6.f669b) && kotlin.jvm.internal.m.b(this.f670c, k6.f670c);
    }

    public int hashCode() {
        return (((this.f668a.hashCode() * 31) + this.f669b.hashCode()) * 31) + this.f670c.hashCode();
    }

    public String toString() {
        return "SessionEvent(eventType=" + this.f668a + ", sessionData=" + this.f669b + ", applicationInfo=" + this.f670c + ')';
    }
}
