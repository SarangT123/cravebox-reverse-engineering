package W1;

import android.content.Context;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class p {

    /* renamed from: d, reason: collision with root package name */
    private static p f5060d;

    /* renamed from: a, reason: collision with root package name */
    final c f5061a;

    /* renamed from: b, reason: collision with root package name */
    GoogleSignInAccount f5062b;

    /* renamed from: c, reason: collision with root package name */
    GoogleSignInOptions f5063c;

    private p(Context context) {
        c cVarB = c.b(context);
        this.f5061a = cVarB;
        this.f5062b = cVarB.c();
        this.f5063c = cVarB.d();
    }

    public static synchronized p a(Context context) {
        return d(context.getApplicationContext());
    }

    private static synchronized p d(Context context) {
        p pVar = f5060d;
        if (pVar != null) {
            return pVar;
        }
        p pVar2 = new p(context);
        f5060d = pVar2;
        return pVar2;
    }

    public final synchronized void b() {
        this.f5061a.a();
        this.f5062b = null;
        this.f5063c = null;
    }

    public final synchronized void c(GoogleSignInOptions googleSignInOptions, GoogleSignInAccount googleSignInAccount) {
        this.f5061a.f(googleSignInAccount, googleSignInOptions);
        this.f5062b = googleSignInAccount;
        this.f5063c = googleSignInOptions;
    }
}
