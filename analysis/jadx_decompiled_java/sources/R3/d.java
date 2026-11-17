package R3;

import com.nimbusds.jose.shaded.gson.JsonIOException;
import com.nimbusds.jose.shaded.gson.JsonSyntaxException;
import com.nimbusds.jose.shaded.gson.stream.MalformedJsonException;
import java.io.EOFException;
import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import java.io.StringWriter;
import java.io.Writer;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicLongArray;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class d {

    /* renamed from: A, reason: collision with root package name */
    static final R3.c f4201A = R3.b.f4193m;

    /* renamed from: B, reason: collision with root package name */
    static final n f4202B = m.f4267m;

    /* renamed from: C, reason: collision with root package name */
    static final n f4203C = m.f4268n;

    /* renamed from: z, reason: collision with root package name */
    static final String f4204z = null;

    /* renamed from: a, reason: collision with root package name */
    private final ThreadLocal f4205a = new ThreadLocal();

    /* renamed from: b, reason: collision with root package name */
    private final ConcurrentMap f4206b = new ConcurrentHashMap();

    /* renamed from: c, reason: collision with root package name */
    private final T3.c f4207c;

    /* renamed from: d, reason: collision with root package name */
    private final U3.e f4208d;

    /* renamed from: e, reason: collision with root package name */
    final List f4209e;

    /* renamed from: f, reason: collision with root package name */
    final T3.d f4210f;

    /* renamed from: g, reason: collision with root package name */
    final R3.c f4211g;

    /* renamed from: h, reason: collision with root package name */
    final Map f4212h;

    /* renamed from: i, reason: collision with root package name */
    final boolean f4213i;

    /* renamed from: j, reason: collision with root package name */
    final boolean f4214j;

    /* renamed from: k, reason: collision with root package name */
    final boolean f4215k;

    /* renamed from: l, reason: collision with root package name */
    final boolean f4216l;

    /* renamed from: m, reason: collision with root package name */
    final boolean f4217m;

    /* renamed from: n, reason: collision with root package name */
    final boolean f4218n;

    /* renamed from: o, reason: collision with root package name */
    final boolean f4219o;

    /* renamed from: p, reason: collision with root package name */
    final boolean f4220p;

    /* renamed from: q, reason: collision with root package name */
    final String f4221q;

    /* renamed from: r, reason: collision with root package name */
    final int f4222r;

    /* renamed from: s, reason: collision with root package name */
    final int f4223s;

    /* renamed from: t, reason: collision with root package name */
    final k f4224t;

    /* renamed from: u, reason: collision with root package name */
    final List f4225u;

    /* renamed from: v, reason: collision with root package name */
    final List f4226v;

    /* renamed from: w, reason: collision with root package name */
    final n f4227w;

    /* renamed from: x, reason: collision with root package name */
    final n f4228x;

    /* renamed from: y, reason: collision with root package name */
    final List f4229y;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class a extends o {
        a() {
        }

        @Override // R3.o
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public Double b(Z3.a aVar) throws IOException {
            if (aVar.y0() != Z3.b.NULL) {
                return Double.valueOf(aVar.e0());
            }
            aVar.n0();
            return null;
        }

        @Override // R3.o
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(Z3.c cVar, Number number) throws IOException {
            if (number == null) {
                cVar.W();
                return;
            }
            double dDoubleValue = number.doubleValue();
            d.d(dDoubleValue);
            cVar.w0(dDoubleValue);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class b extends o {
        b() {
        }

        @Override // R3.o
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public Float b(Z3.a aVar) throws IOException {
            if (aVar.y0() != Z3.b.NULL) {
                return Float.valueOf((float) aVar.e0());
            }
            aVar.n0();
            return null;
        }

        @Override // R3.o
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(Z3.c cVar, Number number) throws IOException {
            if (number == null) {
                cVar.W();
                return;
            }
            float fFloatValue = number.floatValue();
            d.d(fFloatValue);
            if (!(number instanceof Float)) {
                number = Float.valueOf(fFloatValue);
            }
            cVar.z0(number);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class c extends o {
        c() {
        }

        @Override // R3.o
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public Number b(Z3.a aVar) throws IOException {
            if (aVar.y0() != Z3.b.NULL) {
                return Long.valueOf(aVar.h0());
            }
            aVar.n0();
            return null;
        }

        @Override // R3.o
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(Z3.c cVar, Number number) throws IOException {
            if (number == null) {
                cVar.W();
            } else {
                cVar.A0(number.toString());
            }
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: R3.d$d, reason: collision with other inner class name */
    class C0085d extends o {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ o f4232a;

        C0085d(o oVar) {
            this.f4232a = oVar;
        }

        @Override // R3.o
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public AtomicLong b(Z3.a aVar) {
            return new AtomicLong(((Number) this.f4232a.b(aVar)).longValue());
        }

        @Override // R3.o
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(Z3.c cVar, AtomicLong atomicLong) {
            this.f4232a.d(cVar, Long.valueOf(atomicLong.get()));
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class e extends o {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ o f4233a;

        e(o oVar) {
            this.f4233a = oVar;
        }

        @Override // R3.o
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public AtomicLongArray b(Z3.a aVar) throws IOException {
            ArrayList arrayList = new ArrayList();
            aVar.f();
            while (aVar.T()) {
                arrayList.add(Long.valueOf(((Number) this.f4233a.b(aVar)).longValue()));
            }
            aVar.x();
            int size = arrayList.size();
            AtomicLongArray atomicLongArray = new AtomicLongArray(size);
            for (int i6 = 0; i6 < size; i6++) {
                atomicLongArray.set(i6, ((Long) arrayList.get(i6)).longValue());
            }
            return atomicLongArray;
        }

        @Override // R3.o
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(Z3.c cVar, AtomicLongArray atomicLongArray) throws IOException {
            cVar.i();
            int length = atomicLongArray.length();
            for (int i6 = 0; i6 < length; i6++) {
                this.f4233a.d(cVar, Long.valueOf(atomicLongArray.get(i6)));
            }
            cVar.x();
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static class f extends U3.k {

        /* renamed from: a, reason: collision with root package name */
        private o f4234a = null;

        f() {
        }

        private o f() {
            o oVar = this.f4234a;
            if (oVar != null) {
                return oVar;
            }
            throw new IllegalStateException("Adapter for type with cyclic dependency has been used before dependency has been resolved");
        }

        @Override // R3.o
        public Object b(Z3.a aVar) {
            return f().b(aVar);
        }

        @Override // R3.o
        public void d(Z3.c cVar, Object obj) {
            f().d(cVar, obj);
        }

        @Override // U3.k
        public o e() {
            return f();
        }

        public void g(o oVar) {
            if (this.f4234a != null) {
                throw new AssertionError("Delegate is already set");
            }
            this.f4234a = oVar;
        }
    }

    d(T3.d dVar, R3.c cVar, Map map, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11, boolean z12, boolean z13, k kVar, String str, int i6, int i7, List list, List list2, List list3, n nVar, n nVar2, List list4) {
        this.f4210f = dVar;
        this.f4211g = cVar;
        this.f4212h = map;
        T3.c cVar2 = new T3.c(map, z13, list4);
        this.f4207c = cVar2;
        this.f4213i = z6;
        this.f4214j = z7;
        this.f4215k = z8;
        this.f4216l = z9;
        this.f4217m = z10;
        this.f4218n = z11;
        this.f4219o = z12;
        this.f4220p = z13;
        this.f4224t = kVar;
        this.f4221q = str;
        this.f4222r = i6;
        this.f4223s = i7;
        this.f4225u = list;
        this.f4226v = list2;
        this.f4227w = nVar;
        this.f4228x = nVar2;
        this.f4229y = list4;
        ArrayList arrayList = new ArrayList();
        arrayList.add(U3.m.f4740W);
        arrayList.add(U3.i.e(nVar));
        arrayList.add(dVar);
        arrayList.addAll(list3);
        arrayList.add(U3.m.f4720C);
        arrayList.add(U3.m.f4754m);
        arrayList.add(U3.m.f4748g);
        arrayList.add(U3.m.f4750i);
        arrayList.add(U3.m.f4752k);
        o oVarN = n(kVar);
        arrayList.add(U3.m.b(Long.TYPE, Long.class, oVarN));
        arrayList.add(U3.m.b(Double.TYPE, Double.class, e(z12)));
        arrayList.add(U3.m.b(Float.TYPE, Float.class, f(z12)));
        arrayList.add(U3.h.e(nVar2));
        arrayList.add(U3.m.f4756o);
        arrayList.add(U3.m.f4758q);
        arrayList.add(U3.m.a(AtomicLong.class, b(oVarN)));
        arrayList.add(U3.m.a(AtomicLongArray.class, c(oVarN)));
        arrayList.add(U3.m.f4760s);
        arrayList.add(U3.m.f4765x);
        arrayList.add(U3.m.f4722E);
        arrayList.add(U3.m.f4724G);
        arrayList.add(U3.m.a(BigDecimal.class, U3.m.f4767z));
        arrayList.add(U3.m.a(BigInteger.class, U3.m.f4718A));
        arrayList.add(U3.m.a(T3.g.class, U3.m.f4719B));
        arrayList.add(U3.m.f4726I);
        arrayList.add(U3.m.f4728K);
        arrayList.add(U3.m.f4732O);
        arrayList.add(U3.m.f4734Q);
        arrayList.add(U3.m.f4738U);
        arrayList.add(U3.m.f4730M);
        arrayList.add(U3.m.f4745d);
        arrayList.add(U3.c.f4663b);
        arrayList.add(U3.m.f4736S);
        if (X3.d.f5462a) {
            arrayList.add(X3.d.f5466e);
            arrayList.add(X3.d.f5465d);
            arrayList.add(X3.d.f5467f);
        }
        arrayList.add(U3.a.f4657c);
        arrayList.add(U3.m.f4743b);
        arrayList.add(new U3.b(cVar2));
        arrayList.add(new U3.g(cVar2, z7));
        U3.e eVar = new U3.e(cVar2);
        this.f4208d = eVar;
        arrayList.add(eVar);
        arrayList.add(U3.m.f4741X);
        arrayList.add(new U3.j(cVar2, cVar, dVar, eVar, list4));
        this.f4209e = Collections.unmodifiableList(arrayList);
    }

    private static void a(Object obj, Z3.a aVar) {
        if (obj != null) {
            try {
                if (aVar.y0() == Z3.b.END_DOCUMENT) {
                } else {
                    throw new JsonSyntaxException("JSON document was not fully consumed.");
                }
            } catch (MalformedJsonException e6) {
                throw new JsonSyntaxException(e6);
            } catch (IOException e7) {
                throw new JsonIOException(e7);
            }
        }
    }

    private static o b(o oVar) {
        return new C0085d(oVar).a();
    }

    private static o c(o oVar) {
        return new e(oVar).a();
    }

    static void d(double d6) {
        if (Double.isNaN(d6) || Double.isInfinite(d6)) {
            throw new IllegalArgumentException(d6 + " is not a valid double value as per JSON specification. To override this behavior, use GsonBuilder.serializeSpecialFloatingPointValues() method.");
        }
    }

    private o e(boolean z6) {
        return z6 ? U3.m.f4763v : new a();
    }

    private o f(boolean z6) {
        return z6 ? U3.m.f4762u : new b();
    }

    private static o n(k kVar) {
        return kVar == k.f4259m ? U3.m.f4761t : new c();
    }

    public Object g(Z3.a aVar, Y3.a aVar2) {
        boolean zV = aVar.V();
        boolean z6 = true;
        aVar.D0(true);
        try {
            try {
                try {
                    aVar.y0();
                    z6 = false;
                    return k(aVar2).b(aVar);
                } catch (AssertionError e6) {
                    throw new AssertionError("AssertionError (GSON 2.10.1): " + e6.getMessage(), e6);
                } catch (IllegalStateException e7) {
                    throw new JsonSyntaxException(e7);
                }
            } catch (EOFException e8) {
                if (!z6) {
                    throw new JsonSyntaxException(e8);
                }
                aVar.D0(zV);
                return null;
            } catch (IOException e9) {
                throw new JsonSyntaxException(e9);
            }
        } finally {
            aVar.D0(zV);
        }
    }

    public Object h(Reader reader, Y3.a aVar) {
        Z3.a aVarO = o(reader);
        Object objG = g(aVarO, aVar);
        a(objG, aVarO);
        return objG;
    }

    public Object i(String str, Y3.a aVar) {
        if (str == null) {
            return null;
        }
        return h(new StringReader(str), aVar);
    }

    public Object j(String str, Type type) {
        return i(str, Y3.a.b(type));
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0051, code lost:
    
        r2.g(r4);
        r0.put(r7, r4);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public R3.o k(Y3.a r7) {
        /*
            r6 = this;
            java.lang.String r0 = "type must not be null"
            java.util.Objects.requireNonNull(r7, r0)
            java.util.concurrent.ConcurrentMap r0 = r6.f4206b
            java.lang.Object r0 = r0.get(r7)
            R3.o r0 = (R3.o) r0
            if (r0 == 0) goto L10
            return r0
        L10:
            java.lang.ThreadLocal r0 = r6.f4205a
            java.lang.Object r0 = r0.get()
            java.util.Map r0 = (java.util.Map) r0
            if (r0 != 0) goto L26
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            java.lang.ThreadLocal r1 = r6.f4205a
            r1.set(r0)
            r1 = 1
            goto L30
        L26:
            java.lang.Object r1 = r0.get(r7)
            R3.o r1 = (R3.o) r1
            if (r1 == 0) goto L2f
            return r1
        L2f:
            r1 = 0
        L30:
            R3.d$f r2 = new R3.d$f     // Catch: java.lang.Throwable -> L58
            r2.<init>()     // Catch: java.lang.Throwable -> L58
            r0.put(r7, r2)     // Catch: java.lang.Throwable -> L58
            java.util.List r3 = r6.f4209e     // Catch: java.lang.Throwable -> L58
            java.util.Iterator r3 = r3.iterator()     // Catch: java.lang.Throwable -> L58
            r4 = 0
        L3f:
            boolean r5 = r3.hasNext()     // Catch: java.lang.Throwable -> L58
            if (r5 == 0) goto L5a
            java.lang.Object r4 = r3.next()     // Catch: java.lang.Throwable -> L58
            R3.p r4 = (R3.p) r4     // Catch: java.lang.Throwable -> L58
            R3.o r4 = r4.a(r6, r7)     // Catch: java.lang.Throwable -> L58
            if (r4 == 0) goto L3f
            r2.g(r4)     // Catch: java.lang.Throwable -> L58
            r0.put(r7, r4)     // Catch: java.lang.Throwable -> L58
            goto L5a
        L58:
            r7 = move-exception
            goto L82
        L5a:
            if (r1 == 0) goto L61
            java.lang.ThreadLocal r2 = r6.f4205a
            r2.remove()
        L61:
            if (r4 == 0) goto L6b
            if (r1 == 0) goto L6a
            java.util.concurrent.ConcurrentMap r7 = r6.f4206b
            r7.putAll(r0)
        L6a:
            return r4
        L6b:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "GSON (2.10.1) cannot handle "
            r1.append(r2)
            r1.append(r7)
            java.lang.String r7 = r1.toString()
            r0.<init>(r7)
            throw r0
        L82:
            if (r1 == 0) goto L89
            java.lang.ThreadLocal r0 = r6.f4205a
            r0.remove()
        L89:
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: R3.d.k(Y3.a):R3.o");
    }

    public o l(Class cls) {
        return k(Y3.a.a(cls));
    }

    public o m(p pVar, Y3.a aVar) {
        if (!this.f4209e.contains(pVar)) {
            pVar = this.f4208d;
        }
        boolean z6 = false;
        for (p pVar2 : this.f4209e) {
            if (z6) {
                o oVarA = pVar2.a(this, aVar);
                if (oVarA != null) {
                    return oVarA;
                }
            } else if (pVar2 == pVar) {
                z6 = true;
            }
        }
        throw new IllegalArgumentException("GSON cannot serialize " + aVar);
    }

    public Z3.a o(Reader reader) {
        Z3.a aVar = new Z3.a(reader);
        aVar.D0(this.f4218n);
        return aVar;
    }

    public Z3.c p(Writer writer) throws IOException {
        if (this.f4215k) {
            writer.write(")]}'\n");
        }
        Z3.c cVar = new Z3.c(writer);
        if (this.f4217m) {
            cVar.i0("  ");
        }
        cVar.h0(this.f4216l);
        cVar.j0(this.f4218n);
        cVar.n0(this.f4213i);
        return cVar;
    }

    public String q(g gVar) {
        StringWriter stringWriter = new StringWriter();
        u(gVar, stringWriter);
        return stringWriter.toString();
    }

    public String r(Object obj) {
        return obj == null ? q(h.f4256m) : s(obj, obj.getClass());
    }

    public String s(Object obj, Type type) {
        StringWriter stringWriter = new StringWriter();
        w(obj, type, stringWriter);
        return stringWriter.toString();
    }

    public void t(g gVar, Z3.c cVar) {
        boolean zM = cVar.M();
        cVar.j0(true);
        boolean zF = cVar.F();
        cVar.h0(this.f4216l);
        boolean zD = cVar.D();
        cVar.n0(this.f4213i);
        try {
            try {
                T3.m.a(gVar, cVar);
            } catch (IOException e6) {
                throw new JsonIOException(e6);
            } catch (AssertionError e7) {
                throw new AssertionError("AssertionError (GSON 2.10.1): " + e7.getMessage(), e7);
            }
        } finally {
            cVar.j0(zM);
            cVar.h0(zF);
            cVar.n0(zD);
        }
    }

    public String toString() {
        return "{serializeNulls:" + this.f4213i + ",factories:" + this.f4209e + ",instanceCreators:" + this.f4207c + "}";
    }

    public void u(g gVar, Appendable appendable) {
        try {
            t(gVar, p(T3.m.b(appendable)));
        } catch (IOException e6) {
            throw new JsonIOException(e6);
        }
    }

    public void v(Object obj, Type type, Z3.c cVar) {
        o oVarK = k(Y3.a.b(type));
        boolean zM = cVar.M();
        cVar.j0(true);
        boolean zF = cVar.F();
        cVar.h0(this.f4216l);
        boolean zD = cVar.D();
        cVar.n0(this.f4213i);
        try {
            try {
                oVarK.d(cVar, obj);
            } catch (IOException e6) {
                throw new JsonIOException(e6);
            } catch (AssertionError e7) {
                throw new AssertionError("AssertionError (GSON 2.10.1): " + e7.getMessage(), e7);
            }
        } finally {
            cVar.j0(zM);
            cVar.h0(zF);
            cVar.n0(zD);
        }
    }

    public void w(Object obj, Type type, Appendable appendable) {
        try {
            v(obj, type, p(T3.m.b(appendable)));
        } catch (IOException e6) {
            throw new JsonIOException(e6);
        }
    }
}
