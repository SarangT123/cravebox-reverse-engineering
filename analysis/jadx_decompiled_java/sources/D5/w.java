package D5;

import B5.d;
import java.util.List;
import kotlin.KotlinNothingValueException;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class w implements B5.d {

    /* renamed from: a, reason: collision with root package name */
    private final String f553a;

    /* renamed from: b, reason: collision with root package name */
    private final B5.c f554b;

    public w(String serialName, B5.c kind) {
        kotlin.jvm.internal.m.f(serialName, "serialName");
        kotlin.jvm.internal.m.f(kind, "kind");
        this.f553a = serialName;
        this.f554b = kind;
    }

    private final Void b() {
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    @Override // B5.d
    public String a() {
        return this.f553a;
    }

    @Override // B5.d
    public boolean c() {
        return d.a.c(this);
    }

    @Override // B5.d
    public int d(String name) {
        kotlin.jvm.internal.m.f(name, "name");
        b();
        throw new KotlinNothingValueException();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w)) {
            return false;
        }
        w wVar = (w) obj;
        return kotlin.jvm.internal.m.b(a(), wVar.a()) && kotlin.jvm.internal.m.b(e(), wVar.e());
    }

    @Override // B5.d
    public int f() {
        return 0;
    }

    @Override // B5.d
    public String g(int i6) {
        b();
        throw new KotlinNothingValueException();
    }

    @Override // B5.d
    public List getAnnotations() {
        return d.a.a(this);
    }

    @Override // B5.d
    public List h(int i6) {
        b();
        throw new KotlinNothingValueException();
    }

    public int hashCode() {
        return a().hashCode() + (e().hashCode() * 31);
    }

    @Override // B5.d
    public B5.d i(int i6) {
        b();
        throw new KotlinNothingValueException();
    }

    @Override // B5.d
    public boolean isInline() {
        return d.a.b(this);
    }

    @Override // B5.d
    public boolean j(int i6) {
        b();
        throw new KotlinNothingValueException();
    }

    @Override // B5.d
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public B5.c e() {
        return this.f554b;
    }

    public String toString() {
        return "PrimitiveDescriptor(" + a() + ')';
    }
}
