package I5;

import H5.C;
import H5.E;
import H5.InterfaceC0346e;
import H5.r;
import H5.t;
import H5.u;
import H5.z;
import T4.AbstractC0384i;
import T4.AbstractC0390o;
import T4.D;
import W5.C0432h;
import W5.i;
import W5.j;
import W5.k;
import W5.v;
import com.facebook.react.uimanager.ViewDefaults;
import d5.AbstractC1418b;
import j5.d;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.Socket;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.m;
import m5.AbstractC1715h;
import m5.C1711d;
import m5.C1714g;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class c {

    /* renamed from: a, reason: collision with root package name */
    public static final byte[] f2525a;

    /* renamed from: b, reason: collision with root package name */
    public static final t f2526b = t.f2340n.i(new String[0]);

    /* renamed from: c, reason: collision with root package name */
    public static final E f2527c;

    /* renamed from: d, reason: collision with root package name */
    public static final C f2528d;

    /* renamed from: e, reason: collision with root package name */
    private static final v f2529e;

    /* renamed from: f, reason: collision with root package name */
    public static final TimeZone f2530f;

    /* renamed from: g, reason: collision with root package name */
    private static final C1714g f2531g;

    /* renamed from: h, reason: collision with root package name */
    public static final boolean f2532h;

    /* renamed from: i, reason: collision with root package name */
    public static final String f2533i;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class a implements r.c {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ r f2534a;

        a(r rVar) {
            this.f2534a = rVar;
        }

        @Override // H5.r.c
        public final r a(InterfaceC0346e it) {
            m.f(it, "it");
            return this.f2534a;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class b implements ThreadFactory {

        /* renamed from: m, reason: collision with root package name */
        final /* synthetic */ String f2535m;

        /* renamed from: n, reason: collision with root package name */
        final /* synthetic */ boolean f2536n;

        b(String str, boolean z6) {
            this.f2535m = str;
            this.f2536n = z6;
        }

        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable, this.f2535m);
            thread.setDaemon(this.f2536n);
            return thread;
        }
    }

    static {
        byte[] bArr = new byte[0];
        f2525a = bArr;
        f2527c = E.b.i(E.Companion, bArr, null, 1, null);
        f2528d = C.a.j(C.Companion, bArr, null, 0, 0, 7, null);
        v.a aVar = v.f5326p;
        k.a aVar2 = k.f5304p;
        f2529e = aVar.d(aVar2.e("efbbbf"), aVar2.e("feff"), aVar2.e("fffe"), aVar2.e("0000ffff"), aVar2.e("ffff0000"));
        TimeZone timeZone = TimeZone.getTimeZone("GMT");
        m.c(timeZone);
        f2530f = timeZone;
        f2531g = new C1714g("([0-9a-fA-F]*:[0-9a-fA-F:.]*)|([\\d.]+)");
        f2532h = false;
        String name = z.class.getName();
        m.e(name, "OkHttpClient::class.java.name");
        f2533i = AbstractC1715h.r0(AbstractC1715h.q0(name, "okhttp3."), "Client");
    }

    public static final int A(String indexOfNonWhitespace, int i6) {
        m.f(indexOfNonWhitespace, "$this$indexOfNonWhitespace");
        int length = indexOfNonWhitespace.length();
        while (i6 < length) {
            char cCharAt = indexOfNonWhitespace.charAt(i6);
            if (cCharAt != ' ' && cCharAt != '\t') {
                return i6;
            }
            i6++;
        }
        return indexOfNonWhitespace.length();
    }

    public static final String[] B(String[] intersect, String[] other, Comparator comparator) {
        m.f(intersect, "$this$intersect");
        m.f(other, "other");
        m.f(comparator, "comparator");
        ArrayList arrayList = new ArrayList();
        for (String str : intersect) {
            int length = other.length;
            int i6 = 0;
            while (true) {
                if (i6 >= length) {
                    break;
                }
                if (comparator.compare(str, other[i6]) == 0) {
                    arrayList.add(str);
                    break;
                }
                i6++;
            }
        }
        Object[] array = arrayList.toArray(new String[0]);
        if (array != null) {
            return (String[]) array;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
    }

    public static final boolean C(Q5.a isCivilized, File file) throws IOException {
        m.f(isCivilized, "$this$isCivilized");
        m.f(file, "file");
        W5.C cB = isCivilized.b(file);
        try {
            try {
                isCivilized.f(file);
                AbstractC1418b.a(cB, null);
                return true;
            } catch (IOException unused) {
                S4.v vVar = S4.v.f4429a;
                AbstractC1418b.a(cB, null);
                isCivilized.f(file);
                return false;
            }
        } finally {
        }
    }

    public static final boolean D(Socket isHealthy, j source) throws SocketException {
        m.f(isHealthy, "$this$isHealthy");
        m.f(source, "source");
        try {
            int soTimeout = isHealthy.getSoTimeout();
            try {
                isHealthy.setSoTimeout(1);
                return !source.p();
            } finally {
                isHealthy.setSoTimeout(soTimeout);
            }
        } catch (SocketTimeoutException unused) {
            return true;
        } catch (IOException unused2) {
            return false;
        }
    }

    public static final boolean E(String name) {
        m.f(name, "name");
        return AbstractC1715h.w(name, "Authorization", true) || AbstractC1715h.w(name, "Cookie", true) || AbstractC1715h.w(name, "Proxy-Authorization", true) || AbstractC1715h.w(name, "Set-Cookie", true);
    }

    public static final int F(char c6) {
        if ('0' <= c6 && '9' >= c6) {
            return c6 - '0';
        }
        if ('a' <= c6 && 'f' >= c6) {
            return c6 - 'W';
        }
        if ('A' <= c6 && 'F' >= c6) {
            return c6 - '7';
        }
        return -1;
    }

    public static final Charset G(j readBomAsCharset, Charset charset) {
        m.f(readBomAsCharset, "$this$readBomAsCharset");
        m.f(charset, "default");
        int iN = readBomAsCharset.N(f2529e);
        if (iN == -1) {
            return charset;
        }
        if (iN == 0) {
            Charset UTF_8 = StandardCharsets.UTF_8;
            m.e(UTF_8, "UTF_8");
            return UTF_8;
        }
        if (iN == 1) {
            Charset UTF_16BE = StandardCharsets.UTF_16BE;
            m.e(UTF_16BE, "UTF_16BE");
            return UTF_16BE;
        }
        if (iN == 2) {
            Charset UTF_16LE = StandardCharsets.UTF_16LE;
            m.e(UTF_16LE, "UTF_16LE");
            return UTF_16LE;
        }
        if (iN == 3) {
            return C1711d.f16503a.a();
        }
        if (iN == 4) {
            return C1711d.f16503a.b();
        }
        throw new AssertionError();
    }

    public static final int H(j readMedium) {
        m.f(readMedium, "$this$readMedium");
        return b(readMedium.readByte(), 255) | (b(readMedium.readByte(), 255) << 16) | (b(readMedium.readByte(), 255) << 8);
    }

    public static final int I(C0432h skipAll, byte b6) throws EOFException {
        m.f(skipAll, "$this$skipAll");
        int i6 = 0;
        while (!skipAll.p() && skipAll.Z(0L) == b6) {
            i6++;
            skipAll.readByte();
        }
        return i6;
    }

    public static final boolean J(W5.E skipAll, int i6, TimeUnit timeUnit) {
        m.f(skipAll, "$this$skipAll");
        m.f(timeUnit, "timeUnit");
        long jNanoTime = System.nanoTime();
        long jC = skipAll.timeout().e() ? skipAll.timeout().c() - jNanoTime : Long.MAX_VALUE;
        skipAll.timeout().d(Math.min(jC, timeUnit.toNanos(i6)) + jNanoTime);
        try {
            C0432h c0432h = new C0432h();
            while (skipAll.read(c0432h, 8192L) != -1) {
                c0432h.k();
            }
            if (jC == Long.MAX_VALUE) {
                skipAll.timeout().a();
                return true;
            }
            skipAll.timeout().d(jNanoTime + jC);
            return true;
        } catch (InterruptedIOException unused) {
            if (jC == Long.MAX_VALUE) {
                skipAll.timeout().a();
                return false;
            }
            skipAll.timeout().d(jNanoTime + jC);
            return false;
        } catch (Throwable th) {
            if (jC == Long.MAX_VALUE) {
                skipAll.timeout().a();
            } else {
                skipAll.timeout().d(jNanoTime + jC);
            }
            throw th;
        }
    }

    public static final ThreadFactory K(String name, boolean z6) {
        m.f(name, "name");
        return new b(name, z6);
    }

    public static final List L(t toHeaderList) {
        m.f(toHeaderList, "$this$toHeaderList");
        j5.c cVarL = d.l(0, toHeaderList.size());
        ArrayList arrayList = new ArrayList(AbstractC0390o.q(cVarL, 10));
        Iterator it = cVarL.iterator();
        while (it.hasNext()) {
            int iNextInt = ((D) it).nextInt();
            arrayList.add(new P5.b(toHeaderList.e(iNextInt), toHeaderList.l(iNextInt)));
        }
        return arrayList;
    }

    public static final t M(List toHeaders) {
        m.f(toHeaders, "$this$toHeaders");
        t.a aVar = new t.a();
        Iterator it = toHeaders.iterator();
        while (it.hasNext()) {
            P5.b bVar = (P5.b) it.next();
            aVar.c(bVar.a().G(), bVar.b().G());
        }
        return aVar.e();
    }

    public static final String N(int i6) {
        String hexString = Integer.toHexString(i6);
        m.e(hexString, "Integer.toHexString(this)");
        return hexString;
    }

    public static final String O(long j6) {
        String hexString = Long.toHexString(j6);
        m.e(hexString, "java.lang.Long.toHexString(this)");
        return hexString;
    }

    public static final String P(u toHostHeader, boolean z6) {
        String strH;
        m.f(toHostHeader, "$this$toHostHeader");
        if (AbstractC1715h.N(toHostHeader.h(), ":", false, 2, null)) {
            strH = '[' + toHostHeader.h() + ']';
        } else {
            strH = toHostHeader.h();
        }
        if (!z6 && toHostHeader.l() == u.f2344l.c(toHostHeader.p())) {
            return strH;
        }
        return strH + ':' + toHostHeader.l();
    }

    public static /* synthetic */ String Q(u uVar, boolean z6, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            z6 = false;
        }
        return P(uVar, z6);
    }

    public static final List R(List toImmutableList) {
        m.f(toImmutableList, "$this$toImmutableList");
        List listUnmodifiableList = Collections.unmodifiableList(AbstractC0390o.h0(toImmutableList));
        m.e(listUnmodifiableList, "Collections.unmodifiableList(toMutableList())");
        return listUnmodifiableList;
    }

    public static final Map S(Map toImmutableMap) {
        m.f(toImmutableMap, "$this$toImmutableMap");
        if (toImmutableMap.isEmpty()) {
            return T4.E.g();
        }
        Map mapUnmodifiableMap = Collections.unmodifiableMap(new LinkedHashMap(toImmutableMap));
        m.e(mapUnmodifiableMap, "Collections.unmodifiableMap(LinkedHashMap(this))");
        return mapUnmodifiableMap;
    }

    public static final long T(String toLongOrDefault, long j6) {
        m.f(toLongOrDefault, "$this$toLongOrDefault");
        try {
            return Long.parseLong(toLongOrDefault);
        } catch (NumberFormatException unused) {
            return j6;
        }
    }

    public static final int U(String str, int i6) throws NumberFormatException {
        if (str != null) {
            try {
                long j6 = Long.parseLong(str);
                if (j6 > ViewDefaults.NUMBER_OF_LINES) {
                    return ViewDefaults.NUMBER_OF_LINES;
                }
                if (j6 < 0) {
                    return 0;
                }
                return (int) j6;
            } catch (NumberFormatException unused) {
            }
        }
        return i6;
    }

    public static final String V(String trimSubstring, int i6, int i7) {
        m.f(trimSubstring, "$this$trimSubstring");
        int iW = w(trimSubstring, i6, i7);
        String strSubstring = trimSubstring.substring(iW, y(trimSubstring, iW, i7));
        m.e(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        return strSubstring;
    }

    public static /* synthetic */ String W(String str, int i6, int i7, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            i6 = 0;
        }
        if ((i8 & 2) != 0) {
            i7 = str.length();
        }
        return V(str, i6, i7);
    }

    public static final Throwable X(Exception withSuppressed, List suppressed) {
        m.f(withSuppressed, "$this$withSuppressed");
        m.f(suppressed, "suppressed");
        if (suppressed.size() > 1) {
            System.out.println(suppressed);
        }
        Iterator it = suppressed.iterator();
        while (it.hasNext()) {
            S4.a.a(withSuppressed, (Exception) it.next());
        }
        return withSuppressed;
    }

    public static final void Y(i writeMedium, int i6) {
        m.f(writeMedium, "$this$writeMedium");
        writeMedium.writeByte((i6 >>> 16) & 255);
        writeMedium.writeByte((i6 >>> 8) & 255);
        writeMedium.writeByte(i6 & 255);
    }

    public static final void a(List addIfAbsent, Object obj) {
        m.f(addIfAbsent, "$this$addIfAbsent");
        if (addIfAbsent.contains(obj)) {
            return;
        }
        addIfAbsent.add(obj);
    }

    public static final int b(byte b6, int i6) {
        return b6 & i6;
    }

    public static final int c(short s6, int i6) {
        return s6 & i6;
    }

    public static final long d(int i6, long j6) {
        return i6 & j6;
    }

    public static final r.c e(r asFactory) {
        m.f(asFactory, "$this$asFactory");
        return new a(asFactory);
    }

    public static final boolean f(String canParseAsIpAddress) {
        m.f(canParseAsIpAddress, "$this$canParseAsIpAddress");
        return f2531g.a(canParseAsIpAddress);
    }

    public static final boolean g(u canReuseConnectionFor, u other) {
        m.f(canReuseConnectionFor, "$this$canReuseConnectionFor");
        m.f(other, "other");
        return m.b(canReuseConnectionFor.h(), other.h()) && canReuseConnectionFor.l() == other.l() && m.b(canReuseConnectionFor.p(), other.p());
    }

    public static final int h(String name, long j6, TimeUnit timeUnit) {
        m.f(name, "name");
        if (!(j6 >= 0)) {
            throw new IllegalStateException((name + " < 0").toString());
        }
        if (!(timeUnit != null)) {
            throw new IllegalStateException("unit == null");
        }
        long millis = timeUnit.toMillis(j6);
        if (!(millis <= ((long) ViewDefaults.NUMBER_OF_LINES))) {
            throw new IllegalArgumentException((name + " too large.").toString());
        }
        if (millis != 0 || j6 <= 0) {
            return (int) millis;
        }
        throw new IllegalArgumentException((name + " too small.").toString());
    }

    public static final void i(long j6, long j7, long j8) {
        if ((j7 | j8) < 0 || j7 > j6 || j6 - j7 < j8) {
            throw new ArrayIndexOutOfBoundsException();
        }
    }

    public static final void j(Closeable closeQuietly) throws IOException {
        m.f(closeQuietly, "$this$closeQuietly");
        try {
            closeQuietly.close();
        } catch (RuntimeException e6) {
            throw e6;
        } catch (Exception unused) {
        }
    }

    public static final void k(Socket closeQuietly) throws IOException {
        m.f(closeQuietly, "$this$closeQuietly");
        try {
            closeQuietly.close();
        } catch (AssertionError e6) {
            throw e6;
        } catch (RuntimeException e7) {
            if (!m.b(e7.getMessage(), "bio == null")) {
                throw e7;
            }
        } catch (Exception unused) {
        }
    }

    public static final String[] l(String[] concat, String value) {
        m.f(concat, "$this$concat");
        m.f(value, "value");
        Object[] objArrCopyOf = Arrays.copyOf(concat, concat.length + 1);
        m.e(objArrCopyOf, "java.util.Arrays.copyOf(this, newSize)");
        String[] strArr = (String[]) objArrCopyOf;
        strArr[AbstractC0384i.w(strArr)] = value;
        return strArr;
    }

    public static final int m(String delimiterOffset, char c6, int i6, int i7) {
        m.f(delimiterOffset, "$this$delimiterOffset");
        while (i6 < i7) {
            if (delimiterOffset.charAt(i6) == c6) {
                return i6;
            }
            i6++;
        }
        return i7;
    }

    public static final int n(String delimiterOffset, String delimiters, int i6, int i7) {
        m.f(delimiterOffset, "$this$delimiterOffset");
        m.f(delimiters, "delimiters");
        while (i6 < i7) {
            if (AbstractC1715h.M(delimiters, delimiterOffset.charAt(i6), false, 2, null)) {
                return i6;
            }
            i6++;
        }
        return i7;
    }

    public static /* synthetic */ int o(String str, char c6, int i6, int i7, int i8, Object obj) {
        if ((i8 & 2) != 0) {
            i6 = 0;
        }
        if ((i8 & 4) != 0) {
            i7 = str.length();
        }
        return m(str, c6, i6, i7);
    }

    public static final boolean p(W5.E discard, int i6, TimeUnit timeUnit) {
        m.f(discard, "$this$discard");
        m.f(timeUnit, "timeUnit");
        try {
            return J(discard, i6, timeUnit);
        } catch (IOException unused) {
            return false;
        }
    }

    public static final String q(String format, Object... args) {
        m.f(format, "format");
        m.f(args, "args");
        kotlin.jvm.internal.D d6 = kotlin.jvm.internal.D.f16155a;
        Locale locale = Locale.US;
        Object[] objArrCopyOf = Arrays.copyOf(args, args.length);
        String str = String.format(locale, format, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
        m.e(str, "java.lang.String.format(locale, format, *args)");
        return str;
    }

    public static final boolean r(String[] hasIntersection, String[] strArr, Comparator comparator) {
        m.f(hasIntersection, "$this$hasIntersection");
        m.f(comparator, "comparator");
        if (hasIntersection.length != 0 && strArr != null && strArr.length != 0) {
            for (String str : hasIntersection) {
                for (String str2 : strArr) {
                    if (comparator.compare(str, str2) == 0) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static final long s(H5.D headersContentLength) {
        m.f(headersContentLength, "$this$headersContentLength");
        String strD = headersContentLength.Y().d("Content-Length");
        if (strD != null) {
            return T(strD, -1L);
        }
        return -1L;
    }

    public static final List t(Object... elements) {
        m.f(elements, "elements");
        Object[] objArr = (Object[]) elements.clone();
        List listUnmodifiableList = Collections.unmodifiableList(AbstractC0390o.k(Arrays.copyOf(objArr, objArr.length)));
        m.e(listUnmodifiableList, "Collections.unmodifiable…istOf(*elements.clone()))");
        return listUnmodifiableList;
    }

    public static final int u(String[] indexOf, String value, Comparator comparator) {
        m.f(indexOf, "$this$indexOf");
        m.f(value, "value");
        m.f(comparator, "comparator");
        int length = indexOf.length;
        for (int i6 = 0; i6 < length; i6++) {
            if (comparator.compare(indexOf[i6], value) == 0) {
                return i6;
            }
        }
        return -1;
    }

    public static final int v(String indexOfControlOrNonAscii) {
        m.f(indexOfControlOrNonAscii, "$this$indexOfControlOrNonAscii");
        int length = indexOfControlOrNonAscii.length();
        for (int i6 = 0; i6 < length; i6++) {
            char cCharAt = indexOfControlOrNonAscii.charAt(i6);
            if (m.g(cCharAt, 31) <= 0 || m.g(cCharAt, 127) >= 0) {
                return i6;
            }
        }
        return -1;
    }

    public static final int w(String indexOfFirstNonAsciiWhitespace, int i6, int i7) {
        m.f(indexOfFirstNonAsciiWhitespace, "$this$indexOfFirstNonAsciiWhitespace");
        while (i6 < i7) {
            char cCharAt = indexOfFirstNonAsciiWhitespace.charAt(i6);
            if (cCharAt != '\t' && cCharAt != '\n' && cCharAt != '\f' && cCharAt != '\r' && cCharAt != ' ') {
                return i6;
            }
            i6++;
        }
        return i7;
    }

    public static /* synthetic */ int x(String str, int i6, int i7, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            i6 = 0;
        }
        if ((i8 & 2) != 0) {
            i7 = str.length();
        }
        return w(str, i6, i7);
    }

    public static final int y(String indexOfLastNonAsciiWhitespace, int i6, int i7) {
        m.f(indexOfLastNonAsciiWhitespace, "$this$indexOfLastNonAsciiWhitespace");
        int i8 = i7 - 1;
        if (i8 >= i6) {
            while (true) {
                char cCharAt = indexOfLastNonAsciiWhitespace.charAt(i8);
                if (cCharAt != '\t' && cCharAt != '\n' && cCharAt != '\f' && cCharAt != '\r' && cCharAt != ' ') {
                    return i8 + 1;
                }
                if (i8 == i6) {
                    break;
                }
                i8--;
            }
        }
        return i6;
    }

    public static /* synthetic */ int z(String str, int i6, int i7, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            i6 = 0;
        }
        if ((i8 & 2) != 0) {
            i7 = str.length();
        }
        return y(str, i6, i7);
    }
}
