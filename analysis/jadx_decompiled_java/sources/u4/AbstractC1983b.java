package u4;

import v4.InterfaceC2005c;
import w4.AbstractC2033a;
import x4.InterfaceC2049a;
import x4.InterfaceC2052d;
import x4.InterfaceC2053e;
import x4.InterfaceC2055g;
import z4.AbstractC2160a;
import z4.AbstractC2161b;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: u4.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1983b implements InterfaceC1985d {
    private AbstractC1983b g(InterfaceC2052d interfaceC2052d, InterfaceC2052d interfaceC2052d2, InterfaceC2049a interfaceC2049a, InterfaceC2049a interfaceC2049a2, InterfaceC2049a interfaceC2049a3, InterfaceC2049a interfaceC2049a4) {
        AbstractC2161b.e(interfaceC2052d, "onSubscribe is null");
        AbstractC2161b.e(interfaceC2052d2, "onError is null");
        AbstractC2161b.e(interfaceC2049a, "onComplete is null");
        AbstractC2161b.e(interfaceC2049a2, "onTerminate is null");
        AbstractC2161b.e(interfaceC2049a3, "onAfterTerminate is null");
        AbstractC2161b.e(interfaceC2049a4, "onDispose is null");
        return P4.a.k(new C4.f(this, interfaceC2052d, interfaceC2052d2, interfaceC2049a, interfaceC2049a2, interfaceC2049a3, interfaceC2049a4));
    }

    public static AbstractC1983b h(Throwable th) {
        AbstractC2161b.e(th, "error is null");
        return P4.a.k(new C4.b(th));
    }

    public static AbstractC1983b i(InterfaceC2049a interfaceC2049a) {
        AbstractC2161b.e(interfaceC2049a, "run is null");
        return P4.a.k(new C4.c(interfaceC2049a));
    }

    private static NullPointerException o(Throwable th) {
        NullPointerException nullPointerException = new NullPointerException("Actually not, but can't pass out an exception otherwise...");
        nullPointerException.initCause(th);
        return nullPointerException;
    }

    public static AbstractC1983b q(InterfaceC1985d interfaceC1985d) {
        AbstractC2161b.e(interfaceC1985d, "source is null");
        return interfaceC1985d instanceof AbstractC1983b ? P4.a.k((AbstractC1983b) interfaceC1985d) : P4.a.k(new C4.d(interfaceC1985d));
    }

    @Override // u4.InterfaceC1985d
    public final void a(InterfaceC1984c interfaceC1984c) {
        AbstractC2161b.e(interfaceC1984c, "observer is null");
        try {
            InterfaceC1984c interfaceC1984cU = P4.a.u(this, interfaceC1984c);
            AbstractC2161b.e(interfaceC1984cU, "The RxJavaPlugins.onSubscribe hook returned a null CompletableObserver. Please check the handler provided to RxJavaPlugins.setOnCompletableSubscribe for invalid null returns. Further reading: https://github.com/ReactiveX/RxJava/wiki/Plugins");
            n(interfaceC1984cU);
        } catch (NullPointerException e6) {
            throw e6;
        } catch (Throwable th) {
            AbstractC2033a.a(th);
            P4.a.q(th);
            throw o(th);
        }
    }

    public final AbstractC1983b c(InterfaceC1985d interfaceC1985d) {
        AbstractC2161b.e(interfaceC1985d, "next is null");
        return P4.a.k(new C4.a(this, interfaceC1985d));
    }

    public final l d(o oVar) {
        AbstractC2161b.e(oVar, "next is null");
        return P4.a.n(new F4.a(this, oVar));
    }

    public final AbstractC1983b e(InterfaceC1986e interfaceC1986e) {
        return q(((InterfaceC1986e) AbstractC2161b.e(interfaceC1986e, "transformer is null")).a(this));
    }

    public final AbstractC1983b f(InterfaceC2049a interfaceC2049a) {
        InterfaceC2052d interfaceC2052dD = AbstractC2160a.d();
        InterfaceC2052d interfaceC2052dD2 = AbstractC2160a.d();
        InterfaceC2049a interfaceC2049a2 = AbstractC2160a.f18207c;
        return g(interfaceC2052dD, interfaceC2052dD2, interfaceC2049a2, interfaceC2049a2, interfaceC2049a2, interfaceC2049a);
    }

    public final AbstractC1983b j() {
        return k(AbstractC2160a.b());
    }

    public final AbstractC1983b k(InterfaceC2055g interfaceC2055g) {
        AbstractC2161b.e(interfaceC2055g, "predicate is null");
        return P4.a.k(new C4.e(this, interfaceC2055g));
    }

    public final AbstractC1983b l(InterfaceC2053e interfaceC2053e) {
        AbstractC2161b.e(interfaceC2053e, "errorMapper is null");
        return P4.a.k(new C4.g(this, interfaceC2053e));
    }

    public final InterfaceC2005c m(InterfaceC2049a interfaceC2049a, InterfaceC2052d interfaceC2052d) {
        AbstractC2161b.e(interfaceC2052d, "onError is null");
        AbstractC2161b.e(interfaceC2049a, "onComplete is null");
        B4.d dVar = new B4.d(interfaceC2052d, interfaceC2049a);
        a(dVar);
        return dVar;
    }

    protected abstract void n(InterfaceC1984c interfaceC1984c);

    /* JADX WARN: Multi-variable type inference failed */
    public final l p() {
        return this instanceof A4.b ? ((A4.b) this).b() : P4.a.n(new C4.h(this));
    }
}
