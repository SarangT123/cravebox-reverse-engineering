package u4;

import com.facebook.react.uimanager.ViewDefaults;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import v4.InterfaceC2005c;
import w4.AbstractC2033a;
import x4.InterfaceC2049a;
import x4.InterfaceC2052d;
import x4.InterfaceC2053e;
import x4.InterfaceC2055g;
import z4.AbstractC2160a;
import z4.AbstractC2161b;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class s implements w {
    private s E(long j6, TimeUnit timeUnit, r rVar, w wVar) {
        AbstractC2161b.e(timeUnit, "unit is null");
        AbstractC2161b.e(rVar, "scheduler is null");
        return P4.a.o(new H4.r(this, j6, timeUnit, rVar, wVar));
    }

    public static s F(long j6, TimeUnit timeUnit, r rVar) {
        AbstractC2161b.e(timeUnit, "unit is null");
        AbstractC2161b.e(rVar, "scheduler is null");
        return P4.a.o(new H4.s(j6, timeUnit, rVar));
    }

    public static s H(w wVar) {
        AbstractC2161b.e(wVar, "source is null");
        return wVar instanceof s ? P4.a.o((s) wVar) : P4.a.o(new H4.m(wVar));
    }

    public static s g(v vVar) {
        AbstractC2161b.e(vVar, "source is null");
        return P4.a.o(new H4.b(vVar));
    }

    public static s h(Callable callable) {
        AbstractC2161b.e(callable, "singleSupplier is null");
        return P4.a.o(new H4.c(callable));
    }

    public static s o(Throwable th) {
        AbstractC2161b.e(th, "exception is null");
        return p(AbstractC2160a.f(th));
    }

    public static s p(Callable callable) {
        AbstractC2161b.e(callable, "errorSupplier is null");
        return P4.a.o(new H4.j(callable));
    }

    public static s t(Callable callable) {
        AbstractC2161b.e(callable, "callable is null");
        return P4.a.o(new H4.l(callable));
    }

    public static s u(Object obj) {
        AbstractC2161b.e(obj, "item is null");
        return P4.a.o(new H4.o(obj));
    }

    public static AbstractC1988g w(Z5.a aVar) {
        AbstractC2161b.e(aVar, "sources is null");
        return P4.a.l(new D4.g(aVar, H4.n.a(), false, ViewDefaults.NUMBER_OF_LINES, AbstractC1988g.b()));
    }

    public static AbstractC1988g x(w wVar, w wVar2) {
        AbstractC2161b.e(wVar, "source1 is null");
        AbstractC2161b.e(wVar2, "source2 is null");
        return w(AbstractC1988g.j(wVar, wVar2));
    }

    public final InterfaceC2005c A(InterfaceC2052d interfaceC2052d, InterfaceC2052d interfaceC2052d2) {
        AbstractC2161b.e(interfaceC2052d, "onSuccess is null");
        AbstractC2161b.e(interfaceC2052d2, "onError is null");
        B4.e eVar = new B4.e(interfaceC2052d, interfaceC2052d2);
        d(eVar);
        return eVar;
    }

    protected abstract void B(u uVar);

    public final u C(u uVar) {
        d(uVar);
        return uVar;
    }

    public final s D(long j6, TimeUnit timeUnit, r rVar, w wVar) {
        AbstractC2161b.e(wVar, "other is null");
        return E(j6, timeUnit, rVar, wVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final l G() {
        return this instanceof A4.b ? ((A4.b) this).b() : P4.a.n(new H4.u(this));
    }

    @Override // u4.w
    public final void d(u uVar) {
        AbstractC2161b.e(uVar, "observer is null");
        u uVarX = P4.a.x(this, uVar);
        AbstractC2161b.e(uVarX, "The RxJavaPlugins.onSubscribe hook returned a null SingleObserver. Please check the handler provided to RxJavaPlugins.setOnSingleSubscribe for invalid null returns. Further reading: https://github.com/ReactiveX/RxJava/wiki/Plugins");
        try {
            B(uVarX);
        } catch (NullPointerException e6) {
            throw e6;
        } catch (Throwable th) {
            AbstractC2033a.a(th);
            NullPointerException nullPointerException = new NullPointerException("subscribeActual failed");
            nullPointerException.initCause(th);
            throw nullPointerException;
        }
    }

    public final s e() {
        return P4.a.o(new H4.a(this));
    }

    public final s f(x xVar) {
        return H(((x) AbstractC2161b.e(xVar, "transformer is null")).a(this));
    }

    public final s i(o oVar) {
        AbstractC2161b.e(oVar, "other is null");
        return P4.a.o(new H4.d(this, oVar));
    }

    public final s j(InterfaceC2049a interfaceC2049a) {
        AbstractC2161b.e(interfaceC2049a, "onFinally is null");
        return P4.a.o(new H4.e(this, interfaceC2049a));
    }

    public final s k(InterfaceC2049a interfaceC2049a) {
        AbstractC2161b.e(interfaceC2049a, "onDispose is null");
        return P4.a.o(new H4.f(this, interfaceC2049a));
    }

    public final s l(InterfaceC2052d interfaceC2052d) {
        AbstractC2161b.e(interfaceC2052d, "onError is null");
        return P4.a.o(new H4.g(this, interfaceC2052d));
    }

    public final s m(InterfaceC2052d interfaceC2052d) {
        AbstractC2161b.e(interfaceC2052d, "onSubscribe is null");
        return P4.a.o(new H4.h(this, interfaceC2052d));
    }

    public final s n(InterfaceC2052d interfaceC2052d) {
        AbstractC2161b.e(interfaceC2052d, "onSuccess is null");
        return P4.a.o(new H4.i(this, interfaceC2052d));
    }

    public final i q(InterfaceC2055g interfaceC2055g) {
        AbstractC2161b.e(interfaceC2055g, "predicate is null");
        return P4.a.m(new E4.c(this, interfaceC2055g));
    }

    public final s r(InterfaceC2053e interfaceC2053e) {
        AbstractC2161b.e(interfaceC2053e, "mapper is null");
        return P4.a.o(new H4.k(this, interfaceC2053e));
    }

    public final l s(InterfaceC2053e interfaceC2053e) {
        AbstractC2161b.e(interfaceC2053e, "mapper is null");
        return P4.a.n(new F4.b(this, interfaceC2053e));
    }

    public final s v(InterfaceC2053e interfaceC2053e) {
        AbstractC2161b.e(interfaceC2053e, "mapper is null");
        return P4.a.o(new H4.p(this, interfaceC2053e));
    }

    public final AbstractC1988g y(w wVar) {
        return x(this, wVar);
    }

    public final s z(r rVar) {
        AbstractC2161b.e(rVar, "scheduler is null");
        return P4.a.o(new H4.q(this, rVar));
    }
}
