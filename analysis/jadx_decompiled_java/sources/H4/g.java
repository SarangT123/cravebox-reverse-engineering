package H4;

import io.reactivex.exceptions.CompositeException;
import u4.w;
import v4.InterfaceC2005c;
import w4.AbstractC2033a;
import x4.InterfaceC2052d;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class g extends u4.s {

    /* renamed from: m, reason: collision with root package name */
    final w f1948m;

    /* renamed from: n, reason: collision with root package name */
    final InterfaceC2052d f1949n;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    final class a implements u4.u {

        /* renamed from: m, reason: collision with root package name */
        private final u4.u f1950m;

        a(u4.u uVar) {
            this.f1950m = uVar;
        }

        @Override // u4.u
        public void a(Object obj) {
            this.f1950m.a(obj);
        }

        @Override // u4.u
        public void c(InterfaceC2005c interfaceC2005c) {
            this.f1950m.c(interfaceC2005c);
        }

        @Override // u4.u
        public void onError(Throwable th) {
            try {
                g.this.f1949n.accept(th);
            } catch (Throwable th2) {
                AbstractC2033a.a(th2);
                th = new CompositeException(th, th2);
            }
            this.f1950m.onError(th);
        }
    }

    public g(w wVar, InterfaceC2052d interfaceC2052d) {
        this.f1948m = wVar;
        this.f1949n = interfaceC2052d;
    }

    @Override // u4.s
    protected void B(u4.u uVar) {
        this.f1948m.d(new a(uVar));
    }
}
