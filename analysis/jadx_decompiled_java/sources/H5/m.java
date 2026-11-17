package H5;

import T4.AbstractC0390o;
import com.facebook.react.uimanager.events.PointerEventHelper;
import com.facebook.react.views.progressbar.ProgressBarContainerView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.jvm.internal.DefaultConstructorMarker;
import m5.AbstractC1715h;
import m5.C1714g;
import okhttp3.internal.publicsuffix.PublicSuffixDatabase;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class m {

    /* renamed from: a, reason: collision with root package name */
    private final String f2300a;

    /* renamed from: b, reason: collision with root package name */
    private final String f2301b;

    /* renamed from: c, reason: collision with root package name */
    private final long f2302c;

    /* renamed from: d, reason: collision with root package name */
    private final String f2303d;

    /* renamed from: e, reason: collision with root package name */
    private final String f2304e;

    /* renamed from: f, reason: collision with root package name */
    private final boolean f2305f;

    /* renamed from: g, reason: collision with root package name */
    private final boolean f2306g;

    /* renamed from: h, reason: collision with root package name */
    private final boolean f2307h;

    /* renamed from: i, reason: collision with root package name */
    private final boolean f2308i;

    /* renamed from: n, reason: collision with root package name */
    public static final b f2299n = new b(null);

    /* renamed from: j, reason: collision with root package name */
    private static final Pattern f2295j = Pattern.compile("(\\d{2,4})[^\\d]*");

    /* renamed from: k, reason: collision with root package name */
    private static final Pattern f2296k = Pattern.compile("(?i)(jan|feb|mar|apr|may|jun|jul|aug|sep|oct|nov|dec).*");

    /* renamed from: l, reason: collision with root package name */
    private static final Pattern f2297l = Pattern.compile("(\\d{1,2})[^\\d]*");

    /* renamed from: m, reason: collision with root package name */
    private static final Pattern f2298m = Pattern.compile("(\\d{1,2}):(\\d{1,2}):(\\d{1,2})[^\\d]*");

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        private String f2309a;

        /* renamed from: b, reason: collision with root package name */
        private String f2310b;

        /* renamed from: d, reason: collision with root package name */
        private String f2312d;

        /* renamed from: f, reason: collision with root package name */
        private boolean f2314f;

        /* renamed from: g, reason: collision with root package name */
        private boolean f2315g;

        /* renamed from: h, reason: collision with root package name */
        private boolean f2316h;

        /* renamed from: i, reason: collision with root package name */
        private boolean f2317i;

        /* renamed from: c, reason: collision with root package name */
        private long f2311c = 253402300799999L;

        /* renamed from: e, reason: collision with root package name */
        private String f2313e = "/";

        private final a c(String str, boolean z6) {
            String strE = I5.a.e(str);
            if (strE != null) {
                this.f2312d = strE;
                this.f2317i = z6;
                return this;
            }
            throw new IllegalArgumentException("unexpected domain: " + str);
        }

        public final m a() {
            String str = this.f2309a;
            if (str == null) {
                throw new NullPointerException("builder.name == null");
            }
            String str2 = this.f2310b;
            if (str2 == null) {
                throw new NullPointerException("builder.value == null");
            }
            long j6 = this.f2311c;
            String str3 = this.f2312d;
            if (str3 != null) {
                return new m(str, str2, j6, str3, this.f2313e, this.f2314f, this.f2315g, this.f2316h, this.f2317i, null);
            }
            throw new NullPointerException("builder.domain == null");
        }

        public final a b(String domain) {
            kotlin.jvm.internal.m.f(domain, "domain");
            return c(domain, false);
        }

        public final a d(String name) {
            kotlin.jvm.internal.m.f(name, "name");
            if (!kotlin.jvm.internal.m.b(AbstractC1715h.J0(name).toString(), name)) {
                throw new IllegalArgumentException("name is not trimmed");
            }
            this.f2309a = name;
            return this;
        }

        public final a e(String value) {
            kotlin.jvm.internal.m.f(value, "value");
            if (!kotlin.jvm.internal.m.b(AbstractC1715h.J0(value).toString(), value)) {
                throw new IllegalArgumentException("value is not trimmed");
            }
            this.f2310b = value;
            return this;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class b {
        private b() {
        }

        private final int a(String str, int i6, int i7, boolean z6) {
            while (i6 < i7) {
                char cCharAt = str.charAt(i6);
                if (((cCharAt < ' ' && cCharAt != '\t') || cCharAt >= 127 || ('0' <= cCharAt && '9' >= cCharAt) || (('a' <= cCharAt && 'z' >= cCharAt) || (('A' <= cCharAt && 'Z' >= cCharAt) || cCharAt == ':'))) == (!z6)) {
                    return i6;
                }
                i6++;
            }
            return i7;
        }

        private final boolean b(String str, String str2) {
            if (kotlin.jvm.internal.m.b(str, str2)) {
                return true;
            }
            return AbstractC1715h.v(str, str2, false, 2, null) && str.charAt((str.length() - str2.length()) - 1) == '.' && !I5.c.f(str);
        }

        private final String f(String str) {
            if (AbstractC1715h.v(str, ".", false, 2, null)) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            String strE = I5.a.e(AbstractC1715h.q0(str, "."));
            if (strE != null) {
                return strE;
            }
            throw new IllegalArgumentException();
        }

        private final long g(String str, int i6, int i7) throws NumberFormatException {
            int iA = a(str, i6, i7, false);
            Matcher matcher = m.f2298m.matcher(str);
            int i8 = -1;
            int i9 = -1;
            int i10 = -1;
            int iX = -1;
            int i11 = -1;
            int i12 = -1;
            while (iA < i7) {
                int iA2 = a(str, iA + 1, i7, true);
                matcher.region(iA, iA2);
                if (i9 == -1 && matcher.usePattern(m.f2298m).matches()) {
                    String strGroup = matcher.group(1);
                    kotlin.jvm.internal.m.e(strGroup, "matcher.group(1)");
                    i9 = Integer.parseInt(strGroup);
                    String strGroup2 = matcher.group(2);
                    kotlin.jvm.internal.m.e(strGroup2, "matcher.group(2)");
                    i11 = Integer.parseInt(strGroup2);
                    String strGroup3 = matcher.group(3);
                    kotlin.jvm.internal.m.e(strGroup3, "matcher.group(3)");
                    i12 = Integer.parseInt(strGroup3);
                } else if (i10 == -1 && matcher.usePattern(m.f2297l).matches()) {
                    String strGroup4 = matcher.group(1);
                    kotlin.jvm.internal.m.e(strGroup4, "matcher.group(1)");
                    i10 = Integer.parseInt(strGroup4);
                } else if (iX == -1 && matcher.usePattern(m.f2296k).matches()) {
                    String strGroup5 = matcher.group(1);
                    kotlin.jvm.internal.m.e(strGroup5, "matcher.group(1)");
                    Locale locale = Locale.US;
                    kotlin.jvm.internal.m.e(locale, "Locale.US");
                    if (strGroup5 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
                    }
                    String lowerCase = strGroup5.toLowerCase(locale);
                    kotlin.jvm.internal.m.e(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
                    String strPattern = m.f2296k.pattern();
                    kotlin.jvm.internal.m.e(strPattern, "MONTH_PATTERN.pattern()");
                    iX = AbstractC1715h.X(strPattern, lowerCase, 0, false, 6, null) / 4;
                } else if (i8 == -1 && matcher.usePattern(m.f2295j).matches()) {
                    String strGroup6 = matcher.group(1);
                    kotlin.jvm.internal.m.e(strGroup6, "matcher.group(1)");
                    i8 = Integer.parseInt(strGroup6);
                }
                iA = a(str, iA2 + 1, i7, false);
            }
            if (70 <= i8 && 99 >= i8) {
                i8 += 1900;
            }
            if (i8 >= 0 && 69 >= i8) {
                i8 += 2000;
            }
            if (!(i8 >= 1601)) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            if (!(iX != -1)) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            if (!(1 <= i10 && 31 >= i10)) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            if (!(i9 >= 0 && 23 >= i9)) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            if (!(i11 >= 0 && 59 >= i11)) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            if (!(i12 >= 0 && 59 >= i12)) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            GregorianCalendar gregorianCalendar = new GregorianCalendar(I5.c.f2530f);
            gregorianCalendar.setLenient(false);
            gregorianCalendar.set(1, i8);
            gregorianCalendar.set(2, iX - 1);
            gregorianCalendar.set(5, i10);
            gregorianCalendar.set(11, i9);
            gregorianCalendar.set(12, i11);
            gregorianCalendar.set(13, i12);
            gregorianCalendar.set(14, 0);
            return gregorianCalendar.getTimeInMillis();
        }

        private final long h(String str) throws NumberFormatException {
            try {
                long j6 = Long.parseLong(str);
                if (j6 <= 0) {
                    return Long.MIN_VALUE;
                }
                return j6;
            } catch (NumberFormatException e6) {
                if (new C1714g("-?\\d+").a(str)) {
                    return AbstractC1715h.H(str, "-", false, 2, null) ? Long.MIN_VALUE : Long.MAX_VALUE;
                }
                throw e6;
            }
        }

        public final m c(u url, String setCookie) {
            kotlin.jvm.internal.m.f(url, "url");
            kotlin.jvm.internal.m.f(setCookie, "setCookie");
            return d(System.currentTimeMillis(), url, setCookie);
        }

        public final m d(long j6, u url, String setCookie) throws NumberFormatException {
            long j7;
            kotlin.jvm.internal.m.f(url, "url");
            kotlin.jvm.internal.m.f(setCookie, "setCookie");
            int iO = I5.c.o(setCookie, ';', 0, 0, 6, null);
            int iO2 = I5.c.o(setCookie, '=', 0, iO, 2, null);
            m mVar = null;
            if (iO2 == iO) {
                return null;
            }
            String strW = I5.c.W(setCookie, 0, iO2, 1, null);
            if (strW.length() == 0 || I5.c.v(strW) != -1) {
                return null;
            }
            String strV = I5.c.V(setCookie, iO2 + 1, iO);
            if (I5.c.v(strV) != -1) {
                return null;
            }
            int i6 = iO + 1;
            int length = setCookie.length();
            String strF = null;
            String str = null;
            boolean z6 = false;
            boolean z7 = false;
            boolean z8 = false;
            boolean z9 = true;
            long jH = -1;
            long jG = 253402300799999L;
            while (i6 < length) {
                int iM = I5.c.m(setCookie, ';', i6, length);
                int iM2 = I5.c.m(setCookie, '=', i6, iM);
                String strV2 = I5.c.V(setCookie, i6, iM2);
                String strV3 = iM2 < iM ? I5.c.V(setCookie, iM2 + 1, iM) : PointerEventHelper.POINTER_TYPE_UNKNOWN;
                m mVar2 = mVar;
                if (AbstractC1715h.w(strV2, "expires", true)) {
                    try {
                        jG = g(strV3, 0, strV3.length());
                        z7 = true;
                    } catch (NumberFormatException | IllegalArgumentException unused) {
                    }
                } else if (AbstractC1715h.w(strV2, "max-age", true)) {
                    jH = h(strV3);
                    z7 = true;
                } else if (AbstractC1715h.w(strV2, "domain", true)) {
                    strF = f(strV3);
                    z9 = false;
                } else if (AbstractC1715h.w(strV2, "path", true)) {
                    str = strV3;
                } else if (AbstractC1715h.w(strV2, "secure", true)) {
                    z8 = true;
                } else if (AbstractC1715h.w(strV2, "httponly", true)) {
                    z6 = true;
                }
                i6 = iM + 1;
                mVar = mVar2;
            }
            m mVar3 = mVar;
            if (jH == Long.MIN_VALUE) {
                j7 = Long.MIN_VALUE;
            } else if (jH != -1) {
                long j8 = j6 + (jH <= 9223372036854775L ? jH * ProgressBarContainerView.MAX_PROGRESS : Long.MAX_VALUE);
                j7 = (j8 < j6 || j8 > 253402300799999L) ? 253402300799999L : j8;
            } else {
                j7 = jG;
            }
            String strH = url.h();
            if (strF == null) {
                strF = strH;
            } else if (!b(strH, strF)) {
                return mVar3;
            }
            if (strH.length() != strF.length() && PublicSuffixDatabase.f16853h.c().c(strF) == null) {
                return mVar3;
            }
            String strSubstring = "/";
            if (str == null || !AbstractC1715h.H(str, "/", false, 2, mVar3)) {
                String strD = url.d();
                int iC0 = AbstractC1715h.c0(strD, '/', 0, false, 6, null);
                if (iC0 != 0) {
                    if (strD == null) {
                        throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
                    }
                    strSubstring = strD.substring(0, iC0);
                    kotlin.jvm.internal.m.e(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                }
                str = strSubstring;
            }
            return new m(strW, strV, j7, strF, str, z8, z6, z7, z9, null);
        }

        public final List e(u url, t headers) {
            kotlin.jvm.internal.m.f(url, "url");
            kotlin.jvm.internal.m.f(headers, "headers");
            List listM = headers.m("Set-Cookie");
            int size = listM.size();
            ArrayList arrayList = null;
            for (int i6 = 0; i6 < size; i6++) {
                m mVarC = c(url, (String) listM.get(i6));
                if (mVarC != null) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(mVarC);
                }
            }
            if (arrayList == null) {
                return AbstractC0390o.i();
            }
            List listUnmodifiableList = Collections.unmodifiableList(arrayList);
            kotlin.jvm.internal.m.e(listUnmodifiableList, "Collections.unmodifiableList(cookies)");
            return listUnmodifiableList;
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private m(String str, String str2, long j6, String str3, String str4, boolean z6, boolean z7, boolean z8, boolean z9) {
        this.f2300a = str;
        this.f2301b = str2;
        this.f2302c = j6;
        this.f2303d = str3;
        this.f2304e = str4;
        this.f2305f = z6;
        this.f2306g = z7;
        this.f2307h = z8;
        this.f2308i = z9;
    }

    public final String a() {
        return this.f2300a;
    }

    public final String b() {
        return this.f2301b;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return kotlin.jvm.internal.m.b(mVar.f2300a, this.f2300a) && kotlin.jvm.internal.m.b(mVar.f2301b, this.f2301b) && mVar.f2302c == this.f2302c && kotlin.jvm.internal.m.b(mVar.f2303d, this.f2303d) && kotlin.jvm.internal.m.b(mVar.f2304e, this.f2304e) && mVar.f2305f == this.f2305f && mVar.f2306g == this.f2306g && mVar.f2307h == this.f2307h && mVar.f2308i == this.f2308i;
    }

    public final String g() {
        return this.f2300a;
    }

    public final String h(boolean z6) {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f2300a);
        sb.append('=');
        sb.append(this.f2301b);
        if (this.f2307h) {
            if (this.f2302c == Long.MIN_VALUE) {
                sb.append("; max-age=0");
            } else {
                sb.append("; expires=");
                sb.append(N5.c.b(new Date(this.f2302c)));
            }
        }
        if (!this.f2308i) {
            sb.append("; domain=");
            if (z6) {
                sb.append(".");
            }
            sb.append(this.f2303d);
        }
        sb.append("; path=");
        sb.append(this.f2304e);
        if (this.f2305f) {
            sb.append("; secure");
        }
        if (this.f2306g) {
            sb.append("; httponly");
        }
        String string = sb.toString();
        kotlin.jvm.internal.m.e(string, "toString()");
        return string;
    }

    public int hashCode() {
        return ((((((((((((((((527 + this.f2300a.hashCode()) * 31) + this.f2301b.hashCode()) * 31) + Long.hashCode(this.f2302c)) * 31) + this.f2303d.hashCode()) * 31) + this.f2304e.hashCode()) * 31) + Boolean.hashCode(this.f2305f)) * 31) + Boolean.hashCode(this.f2306g)) * 31) + Boolean.hashCode(this.f2307h)) * 31) + Boolean.hashCode(this.f2308i);
    }

    public final String i() {
        return this.f2301b;
    }

    public String toString() {
        return h(false);
    }

    public /* synthetic */ m(String str, String str2, long j6, String str3, String str4, boolean z6, boolean z7, boolean z8, boolean z9, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, j6, str3, str4, z6, z7, z8, z9);
    }
}
