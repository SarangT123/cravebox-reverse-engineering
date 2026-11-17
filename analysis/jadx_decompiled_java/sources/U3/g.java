package U3;

import R3.o;
import R3.p;
import com.nimbusds.jose.shaded.gson.JsonSyntaxException;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Map;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class g implements p {

    /* renamed from: m, reason: collision with root package name */
    private final T3.c f4675m;

    /* renamed from: n, reason: collision with root package name */
    final boolean f4676n;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private final class a extends o {

        /* renamed from: a, reason: collision with root package name */
        private final o f4677a;

        /* renamed from: b, reason: collision with root package name */
        private final o f4678b;

        /* renamed from: c, reason: collision with root package name */
        private final T3.i f4679c;

        public a(R3.d dVar, Type type, o oVar, Type type2, o oVar2, T3.i iVar) {
            this.f4677a = new l(dVar, oVar, type);
            this.f4678b = new l(dVar, oVar2, type2);
            this.f4679c = iVar;
        }

        private String e(R3.g gVar) {
            if (!gVar.m()) {
                if (gVar.i()) {
                    return "null";
                }
                throw new AssertionError();
            }
            R3.j jVarE = gVar.e();
            if (jVarE.v()) {
                return String.valueOf(jVarE.o());
            }
            if (jVarE.r()) {
                return Boolean.toString(jVarE.n());
            }
            if (jVarE.w()) {
                return jVarE.q();
            }
            throw new AssertionError();
        }

        @Override // R3.o
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public Map b(Z3.a aVar) throws IOException {
            Z3.b bVarY0 = aVar.y0();
            if (bVarY0 == Z3.b.NULL) {
                aVar.n0();
                return null;
            }
            Map map = (Map) this.f4679c.a();
            if (bVarY0 != Z3.b.BEGIN_ARRAY) {
                aVar.h();
                while (aVar.T()) {
                    T3.f.f4538a.a(aVar);
                    Object objB = this.f4677a.b(aVar);
                    if (map.put(objB, this.f4678b.b(aVar)) != null) {
                        throw new JsonSyntaxException("duplicate key: " + objB);
                    }
                }
                aVar.y();
                return map;
            }
            aVar.f();
            while (aVar.T()) {
                aVar.f();
                Object objB2 = this.f4677a.b(aVar);
                if (map.put(objB2, this.f4678b.b(aVar)) != null) {
                    throw new JsonSyntaxException("duplicate key: " + objB2);
                }
                aVar.x();
            }
            aVar.x();
            return map;
        }

        @Override // R3.o
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public void d(Z3.c cVar, Map map) throws IOException {
            if (map == null) {
                cVar.W();
                return;
            }
            if (!g.this.f4676n) {
                cVar.k();
                for (Map.Entry entry : map.entrySet()) {
                    cVar.T(String.valueOf(entry.getKey()));
                    this.f4678b.d(cVar, entry.getValue());
                }
                cVar.y();
                return;
            }
            ArrayList arrayList = new ArrayList(map.size());
            ArrayList arrayList2 = new ArrayList(map.size());
            int i6 = 0;
            boolean z6 = false;
            for (Map.Entry entry2 : map.entrySet()) {
                R3.g gVarC = this.f4677a.c(entry2.getKey());
                arrayList.add(gVarC);
                arrayList2.add(entry2.getValue());
                z6 |= gVarC.f() || gVarC.l();
            }
            if (!z6) {
                cVar.k();
                int size = arrayList.size();
                while (i6 < size) {
                    cVar.T(e((R3.g) arrayList.get(i6)));
                    this.f4678b.d(cVar, arrayList2.get(i6));
                    i6++;
                }
                cVar.y();
                return;
            }
            cVar.i();
            int size2 = arrayList.size();
            while (i6 < size2) {
                cVar.i();
                T3.m.a((R3.g) arrayList.get(i6), cVar);
                this.f4678b.d(cVar, arrayList2.get(i6));
                cVar.x();
                i6++;
            }
            cVar.x();
        }
    }

    public g(T3.c cVar, boolean z6) {
        this.f4675m = cVar;
        this.f4676n = z6;
    }

    private o b(R3.d dVar, Type type) {
        return (type == Boolean.TYPE || type == Boolean.class) ? m.f4747f : dVar.k(Y3.a.b(type));
    }

    @Override // R3.p
    public o a(R3.d dVar, Y3.a aVar) throws NoSuchMethodException, SecurityException {
        Type typeE = aVar.e();
        Class clsD = aVar.d();
        if (!Map.class.isAssignableFrom(clsD)) {
            return null;
        }
        Type[] typeArrJ = T3.b.j(typeE, clsD);
        return new a(dVar, typeArrJ[0], b(dVar, typeArrJ[0]), typeArrJ[1], dVar.k(Y3.a.b(typeArrJ[1])), this.f4675m.b(aVar));
    }
}
