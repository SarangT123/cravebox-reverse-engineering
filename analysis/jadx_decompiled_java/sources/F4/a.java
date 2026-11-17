package F4;

import java.util.concurrent.atomic.AtomicReference;
import u4.InterfaceC1984c;
import u4.InterfaceC1985d;
import u4.l;
import u4.o;
import u4.q;
import v4.InterfaceC2005c;
import y4.EnumC2134c;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class a extends l {

    /* renamed from: m, reason: collision with root package name */
    final InterfaceC1985d f1189m;

    /* renamed from: n, reason: collision with root package name */
    final o f1190n;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: F4.a$a, reason: collision with other inner class name */
    static final class C0026a extends AtomicReference implements q, InterfaceC1984c, InterfaceC2005c {

        /* renamed from: m, reason: collision with root package name */
        final q f1191m;

        /* renamed from: n, reason: collision with root package name */
        o f1192n;

        C0026a(q qVar, o oVar) {
            this.f1192n = oVar;
            this.f1191m = qVar;
        }

        @Override // u4.q
        public void b() {
            o oVar = this.f1192n;
            if (oVar == null) {
                this.f1191m.b();
            } else {
                this.f1192n = null;
                oVar.a(this);
            }
        }

        @Override // u4.q
        public void c(InterfaceC2005c interfaceC2005c) {
            EnumC2134c.m(this, interfaceC2005c);
        }

        @Override // u4.q
        public void d(Object obj) {
            this.f1191m.d(obj);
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
            this.f1191m.onError(th);
        }
    }

    public a(InterfaceC1985d interfaceC1985d, o oVar) {
        this.f1189m = interfaceC1985d;
        this.f1190n = oVar;
    }

    @Override // u4.l
    protected void n0(q qVar) {
        C0026a c0026a = new C0026a(qVar, this.f1190n);
        qVar.c(c0026a);
        this.f1189m.a(c0026a);
    }
}
