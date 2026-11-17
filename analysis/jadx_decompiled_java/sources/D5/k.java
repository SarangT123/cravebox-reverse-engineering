package D5;

import B5.d;
import B5.g;
import T4.AbstractC0390o;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import m5.AbstractC1715h;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class k implements B5.d {

    /* renamed from: a, reason: collision with root package name */
    private final String f527a;

    /* renamed from: b, reason: collision with root package name */
    private final B5.d f528b;

    /* renamed from: c, reason: collision with root package name */
    private final B5.d f529c;

    /* renamed from: d, reason: collision with root package name */
    private final int f530d;

    public /* synthetic */ k(String str, B5.d dVar, B5.d dVar2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, dVar, dVar2);
    }

    @Override // B5.d
    public String a() {
        return this.f527a;
    }

    @Override // B5.d
    public boolean c() {
        return d.a.c(this);
    }

    @Override // B5.d
    public int d(String name) {
        kotlin.jvm.internal.m.f(name, "name");
        Integer numM = AbstractC1715h.m(name);
        if (numM != null) {
            return numM.intValue();
        }
        throw new IllegalArgumentException(name + " is not a valid map index");
    }

    @Override // B5.d
    public B5.f e() {
        return g.c.f204a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return kotlin.jvm.internal.m.b(a(), kVar.a()) && kotlin.jvm.internal.m.b(this.f528b, kVar.f528b) && kotlin.jvm.internal.m.b(this.f529c, kVar.f529c);
    }

    @Override // B5.d
    public int f() {
        return this.f530d;
    }

    @Override // B5.d
    public String g(int i6) {
        return String.valueOf(i6);
    }

    @Override // B5.d
    public List getAnnotations() {
        return d.a.a(this);
    }

    @Override // B5.d
    public List h(int i6) {
        if (i6 >= 0) {
            return AbstractC0390o.i();
        }
        throw new IllegalArgumentException(("Illegal index " + i6 + ", " + a() + " expects only non-negative indices").toString());
    }

    public int hashCode() {
        return (((a().hashCode() * 31) + this.f528b.hashCode()) * 31) + this.f529c.hashCode();
    }

    @Override // B5.d
    public B5.d i(int i6) {
        if (i6 >= 0) {
            int i7 = i6 % 2;
            if (i7 == 0) {
                return this.f528b;
            }
            if (i7 == 1) {
                return this.f529c;
            }
            throw new IllegalStateException("Unreached");
        }
        throw new IllegalArgumentException(("Illegal index " + i6 + ", " + a() + " expects only non-negative indices").toString());
    }

    @Override // B5.d
    public boolean isInline() {
        return d.a.b(this);
    }

    @Override // B5.d
    public boolean j(int i6) {
        if (i6 >= 0) {
            return false;
        }
        throw new IllegalArgumentException(("Illegal index " + i6 + ", " + a() + " expects only non-negative indices").toString());
    }

    public String toString() {
        return a() + '(' + this.f528b + ", " + this.f529c + ')';
    }

    private k(String str, B5.d dVar, B5.d dVar2) {
        this.f527a = str;
        this.f528b = dVar;
        this.f529c = dVar2;
        this.f530d = 2;
    }
}
