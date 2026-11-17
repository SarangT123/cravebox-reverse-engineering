package H5;

import T4.AbstractC0390o;
import W5.C0432h;
import com.facebook.imageutils.JfifUtil;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import com.facebook.react.uimanager.events.PointerEventHelper;
import j5.C1615a;
import java.io.EOFException;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import m5.AbstractC1715h;
import m5.C1714g;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class u {

    /* renamed from: a, reason: collision with root package name */
    private final boolean f2345a;

    /* renamed from: b, reason: collision with root package name */
    private final String f2346b;

    /* renamed from: c, reason: collision with root package name */
    private final String f2347c;

    /* renamed from: d, reason: collision with root package name */
    private final String f2348d;

    /* renamed from: e, reason: collision with root package name */
    private final String f2349e;

    /* renamed from: f, reason: collision with root package name */
    private final int f2350f;

    /* renamed from: g, reason: collision with root package name */
    private final List f2351g;

    /* renamed from: h, reason: collision with root package name */
    private final List f2352h;

    /* renamed from: i, reason: collision with root package name */
    private final String f2353i;

    /* renamed from: j, reason: collision with root package name */
    private final String f2354j;

    /* renamed from: l, reason: collision with root package name */
    public static final b f2344l = new b(null);

    /* renamed from: k, reason: collision with root package name */
    private static final char[] f2343k = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class a {

        /* renamed from: i, reason: collision with root package name */
        public static final C0052a f2355i = new C0052a(null);

        /* renamed from: a, reason: collision with root package name */
        private String f2356a;

        /* renamed from: d, reason: collision with root package name */
        private String f2359d;

        /* renamed from: f, reason: collision with root package name */
        private final List f2361f;

        /* renamed from: g, reason: collision with root package name */
        private List f2362g;

        /* renamed from: h, reason: collision with root package name */
        private String f2363h;

        /* renamed from: b, reason: collision with root package name */
        private String f2357b = PointerEventHelper.POINTER_TYPE_UNKNOWN;

        /* renamed from: c, reason: collision with root package name */
        private String f2358c = PointerEventHelper.POINTER_TYPE_UNKNOWN;

        /* renamed from: e, reason: collision with root package name */
        private int f2360e = -1;

        /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
        /* renamed from: H5.u$a$a, reason: collision with other inner class name */
        public static final class C0052a {
            private C0052a() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public final int e(String str, int i6, int i7) throws NumberFormatException {
                int i8;
                try {
                    i8 = Integer.parseInt(b.b(u.f2344l, str, i6, i7, PointerEventHelper.POINTER_TYPE_UNKNOWN, false, false, false, false, null, 248, null));
                } catch (NumberFormatException unused) {
                }
                if (1 <= i8 && 65535 >= i8) {
                    return i8;
                }
                return -1;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public final int f(String str, int i6, int i7) {
                while (i6 < i7) {
                    char cCharAt = str.charAt(i6);
                    if (cCharAt == ':') {
                        return i6;
                    }
                    if (cCharAt == '[') {
                        do {
                            i6++;
                            if (i6 < i7) {
                            }
                        } while (str.charAt(i6) != ']');
                    }
                    i6++;
                }
                return i7;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public final int g(String str, int i6, int i7) {
                if (i7 - i6 < 2) {
                    return -1;
                }
                char cCharAt = str.charAt(i6);
                if ((kotlin.jvm.internal.m.g(cCharAt, 97) >= 0 && kotlin.jvm.internal.m.g(cCharAt, 122) <= 0) || (kotlin.jvm.internal.m.g(cCharAt, 65) >= 0 && kotlin.jvm.internal.m.g(cCharAt, 90) <= 0)) {
                    while (true) {
                        i6++;
                        if (i6 >= i7) {
                            break;
                        }
                        char cCharAt2 = str.charAt(i6);
                        if ('a' > cCharAt2 || 'z' < cCharAt2) {
                            if ('A' > cCharAt2 || 'Z' < cCharAt2) {
                                if ('0' > cCharAt2 || '9' < cCharAt2) {
                                    if (cCharAt2 != '+' && cCharAt2 != '-' && cCharAt2 != '.') {
                                        if (cCharAt2 == ':') {
                                            return i6;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                return -1;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public final int h(String str, int i6, int i7) {
                int i8 = 0;
                while (i6 < i7) {
                    char cCharAt = str.charAt(i6);
                    if (cCharAt != '\\' && cCharAt != '/') {
                        break;
                    }
                    i8++;
                    i6++;
                }
                return i8;
            }

            public /* synthetic */ C0052a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        public a() {
            ArrayList arrayList = new ArrayList();
            this.f2361f = arrayList;
            arrayList.add(PointerEventHelper.POINTER_TYPE_UNKNOWN);
        }

        private final int b() {
            int i6 = this.f2360e;
            if (i6 != -1) {
                return i6;
            }
            b bVar = u.f2344l;
            String str = this.f2356a;
            kotlin.jvm.internal.m.c(str);
            return bVar.c(str);
        }

        private final boolean f(String str) {
            return kotlin.jvm.internal.m.b(str, ".") || AbstractC1715h.w(str, "%2e", true);
        }

        private final boolean g(String str) {
            return kotlin.jvm.internal.m.b(str, "..") || AbstractC1715h.w(str, "%2e.", true) || AbstractC1715h.w(str, ".%2e", true) || AbstractC1715h.w(str, "%2e%2e", true);
        }

        private final void j() {
            if (((String) this.f2361f.remove(r0.size() - 1)).length() != 0 || this.f2361f.isEmpty()) {
                this.f2361f.add(PointerEventHelper.POINTER_TYPE_UNKNOWN);
            } else {
                this.f2361f.set(r0.size() - 1, PointerEventHelper.POINTER_TYPE_UNKNOWN);
            }
        }

        private final void l(String str, int i6, int i7, boolean z6, boolean z7) {
            String strB = b.b(u.f2344l, str, i6, i7, " \"<>^`{}|/\\?#", z7, false, false, false, null, 240, null);
            if (f(strB)) {
                return;
            }
            if (g(strB)) {
                j();
                return;
            }
            if (((CharSequence) this.f2361f.get(r14.size() - 1)).length() == 0) {
                this.f2361f.set(r14.size() - 1, strB);
            } else {
                this.f2361f.add(strB);
            }
            if (z6) {
                this.f2361f.add(PointerEventHelper.POINTER_TYPE_UNKNOWN);
            }
        }

        private final void n(String str, int i6, int i7) {
            if (i6 == i7) {
                return;
            }
            char cCharAt = str.charAt(i6);
            if (cCharAt == '/' || cCharAt == '\\') {
                this.f2361f.clear();
                this.f2361f.add(PointerEventHelper.POINTER_TYPE_UNKNOWN);
                i6++;
            } else {
                List list = this.f2361f;
                list.set(list.size() - 1, PointerEventHelper.POINTER_TYPE_UNKNOWN);
            }
            int i8 = i6;
            while (i8 < i7) {
                int iN = I5.c.n(str, "/\\", i8, i7);
                boolean z6 = iN < i7;
                String str2 = str;
                l(str2, i8, iN, z6, true);
                if (z6) {
                    iN++;
                }
                i8 = iN;
                str = str2;
            }
        }

        public final u a() {
            ArrayList arrayList;
            String str = this.f2356a;
            if (str == null) {
                throw new IllegalStateException("scheme == null");
            }
            b bVar = u.f2344l;
            String strG = b.g(bVar, this.f2357b, 0, 0, false, 7, null);
            String strG2 = b.g(bVar, this.f2358c, 0, 0, false, 7, null);
            String str2 = this.f2359d;
            if (str2 == null) {
                throw new IllegalStateException("host == null");
            }
            int iB = b();
            List list = this.f2361f;
            ArrayList arrayList2 = new ArrayList(AbstractC0390o.q(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList2.add(b.g(u.f2344l, (String) it.next(), 0, 0, false, 7, null));
            }
            List<String> list2 = this.f2362g;
            if (list2 != null) {
                ArrayList arrayList3 = new ArrayList(AbstractC0390o.q(list2, 10));
                for (String str3 : list2) {
                    arrayList3.add(str3 != null ? b.g(u.f2344l, str3, 0, 0, true, 3, null) : null);
                }
                arrayList = arrayList3;
            } else {
                arrayList = null;
            }
            String str4 = this.f2363h;
            return new u(str, strG, strG2, str2, iB, arrayList2, arrayList, str4 != null ? b.g(u.f2344l, str4, 0, 0, false, 7, null) : null, toString());
        }

        public final a c(String str) {
            b bVar;
            String strB;
            this.f2362g = (str == null || (strB = b.b((bVar = u.f2344l), str, 0, 0, " \"'<>#", true, false, true, false, null, 211, null)) == null) ? null : bVar.i(strB);
            return this;
        }

        public final List d() {
            return this.f2361f;
        }

        public final a e(String host) {
            kotlin.jvm.internal.m.f(host, "host");
            String strE = I5.a.e(b.g(u.f2344l, host, 0, 0, false, 7, null));
            if (strE != null) {
                this.f2359d = strE;
                return this;
            }
            throw new IllegalArgumentException("unexpected host: " + host);
        }

        public final a h(u uVar, String str) throws NumberFormatException {
            int iN;
            int i6;
            String str2;
            boolean z6;
            int i7;
            String str3;
            char c6;
            int i8;
            boolean z7;
            int i9;
            boolean z8;
            char c7;
            String input = str;
            kotlin.jvm.internal.m.f(input, "input");
            int iX = I5.c.x(input, 0, 0, 3, null);
            int iZ = I5.c.z(input, iX, 0, 2, null);
            C0052a c0052a = f2355i;
            int iG = c0052a.g(input, iX, iZ);
            String str4 = "(this as java.lang.Strin…ing(startIndex, endIndex)";
            boolean z9 = true;
            char c8 = 65535;
            if (iG != -1) {
                if (AbstractC1715h.E(input, "https:", iX, true)) {
                    this.f2356a = "https";
                    iX += 6;
                } else {
                    if (!AbstractC1715h.E(input, "http:", iX, true)) {
                        StringBuilder sb = new StringBuilder();
                        sb.append("Expected URL scheme 'http' or 'https' but was '");
                        String strSubstring = input.substring(0, iG);
                        kotlin.jvm.internal.m.e(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                        sb.append(strSubstring);
                        sb.append("'");
                        throw new IllegalArgumentException(sb.toString());
                    }
                    this.f2356a = "http";
                    iX += 5;
                }
            } else {
                if (uVar == null) {
                    throw new IllegalArgumentException("Expected URL scheme 'http' or 'https' but no colon was found");
                }
                this.f2356a = uVar.p();
            }
            int iH = c0052a.h(input, iX, iZ);
            char c9 = '?';
            char c10 = '#';
            if (iH >= 2 || uVar == null || !kotlin.jvm.internal.m.b(uVar.p(), this.f2356a)) {
                int i10 = iX + iH;
                boolean z10 = false;
                boolean z11 = false;
                while (true) {
                    iN = I5.c.n(input, "@/\\?#", i10, iZ);
                    char cCharAt = iN != iZ ? input.charAt(iN) : c8;
                    if (cCharAt == c8 || cCharAt == c10 || cCharAt == '/' || cCharAt == '\\' || cCharAt == c9) {
                        break;
                    }
                    if (cCharAt != '@') {
                        z6 = z9;
                        i7 = iZ;
                        str3 = str4;
                        c6 = c8;
                    } else {
                        if (z10) {
                            z6 = z9;
                            i7 = iZ;
                            str3 = str4;
                            c6 = c8;
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(this.f2358c);
                            sb2.append("%40");
                            input = str;
                            i8 = iN;
                            sb2.append(b.b(u.f2344l, input, i10, iN, " \"':;<=>@[]^`{}|/\\?#", true, false, false, false, null, 240, null));
                            this.f2358c = sb2.toString();
                            z7 = z11;
                        } else {
                            int iM = I5.c.m(input, ':', i10, iN);
                            b bVar = u.f2344l;
                            z6 = z9;
                            str3 = str4;
                            c6 = c8;
                            i7 = iZ;
                            String strB = b.b(bVar, input, i10, iM, " \"':;<=>@[]^`{}|/\\?#", true, false, false, false, null, 240, null);
                            if (z11) {
                                strB = this.f2357b + "%40" + strB;
                            }
                            this.f2357b = strB;
                            if (iM != iN) {
                                i9 = iN;
                                this.f2358c = b.b(bVar, str, iM + 1, i9, " \"':;<=>@[]^`{}|/\\?#", true, false, false, false, null, 240, null);
                                z8 = z6;
                            } else {
                                i9 = iN;
                                z8 = z10;
                            }
                            input = str;
                            i8 = i9;
                            z10 = z8;
                            z7 = z6;
                        }
                        i10 = i8 + 1;
                        z11 = z7;
                    }
                    c8 = c6;
                    z9 = z6;
                    iZ = i7;
                    str4 = str3;
                    c9 = '?';
                    c10 = '#';
                }
                boolean z12 = z9;
                i6 = iZ;
                String str5 = str4;
                char c11 = c8;
                C0052a c0052a2 = f2355i;
                int iF = c0052a2.f(input, i10, iN);
                int i11 = iF + 1;
                if (i11 < iN) {
                    this.f2359d = I5.a.e(b.g(u.f2344l, input, i10, iF, false, 4, null));
                    int iE = c0052a2.e(input, i11, iN);
                    this.f2360e = iE;
                    if (!(iE != c11 ? z12 : false)) {
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append("Invalid URL port: \"");
                        String strSubstring2 = input.substring(i11, iN);
                        kotlin.jvm.internal.m.e(strSubstring2, str5);
                        sb3.append(strSubstring2);
                        sb3.append('\"');
                        throw new IllegalArgumentException(sb3.toString().toString());
                    }
                    str2 = str5;
                } else {
                    str2 = str5;
                    b bVar2 = u.f2344l;
                    this.f2359d = I5.a.e(b.g(bVar2, input, i10, iF, false, 4, null));
                    String str6 = this.f2356a;
                    kotlin.jvm.internal.m.c(str6);
                    this.f2360e = bVar2.c(str6);
                }
                if (!(this.f2359d != null ? z12 : false)) {
                    StringBuilder sb4 = new StringBuilder();
                    sb4.append("Invalid URL host: \"");
                    String strSubstring3 = input.substring(i10, iF);
                    kotlin.jvm.internal.m.e(strSubstring3, str2);
                    sb4.append(strSubstring3);
                    sb4.append('\"');
                    throw new IllegalArgumentException(sb4.toString().toString());
                }
                iX = iN;
            } else {
                this.f2357b = uVar.g();
                this.f2358c = uVar.c();
                this.f2359d = uVar.h();
                this.f2360e = uVar.l();
                this.f2361f.clear();
                this.f2361f.addAll(uVar.e());
                if (iX == iZ || input.charAt(iX) == '#') {
                    c(uVar.f());
                }
                i6 = iZ;
            }
            int i12 = i6;
            int iN2 = I5.c.n(input, "?#", iX, i12);
            n(input, iX, iN2);
            if (iN2 >= i12 || input.charAt(iN2) != '?') {
                c7 = '#';
            } else {
                c7 = '#';
                int iM2 = I5.c.m(input, '#', iN2, i12);
                b bVar3 = u.f2344l;
                this.f2362g = bVar3.i(b.b(bVar3, input, iN2 + 1, iM2, " \"'<>#", true, false, true, false, null, JfifUtil.MARKER_RST0, null));
                iN2 = iM2;
            }
            if (iN2 < i12 && input.charAt(iN2) == c7) {
                this.f2363h = b.b(u.f2344l, input, iN2 + 1, i12, PointerEventHelper.POINTER_TYPE_UNKNOWN, true, false, false, true, null, 176, null);
            }
            return this;
        }

        public final a i(String password) {
            kotlin.jvm.internal.m.f(password, "password");
            this.f2358c = b.b(u.f2344l, password, 0, 0, " \"':;<=>@[]^`{}|/\\?#", false, false, false, false, null, 251, null);
            return this;
        }

        public final a k(int i6) {
            if (1 <= i6 && 65535 >= i6) {
                this.f2360e = i6;
                return this;
            }
            throw new IllegalArgumentException(("unexpected port: " + i6).toString());
        }

        public final a m() {
            String str = this.f2359d;
            this.f2359d = str != null ? new C1714g("[\"<>^`{|}]").b(str, PointerEventHelper.POINTER_TYPE_UNKNOWN) : null;
            int size = this.f2361f.size();
            for (int i6 = 0; i6 < size; i6++) {
                List list = this.f2361f;
                list.set(i6, b.b(u.f2344l, (String) list.get(i6), 0, 0, "[]", true, true, false, false, null, 227, null));
            }
            List list2 = this.f2362g;
            if (list2 != null) {
                int size2 = list2.size();
                for (int i7 = 0; i7 < size2; i7++) {
                    String str2 = (String) list2.get(i7);
                    list2.set(i7, str2 != null ? b.b(u.f2344l, str2, 0, 0, "\\^`{|}", true, true, true, false, null, 195, null) : null);
                }
            }
            String str3 = this.f2363h;
            this.f2363h = str3 != null ? b.b(u.f2344l, str3, 0, 0, " \"#<>\\^`{|}", true, true, false, true, null, 163, null) : null;
            return this;
        }

        public final a o(String scheme) {
            kotlin.jvm.internal.m.f(scheme, "scheme");
            if (AbstractC1715h.w(scheme, "http", true)) {
                this.f2356a = "http";
                return this;
            }
            if (AbstractC1715h.w(scheme, "https", true)) {
                this.f2356a = "https";
                return this;
            }
            throw new IllegalArgumentException("unexpected scheme: " + scheme);
        }

        public final void p(String str) {
            this.f2363h = str;
        }

        public final void q(String str) {
            kotlin.jvm.internal.m.f(str, "<set-?>");
            this.f2358c = str;
        }

        public final void r(String str) {
            kotlin.jvm.internal.m.f(str, "<set-?>");
            this.f2357b = str;
        }

        public final void s(String str) {
            this.f2359d = str;
        }

        public final void t(int i6) {
            this.f2360e = i6;
        }

        /* JADX WARN: Removed duplicated region for block: B:29:0x0085  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public java.lang.String toString() {
            /*
                r6 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                java.lang.String r1 = r6.f2356a
                if (r1 == 0) goto L12
                r0.append(r1)
                java.lang.String r1 = "://"
                r0.append(r1)
                goto L17
            L12:
                java.lang.String r1 = "//"
                r0.append(r1)
            L17:
                java.lang.String r1 = r6.f2357b
                int r1 = r1.length()
                r2 = 58
                if (r1 <= 0) goto L22
                goto L2a
            L22:
                java.lang.String r1 = r6.f2358c
                int r1 = r1.length()
                if (r1 <= 0) goto L44
            L2a:
                java.lang.String r1 = r6.f2357b
                r0.append(r1)
                java.lang.String r1 = r6.f2358c
                int r1 = r1.length()
                if (r1 <= 0) goto L3f
                r0.append(r2)
                java.lang.String r1 = r6.f2358c
                r0.append(r1)
            L3f:
                r1 = 64
                r0.append(r1)
            L44:
                java.lang.String r1 = r6.f2359d
                if (r1 == 0) goto L69
                kotlin.jvm.internal.m.c(r1)
                r3 = 2
                r4 = 0
                r5 = 0
                boolean r1 = m5.AbstractC1715h.M(r1, r2, r5, r3, r4)
                if (r1 == 0) goto L64
                r1 = 91
                r0.append(r1)
                java.lang.String r1 = r6.f2359d
                r0.append(r1)
                r1 = 93
                r0.append(r1)
                goto L69
            L64:
                java.lang.String r1 = r6.f2359d
                r0.append(r1)
            L69:
                int r1 = r6.f2360e
                r3 = -1
                if (r1 != r3) goto L72
                java.lang.String r1 = r6.f2356a
                if (r1 == 0) goto L8b
            L72:
                int r1 = r6.b()
                java.lang.String r3 = r6.f2356a
                if (r3 == 0) goto L85
                H5.u$b r4 = H5.u.f2344l
                kotlin.jvm.internal.m.c(r3)
                int r3 = r4.c(r3)
                if (r1 == r3) goto L8b
            L85:
                r0.append(r2)
                r0.append(r1)
            L8b:
                H5.u$b r1 = H5.u.f2344l
                java.util.List r2 = r6.f2361f
                r1.h(r2, r0)
                java.util.List r2 = r6.f2362g
                if (r2 == 0) goto La3
                r2 = 63
                r0.append(r2)
                java.util.List r2 = r6.f2362g
                kotlin.jvm.internal.m.c(r2)
                r1.j(r2, r0)
            La3:
                java.lang.String r1 = r6.f2363h
                if (r1 == 0) goto Lb1
                r1 = 35
                r0.append(r1)
                java.lang.String r1 = r6.f2363h
                r0.append(r1)
            Lb1:
                java.lang.String r0 = r0.toString()
                java.lang.String r1 = "StringBuilder().apply(builderAction).toString()"
                kotlin.jvm.internal.m.e(r0, r1)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: H5.u.a.toString():java.lang.String");
        }

        public final void u(String str) {
            this.f2356a = str;
        }

        public final a v(String username) {
            kotlin.jvm.internal.m.f(username, "username");
            this.f2357b = b.b(u.f2344l, username, 0, 0, " \"':;<=>@[]^`{}|/\\?#", false, false, false, false, null, 251, null);
            return this;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class b {
        private b() {
        }

        public static /* synthetic */ String b(b bVar, String str, int i6, int i7, String str2, boolean z6, boolean z7, boolean z8, boolean z9, Charset charset, int i8, Object obj) {
            if ((i8 & 1) != 0) {
                i6 = 0;
            }
            if ((i8 & 2) != 0) {
                i7 = str.length();
            }
            if ((i8 & 8) != 0) {
                z6 = false;
            }
            if ((i8 & 16) != 0) {
                z7 = false;
            }
            if ((i8 & 32) != 0) {
                z8 = false;
            }
            if ((i8 & 64) != 0) {
                z9 = false;
            }
            if ((i8 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) != 0) {
                charset = null;
            }
            return bVar.a(str, i6, i7, str2, z6, z7, z8, z9, charset);
        }

        private final boolean e(String str, int i6, int i7) {
            int i8 = i6 + 2;
            return i8 < i7 && str.charAt(i6) == '%' && I5.c.F(str.charAt(i6 + 1)) != -1 && I5.c.F(str.charAt(i8)) != -1;
        }

        public static /* synthetic */ String g(b bVar, String str, int i6, int i7, boolean z6, int i8, Object obj) {
            if ((i8 & 1) != 0) {
                i6 = 0;
            }
            if ((i8 & 2) != 0) {
                i7 = str.length();
            }
            if ((i8 & 4) != 0) {
                z6 = false;
            }
            return bVar.f(str, i6, i7, z6);
        }

        private final void k(C0432h c0432h, String str, int i6, int i7, String str2, boolean z6, boolean z7, boolean z8, boolean z9, Charset charset) throws EOFException {
            int iCharCount = i6;
            C0432h c0432h2 = null;
            while (iCharCount < i7) {
                if (str == null) {
                    throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
                }
                int iCodePointAt = str.codePointAt(iCharCount);
                if (!z6 || (iCodePointAt != 9 && iCodePointAt != 10 && iCodePointAt != 12 && iCodePointAt != 13)) {
                    if (iCodePointAt == 43 && z8) {
                        c0432h.H(z6 ? "+" : "%2B");
                    } else {
                        if (iCodePointAt >= 32 && iCodePointAt != 127 && (iCodePointAt < 128 || z9)) {
                            if (!AbstractC1715h.M(str2, (char) iCodePointAt, false, 2, null) && (iCodePointAt != 37 || (z6 && (!z7 || e(str, iCharCount, i7))))) {
                                c0432h.T0(iCodePointAt);
                            }
                        }
                        if (c0432h2 == null) {
                            c0432h2 = new C0432h();
                        }
                        if (charset == null || kotlin.jvm.internal.m.b(charset, StandardCharsets.UTF_8)) {
                            c0432h2.T0(iCodePointAt);
                        } else {
                            c0432h2.P0(str, iCharCount, Character.charCount(iCodePointAt) + iCharCount, charset);
                        }
                        while (!c0432h2.p()) {
                            byte b6 = c0432h2.readByte();
                            c0432h.writeByte(37);
                            c0432h.writeByte(u.f2343k[((b6 & 255) >> 4) & 15]);
                            c0432h.writeByte(u.f2343k[b6 & 15]);
                        }
                    }
                }
                iCharCount += Character.charCount(iCodePointAt);
            }
        }

        private final void l(C0432h c0432h, String str, int i6, int i7, boolean z6) {
            int i8;
            while (i6 < i7) {
                if (str == null) {
                    throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
                }
                int iCodePointAt = str.codePointAt(i6);
                if (iCodePointAt == 37 && (i8 = i6 + 2) < i7) {
                    int iF = I5.c.F(str.charAt(i6 + 1));
                    int iF2 = I5.c.F(str.charAt(i8));
                    if (iF == -1 || iF2 == -1) {
                        c0432h.T0(iCodePointAt);
                        i6 += Character.charCount(iCodePointAt);
                    } else {
                        c0432h.writeByte((iF << 4) + iF2);
                        i6 = Character.charCount(iCodePointAt) + i8;
                    }
                } else if (iCodePointAt == 43 && z6) {
                    c0432h.writeByte(32);
                    i6++;
                } else {
                    c0432h.T0(iCodePointAt);
                    i6 += Character.charCount(iCodePointAt);
                }
            }
        }

        public final String a(String canonicalize, int i6, int i7, String encodeSet, boolean z6, boolean z7, boolean z8, boolean z9, Charset charset) throws EOFException {
            kotlin.jvm.internal.m.f(canonicalize, "$this$canonicalize");
            kotlin.jvm.internal.m.f(encodeSet, "encodeSet");
            int iCharCount = i6;
            while (iCharCount < i7) {
                int iCodePointAt = canonicalize.codePointAt(iCharCount);
                if (iCodePointAt < 32 || iCodePointAt == 127 || ((iCodePointAt >= 128 && !z9) || AbstractC1715h.M(encodeSet, (char) iCodePointAt, false, 2, null) || ((iCodePointAt == 37 && (!z6 || (z7 && !e(canonicalize, iCharCount, i7)))) || (iCodePointAt == 43 && z8)))) {
                    C0432h c0432h = new C0432h();
                    c0432h.S0(canonicalize, i6, iCharCount);
                    k(c0432h, canonicalize, iCharCount, i7, encodeSet, z6, z7, z8, z9, charset);
                    return c0432h.c0();
                }
                iCharCount += Character.charCount(iCodePointAt);
            }
            String strSubstring = canonicalize.substring(i6, i7);
            kotlin.jvm.internal.m.e(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            return strSubstring;
        }

        public final int c(String scheme) {
            kotlin.jvm.internal.m.f(scheme, "scheme");
            int iHashCode = scheme.hashCode();
            return iHashCode != 3213448 ? (iHashCode == 99617003 && scheme.equals("https")) ? 443 : -1 : scheme.equals("http") ? 80 : -1;
        }

        public final u d(String toHttpUrl) {
            kotlin.jvm.internal.m.f(toHttpUrl, "$this$toHttpUrl");
            return new a().h(null, toHttpUrl).a();
        }

        public final String f(String percentDecode, int i6, int i7, boolean z6) {
            kotlin.jvm.internal.m.f(percentDecode, "$this$percentDecode");
            for (int i8 = i6; i8 < i7; i8++) {
                char cCharAt = percentDecode.charAt(i8);
                if (cCharAt == '%' || (cCharAt == '+' && z6)) {
                    C0432h c0432h = new C0432h();
                    c0432h.S0(percentDecode, i6, i8);
                    l(c0432h, percentDecode, i8, i7, z6);
                    return c0432h.c0();
                }
            }
            String strSubstring = percentDecode.substring(i6, i7);
            kotlin.jvm.internal.m.e(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            return strSubstring;
        }

        public final void h(List toPathString, StringBuilder out) {
            kotlin.jvm.internal.m.f(toPathString, "$this$toPathString");
            kotlin.jvm.internal.m.f(out, "out");
            int size = toPathString.size();
            for (int i6 = 0; i6 < size; i6++) {
                out.append('/');
                out.append((String) toPathString.get(i6));
            }
        }

        public final List i(String toQueryNamesAndValues) {
            kotlin.jvm.internal.m.f(toQueryNamesAndValues, "$this$toQueryNamesAndValues");
            ArrayList arrayList = new ArrayList();
            int i6 = 0;
            while (i6 <= toQueryNamesAndValues.length()) {
                String str = toQueryNamesAndValues;
                int iW = AbstractC1715h.W(str, '&', i6, false, 4, null);
                if (iW == -1) {
                    iW = str.length();
                }
                int iW2 = AbstractC1715h.W(str, '=', i6, false, 4, null);
                if (iW2 == -1 || iW2 > iW) {
                    String strSubstring = str.substring(i6, iW);
                    kotlin.jvm.internal.m.e(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                    arrayList.add(strSubstring);
                    arrayList.add(null);
                } else {
                    String strSubstring2 = str.substring(i6, iW2);
                    kotlin.jvm.internal.m.e(strSubstring2, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                    arrayList.add(strSubstring2);
                    String strSubstring3 = str.substring(iW2 + 1, iW);
                    kotlin.jvm.internal.m.e(strSubstring3, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                    arrayList.add(strSubstring3);
                }
                i6 = iW + 1;
                toQueryNamesAndValues = str;
            }
            return arrayList;
        }

        public final void j(List toQueryString, StringBuilder out) {
            kotlin.jvm.internal.m.f(toQueryString, "$this$toQueryString");
            kotlin.jvm.internal.m.f(out, "out");
            C1615a c1615aK = j5.d.k(j5.d.l(0, toQueryString.size()), 2);
            int iC = c1615aK.c();
            int iD = c1615aK.d();
            int iE = c1615aK.e();
            if (iE >= 0) {
                if (iC > iD) {
                    return;
                }
            } else if (iC < iD) {
                return;
            }
            while (true) {
                String str = (String) toQueryString.get(iC);
                String str2 = (String) toQueryString.get(iC + 1);
                if (iC > 0) {
                    out.append('&');
                }
                out.append(str);
                if (str2 != null) {
                    out.append('=');
                    out.append(str2);
                }
                if (iC == iD) {
                    return;
                } else {
                    iC += iE;
                }
            }
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public u(String scheme, String username, String password, String host, int i6, List pathSegments, List list, String str, String url) {
        kotlin.jvm.internal.m.f(scheme, "scheme");
        kotlin.jvm.internal.m.f(username, "username");
        kotlin.jvm.internal.m.f(password, "password");
        kotlin.jvm.internal.m.f(host, "host");
        kotlin.jvm.internal.m.f(pathSegments, "pathSegments");
        kotlin.jvm.internal.m.f(url, "url");
        this.f2346b = scheme;
        this.f2347c = username;
        this.f2348d = password;
        this.f2349e = host;
        this.f2350f = i6;
        this.f2351g = pathSegments;
        this.f2352h = list;
        this.f2353i = str;
        this.f2354j = url;
        this.f2345a = kotlin.jvm.internal.m.b(scheme, "https");
    }

    public final String b() {
        if (this.f2353i == null) {
            return null;
        }
        int iW = AbstractC1715h.W(this.f2354j, '#', 0, false, 6, null) + 1;
        String str = this.f2354j;
        if (str == null) {
            throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
        }
        String strSubstring = str.substring(iW);
        kotlin.jvm.internal.m.e(strSubstring, "(this as java.lang.String).substring(startIndex)");
        return strSubstring;
    }

    public final String c() {
        if (this.f2348d.length() == 0) {
            return PointerEventHelper.POINTER_TYPE_UNKNOWN;
        }
        int iW = AbstractC1715h.W(this.f2354j, ':', this.f2346b.length() + 3, false, 4, null) + 1;
        int iW2 = AbstractC1715h.W(this.f2354j, '@', 0, false, 6, null);
        String str = this.f2354j;
        if (str == null) {
            throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
        }
        String strSubstring = str.substring(iW, iW2);
        kotlin.jvm.internal.m.e(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        return strSubstring;
    }

    public final String d() {
        int iW = AbstractC1715h.W(this.f2354j, '/', this.f2346b.length() + 3, false, 4, null);
        String str = this.f2354j;
        int iN = I5.c.n(str, "?#", iW, str.length());
        String str2 = this.f2354j;
        if (str2 == null) {
            throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
        }
        String strSubstring = str2.substring(iW, iN);
        kotlin.jvm.internal.m.e(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        return strSubstring;
    }

    public final List e() {
        int iW = AbstractC1715h.W(this.f2354j, '/', this.f2346b.length() + 3, false, 4, null);
        String str = this.f2354j;
        int iN = I5.c.n(str, "?#", iW, str.length());
        ArrayList arrayList = new ArrayList();
        while (iW < iN) {
            int i6 = iW + 1;
            int iM = I5.c.m(this.f2354j, '/', i6, iN);
            String str2 = this.f2354j;
            if (str2 == null) {
                throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
            }
            String strSubstring = str2.substring(i6, iM);
            kotlin.jvm.internal.m.e(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            arrayList.add(strSubstring);
            iW = iM;
        }
        return arrayList;
    }

    public boolean equals(Object obj) {
        return (obj instanceof u) && kotlin.jvm.internal.m.b(((u) obj).f2354j, this.f2354j);
    }

    public final String f() {
        if (this.f2352h == null) {
            return null;
        }
        int iW = AbstractC1715h.W(this.f2354j, '?', 0, false, 6, null) + 1;
        String str = this.f2354j;
        int iM = I5.c.m(str, '#', iW, str.length());
        String str2 = this.f2354j;
        if (str2 == null) {
            throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
        }
        String strSubstring = str2.substring(iW, iM);
        kotlin.jvm.internal.m.e(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        return strSubstring;
    }

    public final String g() {
        if (this.f2347c.length() == 0) {
            return PointerEventHelper.POINTER_TYPE_UNKNOWN;
        }
        int length = this.f2346b.length() + 3;
        String str = this.f2354j;
        int iN = I5.c.n(str, ":@", length, str.length());
        String str2 = this.f2354j;
        if (str2 == null) {
            throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
        }
        String strSubstring = str2.substring(length, iN);
        kotlin.jvm.internal.m.e(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        return strSubstring;
    }

    public final String h() {
        return this.f2349e;
    }

    public int hashCode() {
        return this.f2354j.hashCode();
    }

    public final boolean i() {
        return this.f2345a;
    }

    public final a j() {
        a aVar = new a();
        aVar.u(this.f2346b);
        aVar.r(g());
        aVar.q(c());
        aVar.s(this.f2349e);
        aVar.t(this.f2350f != f2344l.c(this.f2346b) ? this.f2350f : -1);
        aVar.d().clear();
        aVar.d().addAll(e());
        aVar.c(f());
        aVar.p(b());
        return aVar;
    }

    public final a k(String link) {
        kotlin.jvm.internal.m.f(link, "link");
        try {
            return new a().h(this, link);
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    public final int l() {
        return this.f2350f;
    }

    public final String m() {
        if (this.f2352h == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        f2344l.j(this.f2352h, sb);
        return sb.toString();
    }

    public final String n() {
        a aVarK = k("/...");
        kotlin.jvm.internal.m.c(aVarK);
        return aVarK.v(PointerEventHelper.POINTER_TYPE_UNKNOWN).i(PointerEventHelper.POINTER_TYPE_UNKNOWN).a().toString();
    }

    public final u o(String link) {
        kotlin.jvm.internal.m.f(link, "link");
        a aVarK = k(link);
        if (aVarK != null) {
            return aVarK.a();
        }
        return null;
    }

    public final String p() {
        return this.f2346b;
    }

    public final URI q() {
        String string = j().m().toString();
        try {
            return new URI(string);
        } catch (URISyntaxException e6) {
            try {
                URI uriCreate = URI.create(new C1714g("[\\u0000-\\u001F\\u007F-\\u009F\\p{javaWhitespace}]").b(string, PointerEventHelper.POINTER_TYPE_UNKNOWN));
                kotlin.jvm.internal.m.e(uriCreate, "try {\n        val stripp…e) // Unexpected!\n      }");
                return uriCreate;
            } catch (Exception unused) {
                throw new RuntimeException(e6);
            }
        }
    }

    public final URL r() {
        try {
            return new URL(this.f2354j);
        } catch (MalformedURLException e6) {
            throw new RuntimeException(e6);
        }
    }

    public String toString() {
        return this.f2354j;
    }
}
