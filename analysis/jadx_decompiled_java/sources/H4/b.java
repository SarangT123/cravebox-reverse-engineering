package H4;

import java.util.concurrent.atomic.AtomicReference;
import u4.v;
import v4.InterfaceC2005c;
import w4.AbstractC2033a;
import y4.EnumC2134c;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class b extends u4.s {

    /* renamed from: m, reason: collision with root package name */
    final v f1931m;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class a extends AtomicReference implements u4.t, InterfaceC2005c {

        /* renamed from: m, reason: collision with root package name */
        final u4.u f1932m;

        a(u4.u uVar) {
            this.f1932m = uVar;
        }

        @Override // u4.t
        public void a(Object obj) {
            InterfaceC2005c interfaceC2005c;
            Object obj2 = get();
            EnumC2134c enumC2134c = EnumC2134c.DISPOSED;
            if (obj2 == enumC2134c || (interfaceC2005c = (InterfaceC2005c) getAndSet(enumC2134c)) == enumC2134c) {
                return;
            }
            try {
                if (obj == null) {
                    this.f1932m.onError(new NullPointerException("onSuccess called with null. Null values are generally not allowed in 2.x operators and sources."));
                } else {
                    this.f1932m.a(obj);
                }
                if (interfaceC2005c != null) {
                    interfaceC2005c.dispose();
                }
            } catch (Throwable th) {
                if (interfaceC2005c != null) {
                    interfaceC2005c.dispose();
                }
                throw th;
            }
        }

        public void b(Throwable th) {
            if (c(th)) {
                return;
            }
            P4.a.q(th);
        }

        @Override // u4.t
        public boolean c(Throwable th) {
            InterfaceC2005c interfaceC2005c;
            if (th == null) {
                th = new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources.");
            }
            Object obj = get();
            EnumC2134c enumC2134c = EnumC2134c.DISPOSED;
            if (obj == enumC2134c || (interfaceC2005c = (InterfaceC2005c) getAndSet(enumC2134c)) == enumC2134c) {
                return false;
            }
            try {
                this.f1932m.onError(th);
            } finally {
                if (interfaceC2005c != null) {
                    interfaceC2005c.dispose();
                }
            }
        }

        @Override // v4.InterfaceC2005c
        public void dispose() {
            EnumC2134c.i(this);
        }

        @Override // v4.InterfaceC2005c
        public boolean e() {
            return EnumC2134c.j((InterfaceC2005c) get());
        }

        @Override // u4.t
        public void f(InterfaceC2005c interfaceC2005c) {
            EnumC2134c.o(this, interfaceC2005c);
        }

        @Override // java.util.concurrent.atomic.AtomicReference
        public String toString() {
            return String.format("%s{%s}", a.class.getSimpleName(), super.toString());
        }
    }

    public b(v vVar) {
        this.f1931m = vVar;
    }

    @Override // u4.s
    protected void B(u4.u uVar) {
        a aVar = new a(uVar);
        uVar.c(aVar);
        try {
            this.f1931m.a(aVar);
        } catch (Throwable th) {
            AbstractC2033a.a(th);
            aVar.b(th);
        }
    }
}
