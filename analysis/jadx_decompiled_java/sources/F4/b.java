package F4;

import java.util.concurrent.atomic.AtomicReference;
import u4.l;
import u4.o;
import u4.q;
import u4.u;
import u4.w;
import v4.InterfaceC2005c;
import w4.AbstractC2033a;
import x4.InterfaceC2053e;
import y4.EnumC2134c;
import z4.AbstractC2161b;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class b extends l {

    /* renamed from: m, reason: collision with root package name */
    final w f1193m;

    /* renamed from: n, reason: collision with root package name */
    final InterfaceC2053e f1194n;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class a extends AtomicReference implements q, u, InterfaceC2005c {

        /* renamed from: m, reason: collision with root package name */
        final q f1195m;

        /* renamed from: n, reason: collision with root package name */
        final InterfaceC2053e f1196n;

        a(q qVar, InterfaceC2053e interfaceC2053e) {
            this.f1195m = qVar;
            this.f1196n = interfaceC2053e;
        }

        @Override // u4.u
        public void a(Object obj) {
            try {
                ((o) AbstractC2161b.e(this.f1196n.apply(obj), "The mapper returned a null Publisher")).a(this);
            } catch (Throwable th) {
                AbstractC2033a.a(th);
                this.f1195m.onError(th);
            }
        }

        @Override // u4.q
        public void b() {
            this.f1195m.b();
        }

        @Override // u4.q
        public void c(InterfaceC2005c interfaceC2005c) {
            EnumC2134c.m(this, interfaceC2005c);
        }

        @Override // u4.q
        public void d(Object obj) {
            this.f1195m.d(obj);
        }

        @Override // v4.InterfaceC2005c
        public void dispose() {
            EnumC2134c.i(this);
        }

        @Override // v4.InterfaceC2005c
        public boolean e() {
            return EnumC2134c.j((InterfaceC2005c) get());
        }

        @Override // u4.q
        public void onError(Throwable th) {
            this.f1195m.onError(th);
        }
    }

    public b(w wVar, InterfaceC2053e interfaceC2053e) {
        this.f1193m = wVar;
        this.f1194n = interfaceC2053e;
    }

    @Override // u4.l
    protected void n0(q qVar) {
        a aVar = new a(qVar, this.f1194n);
        qVar.c(aVar);
        this.f1193m.d(aVar);
    }
}
