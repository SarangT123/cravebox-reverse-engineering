package u4;

import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import v4.InterfaceC2005c;
import w4.AbstractC2033a;
import x4.InterfaceC2049a;
import x4.InterfaceC2052d;
import x4.InterfaceC2054f;
import z4.AbstractC2160a;
import z4.AbstractC2161b;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: u4.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1988g implements Z5.a {

    /* renamed from: m, reason: collision with root package name */
    static final int f17520m = Math.max(1, Integer.getInteger("rx2.buffer-size", IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT).intValue());

    public static int b() {
        return f17520m;
    }

    private AbstractC1988g e(InterfaceC2052d interfaceC2052d, InterfaceC2052d interfaceC2052d2, InterfaceC2049a interfaceC2049a, InterfaceC2049a interfaceC2049a2) {
        AbstractC2161b.e(interfaceC2052d, "onNext is null");
        AbstractC2161b.e(interfaceC2052d2, "onError is null");
        AbstractC2161b.e(interfaceC2049a, "onComplete is null");
        AbstractC2161b.e(interfaceC2049a2, "onAfterTerminate is null");
        return P4.a.l(new D4.b(this, interfaceC2052d, interfaceC2052d2, interfaceC2049a, interfaceC2049a2));
    }

    public static AbstractC1988g h() {
        return P4.a.l(D4.e.f419n);
    }

    public static AbstractC1988g j(Object... objArr) {
        AbstractC2161b.e(objArr, "items is null");
        return objArr.length == 0 ? h() : objArr.length == 1 ? k(objArr[0]) : P4.a.l(new D4.h(objArr));
    }

    public static AbstractC1988g k(Object obj) {
        AbstractC2161b.e(obj, "item is null");
        return P4.a.l(new D4.k(obj));
    }

    @Override // Z5.a
    public final void a(Z5.b bVar) {
        if (bVar instanceof h) {
            t((h) bVar);
        } else {
            AbstractC2161b.e(bVar, "s is null");
            t(new K4.d(bVar));
        }
    }

    public final AbstractC1988g c(InterfaceC2049a interfaceC2049a) {
        return f(AbstractC2160a.d(), AbstractC2160a.f18211g, interfaceC2049a);
    }

    public final AbstractC1988g d(InterfaceC2049a interfaceC2049a) {
        return e(AbstractC2160a.d(), AbstractC2160a.d(), interfaceC2049a, AbstractC2160a.f18207c);
    }

    public final AbstractC1988g f(InterfaceC2052d interfaceC2052d, InterfaceC2054f interfaceC2054f, InterfaceC2049a interfaceC2049a) {
        AbstractC2161b.e(interfaceC2052d, "onSubscribe is null");
        AbstractC2161b.e(interfaceC2054f, "onRequest is null");
        AbstractC2161b.e(interfaceC2049a, "onCancel is null");
        return P4.a.l(new D4.c(this, interfaceC2052d, interfaceC2054f, interfaceC2049a));
    }

    public final s g(long j6) {
        if (j6 >= 0) {
            return P4.a.o(new D4.d(this, j6, null));
        }
        throw new IndexOutOfBoundsException("index >= 0 required but it was " + j6);
    }

    public final s i() {
        return g(0L);
    }

    public final AbstractC1988g l(r rVar) {
        return m(rVar, false, b());
    }

    public final AbstractC1988g m(r rVar, boolean z6, int i6) {
        AbstractC2161b.e(rVar, "scheduler is null");
        AbstractC2161b.f(i6, "bufferSize");
        return P4.a.l(new D4.l(this, rVar, z6, i6));
    }

    public final AbstractC1988g n() {
        return o(b(), false, true);
    }

    public final AbstractC1988g o(int i6, boolean z6, boolean z7) {
        AbstractC2161b.f(i6, "capacity");
        return P4.a.l(new D4.m(this, i6, z7, z6, AbstractC2160a.f18207c));
    }

    public final AbstractC1988g p() {
        return P4.a.l(new D4.n(this));
    }

    public final AbstractC1988g q() {
        return P4.a.l(new D4.p(this));
    }

    public final InterfaceC2005c r(InterfaceC2052d interfaceC2052d, InterfaceC2052d interfaceC2052d2) {
        return s(interfaceC2052d, interfaceC2052d2, AbstractC2160a.f18207c, D4.j.INSTANCE);
    }

    public final InterfaceC2005c s(InterfaceC2052d interfaceC2052d, InterfaceC2052d interfaceC2052d2, InterfaceC2049a interfaceC2049a, InterfaceC2052d interfaceC2052d3) {
        AbstractC2161b.e(interfaceC2052d, "onNext is null");
        AbstractC2161b.e(interfaceC2052d2, "onError is null");
        AbstractC2161b.e(interfaceC2049a, "onComplete is null");
        AbstractC2161b.e(interfaceC2052d3, "onSubscribe is null");
        K4.c cVar = new K4.c(interfaceC2052d, interfaceC2052d2, interfaceC2049a, interfaceC2052d3);
        t(cVar);
        return cVar;
    }

    public final void t(h hVar) {
        AbstractC2161b.e(hVar, "s is null");
        try {
            Z5.b bVarT = P4.a.t(this, hVar);
            AbstractC2161b.e(bVarT, "The RxJavaPlugins.onSubscribe hook returned a null FlowableSubscriber. Please check the handler provided to RxJavaPlugins.setOnFlowableSubscribe for invalid null returns. Further reading: https://github.com/ReactiveX/RxJava/wiki/Plugins");
            u(bVarT);
        } catch (NullPointerException e6) {
            throw e6;
        } catch (Throwable th) {
            AbstractC2033a.a(th);
            P4.a.q(th);
            NullPointerException nullPointerException = new NullPointerException("Actually not, but can't throw other exceptions due to RS");
            nullPointerException.initCause(th);
            throw nullPointerException;
        }
    }

    protected abstract void u(Z5.b bVar);
}
