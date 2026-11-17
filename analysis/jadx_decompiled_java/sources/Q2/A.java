package Q2;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class A {

    /* renamed from: a, reason: collision with root package name */
    private final Class f3997a;

    /* renamed from: b, reason: collision with root package name */
    private final Class f3998b;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private @interface a {
    }

    public A(Class cls, Class cls2) {
        this.f3997a = cls;
        this.f3998b = cls2;
    }

    public static A a(Class cls, Class cls2) {
        return new A(cls, cls2);
    }

    public static A b(Class cls) {
        return new A(a.class, cls);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || A.class != obj.getClass()) {
            return false;
        }
        A a6 = (A) obj;
        if (this.f3998b.equals(a6.f3998b)) {
            return this.f3997a.equals(a6.f3997a);
        }
        return false;
    }

    public int hashCode() {
        return (this.f3998b.hashCode() * 31) + this.f3997a.hashCode();
    }

    public String toString() {
        if (this.f3997a == a.class) {
            return this.f3998b.getName();
        }
        return "@" + this.f3997a.getName() + " " + this.f3998b.getName();
    }
}
