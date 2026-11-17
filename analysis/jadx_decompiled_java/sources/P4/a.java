package P4;

import J4.n;
import M4.f;
import Z5.b;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.exceptions.OnErrorNotImplementedException;
import io.reactivex.exceptions.UndeliverableException;
import java.util.concurrent.Callable;
import java.util.concurrent.ThreadFactory;
import u4.AbstractC1983b;
import u4.AbstractC1988g;
import u4.InterfaceC1984c;
import u4.i;
import u4.j;
import u4.l;
import u4.q;
import u4.r;
import u4.s;
import u4.u;
import x4.InterfaceC2052d;
import x4.InterfaceC2053e;
import z4.AbstractC2161b;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    static volatile InterfaceC2052d f3626a;

    /* renamed from: b, reason: collision with root package name */
    static volatile InterfaceC2053e f3627b;

    /* renamed from: c, reason: collision with root package name */
    static volatile InterfaceC2053e f3628c;

    /* renamed from: d, reason: collision with root package name */
    static volatile InterfaceC2053e f3629d;

    /* renamed from: e, reason: collision with root package name */
    static volatile InterfaceC2053e f3630e;

    /* renamed from: f, reason: collision with root package name */
    static volatile InterfaceC2053e f3631f;

    /* renamed from: g, reason: collision with root package name */
    static volatile InterfaceC2053e f3632g;

    /* renamed from: h, reason: collision with root package name */
    static volatile InterfaceC2053e f3633h;

    /* renamed from: i, reason: collision with root package name */
    static volatile InterfaceC2053e f3634i;

    /* renamed from: j, reason: collision with root package name */
    static volatile InterfaceC2053e f3635j;

    /* renamed from: k, reason: collision with root package name */
    static volatile InterfaceC2053e f3636k;

    /* renamed from: l, reason: collision with root package name */
    static volatile InterfaceC2053e f3637l;

    /* renamed from: m, reason: collision with root package name */
    static volatile InterfaceC2053e f3638m;

    /* renamed from: n, reason: collision with root package name */
    static volatile InterfaceC2053e f3639n;

    /* renamed from: o, reason: collision with root package name */
    static volatile boolean f3640o;

    static Object a(InterfaceC2053e interfaceC2053e, Object obj) {
        try {
            return interfaceC2053e.apply(obj);
        } catch (Throwable th) {
            throw f.e(th);
        }
    }

    static r b(InterfaceC2053e interfaceC2053e, Callable callable) {
        return (r) AbstractC2161b.e(a(interfaceC2053e, callable), "Scheduler Callable result can't be null");
    }

    static r c(Callable callable) {
        try {
            return (r) AbstractC2161b.e(callable.call(), "Scheduler Callable result can't be null");
        } catch (Throwable th) {
            throw f.e(th);
        }
    }

    public static r d(ThreadFactory threadFactory) {
        return new n((ThreadFactory) AbstractC2161b.e(threadFactory, "threadFactory is null"));
    }

    public static r e(Callable callable) {
        AbstractC2161b.e(callable, "Scheduler Callable can't be null");
        InterfaceC2053e interfaceC2053e = f3628c;
        return interfaceC2053e == null ? c(callable) : b(interfaceC2053e, callable);
    }

    public static r f(Callable callable) {
        AbstractC2161b.e(callable, "Scheduler Callable can't be null");
        InterfaceC2053e interfaceC2053e = f3630e;
        return interfaceC2053e == null ? c(callable) : b(interfaceC2053e, callable);
    }

    public static r g(Callable callable) {
        AbstractC2161b.e(callable, "Scheduler Callable can't be null");
        InterfaceC2053e interfaceC2053e = f3631f;
        return interfaceC2053e == null ? c(callable) : b(interfaceC2053e, callable);
    }

    public static r h(Callable callable) {
        AbstractC2161b.e(callable, "Scheduler Callable can't be null");
        InterfaceC2053e interfaceC2053e = f3629d;
        return interfaceC2053e == null ? c(callable) : b(interfaceC2053e, callable);
    }

    static boolean i(Throwable th) {
        return (th instanceof OnErrorNotImplementedException) || (th instanceof MissingBackpressureException) || (th instanceof IllegalStateException) || (th instanceof NullPointerException) || (th instanceof IllegalArgumentException) || (th instanceof CompositeException);
    }

    public static N4.a j(N4.a aVar) {
        InterfaceC2053e interfaceC2053e = f3636k;
        return interfaceC2053e != null ? (N4.a) a(interfaceC2053e, aVar) : aVar;
    }

    public static AbstractC1983b k(AbstractC1983b abstractC1983b) {
        InterfaceC2053e interfaceC2053e = f3639n;
        return interfaceC2053e != null ? (AbstractC1983b) a(interfaceC2053e, abstractC1983b) : abstractC1983b;
    }

    public static AbstractC1988g l(AbstractC1988g abstractC1988g) {
        InterfaceC2053e interfaceC2053e = f3634i;
        return interfaceC2053e != null ? (AbstractC1988g) a(interfaceC2053e, abstractC1988g) : abstractC1988g;
    }

    public static i m(i iVar) {
        InterfaceC2053e interfaceC2053e = f3637l;
        return interfaceC2053e != null ? (i) a(interfaceC2053e, iVar) : iVar;
    }

    public static l n(l lVar) {
        InterfaceC2053e interfaceC2053e = f3635j;
        return interfaceC2053e != null ? (l) a(interfaceC2053e, lVar) : lVar;
    }

    public static s o(s sVar) {
        InterfaceC2053e interfaceC2053e = f3638m;
        return interfaceC2053e != null ? (s) a(interfaceC2053e, sVar) : sVar;
    }

    public static r p(r rVar) {
        InterfaceC2053e interfaceC2053e = f3632g;
        return interfaceC2053e == null ? rVar : (r) a(interfaceC2053e, rVar);
    }

    public static void q(Throwable th) {
        InterfaceC2052d interfaceC2052d = f3626a;
        if (th == null) {
            th = new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        } else if (!i(th)) {
            th = new UndeliverableException(th);
        }
        if (interfaceC2052d != null) {
            try {
                interfaceC2052d.accept(th);
                return;
            } catch (Throwable th2) {
                th2.printStackTrace();
                z(th2);
            }
        }
        th.printStackTrace();
        z(th);
    }

    public static Runnable r(Runnable runnable) {
        AbstractC2161b.e(runnable, "run is null");
        InterfaceC2053e interfaceC2053e = f3627b;
        return interfaceC2053e == null ? runnable : (Runnable) a(interfaceC2053e, runnable);
    }

    public static r s(r rVar) {
        InterfaceC2053e interfaceC2053e = f3633h;
        return interfaceC2053e == null ? rVar : (r) a(interfaceC2053e, rVar);
    }

    public static void y(InterfaceC2052d interfaceC2052d) {
        if (f3640o) {
            throw new IllegalStateException("Plugins can't be changed anymore");
        }
        f3626a = interfaceC2052d;
    }

    static void z(Throwable th) {
        Thread threadCurrentThread = Thread.currentThread();
        threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, th);
    }

    public static b t(AbstractC1988g abstractC1988g, b bVar) {
        return bVar;
    }

    public static InterfaceC1984c u(AbstractC1983b abstractC1983b, InterfaceC1984c interfaceC1984c) {
        return interfaceC1984c;
    }

    public static j v(i iVar, j jVar) {
        return jVar;
    }

    public static q w(l lVar, q qVar) {
        return qVar;
    }

    public static u x(s sVar, u uVar) {
        return uVar;
    }
}
