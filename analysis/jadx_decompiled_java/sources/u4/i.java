package u4;

import w4.AbstractC2033a;
import x4.InterfaceC2053e;
import z4.AbstractC2161b;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class i implements k {
    public static i c(Throwable th) {
        AbstractC2161b.e(th, "exception is null");
        return P4.a.m(new E4.b(th));
    }

    @Override // u4.k
    public final void a(j jVar) {
        AbstractC2161b.e(jVar, "observer is null");
        j jVarV = P4.a.v(this, jVar);
        AbstractC2161b.e(jVarV, "The RxJavaPlugins.onSubscribe hook returned a null MaybeObserver. Please check the handler provided to RxJavaPlugins.setOnMaybeSubscribe for invalid null returns. Further reading: https://github.com/ReactiveX/RxJava/wiki/Plugins");
        try {
            f(jVarV);
        } catch (NullPointerException e6) {
            throw e6;
        } catch (Throwable th) {
            AbstractC2033a.a(th);
            NullPointerException nullPointerException = new NullPointerException("subscribeActual failed");
            nullPointerException.initCause(th);
            throw nullPointerException;
        }
    }

    public final i d(InterfaceC2053e interfaceC2053e) {
        AbstractC2161b.e(interfaceC2053e, "mapper is null");
        return P4.a.m(new E4.d(this, interfaceC2053e));
    }

    public final i e(InterfaceC2053e interfaceC2053e) {
        AbstractC2161b.e(interfaceC2053e, "mapper is null");
        return P4.a.m(new E4.e(this, interfaceC2053e));
    }

    protected abstract void f(j jVar);

    public final s g(w wVar) {
        AbstractC2161b.e(wVar, "other is null");
        return P4.a.o(new E4.f(this, wVar));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final l h() {
        return this instanceof A4.b ? ((A4.b) this).b() : P4.a.n(new E4.g(this));
    }
}
