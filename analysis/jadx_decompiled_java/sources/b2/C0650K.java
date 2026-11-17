package b2;

import Z1.C0460b;
import Z1.C0468j;
import android.app.Activity;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import java.util.concurrent.CancellationException;
import y2.AbstractC2124j;
import y2.C2125k;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: b2.K, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0650K extends d0 {

    /* renamed from: r, reason: collision with root package name */
    private C2125k f9407r;

    private C0650K(InterfaceC0672h interfaceC0672h) {
        super(interfaceC0672h, C0468j.n());
        this.f9407r = new C2125k();
        this.f9482m.a("GmsAvailabilityHelper", this);
    }

    public static C0650K t(Activity activity) {
        InterfaceC0672h interfaceC0672hC = AbstractC0671g.c(activity);
        C0650K c0650k = (C0650K) interfaceC0672hC.b("GmsAvailabilityHelper", C0650K.class);
        if (c0650k == null) {
            return new C0650K(interfaceC0672hC);
        }
        if (c0650k.f9407r.a().m()) {
            c0650k.f9407r = new C2125k();
        }
        return c0650k;
    }

    @Override // b2.AbstractC0671g
    public final void g() {
        super.g();
        this.f9407r.d(new CancellationException("Host activity was destroyed before Google Play services could be made available."));
    }

    @Override // b2.d0
    protected final void m(C0460b c0460b, int i6) {
        String strF = c0460b.f();
        if (strF == null) {
            strF = "Error connecting to Google Play services";
        }
        this.f9407r.b(new ApiException(new Status(c0460b, strF, c0460b.e())));
    }

    @Override // b2.d0
    protected final void n() {
        Activity activityC = this.f9482m.c();
        if (activityC == null) {
            this.f9407r.d(new ApiException(new Status(8)));
            return;
        }
        int iG = this.f9456q.g(activityC);
        if (iG == 0) {
            this.f9407r.e(null);
        } else {
            if (this.f9407r.a().m()) {
                return;
            }
            s(new C0460b(iG, null), 0);
        }
    }

    public final AbstractC2124j u() {
        return this.f9407r.a();
    }
}
