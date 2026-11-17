package G4;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import v4.InterfaceC2005c;
import y4.EnumC2134c;
import y4.EnumC2135d;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class b0 extends u4.l {

    /* renamed from: m, reason: collision with root package name */
    final u4.r f1589m;

    /* renamed from: n, reason: collision with root package name */
    final long f1590n;

    /* renamed from: o, reason: collision with root package name */
    final TimeUnit f1591o;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class a extends AtomicReference implements InterfaceC2005c, Runnable {

        /* renamed from: m, reason: collision with root package name */
        final u4.q f1592m;

        a(u4.q qVar) {
            this.f1592m = qVar;
        }

        public void a(InterfaceC2005c interfaceC2005c) {
            EnumC2134c.q(this, interfaceC2005c);
        }

        @Override // v4.InterfaceC2005c
        public void dispose() {
            EnumC2134c.i(this);
        }

        @Override // v4.InterfaceC2005c
        public boolean e() {
            return get() == EnumC2134c.DISPOSED;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (e()) {
                return;
            }
            this.f1592m.d(0L);
            lazySet(EnumC2135d.INSTANCE);
            this.f1592m.b();
        }
    }

    public b0(long j6, TimeUnit timeUnit, u4.r rVar) {
        this.f1590n = j6;
        this.f1591o = timeUnit;
        this.f1589m = rVar;
    }

    @Override // u4.l
    public void n0(u4.q qVar) {
        a aVar = new a(qVar);
        qVar.c(aVar);
        aVar.a(this.f1589m.d(aVar, this.f1590n, this.f1591o));
    }
}
