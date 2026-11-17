package G4;

import java.util.concurrent.atomic.AtomicReference;
import v4.InterfaceC2005c;
import w4.AbstractC2033a;
import x4.InterfaceC2051c;
import y4.C2132a;
import y4.EnumC2134c;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: G4.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0323g extends u4.l {

    /* renamed from: m, reason: collision with root package name */
    final u4.n f1653m;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: G4.g$a */
    static final class a extends AtomicReference implements u4.m, InterfaceC2005c {

        /* renamed from: m, reason: collision with root package name */
        final u4.q f1654m;

        a(u4.q qVar) {
            this.f1654m = qVar;
        }

        public void a(Throwable th) {
            if (c(th)) {
                return;
            }
            P4.a.q(th);
        }

        @Override // u4.InterfaceC1987f
        public void b() {
            if (e()) {
                return;
            }
            try {
                this.f1654m.b();
            } finally {
                dispose();
            }
        }

        @Override // u4.m
        public boolean c(Throwable th) {
            if (th == null) {
                th = new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources.");
            }
            if (e()) {
                return false;
            }
            try {
                this.f1654m.onError(th);
                dispose();
                return true;
            } catch (Throwable th2) {
                dispose();
                throw th2;
            }
        }

        @Override // u4.InterfaceC1987f
        public void d(Object obj) {
            if (obj == null) {
                a(new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources."));
            } else {
                if (e()) {
                    return;
                }
                this.f1654m.d(obj);
            }
        }

        @Override // v4.InterfaceC2005c
        public void dispose() {
            EnumC2134c.i(this);
        }

        @Override // u4.m, v4.InterfaceC2005c
        public boolean e() {
            return EnumC2134c.j((InterfaceC2005c) get());
        }

        @Override // u4.m
        public void f(InterfaceC2005c interfaceC2005c) {
            EnumC2134c.o(this, interfaceC2005c);
        }

        @Override // u4.m
        public void g(InterfaceC2051c interfaceC2051c) {
            f(new C2132a(interfaceC2051c));
        }

        @Override // java.util.concurrent.atomic.AtomicReference
        public String toString() {
            return String.format("%s{%s}", a.class.getSimpleName(), super.toString());
        }
    }

    public C0323g(u4.n nVar) {
        this.f1653m = nVar;
    }

    @Override // u4.l
    protected void n0(u4.q qVar) {
        a aVar = new a(qVar);
        qVar.c(aVar);
        try {
            this.f1653m.a(aVar);
        } catch (Throwable th) {
            AbstractC2033a.a(th);
            aVar.a(th);
        }
    }
}
