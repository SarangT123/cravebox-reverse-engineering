package G4;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import u4.r;
import v4.InterfaceC2005c;
import y4.EnumC2134c;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class C extends u4.l {

    /* renamed from: m, reason: collision with root package name */
    final u4.r f1411m;

    /* renamed from: n, reason: collision with root package name */
    final long f1412n;

    /* renamed from: o, reason: collision with root package name */
    final long f1413o;

    /* renamed from: p, reason: collision with root package name */
    final TimeUnit f1414p;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class a extends AtomicReference implements InterfaceC2005c, Runnable {

        /* renamed from: m, reason: collision with root package name */
        final u4.q f1415m;

        /* renamed from: n, reason: collision with root package name */
        long f1416n;

        a(u4.q qVar) {
            this.f1415m = qVar;
        }

        public void a(InterfaceC2005c interfaceC2005c) {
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

        @Override // java.lang.Runnable
        public void run() {
            if (get() != EnumC2134c.DISPOSED) {
                u4.q qVar = this.f1415m;
                long j6 = this.f1416n;
                this.f1416n = 1 + j6;
                qVar.d(Long.valueOf(j6));
            }
        }
    }

    public C(long j6, long j7, TimeUnit timeUnit, u4.r rVar) {
        this.f1412n = j6;
        this.f1413o = j7;
        this.f1414p = timeUnit;
        this.f1411m = rVar;
    }

    @Override // u4.l
    public void n0(u4.q qVar) {
        a aVar = new a(qVar);
        qVar.c(aVar);
        u4.r rVar = this.f1411m;
        if (!(rVar instanceof J4.o)) {
            aVar.a(rVar.e(aVar, this.f1412n, this.f1413o, this.f1414p));
            return;
        }
        r.c cVarA = rVar.a();
        aVar.a(cVarA);
        cVarA.d(aVar, this.f1412n, this.f1413o, this.f1414p);
    }
}
