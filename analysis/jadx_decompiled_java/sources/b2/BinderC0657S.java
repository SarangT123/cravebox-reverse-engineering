package b2;

import Z1.C0460b;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import c2.AbstractC0733p;
import c2.C0721d;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.c;
import java.util.Set;
import w2.AbstractBinderC2022d;
import w2.C2030l;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: b2.S, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class BinderC0657S extends AbstractBinderC2022d implements c.a, c.b {

    /* renamed from: h, reason: collision with root package name */
    private static final a.AbstractC0209a f9423h = v2.d.f17573c;

    /* renamed from: a, reason: collision with root package name */
    private final Context f9424a;

    /* renamed from: b, reason: collision with root package name */
    private final Handler f9425b;

    /* renamed from: c, reason: collision with root package name */
    private final a.AbstractC0209a f9426c;

    /* renamed from: d, reason: collision with root package name */
    private final Set f9427d;

    /* renamed from: e, reason: collision with root package name */
    private final C0721d f9428e;

    /* renamed from: f, reason: collision with root package name */
    private v2.e f9429f;

    /* renamed from: g, reason: collision with root package name */
    private InterfaceC0656Q f9430g;

    public BinderC0657S(Context context, Handler handler, C0721d c0721d) {
        a.AbstractC0209a abstractC0209a = f9423h;
        this.f9424a = context;
        this.f9425b = handler;
        this.f9428e = (C0721d) AbstractC0733p.m(c0721d, "ClientSettings must not be null");
        this.f9427d = c0721d.g();
        this.f9426c = abstractC0209a;
    }

    static /* bridge */ /* synthetic */ void g0(BinderC0657S binderC0657S, C2030l c2030l) {
        C0460b c0460bD = c2030l.d();
        if (c0460bD.m()) {
            c2.O o6 = (c2.O) AbstractC0733p.l(c2030l.e());
            C0460b c0460bD2 = o6.d();
            if (!c0460bD2.m()) {
                String strValueOf = String.valueOf(c0460bD2);
                Log.wtf("SignInCoordinator", "Sign-in succeeded with resolve account failure: ".concat(strValueOf), new Exception());
                binderC0657S.f9430g.d(c0460bD2);
                binderC0657S.f9429f.g();
                return;
            }
            binderC0657S.f9430g.b(o6.e(), binderC0657S.f9427d);
        } else {
            binderC0657S.f9430g.d(c0460bD);
        }
        binderC0657S.f9429f.g();
    }

    @Override // b2.InterfaceC0675k
    public final void a(C0460b c0460b) {
        this.f9430g.d(c0460b);
    }

    @Override // b2.InterfaceC0668d
    public final void g(int i6) {
        this.f9430g.c(i6);
    }

    @Override // b2.InterfaceC0668d
    public final void h(Bundle bundle) {
        this.f9429f.i(this);
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [com.google.android.gms.common.api.a$f, v2.e] */
    public final void h0(InterfaceC0656Q interfaceC0656Q) {
        v2.e eVar = this.f9429f;
        if (eVar != null) {
            eVar.g();
        }
        this.f9428e.k(Integer.valueOf(System.identityHashCode(this)));
        a.AbstractC0209a abstractC0209a = this.f9426c;
        Context context = this.f9424a;
        Handler handler = this.f9425b;
        C0721d c0721d = this.f9428e;
        this.f9429f = abstractC0209a.b(context, handler.getLooper(), c0721d, c0721d.h(), this, this);
        this.f9430g = interfaceC0656Q;
        Set set = this.f9427d;
        if (set == null || set.isEmpty()) {
            this.f9425b.post(new RunnableC0654O(this));
        } else {
            this.f9429f.p();
        }
    }

    public final void i0() {
        v2.e eVar = this.f9429f;
        if (eVar != null) {
            eVar.g();
        }
    }

    @Override // w2.InterfaceC2024f
    public final void o(C2030l c2030l) {
        this.f9425b.post(new RunnableC0655P(this, c2030l));
    }
}
