package Q2;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class q {

    /* renamed from: a, reason: collision with root package name */
    private final A f4054a;

    /* renamed from: b, reason: collision with root package name */
    private final int f4055b;

    /* renamed from: c, reason: collision with root package name */
    private final int f4056c;

    private q(Class cls, int i6, int i7) {
        this(A.b(cls), i6, i7);
    }

    public static q a(Class cls) {
        return new q(cls, 0, 2);
    }

    private static String b(int i6) {
        if (i6 == 0) {
            return "direct";
        }
        if (i6 == 1) {
            return "provider";
        }
        if (i6 == 2) {
            return "deferred";
        }
        throw new AssertionError("Unsupported injection: " + i6);
    }

    public static q h(Class cls) {
        return new q(cls, 0, 0);
    }

    public static q i(A a6) {
        return new q(a6, 0, 1);
    }

    public static q j(Class cls) {
        return new q(cls, 0, 1);
    }

    public static q k(A a6) {
        return new q(a6, 1, 0);
    }

    public static q l(Class cls) {
        return new q(cls, 1, 0);
    }

    public static q m(A a6) {
        return new q(a6, 1, 1);
    }

    public static q n(Class cls) {
        return new q(cls, 1, 1);
    }

    public static q o(Class cls) {
        return new q(cls, 2, 0);
    }

    public A c() {
        return this.f4054a;
    }

    public boolean d() {
        return this.f4056c == 2;
    }

    public boolean e() {
        return this.f4056c == 0;
    }

    public boolean equals(Object obj) {
        if (obj instanceof q) {
            q qVar = (q) obj;
            if (this.f4054a.equals(qVar.f4054a) && this.f4055b == qVar.f4055b && this.f4056c == qVar.f4056c) {
                return true;
            }
        }
        return false;
    }

    public boolean f() {
        return this.f4055b == 1;
    }

    public boolean g() {
        return this.f4055b == 2;
    }

    public int hashCode() {
        return ((((this.f4054a.hashCode() ^ 1000003) * 1000003) ^ this.f4055b) * 1000003) ^ this.f4056c;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Dependency{anInterface=");
        sb.append(this.f4054a);
        sb.append(", type=");
        int i6 = this.f4055b;
        sb.append(i6 == 1 ? "required" : i6 == 0 ? "optional" : "set");
        sb.append(", injection=");
        sb.append(b(this.f4056c));
        sb.append("}");
        return sb.toString();
    }

    private q(A a6, int i6, int i7) {
        this.f4054a = (A) z.c(a6, "Null dependency anInterface.");
        this.f4055b = i6;
        this.f4056c = i7;
    }
}
