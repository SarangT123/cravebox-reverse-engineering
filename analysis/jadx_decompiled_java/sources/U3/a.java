package U3;

import R3.o;
import R3.p;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.util.ArrayList;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class a extends o {

    /* renamed from: c, reason: collision with root package name */
    public static final p f4657c = new C0096a();

    /* renamed from: a, reason: collision with root package name */
    private final Class f4658a;

    /* renamed from: b, reason: collision with root package name */
    private final o f4659b;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: U3.a$a, reason: collision with other inner class name */
    class C0096a implements p {
        C0096a() {
        }

        @Override // R3.p
        public o a(R3.d dVar, Y3.a aVar) {
            Type typeE = aVar.e();
            if (!(typeE instanceof GenericArrayType) && (!(typeE instanceof Class) || !((Class) typeE).isArray())) {
                return null;
            }
            Type typeG = T3.b.g(typeE);
            return new a(dVar, dVar.k(Y3.a.b(typeG)), T3.b.k(typeG));
        }
    }

    public a(R3.d dVar, o oVar, Class cls) {
        this.f4659b = new l(dVar, oVar, cls);
        this.f4658a = cls;
    }

    @Override // R3.o
    public Object b(Z3.a aVar) throws IOException, ArrayIndexOutOfBoundsException, IllegalArgumentException, NegativeArraySizeException {
        if (aVar.y0() == Z3.b.NULL) {
            aVar.n0();
            return null;
        }
        ArrayList arrayList = new ArrayList();
        aVar.f();
        while (aVar.T()) {
            arrayList.add(this.f4659b.b(aVar));
        }
        aVar.x();
        int size = arrayList.size();
        if (!this.f4658a.isPrimitive()) {
            return arrayList.toArray((Object[]) Array.newInstance((Class<?>) this.f4658a, size));
        }
        Object objNewInstance = Array.newInstance((Class<?>) this.f4658a, size);
        for (int i6 = 0; i6 < size; i6++) {
            Array.set(objNewInstance, i6, arrayList.get(i6));
        }
        return objNewInstance;
    }

    @Override // R3.o
    public void d(Z3.c cVar, Object obj) throws IOException, ArrayIndexOutOfBoundsException, IllegalArgumentException {
        if (obj == null) {
            cVar.W();
            return;
        }
        cVar.i();
        int length = Array.getLength(obj);
        for (int i6 = 0; i6 < length; i6++) {
            this.f4659b.d(cVar, Array.get(obj, i6));
        }
        cVar.x();
    }
}
