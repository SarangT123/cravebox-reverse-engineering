package androidx.datastore.preferences.protobuf;

import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.security.PrivilegedExceptionAction;
import java.util.logging.Level;
import java.util.logging.Logger;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
abstract class f0 {

    /* renamed from: a, reason: collision with root package name */
    private static final Unsafe f8413a = A();

    /* renamed from: b, reason: collision with root package name */
    private static final Class f8414b = AbstractC0589d.b();

    /* renamed from: c, reason: collision with root package name */
    private static final boolean f8415c = m(Long.TYPE);

    /* renamed from: d, reason: collision with root package name */
    private static final boolean f8416d = m(Integer.TYPE);

    /* renamed from: e, reason: collision with root package name */
    private static final e f8417e = y();

    /* renamed from: f, reason: collision with root package name */
    private static final boolean f8418f = Q();

    /* renamed from: g, reason: collision with root package name */
    private static final boolean f8419g = P();

    /* renamed from: h, reason: collision with root package name */
    static final long f8420h;

    /* renamed from: i, reason: collision with root package name */
    private static final long f8421i;

    /* renamed from: j, reason: collision with root package name */
    private static final long f8422j;

    /* renamed from: k, reason: collision with root package name */
    private static final long f8423k;

    /* renamed from: l, reason: collision with root package name */
    private static final long f8424l;

    /* renamed from: m, reason: collision with root package name */
    private static final long f8425m;

    /* renamed from: n, reason: collision with root package name */
    private static final long f8426n;

    /* renamed from: o, reason: collision with root package name */
    private static final long f8427o;

    /* renamed from: p, reason: collision with root package name */
    private static final long f8428p;

    /* renamed from: q, reason: collision with root package name */
    private static final long f8429q;

    /* renamed from: r, reason: collision with root package name */
    private static final long f8430r;

    /* renamed from: s, reason: collision with root package name */
    private static final long f8431s;

    /* renamed from: t, reason: collision with root package name */
    private static final long f8432t;

    /* renamed from: u, reason: collision with root package name */
    private static final long f8433u;

    /* renamed from: v, reason: collision with root package name */
    private static final int f8434v;

    /* renamed from: w, reason: collision with root package name */
    static final boolean f8435w;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class a implements PrivilegedExceptionAction {
        a() {
        }

        @Override // java.security.PrivilegedExceptionAction
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unsafe run() throws IllegalAccessException, SecurityException, IllegalArgumentException {
            for (Field field : Unsafe.class.getDeclaredFields()) {
                field.setAccessible(true);
                Object obj = field.get(null);
                if (Unsafe.class.isInstance(obj)) {
                    return (Unsafe) Unsafe.class.cast(obj);
                }
            }
            return null;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private static final class b extends e {
        b(Unsafe unsafe) {
            super(unsafe);
        }

        @Override // androidx.datastore.preferences.protobuf.f0.e
        public boolean c(Object obj, long j6) {
            return f0.f8435w ? f0.q(obj, j6) : f0.r(obj, j6);
        }

        @Override // androidx.datastore.preferences.protobuf.f0.e
        public double d(Object obj, long j6) {
            return Double.longBitsToDouble(g(obj, j6));
        }

        @Override // androidx.datastore.preferences.protobuf.f0.e
        public float e(Object obj, long j6) {
            return Float.intBitsToFloat(f(obj, j6));
        }

        @Override // androidx.datastore.preferences.protobuf.f0.e
        public void j(Object obj, long j6, boolean z6) {
            if (f0.f8435w) {
                f0.F(obj, j6, z6);
            } else {
                f0.G(obj, j6, z6);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.f0.e
        public void k(Object obj, long j6, byte b6) {
            if (f0.f8435w) {
                f0.I(obj, j6, b6);
            } else {
                f0.J(obj, j6, b6);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.f0.e
        public void l(Object obj, long j6, double d6) {
            o(obj, j6, Double.doubleToLongBits(d6));
        }

        @Override // androidx.datastore.preferences.protobuf.f0.e
        public void m(Object obj, long j6, float f6) {
            n(obj, j6, Float.floatToIntBits(f6));
        }

        @Override // androidx.datastore.preferences.protobuf.f0.e
        public boolean r() {
            return false;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private static final class c extends e {
        c(Unsafe unsafe) {
            super(unsafe);
        }

        @Override // androidx.datastore.preferences.protobuf.f0.e
        public boolean c(Object obj, long j6) {
            return f0.f8435w ? f0.q(obj, j6) : f0.r(obj, j6);
        }

        @Override // androidx.datastore.preferences.protobuf.f0.e
        public double d(Object obj, long j6) {
            return Double.longBitsToDouble(g(obj, j6));
        }

        @Override // androidx.datastore.preferences.protobuf.f0.e
        public float e(Object obj, long j6) {
            return Float.intBitsToFloat(f(obj, j6));
        }

        @Override // androidx.datastore.preferences.protobuf.f0.e
        public void j(Object obj, long j6, boolean z6) {
            if (f0.f8435w) {
                f0.F(obj, j6, z6);
            } else {
                f0.G(obj, j6, z6);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.f0.e
        public void k(Object obj, long j6, byte b6) {
            if (f0.f8435w) {
                f0.I(obj, j6, b6);
            } else {
                f0.J(obj, j6, b6);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.f0.e
        public void l(Object obj, long j6, double d6) {
            o(obj, j6, Double.doubleToLongBits(d6));
        }

        @Override // androidx.datastore.preferences.protobuf.f0.e
        public void m(Object obj, long j6, float f6) {
            n(obj, j6, Float.floatToIntBits(f6));
        }

        @Override // androidx.datastore.preferences.protobuf.f0.e
        public boolean r() {
            return false;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private static final class d extends e {
        d(Unsafe unsafe) {
            super(unsafe);
        }

        @Override // androidx.datastore.preferences.protobuf.f0.e
        public boolean c(Object obj, long j6) {
            return this.f8436a.getBoolean(obj, j6);
        }

        @Override // androidx.datastore.preferences.protobuf.f0.e
        public double d(Object obj, long j6) {
            return this.f8436a.getDouble(obj, j6);
        }

        @Override // androidx.datastore.preferences.protobuf.f0.e
        public float e(Object obj, long j6) {
            return this.f8436a.getFloat(obj, j6);
        }

        @Override // androidx.datastore.preferences.protobuf.f0.e
        public void j(Object obj, long j6, boolean z6) {
            this.f8436a.putBoolean(obj, j6, z6);
        }

        @Override // androidx.datastore.preferences.protobuf.f0.e
        public void k(Object obj, long j6, byte b6) {
            this.f8436a.putByte(obj, j6, b6);
        }

        @Override // androidx.datastore.preferences.protobuf.f0.e
        public void l(Object obj, long j6, double d6) {
            this.f8436a.putDouble(obj, j6, d6);
        }

        @Override // androidx.datastore.preferences.protobuf.f0.e
        public void m(Object obj, long j6, float f6) {
            this.f8436a.putFloat(obj, j6, f6);
        }

        @Override // androidx.datastore.preferences.protobuf.f0.e
        public boolean q() {
            if (!super.q()) {
                return false;
            }
            try {
                Class<?> cls = this.f8436a.getClass();
                Class cls2 = Long.TYPE;
                cls.getMethod("getByte", Object.class, cls2);
                cls.getMethod("putByte", Object.class, cls2, Byte.TYPE);
                cls.getMethod("getBoolean", Object.class, cls2);
                cls.getMethod("putBoolean", Object.class, cls2, Boolean.TYPE);
                cls.getMethod("getFloat", Object.class, cls2);
                cls.getMethod("putFloat", Object.class, cls2, Float.TYPE);
                cls.getMethod("getDouble", Object.class, cls2);
                cls.getMethod("putDouble", Object.class, cls2, Double.TYPE);
                return true;
            } catch (Throwable th) {
                f0.D(th);
                return false;
            }
        }

        @Override // androidx.datastore.preferences.protobuf.f0.e
        public boolean r() {
            if (!super.r()) {
                return false;
            }
            try {
                Class<?> cls = this.f8436a.getClass();
                Class cls2 = Long.TYPE;
                cls.getMethod("getByte", cls2);
                cls.getMethod("putByte", cls2, Byte.TYPE);
                cls.getMethod("getInt", cls2);
                cls.getMethod("putInt", cls2, Integer.TYPE);
                cls.getMethod("getLong", cls2);
                cls.getMethod("putLong", cls2, cls2);
                cls.getMethod("copyMemory", cls2, cls2, cls2);
                cls.getMethod("copyMemory", Object.class, cls2, Object.class, cls2, cls2);
                return true;
            } catch (Throwable th) {
                f0.D(th);
                return false;
            }
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private static abstract class e {

        /* renamed from: a, reason: collision with root package name */
        Unsafe f8436a;

        e(Unsafe unsafe) {
            this.f8436a = unsafe;
        }

        public final int a(Class cls) {
            return this.f8436a.arrayBaseOffset(cls);
        }

        public final int b(Class cls) {
            return this.f8436a.arrayIndexScale(cls);
        }

        public abstract boolean c(Object obj, long j6);

        public abstract double d(Object obj, long j6);

        public abstract float e(Object obj, long j6);

        public final int f(Object obj, long j6) {
            return this.f8436a.getInt(obj, j6);
        }

        public final long g(Object obj, long j6) {
            return this.f8436a.getLong(obj, j6);
        }

        public final Object h(Object obj, long j6) {
            return this.f8436a.getObject(obj, j6);
        }

        public final long i(Field field) {
            return this.f8436a.objectFieldOffset(field);
        }

        public abstract void j(Object obj, long j6, boolean z6);

        public abstract void k(Object obj, long j6, byte b6);

        public abstract void l(Object obj, long j6, double d6);

        public abstract void m(Object obj, long j6, float f6);

        public final void n(Object obj, long j6, int i6) {
            this.f8436a.putInt(obj, j6, i6);
        }

        public final void o(Object obj, long j6, long j7) {
            this.f8436a.putLong(obj, j6, j7);
        }

        public final void p(Object obj, long j6, Object obj2) {
            this.f8436a.putObject(obj, j6, obj2);
        }

        public boolean q() {
            Unsafe unsafe = this.f8436a;
            if (unsafe == null) {
                return false;
            }
            try {
                Class<?> cls = unsafe.getClass();
                cls.getMethod("objectFieldOffset", Field.class);
                cls.getMethod("arrayBaseOffset", Class.class);
                cls.getMethod("arrayIndexScale", Class.class);
                Class cls2 = Long.TYPE;
                cls.getMethod("getInt", Object.class, cls2);
                cls.getMethod("putInt", Object.class, cls2, Integer.TYPE);
                cls.getMethod("getLong", Object.class, cls2);
                cls.getMethod("putLong", Object.class, cls2, cls2);
                cls.getMethod("getObject", Object.class, cls2);
                cls.getMethod("putObject", Object.class, cls2, Object.class);
                return true;
            } catch (Throwable th) {
                f0.D(th);
                return false;
            }
        }

        public boolean r() {
            Unsafe unsafe = this.f8436a;
            if (unsafe == null) {
                return false;
            }
            try {
                Class<?> cls = unsafe.getClass();
                cls.getMethod("objectFieldOffset", Field.class);
                cls.getMethod("getLong", Object.class, Long.TYPE);
                return f0.l() != null;
            } catch (Throwable th) {
                f0.D(th);
                return false;
            }
        }
    }

    static {
        long j6 = j(byte[].class);
        f8420h = j6;
        f8421i = j(boolean[].class);
        f8422j = k(boolean[].class);
        f8423k = j(int[].class);
        f8424l = k(int[].class);
        f8425m = j(long[].class);
        f8426n = k(long[].class);
        f8427o = j(float[].class);
        f8428p = k(float[].class);
        f8429q = j(double[].class);
        f8430r = k(double[].class);
        f8431s = j(Object[].class);
        f8432t = k(Object[].class);
        f8433u = o(l());
        f8434v = (int) (j6 & 7);
        f8435w = ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN;
    }

    static Unsafe A() {
        try {
            return (Unsafe) AccessController.doPrivileged(new a());
        } catch (Throwable unused) {
            return null;
        }
    }

    static boolean B() {
        return f8419g;
    }

    static boolean C() {
        return f8418f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void D(Throwable th) {
        Logger.getLogger(f0.class.getName()).log(Level.WARNING, "platform method missing - proto runtime falling back to safer methods: " + th);
    }

    static void E(Object obj, long j6, boolean z6) {
        f8417e.j(obj, j6, z6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void F(Object obj, long j6, boolean z6) {
        I(obj, j6, z6 ? (byte) 1 : (byte) 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void G(Object obj, long j6, boolean z6) {
        J(obj, j6, z6 ? (byte) 1 : (byte) 0);
    }

    static void H(byte[] bArr, long j6, byte b6) {
        f8417e.k(bArr, f8420h + j6, b6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void I(Object obj, long j6, byte b6) {
        long j7 = (-4) & j6;
        int iW = w(obj, j7);
        int i6 = ((~((int) j6)) & 3) << 3;
        M(obj, j7, ((255 & b6) << i6) | (iW & (~(255 << i6))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void J(Object obj, long j6, byte b6) {
        long j7 = (-4) & j6;
        int i6 = (((int) j6) & 3) << 3;
        M(obj, j7, ((255 & b6) << i6) | (w(obj, j7) & (~(255 << i6))));
    }

    static void K(Object obj, long j6, double d6) {
        f8417e.l(obj, j6, d6);
    }

    static void L(Object obj, long j6, float f6) {
        f8417e.m(obj, j6, f6);
    }

    static void M(Object obj, long j6, int i6) {
        f8417e.n(obj, j6, i6);
    }

    static void N(Object obj, long j6, long j7) {
        f8417e.o(obj, j6, j7);
    }

    static void O(Object obj, long j6, Object obj2) {
        f8417e.p(obj, j6, obj2);
    }

    private static boolean P() {
        e eVar = f8417e;
        if (eVar == null) {
            return false;
        }
        return eVar.q();
    }

    private static boolean Q() {
        e eVar = f8417e;
        if (eVar == null) {
            return false;
        }
        return eVar.r();
    }

    static Object i(Class cls) {
        try {
            return f8413a.allocateInstance(cls);
        } catch (InstantiationException e6) {
            throw new IllegalStateException(e6);
        }
    }

    private static int j(Class cls) {
        if (f8419g) {
            return f8417e.a(cls);
        }
        return -1;
    }

    private static int k(Class cls) {
        if (f8419g) {
            return f8417e.b(cls);
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Field l() {
        Field fieldN;
        if (AbstractC0589d.c() && (fieldN = n(Buffer.class, "effectiveDirectAddress")) != null) {
            return fieldN;
        }
        Field fieldN2 = n(Buffer.class, "address");
        if (fieldN2 == null || fieldN2.getType() != Long.TYPE) {
            return null;
        }
        return fieldN2;
    }

    static boolean m(Class cls) {
        if (!AbstractC0589d.c()) {
            return false;
        }
        try {
            Class cls2 = f8414b;
            Class cls3 = Boolean.TYPE;
            cls2.getMethod("peekLong", cls, cls3);
            cls2.getMethod("pokeLong", cls, Long.TYPE, cls3);
            Class cls4 = Integer.TYPE;
            cls2.getMethod("pokeInt", cls, cls4, cls3);
            cls2.getMethod("peekInt", cls, cls3);
            cls2.getMethod("pokeByte", cls, Byte.TYPE);
            cls2.getMethod("peekByte", cls);
            cls2.getMethod("pokeByteArray", cls, byte[].class, cls4, cls4);
            cls2.getMethod("peekByteArray", cls, byte[].class, cls4, cls4);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    private static Field n(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    private static long o(Field field) {
        e eVar;
        if (field == null || (eVar = f8417e) == null) {
            return -1L;
        }
        return eVar.i(field);
    }

    static boolean p(Object obj, long j6) {
        return f8417e.c(obj, j6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean q(Object obj, long j6) {
        return s(obj, j6) != 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean r(Object obj, long j6) {
        return t(obj, j6) != 0;
    }

    private static byte s(Object obj, long j6) {
        return (byte) ((w(obj, (-4) & j6) >>> ((int) (((~j6) & 3) << 3))) & 255);
    }

    private static byte t(Object obj, long j6) {
        return (byte) ((w(obj, (-4) & j6) >>> ((int) ((j6 & 3) << 3))) & 255);
    }

    static double u(Object obj, long j6) {
        return f8417e.d(obj, j6);
    }

    static float v(Object obj, long j6) {
        return f8417e.e(obj, j6);
    }

    static int w(Object obj, long j6) {
        return f8417e.f(obj, j6);
    }

    static long x(Object obj, long j6) {
        return f8417e.g(obj, j6);
    }

    private static e y() {
        Unsafe unsafe = f8413a;
        if (unsafe == null) {
            return null;
        }
        if (!AbstractC0589d.c()) {
            return new d(unsafe);
        }
        if (f8415c) {
            return new c(unsafe);
        }
        if (f8416d) {
            return new b(unsafe);
        }
        return null;
    }

    static Object z(Object obj, long j6) {
        return f8417e.h(obj, j6);
    }
}
