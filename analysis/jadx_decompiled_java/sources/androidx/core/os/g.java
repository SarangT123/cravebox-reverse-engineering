package androidx.core.os;

import android.os.LocaleList;
import java.util.Locale;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class g {

    /* renamed from: b, reason: collision with root package name */
    private static final g f8048b = a(new Locale[0]);

    /* renamed from: a, reason: collision with root package name */
    private final h f8049a;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static class a {

        /* renamed from: a, reason: collision with root package name */
        private static final Locale[] f8050a = {new Locale("en", "XA"), new Locale("ar", "XB")};

        static Locale a(String str) {
            return Locale.forLanguageTag(str);
        }

        private static boolean b(Locale locale) {
            for (Locale locale2 : f8050a) {
                if (locale2.equals(locale)) {
                    return true;
                }
            }
            return false;
        }

        static boolean c(Locale locale, Locale locale2) {
            if (locale.equals(locale2)) {
                return true;
            }
            if (!locale.getLanguage().equals(locale2.getLanguage()) || b(locale) || b(locale2)) {
                return false;
            }
            String strA = androidx.core.text.a.a(locale);
            if (!strA.isEmpty()) {
                return strA.equals(androidx.core.text.a.a(locale2));
            }
            String country = locale.getCountry();
            return country.isEmpty() || country.equals(locale2.getCountry());
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static class b {
        static LocaleList a(Locale... localeArr) {
            return new LocaleList(localeArr);
        }

        static LocaleList b() {
            return LocaleList.getAdjustedDefault();
        }

        static LocaleList c() {
            return LocaleList.getDefault();
        }
    }

    private g(h hVar) {
        this.f8049a = hVar;
    }

    public static g a(Locale... localeArr) {
        return i(b.a(localeArr));
    }

    public static g b(String str) {
        if (str == null || str.isEmpty()) {
            return d();
        }
        String[] strArrSplit = str.split(",", -1);
        int length = strArrSplit.length;
        Locale[] localeArr = new Locale[length];
        for (int i6 = 0; i6 < length; i6++) {
            localeArr[i6] = a.a(strArrSplit[i6]);
        }
        return a(localeArr);
    }

    public static g d() {
        return f8048b;
    }

    public static g i(LocaleList localeList) {
        return new g(new i(localeList));
    }

    public Locale c(int i6) {
        return this.f8049a.get(i6);
    }

    public boolean e() {
        return this.f8049a.isEmpty();
    }

    public boolean equals(Object obj) {
        return (obj instanceof g) && this.f8049a.equals(((g) obj).f8049a);
    }

    public int f() {
        return this.f8049a.size();
    }

    public String g() {
        return this.f8049a.a();
    }

    public Object h() {
        return this.f8049a.b();
    }

    public int hashCode() {
        return this.f8049a.hashCode();
    }

    public String toString() {
        return this.f8049a.toString();
    }
}
