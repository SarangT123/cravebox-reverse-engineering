package Z1;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.os.Build;
import android.os.RemoteException;
import android.os.StrictMode;
import android.util.Log;
import c2.AbstractC0733p;
import com.google.android.gms.dynamite.DynamiteModule;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: Z1.q, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0475q {

    /* renamed from: c, reason: collision with root package name */
    private static C0475q f6048c;

    /* renamed from: a, reason: collision with root package name */
    private final Context f6049a;

    /* renamed from: b, reason: collision with root package name */
    private volatile String f6050b;

    public C0475q(Context context) {
        this.f6049a = context.getApplicationContext();
    }

    public static C0475q a(Context context) {
        AbstractC0733p.l(context);
        synchronized (C0475q.class) {
            try {
                if (f6048c == null) {
                    I.a(context);
                    f6048c = new C0475q(context);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return f6048c;
    }

    /* JADX WARN: Code restructure failed: missing block: B:55:0x00c0, code lost:
    
        r5 = r9;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    static final boolean d(android.content.pm.PackageInfo r10, boolean r11) {
        /*
            Method dump skipped, instructions count: 235
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Z1.C0475q.d(android.content.pm.PackageInfo, boolean):boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v4, types: [android.os.StrictMode$ThreadPolicy] */
    /* JADX WARN: Type inference failed for: r8v6, types: [int] */
    private final T e(String str, boolean z6, boolean z7) throws PackageManager.NameNotFoundException {
        T tC;
        ApplicationInfo applicationInfo;
        if (str == null) {
            return T.c("null pkg");
        }
        if (str.equals(this.f6050b)) {
            return T.b();
        }
        G g6 = I.f5984a;
        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
        try {
            try {
                I.b();
            } finally {
                StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
            }
        } catch (RemoteException | DynamiteModule.LoadingException e6) {
            Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e6);
        }
        if (I.f5990g.i()) {
            P p6 = new P(null);
            p6.a(str);
            p6.b(AbstractC0471m.d(this.f6049a));
            p6.c(true);
            tC = I.c(p6.d());
        } else {
            threadPolicyAllowThreadDiskReads = Build.VERSION.SDK_INT;
            try {
                PackageInfo packageInfo = this.f6049a.getPackageManager().getPackageInfo(str, threadPolicyAllowThreadDiskReads >= 28 ? 134217792 : 64);
                boolean zD = AbstractC0471m.d(this.f6049a);
                if (packageInfo == null) {
                    tC = T.c("null pkg");
                } else {
                    Signature[] signatureArr = packageInfo.signatures;
                    if (signatureArr == null || signatureArr.length != 1) {
                        tC = T.c("single cert required");
                    } else {
                        E e7 = new E(packageInfo.signatures[0].toByteArray());
                        String str2 = packageInfo.packageName;
                        T tD = I.d(str2, e7, zD, false);
                        tC = (!tD.f6017a || (applicationInfo = packageInfo.applicationInfo) == null || (applicationInfo.flags & 2) == 0 || !I.d(str2, e7, false, true).f6017a) ? tD : T.c("debuggable release cert app rejected");
                    }
                }
            } catch (PackageManager.NameNotFoundException e8) {
                return T.d("no pkg ".concat(str), e8);
            }
        }
        if (tC.f6017a) {
            this.f6050b = str;
        }
        return tC;
    }

    private static D f(PackageInfo packageInfo, D... dArr) {
        Signature[] signatureArr = packageInfo.signatures;
        if (signatureArr != null) {
            if (signatureArr.length != 1) {
                Log.w("GoogleSignatureVerifier", "Package has more than one signature.");
                return null;
            }
            E e6 = new E(packageInfo.signatures[0].toByteArray());
            for (int i6 = 0; i6 < dArr.length; i6++) {
                if (dArr[i6].equals(e6)) {
                    return dArr[i6];
                }
            }
        }
        return null;
    }

    public boolean b(PackageInfo packageInfo) {
        if (packageInfo == null) {
            return false;
        }
        if (d(packageInfo, false)) {
            return true;
        }
        if (d(packageInfo, true)) {
            if (AbstractC0471m.d(this.f6049a)) {
                return true;
            }
            Log.w("GoogleSignatureVerifier", "Test-keys aren't accepted on this build.");
        }
        return false;
    }

    public boolean c(int i6) throws PackageManager.NameNotFoundException {
        T tC;
        int length;
        String[] packagesForUid = this.f6049a.getPackageManager().getPackagesForUid(i6);
        if (packagesForUid != null && (length = packagesForUid.length) != 0) {
            tC = null;
            int i7 = 0;
            while (true) {
                if (i7 >= length) {
                    AbstractC0733p.l(tC);
                    break;
                }
                tC = e(packagesForUid[i7], false, false);
                if (tC.f6017a) {
                    break;
                }
                i7++;
            }
        } else {
            tC = T.c("no pkgs");
        }
        tC.e();
        return tC.f6017a;
    }
}
