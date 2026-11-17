package Y3;

import T3.b;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.Objects;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private final Class f5641a;

    /* renamed from: b, reason: collision with root package name */
    private final Type f5642b;

    /* renamed from: c, reason: collision with root package name */
    private final int f5643c;

    private a(Type type) {
        Objects.requireNonNull(type);
        Type typeB = b.b(type);
        this.f5642b = typeB;
        this.f5641a = b.k(typeB);
        this.f5643c = typeB.hashCode();
    }

    public static a a(Class cls) {
        return new a(cls);
    }

    public static a b(Type type) {
        return new a(type);
    }

    public static a c(Type type, Type... typeArr) {
        Objects.requireNonNull(type);
        Objects.requireNonNull(typeArr);
        if (!(type instanceof Class)) {
            throw new IllegalArgumentException("rawType must be of type Class, but was " + type);
        }
        Class cls = (Class) type;
        TypeVariable[] typeParameters = cls.getTypeParameters();
        int length = typeParameters.length;
        int length2 = typeArr.length;
        if (length2 != length) {
            throw new IllegalArgumentException(cls.getName() + " requires " + length + " type arguments, but got " + length2);
        }
        for (int i6 = 0; i6 < length; i6++) {
            Type type2 = typeArr[i6];
            Class<?> clsK = b.k(type2);
            TypeVariable typeVariable = typeParameters[i6];
            for (Type type3 : typeVariable.getBounds()) {
                if (!b.k(type3).isAssignableFrom(clsK)) {
                    throw new IllegalArgumentException("Type argument " + type2 + " does not satisfy bounds for type variable " + typeVariable + " declared by " + type);
                }
            }
        }
        return new a(b.n(null, type, typeArr));
    }

    public final Class d() {
        return this.f5641a;
    }

    public final Type e() {
        return this.f5642b;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof a) && b.f(this.f5642b, ((a) obj).f5642b);
    }

    public final int hashCode() {
        return this.f5643c;
    }

    public final String toString() {
        return b.t(this.f5642b);
    }
}
