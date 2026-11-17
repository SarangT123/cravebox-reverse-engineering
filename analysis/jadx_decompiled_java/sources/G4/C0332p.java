package G4;

import java.util.NoSuchElementException;
import v4.InterfaceC2005c;
import y4.EnumC2134c;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: G4.p, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0332p extends AbstractC0317a {

    /* renamed from: n, reason: collision with root package name */
    final long f1718n;

    /* renamed from: o, reason: collision with root package name */
    final Object f1719o;

    /* renamed from: p, reason: collision with root package name */
    final boolean f1720p;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: G4.p$a */
    static final class a implements u4.q, InterfaceC2005c {

        /* renamed from: m, reason: collision with root package name */
        final u4.q f1721m;

        /* renamed from: n, reason: collision with root package name */
        final long f1722n;

        /* renamed from: o, reason: collision with root package name */
        final Object f1723o;

        /* renamed from: p, reason: collision with root package name */
        final boolean f1724p;

        /* renamed from: q, reason: collision with root package name */
        InterfaceC2005c f1725q;

        /* renamed from: r, reason: collision with root package name */
        long f1726r;

        /* renamed from: s, reason: collision with root package name */
        boolean f1727s;

        a(u4.q qVar, long j6, Object obj, boolean z6) {
            this.f1721m = qVar;
            this.f1722n = j6;
            this.f1723o = obj;
            this.f1724p = z6;
        }

        @Override // u4.q
        public void b() {
            if (this.f1727s) {
                return;
            }
            this.f1727s = true;
            Object obj = this.f1723o;
            if (obj == null && this.f1724p) {
                this.f1721m.onError(new NoSuchElementException());
                return;
            }
            if (obj != null) {
                this.f1721m.d(obj);
            }
            this.f1721m.b();
        }

        @Override // u4.q
        public void c(InterfaceC2005c interfaceC2005c) {
            if (EnumC2134c.r(this.f1725q, interfaceC2005c)) {
                this.f1725q = interfaceC2005c;
                this.f1721m.c(this);
            }
        }

        @Override // u4.q
        public void d(Object obj) {
            if (this.f1727s) {
                return;
            }
            long j6 = this.f1726r;
            if (j6 != this.f1722n) {
                this.f1726r = j6 + 1;
                return;
            }
            this.f1727s = true;
            this.f1725q.dispose();
            this.f1721m.d(obj);
            this.f1721m.b();
        }

        @Override // v4.InterfaceC2005c
        public void dispose() {
            this.f1725q.dispose();
        }

        @Override // v4.InterfaceC2005c
        public boolean e() {
            return this.f1725q.e();
        }

        @Override // u4.q
        public void onError(Throwable th) {
            if (this.f1727s) {
                P4.a.q(th);
            } else {
                this.f1727s = true;
                this.f1721m.onError(th);
            }
        }
    }

    public C0332p(u4.o oVar, long j6, Object obj, boolean z6) {
        super(oVar);
        this.f1718n = j6;
        this.f1719o = obj;
        this.f1720p = z6;
    }

    @Override // u4.l
    public void n0(u4.q qVar) {
        this.f1579m.a(new a(qVar, this.f1718n, this.f1719o, this.f1720p));
    }
}
