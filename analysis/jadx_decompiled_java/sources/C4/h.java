package C4;

import u4.InterfaceC1984c;
import u4.InterfaceC1985d;
import u4.l;
import u4.q;
import v4.InterfaceC2005c;
import y4.EnumC2134c;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class h extends l {

    /* renamed from: m, reason: collision with root package name */
    final InterfaceC1985d f283m;

    public h(InterfaceC1985d interfaceC1985d) {
        this.f283m = interfaceC1985d;
    }

    @Override // u4.l
    protected void n0(q qVar) {
        this.f283m.a(new a(qVar));
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class a extends B4.c implements InterfaceC1984c {

        /* renamed from: m, reason: collision with root package name */
        final q f284m;

        /* renamed from: n, reason: collision with root package name */
        InterfaceC2005c f285n;

        a(q qVar) {
            this.f284m = qVar;
        }

        @Override // A4.h
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void poll() {
            return null;
        }

        @Override // u4.InterfaceC1984c
        public void b() {
            this.f284m.b();
        }

        @Override // u4.InterfaceC1984c
        public void c(InterfaceC2005c interfaceC2005c) {
            if (EnumC2134c.r(this.f285n, interfaceC2005c)) {
                this.f285n = interfaceC2005c;
                this.f284m.c(this);
            }
        }

        @Override // v4.InterfaceC2005c
        public void dispose() {
            this.f285n.dispose();
        }

        @Override // v4.InterfaceC2005c
        public boolean e() {
            return this.f285n.e();
        }

        @Override // A4.h
        public boolean isEmpty() {
            return true;
        }

        @Override // A4.d
        public int j(int i6) {
            return i6 & 2;
        }

        @Override // u4.InterfaceC1984c
        public void onError(Throwable th) {
            this.f284m.onError(th);
        }

        @Override // A4.h
        public void clear() {
        }
    }
}
