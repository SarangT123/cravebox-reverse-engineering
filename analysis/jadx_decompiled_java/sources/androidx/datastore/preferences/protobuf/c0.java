package androidx.datastore.preferences.protobuf;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
abstract class c0 {

    /* renamed from: a, reason: collision with root package name */
    private static volatile int f8393a = 100;

    c0() {
    }

    private final void l(Object obj, V v6, int i6) {
        while (v6.z() != Integer.MAX_VALUE && m(obj, v6, i6)) {
        }
    }

    abstract void a(Object obj, int i6, int i7);

    abstract void b(Object obj, int i6, long j6);

    abstract void c(Object obj, int i6, Object obj2);

    abstract void d(Object obj, int i6, AbstractC0591f abstractC0591f);

    abstract void e(Object obj, int i6, long j6);

    abstract Object f(Object obj);

    abstract Object g(Object obj);

    abstract int h(Object obj);

    abstract int i(Object obj);

    abstract void j(Object obj);

    abstract Object k(Object obj, Object obj2);

    final boolean m(Object obj, V v6, int i6) throws InvalidProtocolBufferException {
        int iT = v6.t();
        int iA = h0.a(iT);
        int iB = h0.b(iT);
        if (iB == 0) {
            e(obj, iA, v6.L());
            return true;
        }
        if (iB == 1) {
            b(obj, iA, v6.c());
            return true;
        }
        if (iB == 2) {
            d(obj, iA, v6.C());
            return true;
        }
        if (iB != 3) {
            if (iB == 4) {
                return false;
            }
            if (iB != 5) {
                throw InvalidProtocolBufferException.e();
            }
            a(obj, iA, v6.g());
            return true;
        }
        Object objN = n();
        int iC = h0.c(iA, 4);
        int i7 = i6 + 1;
        if (i7 >= f8393a) {
            throw InvalidProtocolBufferException.i();
        }
        l(objN, v6, i7);
        if (iC != v6.t()) {
            throw InvalidProtocolBufferException.b();
        }
        c(obj, iA, r(objN));
        return true;
    }

    abstract Object n();

    abstract void o(Object obj, Object obj2);

    abstract void p(Object obj, Object obj2);

    abstract boolean q(V v6);

    abstract Object r(Object obj);

    abstract void s(Object obj, i0 i0Var);

    abstract void t(Object obj, i0 i0Var);
}
