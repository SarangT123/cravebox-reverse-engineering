package U3;

import R3.n;
import R3.o;
import R3.p;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class i extends o {

    /* renamed from: c, reason: collision with root package name */
    private static final p f4685c = f(R3.m.f4267m);

    /* renamed from: a, reason: collision with root package name */
    private final R3.d f4686a;

    /* renamed from: b, reason: collision with root package name */
    private final n f4687b;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class a implements p {

        /* renamed from: m, reason: collision with root package name */
        final /* synthetic */ n f4688m;

        a(n nVar) {
            this.f4688m = nVar;
        }

        @Override // R3.p
        public o a(R3.d dVar, Y3.a aVar) {
            a aVar2 = null;
            if (aVar.d() == Object.class) {
                return new i(dVar, this.f4688m, aVar2);
            }
            return null;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static /* synthetic */ class b {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f4689a;

        static {
            int[] iArr = new int[Z3.b.values().length];
            f4689a = iArr;
            try {
                iArr[Z3.b.BEGIN_ARRAY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f4689a[Z3.b.BEGIN_OBJECT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f4689a[Z3.b.STRING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f4689a[Z3.b.NUMBER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f4689a[Z3.b.BOOLEAN.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f4689a[Z3.b.NULL.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* synthetic */ i(R3.d dVar, n nVar, a aVar) {
        this(dVar, nVar);
    }

    public static p e(n nVar) {
        return nVar == R3.m.f4267m ? f4685c : f(nVar);
    }

    private static p f(n nVar) {
        return new a(nVar);
    }

    private Object g(Z3.a aVar, Z3.b bVar) throws IOException {
        int i6 = b.f4689a[bVar.ordinal()];
        if (i6 == 3) {
            return aVar.w0();
        }
        if (i6 == 4) {
            return this.f4687b.e(aVar);
        }
        if (i6 == 5) {
            return Boolean.valueOf(aVar.Z());
        }
        if (i6 == 6) {
            aVar.n0();
            return null;
        }
        throw new IllegalStateException("Unexpected token: " + bVar);
    }

    private Object h(Z3.a aVar, Z3.b bVar) throws IOException {
        int i6 = b.f4689a[bVar.ordinal()];
        if (i6 == 1) {
            aVar.f();
            return new ArrayList();
        }
        if (i6 != 2) {
            return null;
        }
        aVar.h();
        return new T3.h();
    }

    @Override // R3.o
    public Object b(Z3.a aVar) throws IOException {
        Z3.b bVarY0 = aVar.y0();
        Object objH = h(aVar, bVarY0);
        if (objH == null) {
            return g(aVar, bVarY0);
        }
        ArrayDeque arrayDeque = new ArrayDeque();
        while (true) {
            if (aVar.T()) {
                String strI0 = objH instanceof Map ? aVar.i0() : null;
                Z3.b bVarY02 = aVar.y0();
                Object objH2 = h(aVar, bVarY02);
                boolean z6 = objH2 != null;
                if (objH2 == null) {
                    objH2 = g(aVar, bVarY02);
                }
                if (objH instanceof List) {
                    ((List) objH).add(objH2);
                } else {
                    ((Map) objH).put(strI0, objH2);
                }
                if (z6) {
                    arrayDeque.addLast(objH);
                    objH = objH2;
                }
            } else {
                if (objH instanceof List) {
                    aVar.x();
                } else {
                    aVar.y();
                }
                if (arrayDeque.isEmpty()) {
                    return objH;
                }
                objH = arrayDeque.removeLast();
            }
        }
    }

    @Override // R3.o
    public void d(Z3.c cVar, Object obj) throws IOException {
        if (obj == null) {
            cVar.W();
            return;
        }
        o oVarL = this.f4686a.l(obj.getClass());
        if (!(oVarL instanceof i)) {
            oVarL.d(cVar, obj);
        } else {
            cVar.k();
            cVar.y();
        }
    }

    private i(R3.d dVar, n nVar) {
        this.f4686a = dVar;
        this.f4687b = nVar;
    }
}
