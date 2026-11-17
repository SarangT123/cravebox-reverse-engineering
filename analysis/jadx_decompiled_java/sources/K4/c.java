package K4;

import L4.f;
import io.reactivex.exceptions.CompositeException;
import java.util.concurrent.atomic.AtomicReference;
import u4.h;
import v4.InterfaceC2005c;
import w4.AbstractC2033a;
import x4.InterfaceC2049a;
import x4.InterfaceC2052d;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class c extends AtomicReference implements h, Z5.c, InterfaceC2005c {

    /* renamed from: m, reason: collision with root package name */
    final InterfaceC2052d f2827m;

    /* renamed from: n, reason: collision with root package name */
    final InterfaceC2052d f2828n;

    /* renamed from: o, reason: collision with root package name */
    final InterfaceC2049a f2829o;

    /* renamed from: p, reason: collision with root package name */
    final InterfaceC2052d f2830p;

    public c(InterfaceC2052d interfaceC2052d, InterfaceC2052d interfaceC2052d2, InterfaceC2049a interfaceC2049a, InterfaceC2052d interfaceC2052d3) {
        this.f2827m = interfaceC2052d;
        this.f2828n = interfaceC2052d2;
        this.f2829o = interfaceC2049a;
        this.f2830p = interfaceC2052d3;
    }

    @Override // Z5.b
    public void b() {
        Object obj = get();
        f fVar = f.CANCELLED;
        if (obj != fVar) {
            lazySet(fVar);
            try {
                this.f2829o.run();
            } catch (Throwable th) {
                AbstractC2033a.a(th);
                P4.a.q(th);
            }
        }
    }

    @Override // Z5.c
    public void cancel() {
        f.e(this);
    }

    @Override // Z5.b
    public void d(Object obj) {
        if (e()) {
            return;
        }
        try {
            this.f2827m.accept(obj);
        } catch (Throwable th) {
            AbstractC2033a.a(th);
            ((Z5.c) get()).cancel();
            onError(th);
        }
    }

    @Override // v4.InterfaceC2005c
    public void dispose() {
        cancel();
    }

    @Override // v4.InterfaceC2005c
    public boolean e() {
        return get() == f.CANCELLED;
    }

    @Override // u4.h, Z5.b
    public void f(Z5.c cVar) {
        if (f.o(this, cVar)) {
            try {
                this.f2830p.accept(this);
            } catch (Throwable th) {
                AbstractC2033a.a(th);
                cVar.cancel();
                onError(th);
            }
        }
    }

    @Override // Z5.c
    public void i(long j6) {
        ((Z5.c) get()).i(j6);
    }

    @Override // Z5.b
    public void onError(Throwable th) {
        Object obj = get();
        f fVar = f.CANCELLED;
        if (obj == fVar) {
            P4.a.q(th);
            return;
        }
        lazySet(fVar);
        try {
            this.f2828n.accept(th);
        } catch (Throwable th2) {
            AbstractC2033a.a(th2);
            P4.a.q(new CompositeException(th, th2));
        }
    }
}
