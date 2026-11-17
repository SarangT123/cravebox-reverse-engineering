package l4;

import com.polidea.rxandroidble2.exceptions.BleDisconnectedException;
import com.polidea.rxandroidble2.exceptions.BleException;
import f4.p;
import h4.InterfaceC1555m;
import h4.InterfaceC1568z;
import i4.AbstractC1587b;
import j4.InterfaceC1610k;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import u4.l;
import u4.m;
import u4.n;
import u4.r;
import x4.InterfaceC2051c;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: l4.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1672e implements InterfaceC1671d, InterfaceC1555m {

    /* renamed from: m, reason: collision with root package name */
    private final String f16304m;

    /* renamed from: n, reason: collision with root package name */
    private final InterfaceC1568z f16305n;

    /* renamed from: o, reason: collision with root package name */
    private O4.a f16306o;

    /* renamed from: q, reason: collision with root package name */
    private final Future f16308q;

    /* renamed from: p, reason: collision with root package name */
    final h f16307p = new h();

    /* renamed from: r, reason: collision with root package name */
    volatile boolean f16309r = true;

    /* renamed from: s, reason: collision with root package name */
    private BleException f16310s = null;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: l4.e$a */
    class a implements Runnable {

        /* renamed from: m, reason: collision with root package name */
        final /* synthetic */ r f16311m;

        /* renamed from: n, reason: collision with root package name */
        final /* synthetic */ String f16312n;

        a(r rVar, String str) {
            this.f16311m = rVar;
            this.f16312n = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            while (C1672e.this.f16309r) {
                try {
                    g gVarD = C1672e.this.f16307p.d();
                    InterfaceC1610k interfaceC1610k = gVarD.f16325n;
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    AbstractC1587b.s(interfaceC1610k);
                    AbstractC1587b.q(interfaceC1610k);
                    j jVar = new j();
                    gVarD.i(jVar, this.f16311m);
                    jVar.b();
                    AbstractC1587b.n(interfaceC1610k, jCurrentTimeMillis, System.currentTimeMillis());
                } catch (InterruptedException e6) {
                    synchronized (C1672e.this) {
                        try {
                            if (C1672e.this.f16309r) {
                                p.e(e6, "Error while processing connection operation queue", new Object[0]);
                            }
                        } finally {
                        }
                    }
                }
            }
            C1672e.this.d();
            p.q("Terminated (%s)", AbstractC1587b.d(this.f16312n));
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: l4.e$b */
    class b implements n {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ InterfaceC1610k f16314a;

        /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
        /* renamed from: l4.e$b$a */
        class a implements InterfaceC2051c {

            /* renamed from: m, reason: collision with root package name */
            final /* synthetic */ g f16316m;

            a(g gVar) {
                this.f16316m = gVar;
            }

            @Override // x4.InterfaceC2051c
            public void cancel() {
                if (C1672e.this.f16307p.c(this.f16316m)) {
                    AbstractC1587b.p(b.this.f16314a);
                }
            }
        }

        b(InterfaceC1610k interfaceC1610k) {
            this.f16314a = interfaceC1610k;
        }

        @Override // u4.n
        public void a(m mVar) {
            g gVar = new g(this.f16314a, mVar);
            mVar.g(new a(gVar));
            AbstractC1587b.o(this.f16314a);
            C1672e.this.f16307p.a(gVar);
        }
    }

    C1672e(String str, InterfaceC1568z interfaceC1568z, ExecutorService executorService, r rVar) {
        this.f16304m = str;
        this.f16305n = interfaceC1568z;
        this.f16308q = executorService.submit(new a(rVar, str));
    }

    @Override // l4.InterfaceC1668a
    public synchronized l a(InterfaceC1610k interfaceC1610k) {
        if (this.f16309r) {
            return l.n(new b(interfaceC1610k));
        }
        return l.E(this.f16310s);
    }

    @Override // h4.InterfaceC1555m
    public void b() {
        this.f16306o.dispose();
        this.f16306o = null;
        e(new BleDisconnectedException(this.f16304m, -1));
    }

    @Override // h4.InterfaceC1555m
    public void c() {
        this.f16306o = (O4.a) this.f16305n.a().p0(new c());
    }

    synchronized void d() {
        while (!this.f16307p.b()) {
            this.f16307p.e().f16326o.c(this.f16310s);
        }
    }

    public synchronized void e(BleException bleException) {
        if (this.f16310s != null) {
            return;
        }
        p.c(bleException, "Connection operations queue to be terminated (%s)", AbstractC1587b.d(this.f16304m));
        this.f16309r = false;
        this.f16310s = bleException;
        this.f16308q.cancel(true);
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: l4.e$c */
    class c extends O4.a {
        c() {
        }

        @Override // u4.q
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(BleException bleException) {
            C1672e.this.e(bleException);
        }

        @Override // u4.q
        public void b() {
        }

        @Override // u4.q
        public void onError(Throwable th) {
        }
    }
}
