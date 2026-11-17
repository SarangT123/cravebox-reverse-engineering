package E3;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: E3.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0291b {

    /* renamed from: a, reason: collision with root package name */
    private final String f772a;

    /* renamed from: b, reason: collision with root package name */
    private final String f773b;

    /* renamed from: c, reason: collision with root package name */
    private final String f774c;

    /* renamed from: d, reason: collision with root package name */
    private final String f775d;

    /* renamed from: e, reason: collision with root package name */
    private final EnumC0311w f776e;

    /* renamed from: f, reason: collision with root package name */
    private final C0290a f777f;

    public C0291b(String appId, String deviceModel, String sessionSdkVersion, String osVersion, EnumC0311w logEnvironment, C0290a androidAppInfo) {
        kotlin.jvm.internal.m.f(appId, "appId");
        kotlin.jvm.internal.m.f(deviceModel, "deviceModel");
        kotlin.jvm.internal.m.f(sessionSdkVersion, "sessionSdkVersion");
        kotlin.jvm.internal.m.f(osVersion, "osVersion");
        kotlin.jvm.internal.m.f(logEnvironment, "logEnvironment");
        kotlin.jvm.internal.m.f(androidAppInfo, "androidAppInfo");
        this.f772a = appId;
        this.f773b = deviceModel;
        this.f774c = sessionSdkVersion;
        this.f775d = osVersion;
        this.f776e = logEnvironment;
        this.f777f = androidAppInfo;
    }

    public final C0290a a() {
        return this.f777f;
    }

    public final String b() {
        return this.f772a;
    }

    public final String c() {
        return this.f773b;
    }

    public final EnumC0311w d() {
        return this.f776e;
    }

    public final String e() {
        return this.f775d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0291b)) {
            return false;
        }
        C0291b c0291b = (C0291b) obj;
        return kotlin.jvm.internal.m.b(this.f772a, c0291b.f772a) && kotlin.jvm.internal.m.b(this.f773b, c0291b.f773b) && kotlin.jvm.internal.m.b(this.f774c, c0291b.f774c) && kotlin.jvm.internal.m.b(this.f775d, c0291b.f775d) && this.f776e == c0291b.f776e && kotlin.jvm.internal.m.b(this.f777f, c0291b.f777f);
    }

    public final String f() {
        return this.f774c;
    }

    public int hashCode() {
        return (((((((((this.f772a.hashCode() * 31) + this.f773b.hashCode()) * 31) + this.f774c.hashCode()) * 31) + this.f775d.hashCode()) * 31) + this.f776e.hashCode()) * 31) + this.f777f.hashCode();
    }

    public String toString() {
        return "ApplicationInfo(appId=" + this.f772a + ", deviceModel=" + this.f773b + ", sessionSdkVersion=" + this.f774c + ", osVersion=" + this.f775d + ", logEnvironment=" + this.f776e + ", androidAppInfo=" + this.f777f + ')';
    }
}
