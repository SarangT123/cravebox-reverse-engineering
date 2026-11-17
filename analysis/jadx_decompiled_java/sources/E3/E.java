package E3;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class E {

    /* renamed from: a, reason: collision with root package name */
    private final String f651a;

    /* renamed from: b, reason: collision with root package name */
    private final int f652b;

    /* renamed from: c, reason: collision with root package name */
    private final int f653c;

    /* renamed from: d, reason: collision with root package name */
    private final boolean f654d;

    public E(String processName, int i6, int i7, boolean z6) {
        kotlin.jvm.internal.m.f(processName, "processName");
        this.f651a = processName;
        this.f652b = i6;
        this.f653c = i7;
        this.f654d = z6;
    }

    public final int a() {
        return this.f653c;
    }

    public final int b() {
        return this.f652b;
    }

    public final String c() {
        return this.f651a;
    }

    public final boolean d() {
        return this.f654d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof E)) {
            return false;
        }
        E e6 = (E) obj;
        return kotlin.jvm.internal.m.b(this.f651a, e6.f651a) && this.f652b == e6.f652b && this.f653c == e6.f653c && this.f654d == e6.f654d;
    }

    public int hashCode() {
        return (((((this.f651a.hashCode() * 31) + Integer.hashCode(this.f652b)) * 31) + Integer.hashCode(this.f653c)) * 31) + Boolean.hashCode(this.f654d);
    }

    public String toString() {
        return "ProcessDetails(processName=" + this.f651a + ", pid=" + this.f652b + ", importance=" + this.f653c + ", isDefaultProcess=" + this.f654d + ')';
    }
}
