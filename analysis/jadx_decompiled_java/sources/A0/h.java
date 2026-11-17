package A0;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import o0.C1738b;
import q0.AbstractC1823i;
import q0.AbstractC1825k;
import q0.InterfaceC1828n;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class h implements InterfaceC1828n {

    /* renamed from: a, reason: collision with root package name */
    private final List f41a;

    /* renamed from: b, reason: collision with root package name */
    private final boolean f42b;

    private h(List list, boolean z6) {
        AbstractC1825k.c(!list.isEmpty(), "List of suppliers is empty!");
        this.f41a = list;
        this.f42b = z6;
    }

    public static h c(List list, boolean z6) {
        return new h(list, z6);
    }

    @Override // q0.InterfaceC1828n
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public c get() {
        return new a();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof h) {
            return AbstractC1823i.a(this.f41a, ((h) obj).f41a);
        }
        return false;
    }

    public int hashCode() {
        return this.f41a.hashCode();
    }

    public String toString() {
        return AbstractC1823i.b(this).b("list", this.f41a).toString();
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private class a extends A0.a {

        /* renamed from: h, reason: collision with root package name */
        private ArrayList f43h;

        /* renamed from: i, reason: collision with root package name */
        private int f44i;

        /* renamed from: j, reason: collision with root package name */
        private int f45j;

        /* renamed from: k, reason: collision with root package name */
        private AtomicInteger f46k;

        /* renamed from: l, reason: collision with root package name */
        private Throwable f47l;

        /* renamed from: m, reason: collision with root package name */
        private Map f48m;

        public a() {
            if (h.this.f42b) {
                return;
            }
            z();
        }

        private synchronized c A(int i6) {
            c cVar;
            ArrayList arrayList = this.f43h;
            cVar = null;
            if (arrayList != null && i6 < arrayList.size()) {
                cVar = (c) this.f43h.set(i6, null);
            }
            return cVar;
        }

        private synchronized c B(int i6) {
            ArrayList arrayList;
            arrayList = this.f43h;
            return (arrayList == null || i6 >= arrayList.size()) ? null : (c) this.f43h.get(i6);
        }

        private synchronized c C() {
            return B(this.f44i);
        }

        private void D() {
            Throwable th;
            if (this.f46k.incrementAndGet() != this.f45j || (th = this.f47l) == null) {
                return;
            }
            p(th, this.f48m);
        }

        private void E(int i6, c cVar, boolean z6) {
            synchronized (this) {
                try {
                    int i7 = this.f44i;
                    if (cVar == B(i6) && i6 != this.f44i) {
                        if (C() == null || (z6 && i6 < this.f44i)) {
                            this.f44i = i6;
                        } else {
                            i6 = i7;
                        }
                        while (i7 > i6) {
                            y(A(i7));
                            i7--;
                        }
                    }
                } finally {
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void F(int i6, c cVar) {
            y(H(i6, cVar));
            if (i6 == 0) {
                this.f47l = cVar.c();
                this.f48m = cVar.getExtras();
            }
            D();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void G(int i6, c cVar) {
            E(i6, cVar, cVar.b());
            if (cVar == C()) {
                t(null, i6 == 0 && cVar.b(), cVar.getExtras());
            }
            D();
        }

        private synchronized c H(int i6, c cVar) {
            if (cVar == C()) {
                return null;
            }
            if (cVar != B(i6)) {
                return cVar;
            }
            return A(i6);
        }

        private void y(c cVar) {
            if (cVar != null) {
                cVar.close();
            }
        }

        private void z() {
            if (this.f46k != null) {
                return;
            }
            synchronized (this) {
                try {
                    if (this.f46k == null) {
                        this.f46k = new AtomicInteger(0);
                        int size = h.this.f41a.size();
                        this.f45j = size;
                        this.f44i = size;
                        this.f43h = new ArrayList(size);
                        for (int i6 = 0; i6 < size; i6++) {
                            c cVar = (c) ((InterfaceC1828n) h.this.f41a.get(i6)).get();
                            this.f43h.add(cVar);
                            cVar.f(new C0003a(i6), C1738b.f());
                            if (!cVar.a()) {
                            }
                        }
                    }
                } finally {
                }
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:13:0x001d  */
        @Override // A0.a, A0.c
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public synchronized boolean a() {
            /*
                r1 = this;
                monitor-enter(r1)
                A0.h r0 = A0.h.this     // Catch: java.lang.Throwable -> Ld
                boolean r0 = A0.h.a(r0)     // Catch: java.lang.Throwable -> Ld
                if (r0 == 0) goto Lf
                r1.z()     // Catch: java.lang.Throwable -> Ld
                goto Lf
            Ld:
                r0 = move-exception
                goto L20
            Lf:
                A0.c r0 = r1.C()     // Catch: java.lang.Throwable -> Ld
                if (r0 == 0) goto L1d
                boolean r0 = r0.a()     // Catch: java.lang.Throwable -> Ld
                if (r0 == 0) goto L1d
                r0 = 1
                goto L1e
            L1d:
                r0 = 0
            L1e:
                monitor-exit(r1)
                return r0
            L20:
                monitor-exit(r1)     // Catch: java.lang.Throwable -> Ld
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: A0.h.a.a():boolean");
        }

        @Override // A0.a, A0.c
        public boolean close() {
            if (h.this.f42b) {
                z();
            }
            synchronized (this) {
                try {
                    if (!super.close()) {
                        return false;
                    }
                    ArrayList arrayList = this.f43h;
                    this.f43h = null;
                    if (arrayList == null) {
                        return true;
                    }
                    for (int i6 = 0; i6 < arrayList.size(); i6++) {
                        y((c) arrayList.get(i6));
                    }
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // A0.a, A0.c
        public synchronized Object getResult() {
            c cVarC;
            try {
                if (h.this.f42b) {
                    z();
                }
                cVarC = C();
            } catch (Throwable th) {
                throw th;
            }
            return cVarC != null ? cVarC.getResult() : null;
        }

        /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
        /* renamed from: A0.h$a$a, reason: collision with other inner class name */
        private class C0003a implements e {

            /* renamed from: a, reason: collision with root package name */
            private int f50a;

            public C0003a(int i6) {
                this.f50a = i6;
            }

            @Override // A0.e
            public void onFailure(c cVar) {
                a.this.F(this.f50a, cVar);
            }

            @Override // A0.e
            public void onNewResult(c cVar) {
                if (cVar.a()) {
                    a.this.G(this.f50a, cVar);
                } else if (cVar.b()) {
                    a.this.F(this.f50a, cVar);
                }
            }

            @Override // A0.e
            public void onProgressUpdate(c cVar) {
                if (this.f50a == 0) {
                    a.this.r(cVar.d());
                }
            }

            @Override // A0.e
            public void onCancellation(c cVar) {
            }
        }
    }
}
