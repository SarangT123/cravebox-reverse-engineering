package com.facebook.soloader;

import android.os.StrictMode;
import com.facebook.soloader.s;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class t {

    /* renamed from: a, reason: collision with root package name */
    private static final int f11092a = 3;

    /* renamed from: b, reason: collision with root package name */
    private static final int f11093b = 3;

    /* renamed from: d, reason: collision with root package name */
    private static volatile boolean f11095d = false;

    /* renamed from: e, reason: collision with root package name */
    private static byte[] f11096e = null;

    /* renamed from: f, reason: collision with root package name */
    private static List f11097f = null;

    /* renamed from: g, reason: collision with root package name */
    private static Map f11098g = null;

    /* renamed from: h, reason: collision with root package name */
    private static volatile boolean f11099h = false;

    /* renamed from: c, reason: collision with root package name */
    private static final int f11094c = 3 + 3;

    /* renamed from: i, reason: collision with root package name */
    private static final ReentrantReadWriteLock f11100i = new ReentrantReadWriteLock();

    /* renamed from: j, reason: collision with root package name */
    private static final HashSet f11101j = new a();

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class a extends HashSet {
        a() {
            add("libEGL.so");
            add("libGLESv2.so");
            add("libGLESv3.so");
            add("libOpenSLES.so");
            add("libandroid.so");
            add("libc.so");
            add("libdl.so");
            add("libjnigraphics.so");
            add("liblog.so");
            add("libm.so");
            add("libstdc++.so");
            add("libz.so");
        }
    }

    private static String[] a(String str) {
        if (f11095d) {
            return i(str);
        }
        if (!f11099h) {
            return null;
        }
        ReentrantReadWriteLock reentrantReadWriteLock = f11100i;
        reentrantReadWriteLock.readLock().lock();
        try {
            String[] strArrI = i(str);
            reentrantReadWriteLock.readLock().unlock();
            return strArrI;
        } catch (Throwable th) {
            f11100i.readLock().unlock();
            throw th;
        }
    }

    public static String[] b(String str, h hVar) {
        boolean z6 = SoLoader.f11038a;
        if (z6) {
            Api18TraceUtils.a("soloader.NativeDeps.getDependencies[", str, "]");
        }
        A1.b.b();
        try {
            try {
                try {
                    String[] strArrA = a(str);
                    if (strArrA != null) {
                        A1.b.a(null);
                        if (z6) {
                            Api18TraceUtils.b();
                        }
                        return strArrA;
                    }
                    String[] strArrA2 = s.a(hVar);
                    A1.b.a(null);
                    if (z6) {
                        Api18TraceUtils.b();
                    }
                    return strArrA2;
                } catch (Error | RuntimeException e6) {
                    throw e6;
                }
            } catch (s.a e7) {
                throw C.b(str, e7);
            }
        } catch (Throwable th) {
            A1.b.a(null);
            if (SoLoader.f11038a) {
                Api18TraceUtils.b();
            }
            throw th;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x003e, code lost:
    
        if (r2 == false) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0040, code lost:
    
        r6 = d(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0044, code lost:
    
        if (r6 != null) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0046, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0047, code lost:
    
        r0.add(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x004e, code lost:
    
        if (r0.isEmpty() == false) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0050, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x005d, code lost:
    
        return (java.lang.String[]) r0.toArray(new java.lang.String[r0.size()]);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static java.lang.String[] c(int r6, int r7) {
        /*
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            int r6 = r6 + r7
            int r7 = com.facebook.soloader.t.f11094c
            int r6 = r6 - r7
            r7 = 0
            r1 = r7
            r2 = r1
        Lc:
            byte[] r3 = com.facebook.soloader.t.f11096e
            int r4 = r3.length
            r5 = 0
            if (r6 >= r4) goto L3e
            r3 = r3[r6]
            r4 = 10
            if (r3 == r4) goto L3e
            r4 = 32
            if (r3 != r4) goto L2b
            if (r2 == 0) goto L3a
            java.lang.String r1 = d(r1)
            if (r1 != 0) goto L25
            return r5
        L25:
            r0.add(r1)
            r1 = r7
            r2 = r1
            goto L3a
        L2b:
            r2 = 48
            if (r3 < r2) goto L3d
            r2 = 57
            if (r3 <= r2) goto L34
            goto L3d
        L34:
            int r1 = r1 * 10
            int r3 = r3 + (-48)
            int r1 = r1 + r3
            r2 = 1
        L3a:
            int r6 = r6 + 1
            goto Lc
        L3d:
            return r5
        L3e:
            if (r2 == 0) goto L4a
            java.lang.String r6 = d(r1)
            if (r6 != 0) goto L47
            return r5
        L47:
            r0.add(r6)
        L4a:
            boolean r6 = r0.isEmpty()
            if (r6 == 0) goto L51
            return r5
        L51:
            int r6 = r0.size()
            java.lang.String[] r6 = new java.lang.String[r6]
            java.lang.Object[] r6 = r0.toArray(r6)
            java.lang.String[] r6 = (java.lang.String[]) r6
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.soloader.t.c(int, int):java.lang.String[]");
    }

    private static String d(int i6) {
        if (i6 >= f11097f.size()) {
            return null;
        }
        int iIntValue = ((Integer) f11097f.get(i6)).intValue();
        int i7 = iIntValue;
        while (true) {
            byte[] bArr = f11096e;
            if (i7 >= bArr.length || bArr[i7] <= 32) {
                break;
            }
            i7++;
        }
        int i8 = (i7 - iIntValue) + f11094c;
        char[] cArr = new char[i8];
        cArr[0] = 'l';
        cArr[1] = 'i';
        cArr[2] = 'b';
        for (int i9 = 0; i9 < i8 - f11094c; i9++) {
            cArr[f11092a + i9] = (char) f11096e[iIntValue + i9];
        }
        cArr[i8 - 3] = '.';
        cArr[i8 - 2] = 's';
        cArr[i8 - 1] = 'o';
        return new String(cArr);
    }

    private static int e(String str) {
        List list = (List) f11098g.get(Integer.valueOf(f(str)));
        if (list == null) {
            return -1;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            int iIntValue = ((Integer) it.next()).intValue();
            if (g(str, iIntValue)) {
                return iIntValue;
            }
        }
        return -1;
    }

    private static int f(String str) {
        int iCodePointAt = 5381;
        for (int i6 = f11092a; i6 < str.length() - f11093b; i6++) {
            iCodePointAt = str.codePointAt(i6) + (iCodePointAt << 5) + iCodePointAt;
        }
        return iCodePointAt;
    }

    private static boolean g(String str, int i6) {
        int i7;
        int i8 = f11092a;
        while (true) {
            int length = str.length();
            i7 = f11093b;
            if (i8 >= length - i7 || i6 >= f11096e.length || (str.codePointAt(i8) & 255) != f11096e[i6]) {
                break;
            }
            i8++;
            i6++;
        }
        return i8 == str.length() - i7;
    }

    public static void h(String str, h hVar, int i6, StrictMode.ThreadPolicy threadPolicy) {
        String[] strArrB = b(str, hVar);
        p.a("SoLoader", "Loading " + str + "'s dependencies: " + Arrays.toString(strArrB));
        for (String str2 : strArrB) {
            if (!str2.startsWith("/") && !f11101j.contains(str2)) {
                SoLoader.s(str2, i6, threadPolicy);
            }
        }
    }

    static String[] i(String str) {
        int iE;
        if (f11095d && str.length() > f11094c && (iE = e(str)) != -1) {
            return c(iE, str.length());
        }
        return null;
    }
}
