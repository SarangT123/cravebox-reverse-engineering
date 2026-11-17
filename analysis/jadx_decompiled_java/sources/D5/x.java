package D5;

import java.util.List;
import java.util.Set;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class x implements B5.d, c {

    /* renamed from: a, reason: collision with root package name */
    private final B5.d f555a;

    /* renamed from: b, reason: collision with root package name */
    private final String f556b;

    /* renamed from: c, reason: collision with root package name */
    private final Set f557c;

    public x(B5.d original) {
        kotlin.jvm.internal.m.f(original, "original");
        this.f555a = original;
        this.f556b = original.a() + '?';
        this.f557c = n.a(original);
    }

    @Override // B5.d
    public String a() {
        return this.f556b;
    }

    @Override // D5.c
    public Set b() {
        return this.f557c;
    }

    @Override // B5.d
    public boolean c() {
        return true;
    }

    @Override // B5.d
    public int d(String name) {
        kotlin.jvm.internal.m.f(name, "name");
        return this.f555a.d(name);
    }

    @Override // B5.d
    public B5.f e() {
        return this.f555a.e();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof x) && kotlin.jvm.internal.m.b(this.f555a, ((x) obj).f555a);
    }

    @Override // B5.d
    public int f() {
        return this.f555a.f();
    }

    @Override // B5.d
    public String g(int i6) {
        return this.f555a.g(i6);
    }

    @Override // B5.d
    public List getAnnotations() {
        return this.f555a.getAnnotations();
    }

    @Override // B5.d
    public List h(int i6) {
        return this.f555a.h(i6);
    }

    public int hashCode() {
        return this.f555a.hashCode() * 31;
    }

    @Override // B5.d
    public B5.d i(int i6) {
        return this.f555a.i(i6);
    }

    @Override // B5.d
    public boolean isInline() {
        return this.f555a.isInline();
    }

    @Override // B5.d
    public boolean j(int i6) {
        return this.f555a.j(i6);
    }

    public final B5.d k() {
        return this.f555a;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f555a);
        sb.append('?');
        return sb.toString();
    }
}
