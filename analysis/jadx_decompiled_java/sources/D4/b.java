package D4;

import io.reactivex.exceptions.CompositeException;
import u4.AbstractC1988g;
import w4.AbstractC2033a;
import x4.InterfaceC2049a;
import x4.InterfaceC2052d;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class b extends D4.a {

    /* renamed from: o, reason: collision with root package name */
    final InterfaceC2052d f390o;

    /* renamed from: p, reason: collision with root package name */
    final InterfaceC2052d f391p;

    /* renamed from: q, reason: collision with root package name */
    final InterfaceC2049a f392q;

    /* renamed from: r, reason: collision with root package name */
    final InterfaceC2049a f393r;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class a extends K4.a {

        /* renamed from: r, reason: collision with root package name */
        final InterfaceC2052d f394r;

        /* renamed from: s, reason: collision with root package name */
        final InterfaceC2052d f395s;

        /* renamed from: t, reason: collision with root package name */
        final InterfaceC2049a f396t;

        /* renamed from: u, reason: collision with root package name */
        final InterfaceC2049a f397u;

        a(A4.a aVar, InterfaceC2052d interfaceC2052d, InterfaceC2052d interfaceC2052d2, InterfaceC2049a interfaceC2049a, InterfaceC2049a interfaceC2049a2) {
            super(aVar);
            this.f394r = interfaceC2052d;
            this.f395s = interfaceC2052d2;
            this.f396t = interfaceC2049a;
            this.f397u = interfaceC2049a2;
        }

        @Override // Z5.b
        public void b() {
            if (this.f2820p) {
                return;
            }
            try {
                this.f396t.run();
                this.f2820p = true;
                this.f2817m.b();
                try {
                    this.f397u.run();
                } catch (Throwable th) {
                    AbstractC2033a.a(th);
                    P4.a.q(th);
                }
            } catch (Throwable th2) {
                e(th2);
            }
        }

        @Override // Z5.b
        public void d(Object obj) {
            if (this.f2820p) {
                return;
            }
            if (this.f2821q != 0) {
                this.f2817m.d(null);
                return;
            }
            try {
                this.f394r.accept(obj);
                this.f2817m.d(obj);
            } catch (Throwable th) {
                e(th);
            }
        }

        @Override // A4.a
        public boolean g(Object obj) {
            if (this.f2820p) {
                return false;
            }
            try {
                this.f394r.accept(obj);
                return this.f2817m.g(obj);
            } catch (Throwable th) {
                e(th);
                return false;
            }
        }

        @Override // A4.d
        public int j(int i6) {
            return h(i6);
        }

        @Override // K4.a, Z5.b
        public void onError(Throwable th) {
            if (this.f2820p) {
                P4.a.q(th);
                return;
            }
            this.f2820p = true;
            try {
                this.f395s.accept(th);
                this.f2817m.onError(th);
            } catch (Throwable th2) {
                AbstractC2033a.a(th2);
                this.f2817m.onError(new CompositeException(th, th2));
            }
            try {
                this.f397u.run();
            } catch (Throwable th3) {
                AbstractC2033a.a(th3);
                P4.a.q(th3);
            }
        }

        @Override // A4.h
        public Object poll() throws Exception {
            CompositeException compositeException;
            try {
                Object objPoll = this.f2819o.poll();
                if (objPoll == null) {
                    if (this.f2821q == 1) {
                        this.f396t.run();
                        this.f397u.run();
                    }
                    return objPoll;
                }
                try {
                    this.f394r.accept(objPoll);
                    this.f397u.run();
                    return objPoll;
                } catch (Throwable th) {
                    try {
                        AbstractC2033a.a(th);
                        try {
                            this.f395s.accept(th);
                            throw M4.f.c(th);
                        } finally {
                        }
                    } catch (Throwable th2) {
                        this.f397u.run();
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                AbstractC2033a.a(th3);
                try {
                    this.f395s.accept(th3);
                    throw M4.f.c(th3);
                } finally {
                }
            }
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: D4.b$b, reason: collision with other inner class name */
    static final class C0016b extends K4.b {

        /* renamed from: r, reason: collision with root package name */
        final InterfaceC2052d f398r;

        /* renamed from: s, reason: collision with root package name */
        final InterfaceC2052d f399s;

        /* renamed from: t, reason: collision with root package name */
        final InterfaceC2049a f400t;

        /* renamed from: u, reason: collision with root package name */
        final InterfaceC2049a f401u;

        C0016b(Z5.b bVar, InterfaceC2052d interfaceC2052d, InterfaceC2052d interfaceC2052d2, InterfaceC2049a interfaceC2049a, InterfaceC2049a interfaceC2049a2) {
            super(bVar);
            this.f398r = interfaceC2052d;
            this.f399s = interfaceC2052d2;
            this.f400t = interfaceC2049a;
            this.f401u = interfaceC2049a2;
        }

        @Override // Z5.b
        public void b() {
            if (this.f2825p) {
                return;
            }
            try {
                this.f400t.run();
                this.f2825p = true;
                this.f2822m.b();
                try {
                    this.f401u.run();
                } catch (Throwable th) {
                    AbstractC2033a.a(th);
                    P4.a.q(th);
                }
            } catch (Throwable th2) {
                e(th2);
            }
        }

        @Override // Z5.b
        public void d(Object obj) {
            if (this.f2825p) {
                return;
            }
            if (this.f2826q != 0) {
                this.f2822m.d(null);
                return;
            }
            try {
                this.f398r.accept(obj);
                this.f2822m.d(obj);
            } catch (Throwable th) {
                e(th);
            }
        }

        @Override // A4.d
        public int j(int i6) {
            return h(i6);
        }

        @Override // K4.b, Z5.b
        public void onError(Throwable th) {
            if (this.f2825p) {
                P4.a.q(th);
                return;
            }
            this.f2825p = true;
            try {
                this.f399s.accept(th);
                this.f2822m.onError(th);
            } catch (Throwable th2) {
                AbstractC2033a.a(th2);
                this.f2822m.onError(new CompositeException(th, th2));
            }
            try {
                this.f401u.run();
            } catch (Throwable th3) {
                AbstractC2033a.a(th3);
                P4.a.q(th3);
            }
        }

        @Override // A4.h
        public Object poll() throws Exception {
            CompositeException compositeException;
            try {
                Object objPoll = this.f2824o.poll();
                if (objPoll == null) {
                    if (this.f2826q == 1) {
                        this.f400t.run();
                        this.f401u.run();
                    }
                    return objPoll;
                }
                try {
                    this.f398r.accept(objPoll);
                    this.f401u.run();
                    return objPoll;
                } catch (Throwable th) {
                    try {
                        AbstractC2033a.a(th);
                        try {
                            this.f399s.accept(th);
                            throw M4.f.c(th);
                        } finally {
                        }
                    } catch (Throwable th2) {
                        this.f401u.run();
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                AbstractC2033a.a(th3);
                try {
                    this.f399s.accept(th3);
                    throw M4.f.c(th3);
                } finally {
                }
            }
        }
    }

    public b(AbstractC1988g abstractC1988g, InterfaceC2052d interfaceC2052d, InterfaceC2052d interfaceC2052d2, InterfaceC2049a interfaceC2049a, InterfaceC2049a interfaceC2049a2) {
        super(abstractC1988g);
        this.f390o = interfaceC2052d;
        this.f391p = interfaceC2052d2;
        this.f392q = interfaceC2049a;
        this.f393r = interfaceC2049a2;
    }

    @Override // u4.AbstractC1988g
    protected void u(Z5.b bVar) {
        if (bVar instanceof A4.a) {
            this.f389n.t(new a((A4.a) bVar, this.f390o, this.f391p, this.f392q, this.f393r));
        } else {
            this.f389n.t(new C0016b(bVar, this.f390o, this.f391p, this.f392q, this.f393r));
        }
    }
}
