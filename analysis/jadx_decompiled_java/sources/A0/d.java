package A0;

import q0.InterfaceC1828n;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class d {

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class a implements InterfaceC1828n {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Throwable f34a;

        a(Throwable th) {
            this.f34a = th;
        }

        @Override // q0.InterfaceC1828n
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public c get() {
            return d.b(this.f34a);
        }
    }

    public static InterfaceC1828n a(Throwable th) {
        return new a(th);
    }

    public static c b(Throwable th) {
        i iVarW = i.w();
        iVarW.o(th);
        return iVarW;
    }
}
