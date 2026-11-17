package Z1;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.RemoteException;
import android.os.StrictMode;
import android.util.Log;
import c2.AbstractC0733p;
import c2.V;
import com.google.android.gms.dynamite.DynamiteModule;
import j2.BinderC1597b;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.concurrent.Callable;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
abstract class I {

    /* renamed from: g, reason: collision with root package name */
    static volatile V f5990g;

    /* renamed from: i, reason: collision with root package name */
    private static Context f5992i;

    /* renamed from: a, reason: collision with root package name */
    static final G f5984a = new x(D.e0("0\u0082\u0005È0\u0082\u0003° \u0003\u0002\u0001\u0002\u0002\u0014\u007f¢fú§p\u0085xb±"));

    /* renamed from: b, reason: collision with root package name */
    static final G f5985b = new y(D.e0("0\u0082\u0006\u00040\u0082\u0003ì \u0003\u0002\u0001\u0002\u0002\u0014QÕÛ\u0004÷XçB\u0086<"));

    /* renamed from: c, reason: collision with root package name */
    static final G f5986c = new z(D.e0("0\u0082\u0005È0\u0082\u0003° \u0003\u0002\u0001\u0002\u0002\u0014\u0010\u008ae\bsù/\u008eQí"));

    /* renamed from: d, reason: collision with root package name */
    static final G f5987d = new A(D.e0("0\u0082\u0006\u00040\u0082\u0003ì \u0003\u0002\u0001\u0002\u0002\u0014\u0003£²\u00ad×árÊkì"));

    /* renamed from: e, reason: collision with root package name */
    static final G f5988e = new B(D.e0("0\u0082\u0004C0\u0082\u0003+ \u0003\u0002\u0001\u0002\u0002\t\u0000Âà\u0087FdJ0\u008d0"));

    /* renamed from: f, reason: collision with root package name */
    static final G f5989f = new C(D.e0("0\u0082\u0004¨0\u0082\u0003\u0090 \u0003\u0002\u0001\u0002\u0002\t\u0000Õ\u0085¸l}ÓNõ0"));

    /* renamed from: h, reason: collision with root package name */
    private static final Object f5991h = new Object();

    static synchronized void a(Context context) {
        if (f5992i != null) {
            Log.w("GoogleCertificates", "GoogleCertificates has been initialized already");
        } else if (context != null) {
            f5992i = context.getApplicationContext();
        }
    }

    static void b() {
        if (f5990g != null) {
            return;
        }
        AbstractC0733p.l(f5992i);
        synchronized (f5991h) {
            try {
                if (f5990g == null) {
                    f5990g = c2.U.g(DynamiteModule.d(f5992i, DynamiteModule.f11413f, "com.google.android.gms.googlecertificates").c("com.google.android.gms.common.GoogleCertificatesImpl"));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    static T c(Q q6) {
        T tD;
        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
        try {
            AbstractC0733p.l(f5992i);
            try {
                b();
                AbstractC0733p.l(f5992i);
                J jB = q6.b(f5992i);
                try {
                    L lM = q6.a() ? f5990g.m(jB) : f5990g.Y(jB);
                    if (lM.a()) {
                        tD = T.f(lM.i(), lM.e());
                    } else {
                        String strD = lM.d();
                        PackageManager.NameNotFoundException nameNotFoundException = lM.f() == 4 ? new PackageManager.NameNotFoundException() : null;
                        if (strD == null) {
                            strD = "error checking package certificate";
                        }
                        tD = T.g(lM.i(), lM.f(), strD, nameNotFoundException);
                    }
                } catch (RemoteException e6) {
                    Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e6);
                    tD = T.d("module call", e6);
                }
            } catch (DynamiteModule.LoadingException e7) {
                Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e7);
                tD = T.d("module init: ".concat(String.valueOf(e7.getMessage())), e7);
            }
            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
            return tD;
        } catch (Throwable th) {
            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
            throw th;
        }
    }

    static T d(String str, D d6, boolean z6, boolean z7) {
        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
        try {
            return f(str, d6, z6, z7);
        } finally {
            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
        }
    }

    static /* synthetic */ String e(boolean z6, String str, D d6) throws NoSuchAlgorithmException {
        String str2 = (z6 || !f(str, d6, true, false).f6017a) ? "not allowed" : "debug cert rejected";
        MessageDigest messageDigestB = com.google.android.gms.common.util.a.b("SHA-256");
        AbstractC0733p.l(messageDigestB);
        return String.format("%s: pkg=%s, sha256=%s, atk=%s, ver=%s", str2, str, com.google.android.gms.common.util.j.a(messageDigestB.digest(d6.h())), Boolean.valueOf(z6), "12451000.false");
    }

    private static T f(final String str, final D d6, final boolean z6, boolean z7) {
        try {
            b();
            AbstractC0733p.l(f5992i);
            try {
                return f5990g.M(new N(str, d6, z6, z7), BinderC1597b.e0(f5992i.getPackageManager())) ? T.b() : new S(new Callable() { // from class: Z1.F
                    @Override // java.util.concurrent.Callable
                    public final /* synthetic */ Object call() {
                        return I.e(z6, str, d6);
                    }
                }, null);
            } catch (RemoteException e6) {
                Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e6);
                return T.d("module call", e6);
            }
        } catch (DynamiteModule.LoadingException e7) {
            Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e7);
            return T.d("module init: ".concat(String.valueOf(e7.getMessage())), e7);
        }
    }
}
