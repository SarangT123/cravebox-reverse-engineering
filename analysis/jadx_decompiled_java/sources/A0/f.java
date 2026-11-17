package A0;

import java.util.List;
import o0.C1738b;
import q0.AbstractC1823i;
import q0.AbstractC1825k;
import q0.InterfaceC1828n;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class f implements InterfaceC1828n {

    /* renamed from: a, reason: collision with root package name */
    private final List f35a;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private class a extends A0.a {

        /* renamed from: h, reason: collision with root package name */
        private int f36h = 0;

        /* renamed from: i, reason: collision with root package name */
        private c f37i = null;

        /* renamed from: j, reason: collision with root package name */
        private c f38j = null;

        /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
        /* renamed from: A0.f$a$a, reason: collision with other inner class name */
        private class C0002a implements e {
            @Override // A0.e
            public void onFailure(c cVar) {
                a.this.D(cVar);
            }

            @Override // A0.e
            public void onNewResult(c cVar) {
                if (cVar.a()) {
                    a.this.E(cVar);
                } else if (cVar.b()) {
                    a.this.D(cVar);
                }
            }

            @Override // A0.e
            public void onProgressUpdate(c cVar) {
                a.this.r(Math.max(a.this.d(), cVar.d()));
            }

            private C0002a() {
            }

            @Override // A0.e
            public void onCancellation(c cVar) {
            }
        }

        public a() {
            if (G()) {
                return;
            }
            o(new RuntimeException("No data source supplier or supplier returned null."));
        }

        private synchronized c A() {
            return this.f38j;
        }

        private synchronized InterfaceC1828n B() {
            if (j() || this.f36h >= f.this.f35a.size()) {
                return null;
            }
            List list = f.this.f35a;
            int i6 = this.f36h;
            this.f36h = i6 + 1;
            return (InterfaceC1828n) list.get(i6);
        }

        private void C(c cVar, boolean z6) {
            c cVar2;
            synchronized (this) {
                if (cVar == this.f37i && cVar != (cVar2 = this.f38j)) {
                    if (cVar2 == null || z6) {
                        this.f38j = cVar;
                    } else {
                        cVar2 = null;
                    }
                    z(cVar2);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void D(c cVar) {
            if (y(cVar)) {
                if (cVar != A()) {
                    z(cVar);
                }
                if (G()) {
                    return;
                }
                p(cVar.c(), cVar.getExtras());
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void E(c cVar) {
            C(cVar, cVar.b());
            if (cVar == A()) {
                t(null, cVar.b(), cVar.getExtras());
            }
        }

        private synchronized boolean F(c cVar) {
            if (j()) {
                return false;
            }
            this.f37i = cVar;
            return true;
        }

        private boolean G() {
            InterfaceC1828n interfaceC1828nB = B();
            c cVar = interfaceC1828nB != null ? (c) interfaceC1828nB.get() : null;
            if (!F(cVar) || cVar == null) {
                z(cVar);
                return false;
            }
            cVar.f(new C0002a(), C1738b.f());
            return true;
        }

        private synchronized boolean y(c cVar) {
            if (!j() && cVar == this.f37i) {
                this.f37i = null;
                return true;
            }
            return false;
        }

        private void z(c cVar) {
            if (cVar != null) {
                cVar.close();
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:10:0x0011  */
        @Override // A0.a, A0.c
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public synchronized boolean a() {
            /*
                r1 = this;
                monitor-enter(r1)
                A0.c r0 = r1.A()     // Catch: java.lang.Throwable -> Lf
                if (r0 == 0) goto L11
                boolean r0 = r0.a()     // Catch: java.lang.Throwable -> Lf
                if (r0 == 0) goto L11
                r0 = 1
                goto L12
            Lf:
                r0 = move-exception
                goto L14
            L11:
                r0 = 0
            L12:
                monitor-exit(r1)
                return r0
            L14:
                monitor-exit(r1)     // Catch: java.lang.Throwable -> Lf
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: A0.f.a.a():boolean");
        }

        @Override // A0.a, A0.c
        public boolean close() {
            synchronized (this) {
                try {
                    if (!super.close()) {
                        return false;
                    }
                    c cVar = this.f37i;
                    this.f37i = null;
                    c cVar2 = this.f38j;
                    this.f38j = null;
                    z(cVar2);
                    z(cVar);
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // A0.a, A0.c
        public synchronized Object getResult() {
            c cVarA;
            cVarA = A();
            return cVarA != null ? cVarA.getResult() : null;
        }
    }

    private f(List list) {
        AbstractC1825k.c(!list.isEmpty(), "List of suppliers is empty!");
        this.f35a = list;
    }

    public static f b(List list) {
        return new f(list);
    }

    @Override // q0.InterfaceC1828n
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public c get() {
        return new a();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof f) {
            return AbstractC1823i.a(this.f35a, ((f) obj).f35a);
        }
        return false;
    }

    public int hashCode() {
        return this.f35a.hashCode();
    }

    public String toString() {
        return AbstractC1823i.b(this).b("list", this.f35a).toString();
    }
}
