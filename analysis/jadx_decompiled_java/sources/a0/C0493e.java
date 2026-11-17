package a0;

import bolts.ExecutorException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: a0.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0493e {

    /* renamed from: i, reason: collision with root package name */
    public static final ExecutorService f6527i = C0490b.a();

    /* renamed from: j, reason: collision with root package name */
    private static final Executor f6528j = C0490b.b();

    /* renamed from: k, reason: collision with root package name */
    public static final Executor f6529k = C0489a.c();

    /* renamed from: l, reason: collision with root package name */
    private static C0493e f6530l = new C0493e((Object) null);

    /* renamed from: m, reason: collision with root package name */
    private static C0493e f6531m = new C0493e(Boolean.TRUE);

    /* renamed from: n, reason: collision with root package name */
    private static C0493e f6532n = new C0493e(Boolean.FALSE);

    /* renamed from: o, reason: collision with root package name */
    private static C0493e f6533o = new C0493e(true);

    /* renamed from: b, reason: collision with root package name */
    private boolean f6535b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f6536c;

    /* renamed from: d, reason: collision with root package name */
    private Object f6537d;

    /* renamed from: e, reason: collision with root package name */
    private Exception f6538e;

    /* renamed from: f, reason: collision with root package name */
    private boolean f6539f;

    /* renamed from: g, reason: collision with root package name */
    private AbstractC0495g f6540g;

    /* renamed from: a, reason: collision with root package name */
    private final Object f6534a = new Object();

    /* renamed from: h, reason: collision with root package name */
    private List f6541h = new ArrayList();

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: a0.e$a */
    class a implements InterfaceC0492d {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ C0494f f6542a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ InterfaceC0492d f6543b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ Executor f6544c;

        a(C0494f c0494f, InterfaceC0492d interfaceC0492d, Executor executor, AbstractC0491c abstractC0491c) {
            this.f6542a = c0494f;
            this.f6543b = interfaceC0492d;
            this.f6544c = executor;
        }

        @Override // a0.InterfaceC0492d
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Void a(C0493e c0493e) {
            C0493e.d(this.f6542a, this.f6543b, c0493e, this.f6544c, null);
            return null;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: a0.e$b */
    static class b implements Runnable {

        /* renamed from: m, reason: collision with root package name */
        final /* synthetic */ C0494f f6546m;

        /* renamed from: n, reason: collision with root package name */
        final /* synthetic */ InterfaceC0492d f6547n;

        /* renamed from: o, reason: collision with root package name */
        final /* synthetic */ C0493e f6548o;

        b(AbstractC0491c abstractC0491c, C0494f c0494f, InterfaceC0492d interfaceC0492d, C0493e c0493e) {
            this.f6546m = c0494f;
            this.f6547n = interfaceC0492d;
            this.f6548o = c0493e;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f6546m.d(this.f6547n.a(this.f6548o));
            } catch (CancellationException unused) {
                this.f6546m.b();
            } catch (Exception e6) {
                this.f6546m.c(e6);
            }
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: a0.e$c */
    static class c implements Runnable {

        /* renamed from: m, reason: collision with root package name */
        final /* synthetic */ C0494f f6549m;

        /* renamed from: n, reason: collision with root package name */
        final /* synthetic */ Callable f6550n;

        c(AbstractC0491c abstractC0491c, C0494f c0494f, Callable callable) {
            this.f6549m = c0494f;
            this.f6550n = callable;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f6549m.d(this.f6550n.call());
            } catch (CancellationException unused) {
                this.f6549m.b();
            } catch (Exception e6) {
                this.f6549m.c(e6);
            }
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: a0.e$d */
    public interface d {
    }

    C0493e() {
    }

    public static C0493e b(Callable callable, Executor executor) {
        return c(callable, executor, null);
    }

    public static C0493e c(Callable callable, Executor executor, AbstractC0491c abstractC0491c) {
        C0494f c0494f = new C0494f();
        try {
            executor.execute(new c(abstractC0491c, c0494f, callable));
        } catch (Exception e6) {
            c0494f.c(new ExecutorException(e6));
        }
        return c0494f.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void d(C0494f c0494f, InterfaceC0492d interfaceC0492d, C0493e c0493e, Executor executor, AbstractC0491c abstractC0491c) {
        try {
            executor.execute(new b(abstractC0491c, c0494f, interfaceC0492d, c0493e));
        } catch (Exception e6) {
            c0494f.c(new ExecutorException(e6));
        }
    }

    public static C0493e g(Exception exc) {
        C0494f c0494f = new C0494f();
        c0494f.c(exc);
        return c0494f.a();
    }

    public static C0493e h(Object obj) {
        if (obj == null) {
            return f6530l;
        }
        if (obj instanceof Boolean) {
            return ((Boolean) obj).booleanValue() ? f6531m : f6532n;
        }
        C0494f c0494f = new C0494f();
        c0494f.d(obj);
        return c0494f.a();
    }

    public static d k() {
        return null;
    }

    private void o() {
        synchronized (this.f6534a) {
            Iterator it = this.f6541h.iterator();
            while (it.hasNext()) {
                try {
                    ((InterfaceC0492d) it.next()).a(this);
                } catch (RuntimeException e6) {
                    throw e6;
                } catch (Exception e7) {
                    throw new RuntimeException(e7);
                }
            }
            this.f6541h = null;
        }
    }

    public C0493e e(InterfaceC0492d interfaceC0492d) {
        return f(interfaceC0492d, f6528j, null);
    }

    public C0493e f(InterfaceC0492d interfaceC0492d, Executor executor, AbstractC0491c abstractC0491c) throws Throwable {
        InterfaceC0492d interfaceC0492d2;
        Executor executor2;
        AbstractC0491c abstractC0491c2;
        C0494f c0494f = new C0494f();
        synchronized (this.f6534a) {
            try {
                try {
                    boolean zM = m();
                    if (zM) {
                        interfaceC0492d2 = interfaceC0492d;
                        executor2 = executor;
                        abstractC0491c2 = abstractC0491c;
                    } else {
                        interfaceC0492d2 = interfaceC0492d;
                        executor2 = executor;
                        abstractC0491c2 = abstractC0491c;
                        this.f6541h.add(new a(c0494f, interfaceC0492d2, executor2, abstractC0491c2));
                    }
                    if (zM) {
                        d(c0494f, interfaceC0492d2, this, executor2, abstractC0491c2);
                    }
                    return c0494f.a();
                } catch (Throwable th) {
                    th = th;
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
    }

    public Exception i() {
        Exception exc;
        synchronized (this.f6534a) {
            try {
                if (this.f6538e != null) {
                    this.f6539f = true;
                }
                exc = this.f6538e;
            } catch (Throwable th) {
                throw th;
            }
        }
        return exc;
    }

    public Object j() {
        Object obj;
        synchronized (this.f6534a) {
            obj = this.f6537d;
        }
        return obj;
    }

    public boolean l() {
        boolean z6;
        synchronized (this.f6534a) {
            z6 = this.f6536c;
        }
        return z6;
    }

    public boolean m() {
        boolean z6;
        synchronized (this.f6534a) {
            z6 = this.f6535b;
        }
        return z6;
    }

    public boolean n() {
        boolean z6;
        synchronized (this.f6534a) {
            z6 = i() != null;
        }
        return z6;
    }

    boolean p() {
        synchronized (this.f6534a) {
            try {
                if (this.f6535b) {
                    return false;
                }
                this.f6535b = true;
                this.f6536c = true;
                this.f6534a.notifyAll();
                o();
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    boolean q(Exception exc) {
        synchronized (this.f6534a) {
            try {
                if (this.f6535b) {
                    return false;
                }
                this.f6535b = true;
                this.f6538e = exc;
                this.f6539f = false;
                this.f6534a.notifyAll();
                o();
                if (!this.f6539f) {
                    k();
                }
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    boolean r(Object obj) {
        synchronized (this.f6534a) {
            try {
                if (this.f6535b) {
                    return false;
                }
                this.f6535b = true;
                this.f6537d = obj;
                this.f6534a.notifyAll();
                o();
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private C0493e(Object obj) {
        r(obj);
    }

    private C0493e(boolean z6) {
        if (z6) {
            p();
        } else {
            r(null);
        }
    }
}
