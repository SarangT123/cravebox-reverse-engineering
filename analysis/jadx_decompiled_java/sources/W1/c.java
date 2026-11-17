package W1;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import c2.AbstractC0733p;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONException;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class c {

    /* renamed from: c, reason: collision with root package name */
    private static final Lock f5047c = new ReentrantLock();

    /* renamed from: d, reason: collision with root package name */
    private static c f5048d;

    /* renamed from: a, reason: collision with root package name */
    private final Lock f5049a = new ReentrantLock();

    /* renamed from: b, reason: collision with root package name */
    private final SharedPreferences f5050b;

    c(Context context) {
        this.f5050b = context.getSharedPreferences("com.google.android.gms.signin", 0);
    }

    public static c b(Context context) {
        AbstractC0733p.l(context);
        Lock lock = f5047c;
        lock.lock();
        try {
            if (f5048d == null) {
                f5048d = new c(context.getApplicationContext());
            }
            c cVar = f5048d;
            lock.unlock();
            return cVar;
        } catch (Throwable th) {
            f5047c.unlock();
            throw th;
        }
    }

    private static final String i(String str, String str2) {
        return str + ":" + str2;
    }

    public void a() {
        this.f5049a.lock();
        try {
            this.f5050b.edit().clear().apply();
        } finally {
            this.f5049a.unlock();
        }
    }

    public GoogleSignInAccount c() {
        String strG;
        String strG2 = g("defaultGoogleSignInAccount");
        if (!TextUtils.isEmpty(strG2) && (strG = g(i("googleSignInAccount", strG2))) != null) {
            try {
                return GoogleSignInAccount.t(strG);
            } catch (JSONException unused) {
            }
        }
        return null;
    }

    public GoogleSignInOptions d() {
        String strG;
        String strG2 = g("defaultGoogleSignInAccount");
        if (!TextUtils.isEmpty(strG2) && (strG = g(i("googleSignInOptions", strG2))) != null) {
            try {
                return GoogleSignInOptions.r(strG);
            } catch (JSONException unused) {
            }
        }
        return null;
    }

    public String e() {
        return g("refreshToken");
    }

    public void f(GoogleSignInAccount googleSignInAccount, GoogleSignInOptions googleSignInOptions) {
        AbstractC0733p.l(googleSignInAccount);
        AbstractC0733p.l(googleSignInOptions);
        h("defaultGoogleSignInAccount", googleSignInAccount.v());
        AbstractC0733p.l(googleSignInAccount);
        AbstractC0733p.l(googleSignInOptions);
        String strV = googleSignInAccount.v();
        h(i("googleSignInAccount", strV), googleSignInAccount.w());
        h(i("googleSignInOptions", strV), googleSignInOptions.x());
    }

    protected final String g(String str) {
        this.f5049a.lock();
        try {
            return this.f5050b.getString(str, null);
        } finally {
            this.f5049a.unlock();
        }
    }

    protected final void h(String str, String str2) {
        this.f5049a.lock();
        try {
            this.f5050b.edit().putString(str, str2).apply();
        } finally {
            this.f5049a.unlock();
        }
    }
}
