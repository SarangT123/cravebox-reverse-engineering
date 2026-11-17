package U3;

import R3.o;
import R3.p;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.Iterator;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class b implements p {

    /* renamed from: m, reason: collision with root package name */
    private final T3.c f4660m;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private static final class a extends o {

        /* renamed from: a, reason: collision with root package name */
        private final o f4661a;

        /* renamed from: b, reason: collision with root package name */
        private final T3.i f4662b;

        public a(R3.d dVar, Type type, o oVar, T3.i iVar) {
            this.f4661a = new l(dVar, oVar, type);
            this.f4662b = iVar;
        }

        @Override // R3.o
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public Collection b(Z3.a aVar) throws IOException {
            if (aVar.y0() == Z3.b.NULL) {
                aVar.n0();
                return null;
            }
            Collection collection = (Collection) this.f4662b.a();
            aVar.f();
            while (aVar.T()) {
                collection.add(this.f4661a.b(aVar));
            }
            aVar.x();
            return collection;
        }

        @Override // R3.o
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(Z3.c cVar, Collection collection) throws IOException {
            if (collection == null) {
                cVar.W();
                return;
            }
            cVar.i();
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                this.f4661a.d(cVar, it.next());
            }
            cVar.x();
        }
    }

    public b(T3.c cVar) {
        this.f4660m = cVar;
    }

    @Override // R3.p
    public o a(R3.d dVar, Y3.a aVar) {
        Type typeE = aVar.e();
        Class clsD = aVar.d();
        if (!Collection.class.isAssignableFrom(clsD)) {
            return null;
        }
        Type typeH = T3.b.h(typeE, clsD);
        return new a(dVar, typeH, dVar.k(Y3.a.b(typeH)), this.f4660m.b(aVar));
    }
}
