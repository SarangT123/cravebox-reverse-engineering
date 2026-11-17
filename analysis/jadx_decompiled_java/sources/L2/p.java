package L2;

import Q2.t;
import android.content.Context;
import android.content.SharedPreferences;
import c2.AbstractC0733p;
import r3.InterfaceC1868b;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class p {

    /* renamed from: b, reason: collision with root package name */
    private static final M2.b f3002b = new M2.b(p.class.getSimpleName());

    /* renamed from: a, reason: collision with root package name */
    private t f3003a;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f3004a;

        static {
            int[] iArr = new int[b.values().length];
            f3004a = iArr;
            try {
                iArr[b.DEFAULT_APP_CHECK_TOKEN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f3004a[b.UNKNOWN_APP_CHECK_TOKEN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    enum b {
        DEFAULT_APP_CHECK_TOKEN,
        UNKNOWN_APP_CHECK_TOKEN
    }

    public p(final Context context, String str) {
        AbstractC0733p.l(context);
        AbstractC0733p.f(str);
        final String str2 = String.format("com.google.firebase.appcheck.store.%s", str);
        this.f3003a = new t(new InterfaceC1868b() { // from class: L2.o
            @Override // r3.InterfaceC1868b
            public final Object get() {
                return context.getSharedPreferences(str2, 0);
            }
        });
    }

    void b() {
        ((SharedPreferences) this.f3003a.get()).edit().remove("com.google.firebase.appcheck.APP_CHECK_TOKEN").remove("com.google.firebase.appcheck.TOKEN_TYPE").apply();
    }

    public I2.c c() {
        String string = ((SharedPreferences) this.f3003a.get()).getString("com.google.firebase.appcheck.TOKEN_TYPE", null);
        String string2 = ((SharedPreferences) this.f3003a.get()).getString("com.google.firebase.appcheck.APP_CHECK_TOKEN", null);
        if (string != null && string2 != null) {
            try {
                int i6 = a.f3004a[b.valueOf(string).ordinal()];
                if (i6 == 1) {
                    return L2.b.e(string2);
                }
                if (i6 == 2) {
                    return L2.b.d(string2);
                }
                f3002b.d("Reached unreachable section in #retrieveAppCheckToken()");
                return null;
            } catch (IllegalArgumentException e6) {
                f3002b.d("Failed to parse TokenType of stored token  with type [" + string + "] with exception: " + e6.getMessage());
                b();
            }
        }
        return null;
    }

    public void d(I2.c cVar) {
        if (cVar instanceof L2.b) {
            ((SharedPreferences) this.f3003a.get()).edit().putString("com.google.firebase.appcheck.APP_CHECK_TOKEN", ((L2.b) cVar).i()).putString("com.google.firebase.appcheck.TOKEN_TYPE", b.DEFAULT_APP_CHECK_TOKEN.name()).apply();
        } else {
            ((SharedPreferences) this.f3003a.get()).edit().putString("com.google.firebase.appcheck.APP_CHECK_TOKEN", cVar.b()).putString("com.google.firebase.appcheck.TOKEN_TYPE", b.UNKNOWN_APP_CHECK_TOKEN.name()).apply();
        }
    }
}
