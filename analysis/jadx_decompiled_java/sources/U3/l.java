package U3;

import R3.o;
import U3.j;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class l extends o {

    /* renamed from: a, reason: collision with root package name */
    private final R3.d f4715a;

    /* renamed from: b, reason: collision with root package name */
    private final o f4716b;

    /* renamed from: c, reason: collision with root package name */
    private final Type f4717c;

    l(R3.d dVar, o oVar, Type type) {
        this.f4715a = dVar;
        this.f4716b = oVar;
        this.f4717c = type;
    }

    private static Type e(Type type, Object obj) {
        return obj != null ? ((type instanceof Class) || (type instanceof TypeVariable)) ? obj.getClass() : type : type;
    }

    private static boolean f(o oVar) {
        o oVarE;
        while ((oVar instanceof k) && (oVarE = ((k) oVar).e()) != oVar) {
            oVar = oVarE;
        }
        return oVar instanceof j.b;
    }

    @Override // R3.o
    public Object b(Z3.a aVar) {
        return this.f4716b.b(aVar);
    }

    @Override // R3.o
    public void d(Z3.c cVar, Object obj) {
        o oVarK = this.f4716b;
        Type typeE = e(this.f4717c, obj);
        if (typeE != this.f4717c) {
            oVarK = this.f4715a.k(Y3.a.b(typeE));
            if ((oVarK instanceof j.b) && !f(this.f4716b)) {
                oVarK = this.f4716b;
            }
        }
        oVarK.d(cVar, obj);
    }
}
