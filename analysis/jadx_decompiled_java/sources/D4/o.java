package D4;

import io.reactivex.exceptions.MissingBackpressureException;
import java.util.concurrent.atomic.AtomicLong;
import u4.AbstractC1988g;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class o extends D4.a {

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class a extends AtomicLong implements u4.h, Z5.c {

        /* renamed from: m, reason: collision with root package name */
        final Z5.b f502m;

        /* renamed from: n, reason: collision with root package name */
        Z5.c f503n;

        /* renamed from: o, reason: collision with root package name */
        boolean f504o;

        a(Z5.b bVar) {
            this.f502m = bVar;
        }

        @Override // Z5.b
        public void b() {
            if (this.f504o) {
                return;
            }
            this.f504o = true;
            this.f502m.b();
        }

        @Override // Z5.c
        public void cancel() {
            this.f503n.cancel();
        }

        @Override // Z5.b
        public void d(Object obj) {
            if (this.f504o) {
                return;
            }
            if (get() == 0) {
                onError(new MissingBackpressureException("could not emit value due to lack of requests"));
            } else {
                this.f502m.d(obj);
                M4.c.c(this, 1L);
            }
        }

        @Override // u4.h, Z5.b
        public void f(Z5.c cVar) {
            if (L4.f.q(this.f503n, cVar)) {
                this.f503n = cVar;
                this.f502m.f(this);
                cVar.i(Long.MAX_VALUE);
            }
        }

        @Override // Z5.c
        public void i(long j6) {
            if (L4.f.p(j6)) {
                M4.c.a(this, j6);
            }
        }

        @Override // Z5.b
        public void onError(Throwable th) {
            if (this.f504o) {
                P4.a.q(th);
            } else {
                this.f504o = true;
                this.f502m.onError(th);
            }
        }
    }

    public o(AbstractC1988g abstractC1988g) {
        super(abstractC1988g);
    }

    @Override // u4.AbstractC1988g
    protected void u(Z5.b bVar) {
        this.f389n.t(new a(bVar));
    }
}
