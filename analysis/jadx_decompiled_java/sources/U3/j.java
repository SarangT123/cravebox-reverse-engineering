package U3;

import R3.o;
import R3.p;
import com.nimbusds.jose.shaded.gson.JsonIOException;
import com.nimbusds.jose.shaded.gson.JsonParseException;
import com.nimbusds.jose.shaded.gson.JsonSyntaxException;
import java.io.IOException;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class j implements p {

    /* renamed from: m, reason: collision with root package name */
    private final T3.c f4690m;

    /* renamed from: n, reason: collision with root package name */
    private final R3.c f4691n;

    /* renamed from: o, reason: collision with root package name */
    private final T3.d f4692o;

    /* renamed from: p, reason: collision with root package name */
    private final U3.e f4693p;

    /* renamed from: q, reason: collision with root package name */
    private final List f4694q;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class a extends c {

        /* renamed from: f, reason: collision with root package name */
        final /* synthetic */ boolean f4695f;

        /* renamed from: g, reason: collision with root package name */
        final /* synthetic */ Method f4696g;

        /* renamed from: h, reason: collision with root package name */
        final /* synthetic */ boolean f4697h;

        /* renamed from: i, reason: collision with root package name */
        final /* synthetic */ o f4698i;

        /* renamed from: j, reason: collision with root package name */
        final /* synthetic */ R3.d f4699j;

        /* renamed from: k, reason: collision with root package name */
        final /* synthetic */ Y3.a f4700k;

        /* renamed from: l, reason: collision with root package name */
        final /* synthetic */ boolean f4701l;

        /* renamed from: m, reason: collision with root package name */
        final /* synthetic */ boolean f4702m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(String str, Field field, boolean z6, boolean z7, boolean z8, Method method, boolean z9, o oVar, R3.d dVar, Y3.a aVar, boolean z10, boolean z11) {
            super(str, field, z6, z7);
            this.f4695f = z8;
            this.f4696g = method;
            this.f4697h = z9;
            this.f4698i = oVar;
            this.f4699j = dVar;
            this.f4700k = aVar;
            this.f4701l = z10;
            this.f4702m = z11;
        }

        @Override // U3.j.c
        void a(Z3.a aVar, int i6, Object[] objArr) {
            Object objB = this.f4698i.b(aVar);
            if (objB != null || !this.f4701l) {
                objArr[i6] = objB;
                return;
            }
            throw new JsonParseException("null is not allowed as value for record component '" + this.f4707c + "' of primitive type; at path " + aVar.F());
        }

        @Override // U3.j.c
        void b(Z3.a aVar, Object obj) throws IllegalAccessException, IllegalArgumentException {
            Object objB = this.f4698i.b(aVar);
            if (objB == null && this.f4701l) {
                return;
            }
            if (this.f4695f) {
                j.c(obj, this.f4706b);
            } else if (this.f4702m) {
                throw new JsonIOException("Cannot set value of 'static final' " + W3.a.g(this.f4706b, false));
            }
            this.f4706b.set(obj, objB);
        }

        @Override // U3.j.c
        void c(Z3.c cVar, Object obj) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            Object objInvoke;
            if (this.f4708d) {
                if (this.f4695f) {
                    Method method = this.f4696g;
                    if (method == null) {
                        j.c(obj, this.f4706b);
                    } else {
                        j.c(obj, method);
                    }
                }
                Method method2 = this.f4696g;
                if (method2 != null) {
                    try {
                        objInvoke = method2.invoke(obj, null);
                    } catch (InvocationTargetException e6) {
                        throw new JsonIOException("Accessor " + W3.a.g(this.f4696g, false) + " threw exception", e6.getCause());
                    }
                } else {
                    objInvoke = this.f4706b.get(obj);
                }
                if (objInvoke == obj) {
                    return;
                }
                cVar.T(this.f4705a);
                (this.f4697h ? this.f4698i : new l(this.f4699j, this.f4698i, this.f4700k.e())).d(cVar, objInvoke);
            }
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static abstract class b extends o {

        /* renamed from: a, reason: collision with root package name */
        final Map f4704a;

        b(Map map) {
            this.f4704a = map;
        }

        @Override // R3.o
        public Object b(Z3.a aVar) throws IOException {
            if (aVar.y0() == Z3.b.NULL) {
                aVar.n0();
                return null;
            }
            Object objE = e();
            try {
                aVar.h();
                while (aVar.T()) {
                    c cVar = (c) this.f4704a.get(aVar.i0());
                    if (cVar == null || !cVar.f4709e) {
                        aVar.I0();
                    } else {
                        g(objE, aVar, cVar);
                    }
                }
                aVar.y();
                return f(objE);
            } catch (IllegalAccessException e6) {
                throw W3.a.e(e6);
            } catch (IllegalStateException e7) {
                throw new JsonSyntaxException(e7);
            }
        }

        @Override // R3.o
        public void d(Z3.c cVar, Object obj) throws IOException {
            if (obj == null) {
                cVar.W();
                return;
            }
            cVar.k();
            try {
                Iterator it = this.f4704a.values().iterator();
                while (it.hasNext()) {
                    ((c) it.next()).c(cVar, obj);
                }
                cVar.y();
            } catch (IllegalAccessException e6) {
                throw W3.a.e(e6);
            }
        }

        abstract Object e();

        abstract Object f(Object obj);

        abstract void g(Object obj, Z3.a aVar, c cVar);
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static abstract class c {

        /* renamed from: a, reason: collision with root package name */
        final String f4705a;

        /* renamed from: b, reason: collision with root package name */
        final Field f4706b;

        /* renamed from: c, reason: collision with root package name */
        final String f4707c;

        /* renamed from: d, reason: collision with root package name */
        final boolean f4708d;

        /* renamed from: e, reason: collision with root package name */
        final boolean f4709e;

        protected c(String str, Field field, boolean z6, boolean z7) {
            this.f4705a = str;
            this.f4706b = field;
            this.f4707c = field.getName();
            this.f4708d = z6;
            this.f4709e = z7;
        }

        abstract void a(Z3.a aVar, int i6, Object[] objArr);

        abstract void b(Z3.a aVar, Object obj);

        abstract void c(Z3.c cVar, Object obj);
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private static final class e extends b {

        /* renamed from: e, reason: collision with root package name */
        static final Map f4711e = j();

        /* renamed from: b, reason: collision with root package name */
        private final Constructor f4712b;

        /* renamed from: c, reason: collision with root package name */
        private final Object[] f4713c;

        /* renamed from: d, reason: collision with root package name */
        private final Map f4714d;

        e(Class cls, Map map, boolean z6) throws SecurityException {
            super(map);
            this.f4714d = new HashMap();
            Constructor constructorI = W3.a.i(cls);
            this.f4712b = constructorI;
            if (z6) {
                j.c(null, constructorI);
            } else {
                W3.a.l(constructorI);
            }
            String[] strArrJ = W3.a.j(cls);
            for (int i6 = 0; i6 < strArrJ.length; i6++) {
                this.f4714d.put(strArrJ[i6], Integer.valueOf(i6));
            }
            Class<?>[] parameterTypes = this.f4712b.getParameterTypes();
            this.f4713c = new Object[parameterTypes.length];
            for (int i7 = 0; i7 < parameterTypes.length; i7++) {
                this.f4713c[i7] = f4711e.get(parameterTypes[i7]);
            }
        }

        private static Map j() {
            HashMap map = new HashMap();
            map.put(Byte.TYPE, (byte) 0);
            map.put(Short.TYPE, (short) 0);
            map.put(Integer.TYPE, 0);
            map.put(Long.TYPE, 0L);
            map.put(Float.TYPE, Float.valueOf(0.0f));
            map.put(Double.TYPE, Double.valueOf(0.0d));
            map.put(Character.TYPE, (char) 0);
            map.put(Boolean.TYPE, Boolean.FALSE);
            return map;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // U3.j.b
        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public Object[] e() {
            return (Object[]) this.f4713c.clone();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // U3.j.b
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public Object f(Object[] objArr) {
            try {
                return this.f4712b.newInstance(objArr);
            } catch (IllegalAccessException e6) {
                throw W3.a.e(e6);
            } catch (IllegalArgumentException e7) {
                e = e7;
                throw new RuntimeException("Failed to invoke constructor '" + W3.a.c(this.f4712b) + "' with args " + Arrays.toString(objArr), e);
            } catch (InstantiationException e8) {
                e = e8;
                throw new RuntimeException("Failed to invoke constructor '" + W3.a.c(this.f4712b) + "' with args " + Arrays.toString(objArr), e);
            } catch (InvocationTargetException e9) {
                throw new RuntimeException("Failed to invoke constructor '" + W3.a.c(this.f4712b) + "' with args " + Arrays.toString(objArr), e9.getCause());
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // U3.j.b
        /* renamed from: k, reason: merged with bridge method [inline-methods] */
        public void g(Object[] objArr, Z3.a aVar, c cVar) {
            Integer num = (Integer) this.f4714d.get(cVar.f4707c);
            if (num != null) {
                cVar.a(aVar, num.intValue(), objArr);
                return;
            }
            throw new IllegalStateException("Could not find the index in the constructor '" + W3.a.c(this.f4712b) + "' for field with name '" + cVar.f4707c + "', unable to determine which argument in the constructor the field corresponds to. This is unexpected behavior, as we expect the RecordComponents to have the same names as the fields in the Java class, and that the order of the RecordComponents is the same as the order of the canonical constructor parameters.");
        }
    }

    public j(T3.c cVar, R3.c cVar2, T3.d dVar, U3.e eVar, List list) {
        this.f4690m = cVar;
        this.f4691n = cVar2;
        this.f4692o = dVar;
        this.f4693p = eVar;
        this.f4694q = list;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static void c(Object obj, AccessibleObject accessibleObject) {
        if (Modifier.isStatic(((Member) accessibleObject).getModifiers())) {
            obj = null;
        }
        if (T3.l.a(accessibleObject, obj)) {
            return;
        }
        throw new JsonIOException(W3.a.g(accessibleObject, true) + " is not accessible and ReflectionAccessFilter does not permit making it accessible. Register a TypeAdapter for the declaring type, adjust the access filter or increase the visibility of the element and its declaring type.");
    }

    private c d(R3.d dVar, Field field, Method method, String str, Y3.a aVar, boolean z6, boolean z7, boolean z8) {
        boolean zA = T3.k.a(aVar.d());
        int modifiers = field.getModifiers();
        boolean z9 = Modifier.isStatic(modifiers) && Modifier.isFinal(modifiers);
        S3.b bVar = (S3.b) field.getAnnotation(S3.b.class);
        o oVarB = bVar != null ? this.f4693p.b(this.f4690m, dVar, aVar, bVar) : null;
        boolean z10 = oVarB != null;
        if (oVarB == null) {
            oVarB = dVar.k(aVar);
        }
        return new a(str, field, z6, z7, z8, method, z10, oVarB, dVar, aVar, zA, z9);
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x012f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0121 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private java.util.Map e(R3.d r22, Y3.a r23, java.lang.Class r24, boolean r25, boolean r26) throws java.lang.SecurityException {
        /*
            Method dump skipped, instructions count: 396
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: U3.j.e(R3.d, Y3.a, java.lang.Class, boolean, boolean):java.util.Map");
    }

    private List f(Field field) {
        S3.c cVar = (S3.c) field.getAnnotation(S3.c.class);
        if (cVar == null) {
            return Collections.singletonList(this.f4691n.e(field));
        }
        String strValue = cVar.value();
        String[] strArrAlternate = cVar.alternate();
        if (strArrAlternate.length == 0) {
            return Collections.singletonList(strValue);
        }
        ArrayList arrayList = new ArrayList(strArrAlternate.length + 1);
        arrayList.add(strValue);
        Collections.addAll(arrayList, strArrAlternate);
        return arrayList;
    }

    private boolean g(Field field, boolean z6) {
        return (this.f4692o.c(field.getType(), z6) || this.f4692o.g(field, z6)) ? false : true;
    }

    @Override // R3.p
    public o a(R3.d dVar, Y3.a aVar) {
        Class clsD = aVar.d();
        if (!Object.class.isAssignableFrom(clsD)) {
            return null;
        }
        R3.l lVarB = T3.l.b(this.f4694q, clsD);
        if (lVarB != R3.l.BLOCK_ALL) {
            boolean z6 = lVarB == R3.l.BLOCK_INACCESSIBLE;
            return W3.a.k(clsD) ? new e(clsD, e(dVar, aVar, clsD, z6, true), z6) : new d(this.f4690m.b(aVar), e(dVar, aVar, clsD, z6, false));
        }
        throw new JsonIOException("ReflectionAccessFilter does not permit using reflection for " + clsD + ". Register a TypeAdapter for this type or adjust the access filter.");
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private static final class d extends b {

        /* renamed from: b, reason: collision with root package name */
        private final T3.i f4710b;

        d(T3.i iVar, Map map) {
            super(map);
            this.f4710b = iVar;
        }

        @Override // U3.j.b
        Object e() {
            return this.f4710b.a();
        }

        @Override // U3.j.b
        void g(Object obj, Z3.a aVar, c cVar) {
            cVar.b(aVar, obj);
        }

        @Override // U3.j.b
        Object f(Object obj) {
            return obj;
        }
    }
}
