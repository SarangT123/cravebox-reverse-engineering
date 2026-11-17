package androidx.datastore.preferences.protobuf;

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class L implements W {

    /* renamed from: a, reason: collision with root package name */
    private final H f8347a;

    /* renamed from: b, reason: collision with root package name */
    private final c0 f8348b;

    /* renamed from: c, reason: collision with root package name */
    private final boolean f8349c;

    /* renamed from: d, reason: collision with root package name */
    private final AbstractC0598m f8350d;

    private L(c0 c0Var, AbstractC0598m abstractC0598m, H h6) {
        this.f8348b = c0Var;
        this.f8349c = abstractC0598m.e(h6);
        this.f8350d = abstractC0598m;
        this.f8347a = h6;
    }

    private int j(c0 c0Var, Object obj) {
        return c0Var.i(c0Var.g(obj));
    }

    private void k(c0 c0Var, AbstractC0598m abstractC0598m, Object obj, V v6, C0597l c0597l) throws Throwable {
        c0 c0Var2;
        Object objF = c0Var.f(obj);
        C0601p c0601pD = abstractC0598m.d(obj);
        while (v6.z() != Integer.MAX_VALUE) {
            try {
                c0Var2 = c0Var;
                AbstractC0598m abstractC0598m2 = abstractC0598m;
                V v7 = v6;
                C0597l c0597l2 = c0597l;
                try {
                    if (!m(v7, c0597l2, abstractC0598m2, c0601pD, c0Var2, objF)) {
                        c0Var2.o(obj, objF);
                        return;
                    }
                    v6 = v7;
                    c0597l = c0597l2;
                    abstractC0598m = abstractC0598m2;
                    c0Var = c0Var2;
                } catch (Throwable th) {
                    th = th;
                    Throwable th2 = th;
                    c0Var2.o(obj, objF);
                    throw th2;
                }
            } catch (Throwable th3) {
                th = th3;
                c0Var2 = c0Var;
            }
        }
        c0Var.o(obj, objF);
    }

    static L l(c0 c0Var, AbstractC0598m abstractC0598m, H h6) {
        return new L(c0Var, abstractC0598m, h6);
    }

    private boolean m(V v6, C0597l c0597l, AbstractC0598m abstractC0598m, C0601p c0601p, c0 c0Var, Object obj) throws InvalidProtocolBufferException {
        int iT = v6.t();
        int iK = 0;
        if (iT != h0.f8466a) {
            if (h0.b(iT) != 2) {
                return v6.G();
            }
            Object objB = abstractC0598m.b(c0597l, this.f8347a, h0.a(iT));
            if (objB == null) {
                return c0Var.m(obj, v6, 0);
            }
            abstractC0598m.h(v6, objB, c0597l, c0601p);
            return true;
        }
        Object objB2 = null;
        AbstractC0591f abstractC0591fC = null;
        while (v6.z() != Integer.MAX_VALUE) {
            int iT2 = v6.t();
            if (iT2 == h0.f8468c) {
                iK = v6.k();
                objB2 = abstractC0598m.b(c0597l, this.f8347a, iK);
            } else if (iT2 == h0.f8469d) {
                if (objB2 != null) {
                    abstractC0598m.h(v6, objB2, c0597l, c0601p);
                } else {
                    abstractC0591fC = v6.C();
                }
            } else if (!v6.G()) {
                break;
            }
        }
        if (v6.t() != h0.f8467b) {
            throw InvalidProtocolBufferException.b();
        }
        if (abstractC0591fC != null) {
            if (objB2 != null) {
                abstractC0598m.i(abstractC0591fC, objB2, c0597l, c0601p);
            } else {
                c0Var.d(obj, iK, abstractC0591fC);
            }
        }
        return true;
    }

    private void n(c0 c0Var, Object obj, i0 i0Var) {
        c0Var.s(c0Var.g(obj), i0Var);
    }

    @Override // androidx.datastore.preferences.protobuf.W
    public void a(Object obj, Object obj2) {
        Y.F(this.f8348b, obj, obj2);
        if (this.f8349c) {
            Y.D(this.f8350d, obj, obj2);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.W
    public void b(Object obj, V v6, C0597l c0597l) throws Throwable {
        k(this.f8348b, this.f8350d, obj, v6, c0597l);
    }

    @Override // androidx.datastore.preferences.protobuf.W
    public void c(Object obj) {
        this.f8348b.j(obj);
        this.f8350d.f(obj);
    }

    @Override // androidx.datastore.preferences.protobuf.W
    public final boolean d(Object obj) {
        return this.f8350d.c(obj).k();
    }

    @Override // androidx.datastore.preferences.protobuf.W
    public void e(Object obj, i0 i0Var) {
        Iterator itN = this.f8350d.c(obj).n();
        if (itN.hasNext()) {
            androidx.appcompat.app.y.a(((Map.Entry) itN.next()).getKey());
            throw null;
        }
        n(this.f8348b, obj, i0Var);
    }

    @Override // androidx.datastore.preferences.protobuf.W
    public boolean f(Object obj, Object obj2) {
        if (!this.f8348b.g(obj).equals(this.f8348b.g(obj2))) {
            return false;
        }
        if (this.f8349c) {
            return this.f8350d.c(obj).equals(this.f8350d.c(obj2));
        }
        return true;
    }

    @Override // androidx.datastore.preferences.protobuf.W
    public int g(Object obj) {
        int iJ = j(this.f8348b, obj);
        return this.f8349c ? iJ + this.f8350d.c(obj).f() : iJ;
    }

    @Override // androidx.datastore.preferences.protobuf.W
    public Object h() {
        H h6 = this.f8347a;
        return h6 instanceof AbstractC0603s ? ((AbstractC0603s) h6).I() : h6.d().D();
    }

    @Override // androidx.datastore.preferences.protobuf.W
    public int i(Object obj) {
        int iHashCode = this.f8348b.g(obj).hashCode();
        return this.f8349c ? (iHashCode * 53) + this.f8350d.c(obj).hashCode() : iHashCode;
    }
}
