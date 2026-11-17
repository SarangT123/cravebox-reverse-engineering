package b2;

import Z1.C0460b;
import Z1.C0468j;
import android.app.PendingIntent;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class d0 extends AbstractC0671g implements DialogInterface.OnCancelListener {

    /* renamed from: n, reason: collision with root package name */
    protected volatile boolean f9453n;

    /* renamed from: o, reason: collision with root package name */
    protected final AtomicReference f9454o;

    /* renamed from: p, reason: collision with root package name */
    private final Handler f9455p;

    /* renamed from: q, reason: collision with root package name */
    protected final C0468j f9456q;

    d0(InterfaceC0672h interfaceC0672h, C0468j c0468j) {
        super(interfaceC0672h);
        this.f9454o = new AtomicReference(null);
        this.f9455p = new o2.h(Looper.getMainLooper());
        this.f9456q = c0468j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void l(C0460b c0460b, int i6) {
        this.f9454o.set(null);
        m(c0460b, i6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void o() {
        this.f9454o.set(null);
        n();
    }

    private static final int p(a0 a0Var) {
        if (a0Var == null) {
            return -1;
        }
        return a0Var.a();
    }

    @Override // b2.AbstractC0671g
    public final void e(int i6, int i7, Intent intent) {
        a0 a0Var = (a0) this.f9454o.get();
        if (i6 != 1) {
            if (i6 == 2) {
                int iG = this.f9456q.g(b());
                if (iG == 0) {
                    o();
                    return;
                } else {
                    if (a0Var == null) {
                        return;
                    }
                    if (a0Var.b().e() == 18 && iG == 18) {
                        return;
                    }
                }
            }
        } else if (i7 == -1) {
            o();
            return;
        } else if (i7 == 0) {
            if (a0Var != null) {
                l(new C0460b(intent != null ? intent.getIntExtra("<<ResolutionFailureErrorDetail>>", 13) : 13, null, a0Var.b().toString()), p(a0Var));
                return;
            }
            return;
        }
        if (a0Var != null) {
            l(a0Var.b(), a0Var.a());
        }
    }

    @Override // b2.AbstractC0671g
    public final void f(Bundle bundle) {
        super.f(bundle);
        if (bundle != null) {
            this.f9454o.set(bundle.getBoolean("resolving_error", false) ? new a0(new C0460b(bundle.getInt("failed_status"), (PendingIntent) bundle.getParcelable("failed_resolution")), bundle.getInt("failed_client_id", -1)) : null);
        }
    }

    @Override // b2.AbstractC0671g
    public final void i(Bundle bundle) {
        super.i(bundle);
        a0 a0Var = (a0) this.f9454o.get();
        if (a0Var == null) {
            return;
        }
        bundle.putBoolean("resolving_error", true);
        bundle.putInt("failed_client_id", a0Var.a());
        bundle.putInt("failed_status", a0Var.b().e());
        bundle.putParcelable("failed_resolution", a0Var.b().i());
    }

    @Override // b2.AbstractC0671g
    public void j() {
        super.j();
        this.f9453n = true;
    }

    @Override // b2.AbstractC0671g
    public void k() {
        super.k();
        this.f9453n = false;
    }

    protected abstract void m(C0460b c0460b, int i6);

    protected abstract void n();

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        l(new C0460b(13, null), p((a0) this.f9454o.get()));
    }

    public final void s(C0460b c0460b, int i6) {
        AtomicReference atomicReference;
        a0 a0Var = new a0(c0460b, i6);
        do {
            atomicReference = this.f9454o;
            if (com.facebook.jni.a.a(atomicReference, null, a0Var)) {
                this.f9455p.post(new c0(this, a0Var));
                return;
            }
        } while (atomicReference.get() == null);
    }
}
