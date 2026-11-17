package w2;

import Z1.C0460b;
import android.accounts.Account;
import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.RemoteException;
import android.util.Log;
import c2.AbstractC0720c;
import c2.AbstractC0724g;
import c2.AbstractC0733p;
import c2.C0721d;
import c2.M;
import com.google.android.gms.common.api.c;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: w2.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C2019a extends AbstractC0724g implements v2.e {

    /* renamed from: M, reason: collision with root package name */
    public static final /* synthetic */ int f17648M = 0;

    /* renamed from: I, reason: collision with root package name */
    private final boolean f17649I;

    /* renamed from: J, reason: collision with root package name */
    private final C0721d f17650J;

    /* renamed from: K, reason: collision with root package name */
    private final Bundle f17651K;

    /* renamed from: L, reason: collision with root package name */
    private final Integer f17652L;

    public C2019a(Context context, Looper looper, boolean z6, C0721d c0721d, Bundle bundle, c.a aVar, c.b bVar) {
        super(context, looper, 44, c0721d, aVar, bVar);
        this.f17649I = true;
        this.f17650J = c0721d;
        this.f17651K = bundle;
        this.f17652L = c0721d.i();
    }

    public static Bundle m0(C0721d c0721d) {
        c0721d.h();
        Integer numI = c0721d.i();
        Bundle bundle = new Bundle();
        bundle.putParcelable("com.google.android.gms.signin.internal.clientRequestedAccount", c0721d.a());
        if (numI != null) {
            bundle.putInt("com.google.android.gms.common.internal.ClientSettings.sessionId", numI.intValue());
        }
        bundle.putBoolean("com.google.android.gms.signin.internal.offlineAccessRequested", false);
        bundle.putBoolean("com.google.android.gms.signin.internal.idTokenRequested", false);
        bundle.putString("com.google.android.gms.signin.internal.serverClientId", null);
        bundle.putBoolean("com.google.android.gms.signin.internal.usePromptModeForAuthCode", true);
        bundle.putBoolean("com.google.android.gms.signin.internal.forceCodeForRefreshToken", false);
        bundle.putString("com.google.android.gms.signin.internal.hostedDomain", null);
        bundle.putString("com.google.android.gms.signin.internal.logSessionId", null);
        bundle.putBoolean("com.google.android.gms.signin.internal.waitForAccessTokenRefresh", false);
        return bundle;
    }

    @Override // c2.AbstractC0720c
    protected final Bundle A() {
        if (!y().getPackageName().equals(this.f17650J.f())) {
            this.f17651K.putString("com.google.android.gms.signin.internal.realClientPackageName", this.f17650J.f());
        }
        return this.f17651K;
    }

    @Override // c2.AbstractC0720c
    protected final String E() {
        return "com.google.android.gms.signin.internal.ISignInService";
    }

    @Override // c2.AbstractC0720c
    protected final String F() {
        return "com.google.android.gms.signin.service.START";
    }

    @Override // v2.e
    public final void i(InterfaceC2024f interfaceC2024f) {
        AbstractC0733p.m(interfaceC2024f, "Expecting a valid ISignInCallbacks");
        try {
            Account accountC = this.f17650J.c();
            ((C2025g) D()).e0(new C2028j(1, new M(accountC, ((Integer) AbstractC0733p.l(this.f17652L)).intValue(), "<<default account>>".equals(accountC.name) ? W1.c.b(y()).c() : null)), interfaceC2024f);
        } catch (RemoteException e6) {
            Log.w("SignInClientImpl", "Remote service probably died when signIn is called");
            try {
                interfaceC2024f.o(new C2030l(1, new C0460b(8, null), null));
            } catch (RemoteException unused) {
                Log.wtf("SignInClientImpl", "ISignInCallbacks#onSignInComplete should be executed from the same process, unexpected RemoteException.", e6);
            }
        }
    }

    @Override // c2.AbstractC0720c, com.google.android.gms.common.api.a.f
    public final int l() {
        return 12451000;
    }

    @Override // c2.AbstractC0720c, com.google.android.gms.common.api.a.f
    public final boolean o() {
        return this.f17649I;
    }

    @Override // v2.e
    public final void p() {
        k(new AbstractC0720c.d(this));
    }

    @Override // c2.AbstractC0720c
    protected final /* synthetic */ IInterface s(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.signin.internal.ISignInService");
        return iInterfaceQueryLocalInterface instanceof C2025g ? (C2025g) iInterfaceQueryLocalInterface : new C2025g(iBinder);
    }
}
