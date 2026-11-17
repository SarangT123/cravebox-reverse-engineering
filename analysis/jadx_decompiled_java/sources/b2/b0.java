package b2;

import android.app.Dialog;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class b0 extends AbstractC0647H {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ Dialog f9444a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ c0 f9445b;

    b0(c0 c0Var, Dialog dialog) {
        this.f9445b = c0Var;
        this.f9444a = dialog;
    }

    @Override // b2.AbstractC0647H
    public final void a() {
        this.f9445b.f9452n.o();
        if (this.f9444a.isShowing()) {
            this.f9444a.dismiss();
        }
    }
}
