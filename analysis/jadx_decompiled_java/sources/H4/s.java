package H4;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import v4.InterfaceC2005c;
import y4.EnumC2134c;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class s extends u4.s {

    /* renamed from: m, reason: collision with root package name */
    final long f1995m;

    /* renamed from: n, reason: collision with root package name */
    final TimeUnit f1996n;

    /* renamed from: o, reason: collision with root package name */
    final u4.r f1997o;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class a extends AtomicReference implements InterfaceC2005c, Runnable {

        /* renamed from: m, reason: collision with root package name */
        final u4.u f1998m;

        a(u4.u uVar) {
            this.f1998m = uVar;
        }

        void a(InterfaceC2005c interfaceC2005c) {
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

        @Override // java.lang.Runnable
        public void run() {
            this.f1998m.a(0L);
        }
    }

    public s(long j6, TimeUnit timeUnit, u4.r rVar) {
        this.f1995m = j6;
        this.f1996n = timeUnit;
        this.f1997o = rVar;
    }

    @Override // u4.s
    protected void B(u4.u uVar) {
        a aVar = new a(uVar);
        uVar.c(aVar);
        aVar.a(this.f1997o.d(aVar, this.f1995m, this.f1996n));
    }
}
