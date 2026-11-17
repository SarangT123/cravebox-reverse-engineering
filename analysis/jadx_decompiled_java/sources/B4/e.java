package B4;

import io.reactivex.exceptions.CompositeException;
import java.util.concurrent.atomic.AtomicReference;
import u4.u;
import v4.InterfaceC2005c;
import w4.AbstractC2033a;
import x4.InterfaceC2052d;
import y4.EnumC2134c;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class e extends AtomicReference implements u, InterfaceC2005c {

    /* renamed from: m, reason: collision with root package name */
    final InterfaceC2052d f178m;

    /* renamed from: n, reason: collision with root package name */
    final InterfaceC2052d f179n;

    public e(InterfaceC2052d interfaceC2052d, InterfaceC2052d interfaceC2052d2) {
        this.f178m = interfaceC2052d;
        this.f179n = interfaceC2052d2;
    }

    @Override // u4.u
    public void a(Object obj) {
        lazySet(EnumC2134c.DISPOSED);
        try {
            this.f178m.accept(obj);
        } catch (Throwable th) {
            AbstractC2033a.a(th);
            P4.a.q(th);
        }
    }

    @Override // u4.u
    public void c(InterfaceC2005c interfaceC2005c) {
        EnumC2134c.p(this, interfaceC2005c);
    }

    @Override // v4.InterfaceC2005c
    public void dispose() {
        EnumC2134c.i(this);
    }

    @Override // v4.InterfaceC2005c
    public boolean e() {
        return get() == EnumC2134c.DISPOSED;
    }

    @Override // u4.u
    public void onError(Throwable th) {
        lazySet(EnumC2134c.DISPOSED);
        try {
            this.f179n.accept(th);
        } catch (Throwable th2) {
            AbstractC2033a.a(th2);
            P4.a.q(new CompositeException(th, th2));
        }
    }
}
