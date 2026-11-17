package t5;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import o5.InterfaceC1773l;
import o5.Q;
import o5.U;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: t5.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1945j extends o5.H implements U {

    /* renamed from: u, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f17397u = AtomicIntegerFieldUpdater.newUpdater(C1945j.class, "runningWorkers$volatile");

    /* renamed from: o, reason: collision with root package name */
    private final /* synthetic */ U f17398o;

    /* renamed from: p, reason: collision with root package name */
    private final o5.H f17399p;

    /* renamed from: q, reason: collision with root package name */
    private final int f17400q;

    /* renamed from: r, reason: collision with root package name */
    private final String f17401r;
    private volatile /* synthetic */ int runningWorkers$volatile;

    /* renamed from: s, reason: collision with root package name */
    private final o f17402s;

    /* renamed from: t, reason: collision with root package name */
    private final Object f17403t;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: t5.j$a */
    private final class a implements Runnable {

        /* renamed from: m, reason: collision with root package name */
        private Runnable f17404m;

        public a(Runnable runnable) {
            this.f17404m = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            int i6 = 0;
            while (true) {
                try {
                    this.f17404m.run();
                } catch (Throwable th) {
                    o5.J.a(X4.j.f5475m, th);
                }
                Runnable runnableD0 = C1945j.this.D0();
                if (runnableD0 == null) {
                    return;
                }
                this.f17404m = runnableD0;
                i6++;
                if (i6 >= 16 && C1945j.this.f17399p.x0(C1945j.this)) {
                    C1945j.this.f17399p.w0(C1945j.this, this);
                    return;
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1945j(o5.H h6, int i6, String str) {
        U u6 = h6 instanceof U ? (U) h6 : null;
        this.f17398o = u6 == null ? Q.a() : u6;
        this.f17399p = h6;
        this.f17400q = i6;
        this.f17401r = str;
        this.f17402s = new o(false);
        this.f17403t = new Object();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Runnable D0() {
        while (true) {
            Runnable runnable = (Runnable) this.f17402s.e();
            if (runnable != null) {
                return runnable;
            }
            synchronized (this.f17403t) {
                f17397u.decrementAndGet(this);
                if (this.f17402s.c() == 0) {
                    return null;
                }
                f17397u.incrementAndGet(this);
            }
        }
    }

    private final boolean E0() {
        synchronized (this.f17403t) {
            if (f17397u.get(this) >= this.f17400q) {
                return false;
            }
            f17397u.incrementAndGet(this);
            return true;
        }
    }

    @Override // o5.U
    public void n0(long j6, InterfaceC1773l interfaceC1773l) {
        this.f17398o.n0(j6, interfaceC1773l);
    }

    @Override // o5.H
    public String toString() {
        String str = this.f17401r;
        if (str != null) {
            return str;
        }
        return this.f17399p + ".limitedParallelism(" + this.f17400q + ')';
    }

    @Override // o5.H
    public void w0(X4.i iVar, Runnable runnable) {
        Runnable runnableD0;
        this.f17402s.a(runnable);
        if (f17397u.get(this) >= this.f17400q || !E0() || (runnableD0 = D0()) == null) {
            return;
        }
        this.f17399p.w0(this, new a(runnableD0));
    }

    @Override // o5.H
    public o5.H y0(int i6, String str) {
        AbstractC1946k.a(i6);
        return i6 >= this.f17400q ? AbstractC1946k.b(this, str) : super.y0(i6, str);
    }
}
