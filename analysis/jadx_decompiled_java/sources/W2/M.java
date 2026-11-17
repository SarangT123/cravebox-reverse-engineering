package W2;

import W2.N;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import com.facebook.react.uimanager.events.PointerEventHelper;
import java.util.Locale;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import s3.InterfaceC1894e;
import y2.AbstractC2127m;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class M implements N {

    /* renamed from: g, reason: collision with root package name */
    private static final Pattern f5127g = Pattern.compile("[^\\p{Alnum}]");

    /* renamed from: h, reason: collision with root package name */
    private static final String f5128h = Pattern.quote("/");

    /* renamed from: a, reason: collision with root package name */
    private final O f5129a;

    /* renamed from: b, reason: collision with root package name */
    private final Context f5130b;

    /* renamed from: c, reason: collision with root package name */
    private final String f5131c;

    /* renamed from: d, reason: collision with root package name */
    private final InterfaceC1894e f5132d;

    /* renamed from: e, reason: collision with root package name */
    private final H f5133e;

    /* renamed from: f, reason: collision with root package name */
    private N.a f5134f;

    public M(Context context, String str, InterfaceC1894e interfaceC1894e, H h6) {
        if (context == null) {
            throw new IllegalArgumentException("appContext must not be null");
        }
        if (str == null) {
            throw new IllegalArgumentException("appIdentifier must not be null");
        }
        this.f5130b = context;
        this.f5131c = str;
        this.f5132d = interfaceC1894e;
        this.f5133e = h6;
        this.f5129a = new O();
    }

    private synchronized String b(String str, SharedPreferences sharedPreferences) {
        String strE;
        strE = e(UUID.randomUUID().toString());
        T2.g.f().i("Created new Crashlytics installation ID: " + strE + " for FID: " + str);
        sharedPreferences.edit().putString("crashlytics.installation.id", strE).putString("firebase.installation.id", str).apply();
        return strE;
    }

    static String c() {
        return "SYN_" + UUID.randomUUID().toString();
    }

    private static String e(String str) {
        return f5127g.matcher(str).replaceAll(PointerEventHelper.POINTER_TYPE_UNKNOWN).toLowerCase(Locale.US);
    }

    static boolean k(String str) {
        return str != null && str.startsWith("SYN_");
    }

    private String l(SharedPreferences sharedPreferences) {
        return sharedPreferences.getString("crashlytics.installation.id", null);
    }

    private String m(String str) {
        return str.replaceAll(f5128h, PointerEventHelper.POINTER_TYPE_UNKNOWN);
    }

    private boolean n() {
        N.a aVar = this.f5134f;
        if (aVar != null) {
            return aVar.e() == null && this.f5133e.d();
        }
        return true;
    }

    @Override // W2.N
    public synchronized N.a a() {
        if (!n()) {
            return this.f5134f;
        }
        T2.g.f().i("Determining Crashlytics installation ID...");
        SharedPreferences sharedPreferencesQ = AbstractC0409j.q(this.f5130b);
        String string = sharedPreferencesQ.getString("firebase.installation.id", null);
        T2.g.f().i("Cached Firebase Installation ID: " + string);
        if (this.f5133e.d()) {
            L lD = d(false);
            T2.g.f().i("Fetched Firebase Installation ID: " + lD.b());
            if (lD.b() == null) {
                lD = new L(string == null ? c() : string, null);
            }
            if (Objects.equals(lD.b(), string)) {
                this.f5134f = N.a.a(l(sharedPreferencesQ), lD);
            } else {
                this.f5134f = N.a.a(b(lD.b(), sharedPreferencesQ), lD);
            }
        } else if (k(string)) {
            this.f5134f = N.a.b(l(sharedPreferencesQ));
        } else {
            this.f5134f = N.a.b(b(c(), sharedPreferencesQ));
        }
        T2.g.f().i("Install IDs: " + this.f5134f);
        return this.f5134f;
    }

    public L d(boolean z6) {
        String strB;
        X2.i.e();
        String str = null;
        if (z6) {
            try {
                strB = ((com.google.firebase.installations.f) AbstractC2127m.b(this.f5132d.a(false), 10000L, TimeUnit.MILLISECONDS)).b();
            } catch (Exception e6) {
                T2.g.f().l("Error getting Firebase authentication token.", e6);
            }
        } else {
            strB = null;
        }
        try {
            str = (String) AbstractC2127m.b(this.f5132d.getId(), 10000L, TimeUnit.MILLISECONDS);
        } catch (Exception e7) {
            T2.g.f().l("Error getting Firebase installation id.", e7);
        }
        return new L(str, strB);
    }

    public String f() {
        return this.f5131c;
    }

    public String g() {
        return this.f5129a.a(this.f5130b);
    }

    public String h() {
        return String.format(Locale.US, "%s/%s", m(Build.MANUFACTURER), m(Build.MODEL));
    }

    public String i() {
        return m(Build.VERSION.INCREMENTAL);
    }

    public String j() {
        return m(Build.VERSION.RELEASE);
    }
}
