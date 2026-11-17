package o5;

import X4.i;
import java.util.concurrent.CancellationException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public interface t0 extends i.b {

    /* renamed from: k, reason: collision with root package name */
    public static final b f16820k = b.f16821m;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class a {
        public static /* synthetic */ void a(t0 t0Var, CancellationException cancellationException, int i6, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: cancel");
            }
            if ((i6 & 1) != 0) {
                cancellationException = null;
            }
            t0Var.i(cancellationException);
        }

        public static Object b(t0 t0Var, Object obj, Function2 function2) {
            return i.b.a.a(t0Var, obj, function2);
        }

        public static i.b c(t0 t0Var, i.c cVar) {
            return i.b.a.b(t0Var, cVar);
        }

        public static X4.i d(t0 t0Var, i.c cVar) {
            return i.b.a.c(t0Var, cVar);
        }

        public static X4.i e(t0 t0Var, X4.i iVar) {
            return i.b.a.d(t0Var, iVar);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class b implements i.c {

        /* renamed from: m, reason: collision with root package name */
        static final /* synthetic */ b f16821m = new b();

        private b() {
        }
    }

    InterfaceC1786s D(InterfaceC1789u interfaceC1789u);

    InterfaceC1752a0 R(Function1 function1);

    boolean h();

    void i(CancellationException cancellationException);

    boolean isCancelled();

    boolean isCompleted();

    boolean start();

    InterfaceC1752a0 t(boolean z6, boolean z7, Function1 function1);

    CancellationException x();
}
