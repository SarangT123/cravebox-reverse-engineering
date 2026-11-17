package X0;

import e1.C1435j;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import q0.AbstractC1825k;
import r0.AbstractC1855a;
import u0.AbstractC1951a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class C {

    /* renamed from: b, reason: collision with root package name */
    private static final Class f5348b = C.class;

    /* renamed from: a, reason: collision with root package name */
    private Map f5349a = new HashMap();

    private C() {
    }

    public static C d() {
        return new C();
    }

    private synchronized void e() {
        AbstractC1855a.y(f5348b, "Count = %d", Integer.valueOf(this.f5349a.size()));
    }

    public void a() {
        ArrayList arrayList;
        synchronized (this) {
            arrayList = new ArrayList(this.f5349a.values());
            this.f5349a.clear();
        }
        for (int i6 = 0; i6 < arrayList.size(); i6++) {
            C1435j c1435j = (C1435j) arrayList.get(i6);
            if (c1435j != null) {
                c1435j.close();
            }
        }
    }

    public synchronized boolean b(k0.d dVar) {
        AbstractC1825k.g(dVar);
        if (!this.f5349a.containsKey(dVar)) {
            return false;
        }
        C1435j c1435j = (C1435j) this.f5349a.get(dVar);
        synchronized (c1435j) {
            if (C1435j.i0(c1435j)) {
                return true;
            }
            this.f5349a.remove(dVar);
            AbstractC1855a.G(f5348b, "Found closed reference %d for key %s (%d)", Integer.valueOf(System.identityHashCode(c1435j)), dVar.c(), Integer.valueOf(System.identityHashCode(dVar)));
            return false;
        }
    }

    public synchronized C1435j c(k0.d dVar) {
        AbstractC1825k.g(dVar);
        C1435j c1435jH = (C1435j) this.f5349a.get(dVar);
        if (c1435jH != null) {
            synchronized (c1435jH) {
                if (!C1435j.i0(c1435jH)) {
                    this.f5349a.remove(dVar);
                    AbstractC1855a.G(f5348b, "Found closed reference %d for key %s (%d)", Integer.valueOf(System.identityHashCode(c1435jH)), dVar.c(), Integer.valueOf(System.identityHashCode(dVar)));
                    return null;
                }
                c1435jH = C1435j.h(c1435jH);
            }
        }
        return c1435jH;
    }

    public synchronized void f(k0.d dVar, C1435j c1435j) {
        AbstractC1825k.g(dVar);
        AbstractC1825k.b(Boolean.valueOf(C1435j.i0(c1435j)));
        C1435j.i((C1435j) this.f5349a.put(dVar, C1435j.h(c1435j)));
        e();
    }

    public boolean g(k0.d dVar) {
        C1435j c1435j;
        AbstractC1825k.g(dVar);
        synchronized (this) {
            c1435j = (C1435j) this.f5349a.remove(dVar);
        }
        if (c1435j == null) {
            return false;
        }
        try {
            return c1435j.h0();
        } finally {
            c1435j.close();
        }
    }

    public synchronized boolean h(k0.d dVar, C1435j c1435j) {
        AbstractC1825k.g(dVar);
        AbstractC1825k.g(c1435j);
        AbstractC1825k.b(Boolean.valueOf(C1435j.i0(c1435j)));
        C1435j c1435j2 = (C1435j) this.f5349a.get(dVar);
        if (c1435j2 == null) {
            return false;
        }
        AbstractC1951a abstractC1951aT = c1435j2.t();
        AbstractC1951a abstractC1951aT2 = c1435j.t();
        if (abstractC1951aT != null && abstractC1951aT2 != null) {
            try {
                if (abstractC1951aT.V() == abstractC1951aT2.V()) {
                    this.f5349a.remove(dVar);
                    AbstractC1951a.T(abstractC1951aT2);
                    AbstractC1951a.T(abstractC1951aT);
                    C1435j.i(c1435j2);
                    e();
                    return true;
                }
            } finally {
                AbstractC1951a.T(abstractC1951aT2);
                AbstractC1951a.T(abstractC1951aT);
                C1435j.i(c1435j2);
            }
        }
        return false;
    }
}
