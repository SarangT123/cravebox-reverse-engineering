package B4;

import io.reactivex.exceptions.CompositeException;
import java.util.concurrent.atomic.AtomicReference;
import u4.q;
import v4.InterfaceC2005c;
import w4.AbstractC2033a;
import x4.InterfaceC2049a;
import x4.InterfaceC2052d;
import y4.EnumC2134c;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class h extends AtomicReference implements q, InterfaceC2005c {

    /* renamed from: m, reason: collision with root package name */
    final InterfaceC2052d f186m;

    /* renamed from: n, reason: collision with root package name */
    final InterfaceC2052d f187n;

    /* renamed from: o, reason: collision with root package name */
    final InterfaceC2049a f188o;

    /* renamed from: p, reason: collision with root package name */
    final InterfaceC2052d f189p;

    public h(InterfaceC2052d interfaceC2052d, InterfaceC2052d interfaceC2052d2, InterfaceC2049a interfaceC2049a, InterfaceC2052d interfaceC2052d3) {
        this.f186m = interfaceC2052d;
        this.f187n = interfaceC2052d2;
        this.f188o = interfaceC2049a;
        this.f189p = interfaceC2052d3;
    }

    @Override // u4.q
    public void b() {
        if (e()) {
            return;
        }
        lazySet(EnumC2134c.DISPOSED);
        try {
            this.f188o.run();
        } catch (Throwable th) {
            AbstractC2033a.a(th);
            P4.a.q(th);
        }
    }

    @Override // u4.q
    public void c(InterfaceC2005c interfaceC2005c) {
        if (EnumC2134c.p(this, interfaceC2005c)) {
            try {
                this.f189p.accept(this);
            } catch (Throwable th) {
                AbstractC2033a.a(th);
                interfaceC2005c.dispose();
                onError(th);
            }
        }
    }

    @Override // u4.q
    public void d(Object obj) {
        if (e()) {
            return;
        }
        try {
            this.f186m.accept(obj);
        } catch (Throwable th) {
            AbstractC2033a.a(th);
            ((InterfaceC2005c) get()).dispose();
            onError(th);
        }
    }

    @Override // v4.InterfaceC2005c
    public void dispose() {
        EnumC2134c.i(this);
    }

    @Override // v4.InterfaceC2005c
    public boolean e() {
        return get() == EnumC2134c.DISPOSED;
    }

    @Override // u4.q
    public void onError(Throwable th) {
        if (e()) {
            P4.a.q(th);
            return;
        }
        lazySet(EnumC2134c.DISPOSED);
        try {
            this.f187n.accept(th);
        } catch (Throwable th2) {
            AbstractC2033a.a(th2);
            P4.a.q(new CompositeException(th, th2));
        }
    }
}
