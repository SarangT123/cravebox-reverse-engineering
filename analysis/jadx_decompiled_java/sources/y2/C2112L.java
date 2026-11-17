package y2;

import c2.AbstractC0733p;
import com.google.android.gms.tasks.DuplicateTaskCompletionException;
import com.google.android.gms.tasks.RuntimeExecutionException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: y2.L, reason: case insensitive filesystem */
/* loaded from: classes.dex */
final class C2112L extends AbstractC2124j {

    /* renamed from: a, reason: collision with root package name */
    private final Object f18120a = new Object();

    /* renamed from: b, reason: collision with root package name */
    private final C2108H f18121b = new C2108H();

    /* renamed from: c, reason: collision with root package name */
    private boolean f18122c;

    /* renamed from: d, reason: collision with root package name */
    private volatile boolean f18123d;

    /* renamed from: e, reason: collision with root package name */
    private Object f18124e;

    /* renamed from: f, reason: collision with root package name */
    private Exception f18125f;

    C2112L() {
    }

    private final void v() {
        AbstractC0733p.p(this.f18122c, "Task is not yet complete");
    }

    private final void w() {
        if (this.f18122c) {
            throw DuplicateTaskCompletionException.a(this);
        }
    }

    private final void x() {
        if (this.f18123d) {
            throw new CancellationException("Task is already canceled.");
        }
    }

    private final void y() {
        synchronized (this.f18120a) {
            try {
                if (this.f18122c) {
                    this.f18121b.b(this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // y2.AbstractC2124j
    public final AbstractC2124j a(Executor executor, InterfaceC2118d interfaceC2118d) {
        this.f18121b.a(new x(executor, interfaceC2118d));
        y();
        return this;
    }

    @Override // y2.AbstractC2124j
    public final AbstractC2124j b(Executor executor, InterfaceC2119e interfaceC2119e) {
        this.f18121b.a(new z(executor, interfaceC2119e));
        y();
        return this;
    }

    @Override // y2.AbstractC2124j
    public final AbstractC2124j c(InterfaceC2119e interfaceC2119e) {
        this.f18121b.a(new z(AbstractC2126l.f18131a, interfaceC2119e));
        y();
        return this;
    }

    @Override // y2.AbstractC2124j
    public final AbstractC2124j d(Executor executor, InterfaceC2120f interfaceC2120f) {
        this.f18121b.a(new C2102B(executor, interfaceC2120f));
        y();
        return this;
    }

    @Override // y2.AbstractC2124j
    public final AbstractC2124j e(InterfaceC2120f interfaceC2120f) {
        d(AbstractC2126l.f18131a, interfaceC2120f);
        return this;
    }

    @Override // y2.AbstractC2124j
    public final AbstractC2124j f(Executor executor, InterfaceC2121g interfaceC2121g) {
        this.f18121b.a(new C2104D(executor, interfaceC2121g));
        y();
        return this;
    }

    @Override // y2.AbstractC2124j
    public final AbstractC2124j g(Executor executor, InterfaceC2117c interfaceC2117c) {
        C2112L c2112l = new C2112L();
        this.f18121b.a(new t(executor, interfaceC2117c, c2112l));
        y();
        return c2112l;
    }

    @Override // y2.AbstractC2124j
    public final AbstractC2124j h(Executor executor, InterfaceC2117c interfaceC2117c) {
        C2112L c2112l = new C2112L();
        this.f18121b.a(new v(executor, interfaceC2117c, c2112l));
        y();
        return c2112l;
    }

    @Override // y2.AbstractC2124j
    public final Exception i() {
        Exception exc;
        synchronized (this.f18120a) {
            exc = this.f18125f;
        }
        return exc;
    }

    @Override // y2.AbstractC2124j
    public final Object j() {
        Object obj;
        synchronized (this.f18120a) {
            try {
                v();
                x();
                Exception exc = this.f18125f;
                if (exc != null) {
                    throw new RuntimeExecutionException(exc);
                }
                obj = this.f18124e;
            } catch (Throwable th) {
                throw th;
            }
        }
        return obj;
    }

    @Override // y2.AbstractC2124j
    public final Object k(Class cls) {
        Object obj;
        synchronized (this.f18120a) {
            try {
                v();
                x();
                if (cls.isInstance(this.f18125f)) {
                    throw ((Throwable) cls.cast(this.f18125f));
                }
                Exception exc = this.f18125f;
                if (exc != null) {
                    throw new RuntimeExecutionException(exc);
                }
                obj = this.f18124e;
            } catch (Throwable th) {
                throw th;
            }
        }
        return obj;
    }

    @Override // y2.AbstractC2124j
    public final boolean l() {
        return this.f18123d;
    }

    @Override // y2.AbstractC2124j
    public final boolean m() {
        boolean z6;
        synchronized (this.f18120a) {
            z6 = this.f18122c;
        }
        return z6;
    }

    @Override // y2.AbstractC2124j
    public final boolean n() {
        boolean z6;
        synchronized (this.f18120a) {
            try {
                z6 = false;
                if (this.f18122c && !this.f18123d && this.f18125f == null) {
                    z6 = true;
                }
            } finally {
            }
        }
        return z6;
    }

    @Override // y2.AbstractC2124j
    public final AbstractC2124j o(Executor executor, InterfaceC2123i interfaceC2123i) {
        C2112L c2112l = new C2112L();
        this.f18121b.a(new C2106F(executor, interfaceC2123i, c2112l));
        y();
        return c2112l;
    }

    @Override // y2.AbstractC2124j
    public final AbstractC2124j p(InterfaceC2123i interfaceC2123i) {
        Executor executor = AbstractC2126l.f18131a;
        C2112L c2112l = new C2112L();
        this.f18121b.a(new C2106F(executor, interfaceC2123i, c2112l));
        y();
        return c2112l;
    }

    public final void q(Object obj) {
        synchronized (this.f18120a) {
            w();
            this.f18122c = true;
            this.f18124e = obj;
        }
        this.f18121b.b(this);
    }

    public final boolean r(Object obj) {
        synchronized (this.f18120a) {
            try {
                if (this.f18122c) {
                    return false;
                }
                this.f18122c = true;
                this.f18124e = obj;
                this.f18121b.b(this);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void s(Exception exc) {
        AbstractC0733p.m(exc, "Exception must not be null");
        synchronized (this.f18120a) {
            w();
            this.f18122c = true;
            this.f18125f = exc;
        }
        this.f18121b.b(this);
    }

    public final boolean t(Exception exc) {
        AbstractC0733p.m(exc, "Exception must not be null");
        synchronized (this.f18120a) {
            try {
                if (this.f18122c) {
                    return false;
                }
                this.f18122c = true;
                this.f18125f = exc;
                this.f18121b.b(this);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean u() {
        synchronized (this.f18120a) {
            try {
                if (this.f18122c) {
                    return false;
                }
                this.f18122c = true;
                this.f18123d = true;
                this.f18121b.b(this);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
