package j5;

import j5.C1615a;
import kotlin.jvm.internal.m;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class f extends e {
    public static float b(float f6, float f7) {
        return f6 < f7 ? f7 : f6;
    }

    public static int c(int i6, int i7) {
        return i6 < i7 ? i7 : i6;
    }

    public static long d(long j6, long j7) {
        return j6 < j7 ? j7 : j6;
    }

    public static float e(float f6, float f7) {
        return f6 > f7 ? f7 : f6;
    }

    public static int f(int i6, int i7) {
        return i6 > i7 ? i7 : i6;
    }

    public static long g(long j6, long j7) {
        return j6 > j7 ? j7 : j6;
    }

    public static int h(int i6, int i7, int i8) {
        if (i7 <= i8) {
            return i6 < i7 ? i7 : i6 > i8 ? i8 : i6;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + i8 + " is less than minimum " + i7 + '.');
    }

    public static long i(long j6, long j7, long j8) {
        if (j7 <= j8) {
            return j6 < j7 ? j7 : j6 > j8 ? j8 : j6;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + j8 + " is less than minimum " + j7 + '.');
    }

    public static C1615a j(int i6, int i7) {
        return C1615a.f15979p.a(i6, i7, -1);
    }

    public static C1615a k(C1615a c1615a, int i6) {
        m.f(c1615a, "<this>");
        e.a(i6 > 0, Integer.valueOf(i6));
        C1615a.C0237a c0237a = C1615a.f15979p;
        int iC = c1615a.c();
        int iD = c1615a.d();
        if (c1615a.e() <= 0) {
            i6 = -i6;
        }
        return c0237a.a(iC, iD, i6);
    }

    public static c l(int i6, int i7) {
        return i7 <= Integer.MIN_VALUE ? c.f15987q.a() : new c(i6, i7 - 1);
    }
}
