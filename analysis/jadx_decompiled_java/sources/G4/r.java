package G4;

import java.util.NoSuchElementException;
import v4.InterfaceC2005c;
import y4.EnumC2134c;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class r extends u4.s implements A4.b {

    /* renamed from: m, reason: collision with root package name */
    final u4.o f1735m;

    /* renamed from: n, reason: collision with root package name */
    final long f1736n;

    /* renamed from: o, reason: collision with root package name */
    final Object f1737o;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class a implements u4.q, InterfaceC2005c {

        /* renamed from: m, reason: collision with root package name */
        final u4.u f1738m;

        /* renamed from: n, reason: collision with root package name */
        final long f1739n;

        /* renamed from: o, reason: collision with root package name */
        final Object f1740o;

        /* renamed from: p, reason: collision with root package name */
        InterfaceC2005c f1741p;

        /* renamed from: q, reason: collision with root package name */
        long f1742q;

        /* renamed from: r, reason: collision with root package name */
        boolean f1743r;

        a(u4.u uVar, long j6, Object obj) {
            this.f1738m = uVar;
            this.f1739n = j6;
            this.f1740o = obj;
        }

        @Override // u4.q
        public void b() {
            if (this.f1743r) {
                return;
            }
            this.f1743r = true;
            Object obj = this.f1740o;
            if (obj != null) {
                this.f1738m.a(obj);
            } else {
                this.f1738m.onError(new NoSuchElementException());
            }
        }

        @Override // u4.q
        public void c(InterfaceC2005c interfaceC2005c) {
            if (EnumC2134c.r(this.f1741p, interfaceC2005c)) {
                this.f1741p = interfaceC2005c;
                this.f1738m.c(this);
            }
        }

        @Override // u4.q
        public void d(Object obj) {
            if (this.f1743r) {
                return;
            }
            long j6 = this.f1742q;
            if (j6 != this.f1739n) {
                this.f1742q = j6 + 1;
                return;
            }
            this.f1743r = true;
            this.f1741p.dispose();
            this.f1738m.a(obj);
        }

        @Override // v4.InterfaceC2005c
        public void dispose() {
            this.f1741p.dispose();
        }

        @Override // v4.InterfaceC2005c
        public boolean e() {
            return this.f1741p.e();
        }

        @Override // u4.q
        public void onError(Throwable th) {
            if (this.f1743r) {
                P4.a.q(th);
            } else {
                this.f1743r = true;
                this.f1738m.onError(th);
            }
        }
    }

    public r(u4.o oVar, long j6, Object obj) {
        this.f1735m = oVar;
        this.f1736n = j6;
        this.f1737o = obj;
    }

    @Override // u4.s
    public void B(u4.u uVar) {
        this.f1735m.a(new a(uVar, this.f1736n, this.f1737o));
    }

    @Override // A4.b
    public u4.l b() {
        return P4.a.n(new C0332p(this.f1735m, this.f1736n, this.f1737o, true));
    }
}
