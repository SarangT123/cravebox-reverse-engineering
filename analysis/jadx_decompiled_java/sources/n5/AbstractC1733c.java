package n5;

import kotlin.jvm.internal.m;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: n5.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1733c {
    /* JADX INFO: Access modifiers changed from: private */
    public static final long d(long j6, int i6) {
        return C1731a.n((j6 << 1) + i6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long e(long j6) {
        return C1731a.n((j6 << 1) + 1);
    }

    private static final long f(long j6) {
        return C1731a.n(j6 << 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long g(long j6) {
        return j6 * 1000000;
    }

    public static final long h(int i6, EnumC1734d unit) {
        m.f(unit, "unit");
        return unit.compareTo(EnumC1734d.f16719q) <= 0 ? f(AbstractC1735e.b(i6, unit, EnumC1734d.f16716n)) : i(i6, unit);
    }

    public static final long i(long j6, EnumC1734d unit) {
        m.f(unit, "unit");
        EnumC1734d enumC1734d = EnumC1734d.f16716n;
        long jB = AbstractC1735e.b(4611686018426999999L, enumC1734d, unit);
        return ((-jB) > j6 || j6 > jB) ? e(j5.d.i(AbstractC1735e.a(j6, unit, EnumC1734d.f16718p), -4611686018427387903L, 4611686018427387903L)) : f(AbstractC1735e.b(j6, unit, enumC1734d));
    }
}
