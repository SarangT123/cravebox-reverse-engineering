package o5;

import java.util.concurrent.CancellationException;
import kotlin.jvm.functions.Function1;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract /* synthetic */ class w0 {

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* synthetic */ class a extends kotlin.jvm.internal.k implements Function1 {
        a(Object obj) {
            super(1, obj, x0.class, "invoke", "invoke(Ljava/lang/Throwable;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object d(Object obj) {
            e((Throwable) obj);
            return S4.v.f4429a;
        }

        public final void e(Throwable th) {
            ((x0) this.receiver).w(th);
        }
    }

    public static final InterfaceC1793y a(t0 t0Var) {
        return new u0(t0Var);
    }

    public static /* synthetic */ InterfaceC1793y b(t0 t0Var, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            t0Var = null;
        }
        return v0.a(t0Var);
    }

    public static final void c(X4.i iVar, CancellationException cancellationException) {
        t0 t0Var = (t0) iVar.f(t0.f16820k);
        if (t0Var != null) {
            t0Var.i(cancellationException);
        }
    }

    public static /* synthetic */ void d(X4.i iVar, CancellationException cancellationException, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            cancellationException = null;
        }
        v0.c(iVar, cancellationException);
    }

    public static final void e(X4.i iVar) {
        t0 t0Var = (t0) iVar.f(t0.f16820k);
        if (t0Var != null) {
            v0.f(t0Var);
        }
    }

    public static final void f(t0 t0Var) {
        if (!t0Var.h()) {
            throw t0Var.x();
        }
    }

    public static final InterfaceC1752a0 g(t0 t0Var, boolean z6, x0 x0Var) {
        return t0Var instanceof y0 ? ((y0) t0Var).m0(z6, x0Var) : t0Var.t(x0Var.v(), z6, new a(x0Var));
    }

    public static /* synthetic */ InterfaceC1752a0 h(t0 t0Var, boolean z6, x0 x0Var, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            z6 = true;
        }
        return v0.g(t0Var, z6, x0Var);
    }
}
