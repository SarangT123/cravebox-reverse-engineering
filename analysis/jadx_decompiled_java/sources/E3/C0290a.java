package E3;

import java.util.List;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: E3.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0290a {

    /* renamed from: a, reason: collision with root package name */
    private final String f765a;

    /* renamed from: b, reason: collision with root package name */
    private final String f766b;

    /* renamed from: c, reason: collision with root package name */
    private final String f767c;

    /* renamed from: d, reason: collision with root package name */
    private final String f768d;

    /* renamed from: e, reason: collision with root package name */
    private final E f769e;

    /* renamed from: f, reason: collision with root package name */
    private final List f770f;

    public C0290a(String packageName, String versionName, String appBuildVersion, String deviceManufacturer, E currentProcessDetails, List appProcessDetails) {
        kotlin.jvm.internal.m.f(packageName, "packageName");
        kotlin.jvm.internal.m.f(versionName, "versionName");
        kotlin.jvm.internal.m.f(appBuildVersion, "appBuildVersion");
        kotlin.jvm.internal.m.f(deviceManufacturer, "deviceManufacturer");
        kotlin.jvm.internal.m.f(currentProcessDetails, "currentProcessDetails");
        kotlin.jvm.internal.m.f(appProcessDetails, "appProcessDetails");
        this.f765a = packageName;
        this.f766b = versionName;
        this.f767c = appBuildVersion;
        this.f768d = deviceManufacturer;
        this.f769e = currentProcessDetails;
        this.f770f = appProcessDetails;
    }

    public final String a() {
        return this.f767c;
    }

    public final List b() {
        return this.f770f;
    }

    public final E c() {
        return this.f769e;
    }

    public final String d() {
        return this.f768d;
    }

    public final String e() {
        return this.f765a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0290a)) {
            return false;
        }
        C0290a c0290a = (C0290a) obj;
        return kotlin.jvm.internal.m.b(this.f765a, c0290a.f765a) && kotlin.jvm.internal.m.b(this.f766b, c0290a.f766b) && kotlin.jvm.internal.m.b(this.f767c, c0290a.f767c) && kotlin.jvm.internal.m.b(this.f768d, c0290a.f768d) && kotlin.jvm.internal.m.b(this.f769e, c0290a.f769e) && kotlin.jvm.internal.m.b(this.f770f, c0290a.f770f);
    }

    public final String f() {
        return this.f766b;
    }

    public int hashCode() {
        return (((((((((this.f765a.hashCode() * 31) + this.f766b.hashCode()) * 31) + this.f767c.hashCode()) * 31) + this.f768d.hashCode()) * 31) + this.f769e.hashCode()) * 31) + this.f770f.hashCode();
    }

    public String toString() {
        return "AndroidApplicationInfo(packageName=" + this.f765a + ", versionName=" + this.f766b + ", appBuildVersion=" + this.f767c + ", deviceManufacturer=" + this.f768d + ", currentProcessDetails=" + this.f769e + ", appProcessDetails=" + this.f770f + ')';
    }
}
