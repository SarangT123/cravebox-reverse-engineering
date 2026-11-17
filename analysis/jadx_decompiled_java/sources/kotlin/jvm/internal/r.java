package kotlin.jvm.internal;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class r implements InterfaceC1650e {

    /* renamed from: m, reason: collision with root package name */
    private final Class f16175m;

    /* renamed from: n, reason: collision with root package name */
    private final String f16176n;

    public r(Class jClass, String moduleName) {
        m.f(jClass, "jClass");
        m.f(moduleName, "moduleName");
        this.f16175m = jClass;
        this.f16176n = moduleName;
    }

    @Override // kotlin.jvm.internal.InterfaceC1650e
    public Class c() {
        return this.f16175m;
    }

    public boolean equals(Object obj) {
        return (obj instanceof r) && m.b(c(), ((r) obj).c());
    }

    public int hashCode() {
        return c().hashCode();
    }

    public String toString() {
        return c() + " (Kotlin reflection is not available)";
    }
}
