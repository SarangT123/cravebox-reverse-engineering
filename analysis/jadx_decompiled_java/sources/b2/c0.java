package b2;

import Z1.C0460b;
import android.app.Dialog;
import android.app.PendingIntent;
import c2.AbstractC0733p;
import com.google.android.gms.common.api.GoogleApiActivity;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class c0 implements Runnable {

    /* renamed from: m, reason: collision with root package name */
    private final a0 f9451m;

    /* renamed from: n, reason: collision with root package name */
    final /* synthetic */ d0 f9452n;

    c0(d0 d0Var, a0 a0Var) {
        this.f9452n = d0Var;
        this.f9451m = a0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f9452n.f9453n) {
            C0460b c0460bB = this.f9451m.b();
            if (c0460bB.l()) {
                d0 d0Var = this.f9452n;
                d0Var.f9482m.startActivityForResult(GoogleApiActivity.a(d0Var.b(), (PendingIntent) AbstractC0733p.l(c0460bB.i()), this.f9451m.a(), false), 1);
                return;
            }
            d0 d0Var2 = this.f9452n;
            if (d0Var2.f9456q.b(d0Var2.b(), c0460bB.e(), null) != null) {
                d0 d0Var3 = this.f9452n;
                d0Var3.f9456q.x(d0Var3.b(), d0Var3.f9482m, c0460bB.e(), 2, this.f9452n);
                return;
            }
            if (c0460bB.e() != 18) {
                this.f9452n.l(c0460bB, this.f9451m.a());
                return;
            }
            d0 d0Var4 = this.f9452n;
            Dialog dialogS = d0Var4.f9456q.s(d0Var4.b(), d0Var4);
            d0 d0Var5 = this.f9452n;
            d0Var5.f9456q.t(d0Var5.b().getApplicationContext(), new b0(this, dialogS));
        }
    }
}
