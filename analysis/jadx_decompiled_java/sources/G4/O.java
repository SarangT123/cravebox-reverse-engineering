package G4;

import io.reactivex.exceptions.CompositeException;
import java.util.concurrent.atomic.AtomicInteger;
import v4.InterfaceC2005c;
import w4.AbstractC2033a;
import x4.InterfaceC2055g;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class O extends AbstractC0317a {

    /* renamed from: n, reason: collision with root package name */
    final InterfaceC2055g f1502n;

    /* renamed from: o, reason: collision with root package name */
    final long f1503o;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class a extends AtomicInteger implements u4.q {

        /* renamed from: m, reason: collision with root package name */
        final u4.q f1504m;

        /* renamed from: n, reason: collision with root package name */
        final y4.g f1505n;

        /* renamed from: o, reason: collision with root package name */
        final u4.o f1506o;

        /* renamed from: p, reason: collision with root package name */
        final InterfaceC2055g f1507p;

        /* renamed from: q, reason: collision with root package name */
        long f1508q;

        a(u4.q qVar, long j6, InterfaceC2055g interfaceC2055g, y4.g gVar, u4.o oVar) {
            this.f1504m = qVar;
            this.f1505n = gVar;
            this.f1506o = oVar;
            this.f1507p = interfaceC2055g;
            this.f1508q = j6;
        }

        void a() {
            if (getAndIncrement() == 0) {
                int iAddAndGet = 1;
                while (!this.f1505n.e()) {
                    this.f1506o.a(this);
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                }
            }
        }

        @Override // u4.q
        public void b() {
            this.f1504m.b();
        }

        @Override // u4.q
        public void c(InterfaceC2005c interfaceC2005c) {
            this.f1505n.a(interfaceC2005c);
        }

        @Override // u4.q
        public void d(Object obj) {
            this.f1504m.d(obj);
        }

        @Override // u4.q
        public void onError(Throwable th) {
            long j6 = this.f1508q;
            if (j6 != Long.MAX_VALUE) {
                this.f1508q = j6 - 1;
            }
            if (j6 == 0) {
                this.f1504m.onError(th);
                return;
            }
            try {
                if (this.f1507p.test(th)) {
                    a();
                } else {
                    this.f1504m.onError(th);
                }
            } catch (Throwable th2) {
                AbstractC2033a.a(th2);
                this.f1504m.onError(new CompositeException(th, th2));
            }
        }
    }

    public O(u4.l lVar, long j6, InterfaceC2055g interfaceC2055g) {
        super(lVar);
        this.f1502n = interfaceC2055g;
        this.f1503o = j6;
    }

    @Override // u4.l
    public void n0(u4.q qVar) {
        y4.g gVar = new y4.g();
        qVar.c(gVar);
        new a(qVar, this.f1503o, this.f1502n, gVar, this.f1579m).a();
    }
}
