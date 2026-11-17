package com.google.android.gms.internal.measurement;

import java.lang.reflect.Field;
import java.nio.Buffer;
import java.security.AccessController;
import java.util.logging.Level;
import java.util.logging.Logger;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
abstract class V5 {

    /* renamed from: a, reason: collision with root package name */
    private static final Unsafe f11764a;

    /* renamed from: b, reason: collision with root package name */
    private static final Class f11765b;

    /* renamed from: c, reason: collision with root package name */
    private static final boolean f11766c;

    /* renamed from: d, reason: collision with root package name */
    private static final U5 f11767d;

    /* renamed from: e, reason: collision with root package name */
    private static final boolean f11768e;

    /* renamed from: f, reason: collision with root package name */
    private static final boolean f11769f;

    /* renamed from: g, reason: collision with root package name */
    static final long f11770g;

    /* renamed from: h, reason: collision with root package name */
    static final boolean f11771h;

    /* JADX WARN: Removed duplicated region for block: B:11:0x003d  */
    static {
        /*
            Method dump skipped, instructions count: 282
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.V5.<clinit>():void");
    }

    static /* synthetic */ boolean A(Object obj, long j6) {
        return ((byte) ((f11767d.f11756a.getInt(obj, (-4) & j6) >>> ((int) ((j6 & 3) << 3))) & 255)) != 0;
    }

    static /* synthetic */ void D(Throwable th) {
        Logger.getLogger(V5.class.getName()).logp(Level.WARNING, "com.google.protobuf.UnsafeUtil", "logMissingMethod", "platform method missing - proto runtime falling back to safer methods: ".concat(th.toString()));
    }

    private static int E(Class cls) {
        if (f11769f) {
            return f11767d.f11756a.arrayBaseOffset(cls);
        }
        return -1;
    }

    private static int a(Class cls) {
        if (f11769f) {
            return f11767d.f11756a.arrayIndexScale(cls);
        }
        return -1;
    }

    private static Field b() {
        int i6 = AbstractC1045p4.f12126a;
        Field fieldC = c(Buffer.class, "effectiveDirectAddress");
        if (fieldC != null) {
            return fieldC;
        }
        Field fieldC2 = c(Buffer.class, "address");
        if (fieldC2 == null || fieldC2.getType() != Long.TYPE) {
            return null;
        }
        return fieldC2;
    }

    private static Field c(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void d(Object obj, long j6, byte b6) {
        Unsafe unsafe = f11767d.f11756a;
        long j7 = (-4) & j6;
        int i6 = unsafe.getInt(obj, j7);
        int i7 = ((~((int) j6)) & 3) << 3;
        unsafe.putInt(obj, j7, ((255 & b6) << i7) | (i6 & (~(255 << i7))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void e(Object obj, long j6, byte b6) {
        Unsafe unsafe = f11767d.f11756a;
        long j7 = (-4) & j6;
        int i6 = (((int) j6) & 3) << 3;
        unsafe.putInt(obj, j7, ((255 & b6) << i6) | (unsafe.getInt(obj, j7) & (~(255 << i6))));
    }

    static boolean f() {
        return f11769f;
    }

    static boolean g() {
        return f11768e;
    }

    static Object h(Class cls) {
        try {
            return f11764a.allocateInstance(cls);
        } catch (InstantiationException e6) {
            throw new IllegalStateException(e6);
        }
    }

    static int i(Object obj, long j6) {
        return f11767d.f11756a.getInt(obj, j6);
    }

    static void j(Object obj, long j6, int i6) {
        f11767d.f11756a.putInt(obj, j6, i6);
    }

    static long k(Object obj, long j6) {
        return f11767d.f11756a.getLong(obj, j6);
    }

    static void l(Object obj, long j6, long j7) {
        f11767d.f11756a.putLong(obj, j6, j7);
    }

    static boolean m(Object obj, long j6) {
        return f11767d.b(obj, j6);
    }

    static void n(Object obj, long j6, boolean z6) {
        f11767d.c(obj, j6, z6);
    }

    static float o(Object obj, long j6) {
        return f11767d.d(obj, j6);
    }

    static void p(Object obj, long j6, float f6) {
        f11767d.e(obj, j6, f6);
    }

    static double q(Object obj, long j6) {
        return f11767d.f(obj, j6);
    }

    static void r(Object obj, long j6, double d6) {
        f11767d.g(obj, j6, d6);
    }

    static Object s(Object obj, long j6) {
        return f11767d.f11756a.getObject(obj, j6);
    }

    static void t(Object obj, long j6, Object obj2) {
        f11767d.f11756a.putObject(obj, j6, obj2);
    }

    static void u(byte[] bArr, long j6, byte b6) {
        f11767d.a(bArr, f11770g + j6, b6);
    }

    static Unsafe v() {
        try {
            return (Unsafe) AccessController.doPrivileged(new R5());
        } catch (Throwable unused) {
            return null;
        }
    }

    static boolean w(Class cls) {
        int i6 = AbstractC1045p4.f12126a;
        try {
            Class cls2 = f11765b;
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

    static /* synthetic */ boolean z(Object obj, long j6) {
        return ((byte) ((f11767d.f11756a.getInt(obj, (-4) & j6) >>> ((int) (((~j6) & 3) << 3))) & 255)) != 0;
    }
}
