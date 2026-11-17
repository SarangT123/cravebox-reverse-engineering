package C4;

import io.reactivex.exceptions.CompositeException;
import java.util.concurrent.atomic.AtomicReference;
import u4.AbstractC1983b;
import u4.InterfaceC1984c;
import u4.InterfaceC1985d;
import v4.InterfaceC2005c;
import w4.AbstractC2033a;
import x4.InterfaceC2053e;
import y4.EnumC2134c;
import z4.AbstractC2161b;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class g extends AbstractC1983b {

    /* renamed from: m, reason: collision with root package name */
    final InterfaceC1985d f278m;

    /* renamed from: n, reason: collision with root package name */
    final InterfaceC2053e f279n;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class a extends AtomicReference implements InterfaceC1984c, InterfaceC2005c {

        /* renamed from: m, reason: collision with root package name */
        final InterfaceC1984c f280m;

        /* renamed from: n, reason: collision with root package name */
        final InterfaceC2053e f281n;

        /* renamed from: o, reason: collision with root package name */
        boolean f282o;

        a(InterfaceC1984c interfaceC1984c, InterfaceC2053e interfaceC2053e) {
            this.f280m = interfaceC1984c;
            this.f281n = interfaceC2053e;
        }

        @Override // u4.InterfaceC1984c
        public void b() {
            this.f280m.b();
        }

        @Override // u4.InterfaceC1984c
        public void c(InterfaceC2005c interfaceC2005c) {
            EnumC2134c.m(this, interfaceC2005c);
        }

        @Override // v4.InterfaceC2005c
        public void dispose() {
            EnumC2134c.i(this);
        }

        @Override // v4.InterfaceC2005c
        public boolean e() {
            return EnumC2134c.j((InterfaceC2005c) get());
        }

        @Override // u4.InterfaceC1984c
        public void onError(Throwable th) {
            if (this.f282o) {
                this.f280m.onError(th);
                return;
            }
            this.f282o = true;
            try {
                ((InterfaceC1985d) AbstractC2161b.e(this.f281n.apply(th), "The errorMapper returned a null CompletableSource")).a(this);
            } catch (Throwable th2) {
                AbstractC2033a.a(th2);
                this.f280m.onError(new CompositeException(th, th2));
            }
        }
    }

    public g(InterfaceC1985d interfaceC1985d, InterfaceC2053e interfaceC2053e) {
        this.f278m = interfaceC1985d;
        this.f279n = interfaceC2053e;
    }

    @Override // u4.AbstractC1983b
    protected void n(InterfaceC1984c interfaceC1984c) {
        a aVar = new a(interfaceC1984c, this.f279n);
        interfaceC1984c.c(aVar);
        this.f278m.a(aVar);
    }
}
