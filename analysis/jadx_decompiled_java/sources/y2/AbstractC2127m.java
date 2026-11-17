package y2;

import c2.AbstractC0733p;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: y2.m, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC2127m {
    public static Object a(AbstractC2124j abstractC2124j) throws InterruptedException {
        AbstractC0733p.j();
        AbstractC0733p.h();
        AbstractC0733p.m(abstractC2124j, "Task must not be null");
        if (abstractC2124j.m()) {
            return k(abstractC2124j);
        }
        C2129o c2129o = new C2129o(null);
        l(abstractC2124j, c2129o);
        c2129o.c();
        return k(abstractC2124j);
    }

    public static Object b(AbstractC2124j abstractC2124j, long j6, TimeUnit timeUnit) throws TimeoutException {
        AbstractC0733p.j();
        AbstractC0733p.h();
        AbstractC0733p.m(abstractC2124j, "Task must not be null");
        AbstractC0733p.m(timeUnit, "TimeUnit must not be null");
        if (abstractC2124j.m()) {
            return k(abstractC2124j);
        }
        C2129o c2129o = new C2129o(null);
        l(abstractC2124j, c2129o);
        if (c2129o.d(j6, timeUnit)) {
            return k(abstractC2124j);
        }
        throw new TimeoutException("Timed out waiting for Task");
    }

    public static AbstractC2124j c(Executor executor, Callable callable) {
        AbstractC0733p.m(executor, "Executor must not be null");
        AbstractC0733p.m(callable, "Callback must not be null");
        C2112L c2112l = new C2112L();
        executor.execute(new RunnableC2113M(c2112l, callable));
        return c2112l;
    }

    public static AbstractC2124j d(Exception exc) {
        C2112L c2112l = new C2112L();
        c2112l.s(exc);
        return c2112l;
    }

    public static AbstractC2124j e(Object obj) {
        C2112L c2112l = new C2112L();
        c2112l.q(obj);
        return c2112l;
    }

    public static AbstractC2124j f(Collection collection) {
        if (collection == null || collection.isEmpty()) {
            return e(null);
        }
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (((AbstractC2124j) it.next()) == null) {
                throw new NullPointerException("null tasks are not accepted");
            }
        }
        C2112L c2112l = new C2112L();
        q qVar = new q(collection.size(), c2112l);
        Iterator it2 = collection.iterator();
        while (it2.hasNext()) {
            l((AbstractC2124j) it2.next(), qVar);
        }
        return c2112l;
    }

    public static AbstractC2124j g(AbstractC2124j... abstractC2124jArr) {
        return (abstractC2124jArr == null || abstractC2124jArr.length == 0) ? e(null) : f(Arrays.asList(abstractC2124jArr));
    }

    public static AbstractC2124j h(Collection collection) {
        return i(AbstractC2126l.f18131a, collection);
    }

    public static AbstractC2124j i(Executor executor, Collection collection) {
        return (collection == null || collection.isEmpty()) ? e(Collections.EMPTY_LIST) : f(collection).h(executor, new C2114N(collection));
    }

    public static AbstractC2124j j(AbstractC2124j... abstractC2124jArr) {
        return (abstractC2124jArr == null || abstractC2124jArr.length == 0) ? e(Collections.EMPTY_LIST) : h(Arrays.asList(abstractC2124jArr));
    }

    private static Object k(AbstractC2124j abstractC2124j) throws ExecutionException {
        if (abstractC2124j.n()) {
            return abstractC2124j.j();
        }
        if (abstractC2124j.l()) {
            throw new CancellationException("Task is already canceled");
        }
        throw new ExecutionException(abstractC2124j.i());
    }

    private static void l(AbstractC2124j abstractC2124j, InterfaceC2130p interfaceC2130p) {
        Executor executor = AbstractC2126l.f18132b;
        abstractC2124j.f(executor, interfaceC2130p);
        abstractC2124j.d(executor, interfaceC2130p);
        abstractC2124j.a(executor, interfaceC2130p);
    }
}
