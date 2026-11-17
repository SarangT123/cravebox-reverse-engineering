package B4;

import io.reactivex.exceptions.OnErrorNotImplementedException;
import java.util.concurrent.atomic.AtomicReference;
import u4.InterfaceC1984c;
import v4.InterfaceC2005c;
import w4.AbstractC2033a;
import x4.InterfaceC2049a;
import x4.InterfaceC2052d;
import y4.EnumC2134c;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class d extends AtomicReference implements InterfaceC1984c, InterfaceC2005c, InterfaceC2052d {

    /* renamed from: m, reason: collision with root package name */
    final InterfaceC2052d f176m;

    /* renamed from: n, reason: collision with root package name */
    final InterfaceC2049a f177n;

    public d(InterfaceC2052d interfaceC2052d, InterfaceC2049a interfaceC2049a) {
        this.f176m = interfaceC2052d;
        this.f177n = interfaceC2049a;
    }

    @Override // x4.InterfaceC2052d
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void accept(Throwable th) {
        P4.a.q(new OnErrorNotImplementedException(th));
    }

    @Override // u4.InterfaceC1984c
    public void b() {
        try {
            this.f177n.run();
        } catch (Throwable th) {
            AbstractC2033a.a(th);
            P4.a.q(th);
        }
        lazySet(EnumC2134c.DISPOSED);
    }

    @Override // u4.InterfaceC1984c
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

    @Override // u4.InterfaceC1984c
    public void onError(Throwable th) {
        try {
            this.f176m.accept(th);
        } catch (Throwable th2) {
            AbstractC2033a.a(th2);
            P4.a.q(th2);
        }
        lazySet(EnumC2134c.DISPOSED);
    }
}
