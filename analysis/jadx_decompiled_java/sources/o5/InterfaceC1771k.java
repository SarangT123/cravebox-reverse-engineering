package o5;

import kotlin.jvm.functions.Function1;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: o5.k, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public interface InterfaceC1771k extends F0 {

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: o5.k$a */
    public static final class a implements InterfaceC1771k {

        /* renamed from: a, reason: collision with root package name */
        private final Function1 f16801a;

        public a(Function1 function1) {
            this.f16801a = function1;
        }

        @Override // o5.InterfaceC1771k
        public void a(Throwable th) {
            this.f16801a.d(th);
        }

        public String toString() {
            return "CancelHandler.UserSupplied[" + O.a(this.f16801a) + '@' + O.b(this) + ']';
        }
    }

    void a(Throwable th);
}
