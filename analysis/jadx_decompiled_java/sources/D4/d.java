package D4;

import java.util.NoSuchElementException;
import u4.AbstractC1988g;
import u4.s;
import u4.u;
import v4.InterfaceC2005c;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class d extends s {

    /* renamed from: m, reason: collision with root package name */
    final AbstractC1988g f410m;

    /* renamed from: n, reason: collision with root package name */
    final long f411n;

    /* renamed from: o, reason: collision with root package name */
    final Object f412o;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class a implements u4.h, InterfaceC2005c {

        /* renamed from: m, reason: collision with root package name */
        final u f413m;

        /* renamed from: n, reason: collision with root package name */
        final long f414n;

        /* renamed from: o, reason: collision with root package name */
        final Object f415o;

        /* renamed from: p, reason: collision with root package name */
        Z5.c f416p;

        /* renamed from: q, reason: collision with root package name */
        long f417q;

        /* renamed from: r, reason: collision with root package name */
        boolean f418r;

        a(u uVar, long j6, Object obj) {
            this.f413m = uVar;
            this.f414n = j6;
            this.f415o = obj;
        }

        @Override // Z5.b
        public void b() {
            this.f416p = L4.f.CANCELLED;
            if (this.f418r) {
                return;
            }
            this.f418r = true;
            Object obj = this.f415o;
            if (obj != null) {
                this.f413m.a(obj);
            } else {
                this.f413m.onError(new NoSuchElementException());
            }
        }

        @Override // Z5.b
        public void d(Object obj) {
            if (this.f418r) {
                return;
            }
            long j6 = this.f417q;
            if (j6 != this.f414n) {
                this.f417q = j6 + 1;
                return;
            }
            this.f418r = true;
            this.f416p.cancel();
            this.f416p = L4.f.CANCELLED;
            this.f413m.a(obj);
        }

        @Override // v4.InterfaceC2005c
        public void dispose() {
            this.f416p.cancel();
            this.f416p = L4.f.CANCELLED;
        }

        @Override // v4.InterfaceC2005c
        public boolean e() {
            return this.f416p == L4.f.CANCELLED;
        }

        @Override // u4.h, Z5.b
        public void f(Z5.c cVar) {
            if (L4.f.q(this.f416p, cVar)) {
                this.f416p = cVar;
                this.f413m.c(this);
                cVar.i(Long.MAX_VALUE);
            }
        }

        @Override // Z5.b
        public void onError(Throwable th) {
            if (this.f418r) {
                P4.a.q(th);
                return;
            }
            this.f418r = true;
            this.f416p = L4.f.CANCELLED;
            this.f413m.onError(th);
        }
    }

    public d(AbstractC1988g abstractC1988g, long j6, Object obj) {
        this.f410m = abstractC1988g;
        this.f411n = j6;
        this.f412o = obj;
    }

    @Override // u4.s
    protected void B(u uVar) {
        this.f410m.t(new a(uVar, this.f411n, this.f412o));
    }
}
