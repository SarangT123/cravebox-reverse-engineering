package U3;

import com.nimbusds.jose.shaded.gson.JsonIOException;
import com.nimbusds.jose.shaded.gson.JsonSyntaxException;
import java.io.IOException;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.net.InetAddress;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Calendar;
import java.util.Currency;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.StringTokenizer;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicIntegerArray;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class m {

    /* renamed from: A, reason: collision with root package name */
    public static final R3.o f4718A;

    /* renamed from: B, reason: collision with root package name */
    public static final R3.o f4719B;

    /* renamed from: C, reason: collision with root package name */
    public static final R3.p f4720C;

    /* renamed from: D, reason: collision with root package name */
    public static final R3.o f4721D;

    /* renamed from: E, reason: collision with root package name */
    public static final R3.p f4722E;

    /* renamed from: F, reason: collision with root package name */
    public static final R3.o f4723F;

    /* renamed from: G, reason: collision with root package name */
    public static final R3.p f4724G;

    /* renamed from: H, reason: collision with root package name */
    public static final R3.o f4725H;

    /* renamed from: I, reason: collision with root package name */
    public static final R3.p f4726I;

    /* renamed from: J, reason: collision with root package name */
    public static final R3.o f4727J;

    /* renamed from: K, reason: collision with root package name */
    public static final R3.p f4728K;

    /* renamed from: L, reason: collision with root package name */
    public static final R3.o f4729L;

    /* renamed from: M, reason: collision with root package name */
    public static final R3.p f4730M;

    /* renamed from: N, reason: collision with root package name */
    public static final R3.o f4731N;

    /* renamed from: O, reason: collision with root package name */
    public static final R3.p f4732O;

    /* renamed from: P, reason: collision with root package name */
    public static final R3.o f4733P;

    /* renamed from: Q, reason: collision with root package name */
    public static final R3.p f4734Q;

    /* renamed from: R, reason: collision with root package name */
    public static final R3.o f4735R;

    /* renamed from: S, reason: collision with root package name */
    public static final R3.p f4736S;

    /* renamed from: T, reason: collision with root package name */
    public static final R3.o f4737T;

    /* renamed from: U, reason: collision with root package name */
    public static final R3.p f4738U;

    /* renamed from: V, reason: collision with root package name */
    public static final R3.o f4739V;

    /* renamed from: W, reason: collision with root package name */
    public static final R3.p f4740W;

    /* renamed from: X, reason: collision with root package name */
    public static final R3.p f4741X;

    /* renamed from: a, reason: collision with root package name */
    public static final R3.o f4742a;

    /* renamed from: b, reason: collision with root package name */
    public static final R3.p f4743b;

    /* renamed from: c, reason: collision with root package name */
    public static final R3.o f4744c;

    /* renamed from: d, reason: collision with root package name */
    public static final R3.p f4745d;

    /* renamed from: e, reason: collision with root package name */
    public static final R3.o f4746e;

    /* renamed from: f, reason: collision with root package name */
    public static final R3.o f4747f;

    /* renamed from: g, reason: collision with root package name */
    public static final R3.p f4748g;

    /* renamed from: h, reason: collision with root package name */
    public static final R3.o f4749h;

    /* renamed from: i, reason: collision with root package name */
    public static final R3.p f4750i;

    /* renamed from: j, reason: collision with root package name */
    public static final R3.o f4751j;

    /* renamed from: k, reason: collision with root package name */
    public static final R3.p f4752k;

    /* renamed from: l, reason: collision with root package name */
    public static final R3.o f4753l;

    /* renamed from: m, reason: collision with root package name */
    public static final R3.p f4754m;

    /* renamed from: n, reason: collision with root package name */
    public static final R3.o f4755n;

    /* renamed from: o, reason: collision with root package name */
    public static final R3.p f4756o;

    /* renamed from: p, reason: collision with root package name */
    public static final R3.o f4757p;

    /* renamed from: q, reason: collision with root package name */
    public static final R3.p f4758q;

    /* renamed from: r, reason: collision with root package name */
    public static final R3.o f4759r;

    /* renamed from: s, reason: collision with root package name */
    public static final R3.p f4760s;

    /* renamed from: t, reason: collision with root package name */
    public static final R3.o f4761t;

    /* renamed from: u, reason: collision with root package name */
    public static final R3.o f4762u;

    /* renamed from: v, reason: collision with root package name */
    public static final R3.o f4763v;

    /* renamed from: w, reason: collision with root package name */
    public static final R3.o f4764w;

    /* renamed from: x, reason: collision with root package name */
    public static final R3.p f4765x;

    /* renamed from: y, reason: collision with root package name */
    public static final R3.o f4766y;

    /* renamed from: z, reason: collision with root package name */
    public static final R3.o f4767z;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static /* synthetic */ class A {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f4768a;

        static {
            int[] iArr = new int[Z3.b.values().length];
            f4768a = iArr;
            try {
                iArr[Z3.b.NUMBER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f4768a[Z3.b.STRING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f4768a[Z3.b.BOOLEAN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f4768a[Z3.b.BEGIN_ARRAY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f4768a[Z3.b.BEGIN_OBJECT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f4768a[Z3.b.NULL.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class B extends R3.o {
        B() {
        }

        @Override // R3.o
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public Boolean b(Z3.a aVar) throws IOException {
            Z3.b bVarY0 = aVar.y0();
            if (bVarY0 != Z3.b.NULL) {
                return bVarY0 == Z3.b.STRING ? Boolean.valueOf(Boolean.parseBoolean(aVar.w0())) : Boolean.valueOf(aVar.Z());
            }
            aVar.n0();
            return null;
        }

        @Override // R3.o
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(Z3.c cVar, Boolean bool) throws IOException {
            cVar.y0(bool);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class C extends R3.o {
        C() {
        }

        @Override // R3.o
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public Boolean b(Z3.a aVar) throws IOException {
            if (aVar.y0() != Z3.b.NULL) {
                return Boolean.valueOf(aVar.w0());
            }
            aVar.n0();
            return null;
        }

        @Override // R3.o
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(Z3.c cVar, Boolean bool) throws IOException {
            cVar.A0(bool == null ? "null" : bool.toString());
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class D extends R3.o {
        D() {
        }

        @Override // R3.o
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public Number b(Z3.a aVar) throws IOException {
            if (aVar.y0() == Z3.b.NULL) {
                aVar.n0();
                return null;
            }
            try {
                int iG0 = aVar.g0();
                if (iG0 <= 255 && iG0 >= -128) {
                    return Byte.valueOf((byte) iG0);
                }
                throw new JsonSyntaxException("Lossy conversion from " + iG0 + " to byte; at path " + aVar.R());
            } catch (NumberFormatException e6) {
                throw new JsonSyntaxException(e6);
            }
        }

        @Override // R3.o
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(Z3.c cVar, Number number) throws IOException {
            if (number == null) {
                cVar.W();
            } else {
                cVar.x0(number.byteValue());
            }
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class E extends R3.o {
        E() {
        }

        @Override // R3.o
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public Number b(Z3.a aVar) throws IOException {
            if (aVar.y0() == Z3.b.NULL) {
                aVar.n0();
                return null;
            }
            try {
                int iG0 = aVar.g0();
                if (iG0 <= 65535 && iG0 >= -32768) {
                    return Short.valueOf((short) iG0);
                }
                throw new JsonSyntaxException("Lossy conversion from " + iG0 + " to short; at path " + aVar.R());
            } catch (NumberFormatException e6) {
                throw new JsonSyntaxException(e6);
            }
        }

        @Override // R3.o
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(Z3.c cVar, Number number) throws IOException {
            if (number == null) {
                cVar.W();
            } else {
                cVar.x0(number.shortValue());
            }
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class F extends R3.o {
        F() {
        }

        @Override // R3.o
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public Number b(Z3.a aVar) throws IOException {
            if (aVar.y0() == Z3.b.NULL) {
                aVar.n0();
                return null;
            }
            try {
                return Integer.valueOf(aVar.g0());
            } catch (NumberFormatException e6) {
                throw new JsonSyntaxException(e6);
            }
        }

        @Override // R3.o
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(Z3.c cVar, Number number) throws IOException {
            if (number == null) {
                cVar.W();
            } else {
                cVar.x0(number.intValue());
            }
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class G extends R3.o {
        G() {
        }

        @Override // R3.o
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public AtomicInteger b(Z3.a aVar) {
            try {
                return new AtomicInteger(aVar.g0());
            } catch (NumberFormatException e6) {
                throw new JsonSyntaxException(e6);
            }
        }

        @Override // R3.o
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(Z3.c cVar, AtomicInteger atomicInteger) throws IOException {
            cVar.x0(atomicInteger.get());
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class H extends R3.o {
        H() {
        }

        @Override // R3.o
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public AtomicBoolean b(Z3.a aVar) {
            return new AtomicBoolean(aVar.Z());
        }

        @Override // R3.o
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(Z3.c cVar, AtomicBoolean atomicBoolean) throws IOException {
            cVar.B0(atomicBoolean.get());
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private static final class I extends R3.o {

        /* renamed from: a, reason: collision with root package name */
        private final Map f4769a = new HashMap();

        /* renamed from: b, reason: collision with root package name */
        private final Map f4770b = new HashMap();

        /* renamed from: c, reason: collision with root package name */
        private final Map f4771c = new HashMap();

        /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
        class a implements PrivilegedAction {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ Class f4772a;

            a(Class cls) {
                this.f4772a = cls;
            }

            @Override // java.security.PrivilegedAction
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Field[] run() throws SecurityException {
                Field[] declaredFields = this.f4772a.getDeclaredFields();
                ArrayList arrayList = new ArrayList(declaredFields.length);
                for (Field field : declaredFields) {
                    if (field.isEnumConstant()) {
                        arrayList.add(field);
                    }
                }
                Field[] fieldArr = (Field[]) arrayList.toArray(new Field[0]);
                AccessibleObject.setAccessible(fieldArr, true);
                return fieldArr;
            }
        }

        public I(Class cls) {
            try {
                for (Field field : (Field[]) AccessController.doPrivileged(new a(cls))) {
                    Enum r42 = (Enum) field.get(null);
                    String strName = r42.name();
                    String string = r42.toString();
                    S3.c cVar = (S3.c) field.getAnnotation(S3.c.class);
                    if (cVar != null) {
                        strName = cVar.value();
                        for (String str : cVar.alternate()) {
                            this.f4769a.put(str, r42);
                        }
                    }
                    this.f4769a.put(strName, r42);
                    this.f4770b.put(string, r42);
                    this.f4771c.put(r42, strName);
                }
            } catch (IllegalAccessException e6) {
                throw new AssertionError(e6);
            }
        }

        @Override // R3.o
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public Enum b(Z3.a aVar) throws IOException {
            if (aVar.y0() == Z3.b.NULL) {
                aVar.n0();
                return null;
            }
            String strW0 = aVar.w0();
            Enum r02 = (Enum) this.f4769a.get(strW0);
            return r02 == null ? (Enum) this.f4770b.get(strW0) : r02;
        }

        @Override // R3.o
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(Z3.c cVar, Enum r32) throws IOException {
            cVar.A0(r32 == null ? null : (String) this.f4771c.get(r32));
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: U3.m$a, reason: case insensitive filesystem */
    class C0391a extends R3.o {
        C0391a() {
        }

        @Override // R3.o
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public AtomicIntegerArray b(Z3.a aVar) throws IOException {
            ArrayList arrayList = new ArrayList();
            aVar.f();
            while (aVar.T()) {
                try {
                    arrayList.add(Integer.valueOf(aVar.g0()));
                } catch (NumberFormatException e6) {
                    throw new JsonSyntaxException(e6);
                }
            }
            aVar.x();
            int size = arrayList.size();
            AtomicIntegerArray atomicIntegerArray = new AtomicIntegerArray(size);
            for (int i6 = 0; i6 < size; i6++) {
                atomicIntegerArray.set(i6, ((Integer) arrayList.get(i6)).intValue());
            }
            return atomicIntegerArray;
        }

        @Override // R3.o
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(Z3.c cVar, AtomicIntegerArray atomicIntegerArray) throws IOException {
            cVar.i();
            int length = atomicIntegerArray.length();
            for (int i6 = 0; i6 < length; i6++) {
                cVar.x0(atomicIntegerArray.get(i6));
            }
            cVar.x();
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: U3.m$b, reason: case insensitive filesystem */
    class C0392b extends R3.o {
        C0392b() {
        }

        @Override // R3.o
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public Number b(Z3.a aVar) throws IOException {
            if (aVar.y0() == Z3.b.NULL) {
                aVar.n0();
                return null;
            }
            try {
                return Long.valueOf(aVar.h0());
            } catch (NumberFormatException e6) {
                throw new JsonSyntaxException(e6);
            }
        }

        @Override // R3.o
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(Z3.c cVar, Number number) throws IOException {
            if (number == null) {
                cVar.W();
            } else {
                cVar.x0(number.longValue());
            }
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: U3.m$c, reason: case insensitive filesystem */
    class C0393c extends R3.o {
        C0393c() {
        }

        @Override // R3.o
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public Number b(Z3.a aVar) throws IOException {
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
            if (!(number instanceof Float)) {
                number = Float.valueOf(number.floatValue());
            }
            cVar.z0(number);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: U3.m$d, reason: case insensitive filesystem */
    class C0394d extends R3.o {
        C0394d() {
        }

        @Override // R3.o
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public Number b(Z3.a aVar) throws IOException {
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
            } else {
                cVar.w0(number.doubleValue());
            }
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: U3.m$e, reason: case insensitive filesystem */
    class C0395e extends R3.o {
        C0395e() {
        }

        @Override // R3.o
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public Character b(Z3.a aVar) throws IOException {
            if (aVar.y0() == Z3.b.NULL) {
                aVar.n0();
                return null;
            }
            String strW0 = aVar.w0();
            if (strW0.length() == 1) {
                return Character.valueOf(strW0.charAt(0));
            }
            throw new JsonSyntaxException("Expecting character, got: " + strW0 + "; at " + aVar.R());
        }

        @Override // R3.o
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(Z3.c cVar, Character ch) throws IOException {
            cVar.A0(ch == null ? null : String.valueOf(ch));
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: U3.m$f, reason: case insensitive filesystem */
    class C0396f extends R3.o {
        C0396f() {
        }

        @Override // R3.o
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public String b(Z3.a aVar) throws IOException {
            Z3.b bVarY0 = aVar.y0();
            if (bVarY0 != Z3.b.NULL) {
                return bVarY0 == Z3.b.BOOLEAN ? Boolean.toString(aVar.Z()) : aVar.w0();
            }
            aVar.n0();
            return null;
        }

        @Override // R3.o
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(Z3.c cVar, String str) throws IOException {
            cVar.A0(str);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: U3.m$g, reason: case insensitive filesystem */
    class C0397g extends R3.o {
        C0397g() {
        }

        @Override // R3.o
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public BigDecimal b(Z3.a aVar) throws IOException {
            if (aVar.y0() == Z3.b.NULL) {
                aVar.n0();
                return null;
            }
            String strW0 = aVar.w0();
            try {
                return new BigDecimal(strW0);
            } catch (NumberFormatException e6) {
                throw new JsonSyntaxException("Failed parsing '" + strW0 + "' as BigDecimal; at path " + aVar.R(), e6);
            }
        }

        @Override // R3.o
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(Z3.c cVar, BigDecimal bigDecimal) throws IOException {
            cVar.z0(bigDecimal);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: U3.m$h, reason: case insensitive filesystem */
    class C0398h extends R3.o {
        C0398h() {
        }

        @Override // R3.o
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public BigInteger b(Z3.a aVar) throws IOException {
            if (aVar.y0() == Z3.b.NULL) {
                aVar.n0();
                return null;
            }
            String strW0 = aVar.w0();
            try {
                return new BigInteger(strW0);
            } catch (NumberFormatException e6) {
                throw new JsonSyntaxException("Failed parsing '" + strW0 + "' as BigInteger; at path " + aVar.R(), e6);
            }
        }

        @Override // R3.o
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(Z3.c cVar, BigInteger bigInteger) throws IOException {
            cVar.z0(bigInteger);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: U3.m$i, reason: case insensitive filesystem */
    class C0399i extends R3.o {
        C0399i() {
        }

        @Override // R3.o
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public T3.g b(Z3.a aVar) throws IOException {
            if (aVar.y0() != Z3.b.NULL) {
                return new T3.g(aVar.w0());
            }
            aVar.n0();
            return null;
        }

        @Override // R3.o
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(Z3.c cVar, T3.g gVar) throws IOException {
            cVar.z0(gVar);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class j extends R3.o {
        j() {
        }

        @Override // R3.o
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public StringBuilder b(Z3.a aVar) throws IOException {
            if (aVar.y0() != Z3.b.NULL) {
                return new StringBuilder(aVar.w0());
            }
            aVar.n0();
            return null;
        }

        @Override // R3.o
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(Z3.c cVar, StringBuilder sb) throws IOException {
            cVar.A0(sb == null ? null : sb.toString());
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class k extends R3.o {
        k() {
        }

        @Override // R3.o
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public Class b(Z3.a aVar) {
            throw new UnsupportedOperationException("Attempted to deserialize a java.lang.Class. Forgot to register a type adapter?");
        }

        @Override // R3.o
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(Z3.c cVar, Class cls) {
            throw new UnsupportedOperationException("Attempted to serialize java.lang.Class: " + cls.getName() + ". Forgot to register a type adapter?");
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class l extends R3.o {
        l() {
        }

        @Override // R3.o
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public StringBuffer b(Z3.a aVar) throws IOException {
            if (aVar.y0() != Z3.b.NULL) {
                return new StringBuffer(aVar.w0());
            }
            aVar.n0();
            return null;
        }

        @Override // R3.o
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(Z3.c cVar, StringBuffer stringBuffer) throws IOException {
            cVar.A0(stringBuffer == null ? null : stringBuffer.toString());
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: U3.m$m, reason: collision with other inner class name */
    class C0097m extends R3.o {
        C0097m() {
        }

        @Override // R3.o
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public URL b(Z3.a aVar) throws IOException {
            if (aVar.y0() == Z3.b.NULL) {
                aVar.n0();
                return null;
            }
            String strW0 = aVar.w0();
            if ("null".equals(strW0)) {
                return null;
            }
            return new URL(strW0);
        }

        @Override // R3.o
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(Z3.c cVar, URL url) throws IOException {
            cVar.A0(url == null ? null : url.toExternalForm());
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class n extends R3.o {
        n() {
        }

        @Override // R3.o
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public URI b(Z3.a aVar) throws IOException {
            if (aVar.y0() == Z3.b.NULL) {
                aVar.n0();
                return null;
            }
            try {
                String strW0 = aVar.w0();
                if ("null".equals(strW0)) {
                    return null;
                }
                return new URI(strW0);
            } catch (URISyntaxException e6) {
                throw new JsonIOException(e6);
            }
        }

        @Override // R3.o
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(Z3.c cVar, URI uri) throws IOException {
            cVar.A0(uri == null ? null : uri.toASCIIString());
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class o extends R3.o {
        o() {
        }

        @Override // R3.o
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public InetAddress b(Z3.a aVar) throws IOException {
            if (aVar.y0() != Z3.b.NULL) {
                return InetAddress.getByName(aVar.w0());
            }
            aVar.n0();
            return null;
        }

        @Override // R3.o
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(Z3.c cVar, InetAddress inetAddress) throws IOException {
            cVar.A0(inetAddress == null ? null : inetAddress.getHostAddress());
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class p extends R3.o {
        p() {
        }

        @Override // R3.o
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public UUID b(Z3.a aVar) throws IOException {
            if (aVar.y0() == Z3.b.NULL) {
                aVar.n0();
                return null;
            }
            String strW0 = aVar.w0();
            try {
                return UUID.fromString(strW0);
            } catch (IllegalArgumentException e6) {
                throw new JsonSyntaxException("Failed parsing '" + strW0 + "' as UUID; at path " + aVar.R(), e6);
            }
        }

        @Override // R3.o
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(Z3.c cVar, UUID uuid) throws IOException {
            cVar.A0(uuid == null ? null : uuid.toString());
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class q extends R3.o {
        q() {
        }

        @Override // R3.o
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public Currency b(Z3.a aVar) throws IOException {
            String strW0 = aVar.w0();
            try {
                return Currency.getInstance(strW0);
            } catch (IllegalArgumentException e6) {
                throw new JsonSyntaxException("Failed parsing '" + strW0 + "' as Currency; at path " + aVar.R(), e6);
            }
        }

        @Override // R3.o
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(Z3.c cVar, Currency currency) throws IOException {
            cVar.A0(currency.getCurrencyCode());
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class r extends R3.o {
        r() {
        }

        @Override // R3.o
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public Calendar b(Z3.a aVar) throws IOException, NumberFormatException {
            if (aVar.y0() == Z3.b.NULL) {
                aVar.n0();
                return null;
            }
            aVar.h();
            int i6 = 0;
            int i7 = 0;
            int i8 = 0;
            int i9 = 0;
            int i10 = 0;
            int i11 = 0;
            while (aVar.y0() != Z3.b.END_OBJECT) {
                String strI0 = aVar.i0();
                int iG0 = aVar.g0();
                if ("year".equals(strI0)) {
                    i6 = iG0;
                } else if ("month".equals(strI0)) {
                    i7 = iG0;
                } else if ("dayOfMonth".equals(strI0)) {
                    i8 = iG0;
                } else if ("hourOfDay".equals(strI0)) {
                    i9 = iG0;
                } else if ("minute".equals(strI0)) {
                    i10 = iG0;
                } else if ("second".equals(strI0)) {
                    i11 = iG0;
                }
            }
            aVar.y();
            return new GregorianCalendar(i6, i7, i8, i9, i10, i11);
        }

        @Override // R3.o
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(Z3.c cVar, Calendar calendar) throws IOException {
            if (calendar == null) {
                cVar.W();
                return;
            }
            cVar.k();
            cVar.T("year");
            cVar.x0(calendar.get(1));
            cVar.T("month");
            cVar.x0(calendar.get(2));
            cVar.T("dayOfMonth");
            cVar.x0(calendar.get(5));
            cVar.T("hourOfDay");
            cVar.x0(calendar.get(11));
            cVar.T("minute");
            cVar.x0(calendar.get(12));
            cVar.T("second");
            cVar.x0(calendar.get(13));
            cVar.y();
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class s extends R3.o {
        s() {
        }

        @Override // R3.o
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public Locale b(Z3.a aVar) throws IOException {
            if (aVar.y0() == Z3.b.NULL) {
                aVar.n0();
                return null;
            }
            StringTokenizer stringTokenizer = new StringTokenizer(aVar.w0(), "_");
            String strNextToken = stringTokenizer.hasMoreElements() ? stringTokenizer.nextToken() : null;
            String strNextToken2 = stringTokenizer.hasMoreElements() ? stringTokenizer.nextToken() : null;
            String strNextToken3 = stringTokenizer.hasMoreElements() ? stringTokenizer.nextToken() : null;
            return (strNextToken2 == null && strNextToken3 == null) ? new Locale(strNextToken) : strNextToken3 == null ? new Locale(strNextToken, strNextToken2) : new Locale(strNextToken, strNextToken2, strNextToken3);
        }

        @Override // R3.o
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(Z3.c cVar, Locale locale) throws IOException {
            cVar.A0(locale == null ? null : locale.toString());
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class t extends R3.o {
        t() {
        }

        private R3.g f(Z3.a aVar, Z3.b bVar) throws IOException {
            int i6 = A.f4768a[bVar.ordinal()];
            if (i6 == 1) {
                return new R3.j(new T3.g(aVar.w0()));
            }
            if (i6 == 2) {
                return new R3.j(aVar.w0());
            }
            if (i6 == 3) {
                return new R3.j(Boolean.valueOf(aVar.Z()));
            }
            if (i6 == 6) {
                aVar.n0();
                return R3.h.f4256m;
            }
            throw new IllegalStateException("Unexpected token: " + bVar);
        }

        private R3.g g(Z3.a aVar, Z3.b bVar) throws IOException {
            int i6 = A.f4768a[bVar.ordinal()];
            if (i6 == 4) {
                aVar.f();
                return new R3.f();
            }
            if (i6 != 5) {
                return null;
            }
            aVar.h();
            return new R3.i();
        }

        @Override // R3.o
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public R3.g b(Z3.a aVar) throws IOException {
            Z3.b bVarY0 = aVar.y0();
            R3.g gVarG = g(aVar, bVarY0);
            if (gVarG == null) {
                return f(aVar, bVarY0);
            }
            ArrayDeque arrayDeque = new ArrayDeque();
            while (true) {
                if (aVar.T()) {
                    String strI0 = gVarG instanceof R3.i ? aVar.i0() : null;
                    Z3.b bVarY02 = aVar.y0();
                    R3.g gVarG2 = g(aVar, bVarY02);
                    boolean z6 = gVarG2 != null;
                    if (gVarG2 == null) {
                        gVarG2 = f(aVar, bVarY02);
                    }
                    if (gVarG instanceof R3.f) {
                        ((R3.f) gVarG).n(gVarG2);
                    } else {
                        ((R3.i) gVarG).n(strI0, gVarG2);
                    }
                    if (z6) {
                        arrayDeque.addLast(gVarG);
                        gVarG = gVarG2;
                    }
                } else {
                    if (gVarG instanceof R3.f) {
                        aVar.x();
                    } else {
                        aVar.y();
                    }
                    if (arrayDeque.isEmpty()) {
                        return gVarG;
                    }
                    gVarG = (R3.g) arrayDeque.removeLast();
                }
            }
        }

        @Override // R3.o
        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public void d(Z3.c cVar, R3.g gVar) throws IOException {
            if (gVar == null || gVar.i()) {
                cVar.W();
                return;
            }
            if (gVar.m()) {
                R3.j jVarE = gVar.e();
                if (jVarE.v()) {
                    cVar.z0(jVarE.o());
                    return;
                } else if (jVarE.r()) {
                    cVar.B0(jVarE.n());
                    return;
                } else {
                    cVar.A0(jVarE.q());
                    return;
                }
            }
            if (gVar.f()) {
                cVar.i();
                Iterator it = gVar.c().iterator();
                while (it.hasNext()) {
                    d(cVar, (R3.g) it.next());
                }
                cVar.x();
                return;
            }
            if (!gVar.l()) {
                throw new IllegalArgumentException("Couldn't write " + gVar.getClass());
            }
            cVar.k();
            for (Map.Entry entry : gVar.d().o()) {
                cVar.T((String) entry.getKey());
                d(cVar, (R3.g) entry.getValue());
            }
            cVar.y();
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class u implements R3.p {
        u() {
        }

        @Override // R3.p
        public R3.o a(R3.d dVar, Y3.a aVar) {
            Class clsD = aVar.d();
            if (!Enum.class.isAssignableFrom(clsD) || clsD == Enum.class) {
                return null;
            }
            if (!clsD.isEnum()) {
                clsD = clsD.getSuperclass();
            }
            return new I(clsD);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class v extends R3.o {
        v() {
        }

        @Override // R3.o
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public BitSet b(Z3.a aVar) throws IOException, NumberFormatException {
            BitSet bitSet = new BitSet();
            aVar.f();
            Z3.b bVarY0 = aVar.y0();
            int i6 = 0;
            while (bVarY0 != Z3.b.END_ARRAY) {
                int i7 = A.f4768a[bVarY0.ordinal()];
                boolean Z6 = true;
                if (i7 == 1 || i7 == 2) {
                    int iG0 = aVar.g0();
                    if (iG0 == 0) {
                        Z6 = false;
                    } else if (iG0 != 1) {
                        throw new JsonSyntaxException("Invalid bitset value " + iG0 + ", expected 0 or 1; at path " + aVar.R());
                    }
                } else {
                    if (i7 != 3) {
                        throw new JsonSyntaxException("Invalid bitset value type: " + bVarY0 + "; at path " + aVar.F());
                    }
                    Z6 = aVar.Z();
                }
                if (Z6) {
                    bitSet.set(i6);
                }
                i6++;
                bVarY0 = aVar.y0();
            }
            aVar.x();
            return bitSet;
        }

        @Override // R3.o
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(Z3.c cVar, BitSet bitSet) throws IOException {
            cVar.i();
            int length = bitSet.length();
            for (int i6 = 0; i6 < length; i6++) {
                cVar.x0(bitSet.get(i6) ? 1L : 0L);
            }
            cVar.x();
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class w implements R3.p {

        /* renamed from: m, reason: collision with root package name */
        final /* synthetic */ Class f4774m;

        /* renamed from: n, reason: collision with root package name */
        final /* synthetic */ R3.o f4775n;

        w(Class cls, R3.o oVar) {
            this.f4774m = cls;
            this.f4775n = oVar;
        }

        @Override // R3.p
        public R3.o a(R3.d dVar, Y3.a aVar) {
            if (aVar.d() == this.f4774m) {
                return this.f4775n;
            }
            return null;
        }

        public String toString() {
            return "Factory[type=" + this.f4774m.getName() + ",adapter=" + this.f4775n + "]";
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class x implements R3.p {

        /* renamed from: m, reason: collision with root package name */
        final /* synthetic */ Class f4776m;

        /* renamed from: n, reason: collision with root package name */
        final /* synthetic */ Class f4777n;

        /* renamed from: o, reason: collision with root package name */
        final /* synthetic */ R3.o f4778o;

        x(Class cls, Class cls2, R3.o oVar) {
            this.f4776m = cls;
            this.f4777n = cls2;
            this.f4778o = oVar;
        }

        @Override // R3.p
        public R3.o a(R3.d dVar, Y3.a aVar) {
            Class clsD = aVar.d();
            if (clsD == this.f4776m || clsD == this.f4777n) {
                return this.f4778o;
            }
            return null;
        }

        public String toString() {
            return "Factory[type=" + this.f4777n.getName() + "+" + this.f4776m.getName() + ",adapter=" + this.f4778o + "]";
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class y implements R3.p {

        /* renamed from: m, reason: collision with root package name */
        final /* synthetic */ Class f4779m;

        /* renamed from: n, reason: collision with root package name */
        final /* synthetic */ Class f4780n;

        /* renamed from: o, reason: collision with root package name */
        final /* synthetic */ R3.o f4781o;

        y(Class cls, Class cls2, R3.o oVar) {
            this.f4779m = cls;
            this.f4780n = cls2;
            this.f4781o = oVar;
        }

        @Override // R3.p
        public R3.o a(R3.d dVar, Y3.a aVar) {
            Class clsD = aVar.d();
            if (clsD == this.f4779m || clsD == this.f4780n) {
                return this.f4781o;
            }
            return null;
        }

        public String toString() {
            return "Factory[type=" + this.f4779m.getName() + "+" + this.f4780n.getName() + ",adapter=" + this.f4781o + "]";
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class z implements R3.p {

        /* renamed from: m, reason: collision with root package name */
        final /* synthetic */ Class f4782m;

        /* renamed from: n, reason: collision with root package name */
        final /* synthetic */ R3.o f4783n;

        /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
        class a extends R3.o {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ Class f4784a;

            a(Class cls) {
                this.f4784a = cls;
            }

            @Override // R3.o
            public Object b(Z3.a aVar) {
                Object objB = z.this.f4783n.b(aVar);
                if (objB == null || this.f4784a.isInstance(objB)) {
                    return objB;
                }
                throw new JsonSyntaxException("Expected a " + this.f4784a.getName() + " but was " + objB.getClass().getName() + "; at path " + aVar.R());
            }

            @Override // R3.o
            public void d(Z3.c cVar, Object obj) {
                z.this.f4783n.d(cVar, obj);
            }
        }

        z(Class cls, R3.o oVar) {
            this.f4782m = cls;
            this.f4783n = oVar;
        }

        @Override // R3.p
        public R3.o a(R3.d dVar, Y3.a aVar) {
            Class<?> clsD = aVar.d();
            if (this.f4782m.isAssignableFrom(clsD)) {
                return new a(clsD);
            }
            return null;
        }

        public String toString() {
            return "Factory[typeHierarchy=" + this.f4782m.getName() + ",adapter=" + this.f4783n + "]";
        }
    }

    static {
        R3.o oVarA = new k().a();
        f4742a = oVarA;
        f4743b = a(Class.class, oVarA);
        R3.o oVarA2 = new v().a();
        f4744c = oVarA2;
        f4745d = a(BitSet.class, oVarA2);
        B b6 = new B();
        f4746e = b6;
        f4747f = new C();
        f4748g = b(Boolean.TYPE, Boolean.class, b6);
        D d6 = new D();
        f4749h = d6;
        f4750i = b(Byte.TYPE, Byte.class, d6);
        E e6 = new E();
        f4751j = e6;
        f4752k = b(Short.TYPE, Short.class, e6);
        F f6 = new F();
        f4753l = f6;
        f4754m = b(Integer.TYPE, Integer.class, f6);
        R3.o oVarA3 = new G().a();
        f4755n = oVarA3;
        f4756o = a(AtomicInteger.class, oVarA3);
        R3.o oVarA4 = new H().a();
        f4757p = oVarA4;
        f4758q = a(AtomicBoolean.class, oVarA4);
        R3.o oVarA5 = new C0391a().a();
        f4759r = oVarA5;
        f4760s = a(AtomicIntegerArray.class, oVarA5);
        f4761t = new C0392b();
        f4762u = new C0393c();
        f4763v = new C0394d();
        C0395e c0395e = new C0395e();
        f4764w = c0395e;
        f4765x = b(Character.TYPE, Character.class, c0395e);
        C0396f c0396f = new C0396f();
        f4766y = c0396f;
        f4767z = new C0397g();
        f4718A = new C0398h();
        f4719B = new C0399i();
        f4720C = a(String.class, c0396f);
        j jVar = new j();
        f4721D = jVar;
        f4722E = a(StringBuilder.class, jVar);
        l lVar = new l();
        f4723F = lVar;
        f4724G = a(StringBuffer.class, lVar);
        C0097m c0097m = new C0097m();
        f4725H = c0097m;
        f4726I = a(URL.class, c0097m);
        n nVar = new n();
        f4727J = nVar;
        f4728K = a(URI.class, nVar);
        o oVar = new o();
        f4729L = oVar;
        f4730M = d(InetAddress.class, oVar);
        p pVar = new p();
        f4731N = pVar;
        f4732O = a(UUID.class, pVar);
        R3.o oVarA6 = new q().a();
        f4733P = oVarA6;
        f4734Q = a(Currency.class, oVarA6);
        r rVar = new r();
        f4735R = rVar;
        f4736S = c(Calendar.class, GregorianCalendar.class, rVar);
        s sVar = new s();
        f4737T = sVar;
        f4738U = a(Locale.class, sVar);
        t tVar = new t();
        f4739V = tVar;
        f4740W = d(R3.g.class, tVar);
        f4741X = new u();
    }

    public static R3.p a(Class cls, R3.o oVar) {
        return new w(cls, oVar);
    }

    public static R3.p b(Class cls, Class cls2, R3.o oVar) {
        return new x(cls, cls2, oVar);
    }

    public static R3.p c(Class cls, Class cls2, R3.o oVar) {
        return new y(cls, cls2, oVar);
    }

    public static R3.p d(Class cls, R3.o oVar) {
        return new z(cls, oVar);
    }
}
