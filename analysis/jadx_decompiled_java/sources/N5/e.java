package N5;

import H5.D;
import H5.n;
import H5.t;
import H5.u;
import W5.C0432h;
import W5.k;
import java.io.EOFException;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.m;
import m5.AbstractC1715h;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class e {

    /* renamed from: a, reason: collision with root package name */
    private static final W5.k f3441a;

    /* renamed from: b, reason: collision with root package name */
    private static final W5.k f3442b;

    static {
        k.a aVar = W5.k.f5304p;
        f3441a = aVar.g("\"\\");
        f3442b = aVar.g("\t ,=");
    }

    public static final List a(t parseChallenges, String headerName) {
        m.f(parseChallenges, "$this$parseChallenges");
        m.f(headerName, "headerName");
        ArrayList arrayList = new ArrayList();
        int size = parseChallenges.size();
        for (int i6 = 0; i6 < size; i6++) {
            if (AbstractC1715h.w(headerName, parseChallenges.e(i6), true)) {
                try {
                    c(new C0432h().H(parseChallenges.l(i6)), arrayList);
                } catch (EOFException e6) {
                    R5.j.f4344c.g().k("Unable to parse challenge", 5, e6);
                }
            }
        }
        return arrayList;
    }

    public static final boolean b(D promisesBody) {
        m.f(promisesBody, "$this$promisesBody");
        if (m.b(promisesBody.p0().l(), "HEAD")) {
            return false;
        }
        int iF = promisesBody.F();
        return (((iF >= 100 && iF < 200) || iF == 204 || iF == 304) && I5.c.s(promisesBody) == -1 && !AbstractC1715h.w("chunked", D.W(promisesBody, "Transfer-Encoding", null, 2, null), true)) ? false : true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:59:0x0087, code lost:
    
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0087, code lost:
    
        continue;
     */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0092  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static final void c(W5.C0432h r7, java.util.List r8) throws java.io.EOFException {
        /*
            r0 = 0
        L1:
            r1 = r0
        L2:
            if (r1 != 0) goto Lf
            g(r7)
            java.lang.String r1 = e(r7)
            if (r1 != 0) goto Lf
            goto Lc9
        Lf:
            boolean r2 = g(r7)
            java.lang.String r3 = e(r7)
            if (r3 != 0) goto L2e
            boolean r7 = r7.p()
            if (r7 != 0) goto L21
            goto Lc9
        L21:
            H5.h r7 = new H5.h
            java.util.Map r0 = T4.E.g()
            r7.<init>(r1, r0)
            r8.add(r7)
            return
        L2e:
            r4 = 61
            byte r4 = (byte) r4
            int r5 = I5.c.I(r7, r4)
            boolean r6 = g(r7)
            if (r2 != 0) goto L6a
            if (r6 != 0) goto L43
            boolean r2 = r7.p()
            if (r2 == 0) goto L6a
        L43:
            H5.h r2 = new H5.h
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            r4.append(r3)
            java.lang.String r3 = "="
            java.lang.String r3 = m5.AbstractC1715h.z(r3, r5)
            r4.append(r3)
            java.lang.String r3 = r4.toString()
            java.util.Map r3 = java.util.Collections.singletonMap(r0, r3)
            java.lang.String r4 = "Collections.singletonMap…ek + \"=\".repeat(eqCount))"
            kotlin.jvm.internal.m.e(r3, r4)
            r2.<init>(r1, r3)
            r8.add(r2)
            goto L1
        L6a:
            java.util.LinkedHashMap r2 = new java.util.LinkedHashMap
            r2.<init>()
            int r6 = I5.c.I(r7, r4)
            int r5 = r5 + r6
        L74:
            if (r3 != 0) goto L85
            java.lang.String r3 = e(r7)
            boolean r5 = g(r7)
            if (r5 == 0) goto L81
            goto L87
        L81:
            int r5 = I5.c.I(r7, r4)
        L85:
            if (r5 != 0) goto L92
        L87:
            H5.h r4 = new H5.h
            r4.<init>(r1, r2)
            r8.add(r4)
            r1 = r3
            goto L2
        L92:
            r6 = 1
            if (r5 <= r6) goto L96
            goto Lc9
        L96:
            boolean r6 = g(r7)
            if (r6 == 0) goto L9d
            goto Lc9
        L9d:
            r6 = 34
            byte r6 = (byte) r6
            boolean r6 = h(r7, r6)
            if (r6 == 0) goto Lab
            java.lang.String r6 = d(r7)
            goto Laf
        Lab:
            java.lang.String r6 = e(r7)
        Laf:
            if (r6 == 0) goto Lc9
            java.lang.Object r3 = r2.put(r3, r6)
            java.lang.String r3 = (java.lang.String) r3
            if (r3 == 0) goto Lba
            goto Lc9
        Lba:
            boolean r3 = g(r7)
            if (r3 != 0) goto Lc7
            boolean r3 = r7.p()
            if (r3 != 0) goto Lc7
            goto Lc9
        Lc7:
            r3 = r0
            goto L74
        Lc9:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: N5.e.c(W5.h, java.util.List):void");
    }

    private static final String d(C0432h c0432h) throws EOFException {
        byte b6 = (byte) 34;
        if (!(c0432h.readByte() == b6)) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        C0432h c0432h2 = new C0432h();
        while (true) {
            long jI0 = c0432h.i0(f3441a);
            if (jI0 == -1) {
                return null;
            }
            if (c0432h.Z(jI0) == b6) {
                c0432h2.r(c0432h, jI0);
                c0432h.readByte();
                return c0432h2.c0();
            }
            if (c0432h.size() == jI0 + 1) {
                return null;
            }
            c0432h2.r(c0432h, jI0);
            c0432h.readByte();
            c0432h2.r(c0432h, 1L);
        }
    }

    private static final String e(C0432h c0432h) {
        long jI0 = c0432h.i0(f3442b);
        if (jI0 == -1) {
            jI0 = c0432h.size();
        }
        if (jI0 != 0) {
            return c0432h.B0(jI0);
        }
        return null;
    }

    public static final void f(n receiveHeaders, u url, t headers) {
        m.f(receiveHeaders, "$this$receiveHeaders");
        m.f(url, "url");
        m.f(headers, "headers");
        if (receiveHeaders == n.f2318a) {
            return;
        }
        List listE = H5.m.f2299n.e(url, headers);
        if (listE.isEmpty()) {
            return;
        }
        receiveHeaders.saveFromResponse(url, listE);
    }

    private static final boolean g(C0432h c0432h) throws EOFException {
        boolean z6 = false;
        while (!c0432h.p()) {
            byte bZ = c0432h.Z(0L);
            if (bZ == 9 || bZ == 32) {
                c0432h.readByte();
            } else {
                if (bZ != 44) {
                    break;
                }
                c0432h.readByte();
                z6 = true;
            }
        }
        return z6;
    }

    private static final boolean h(C0432h c0432h, byte b6) {
        return !c0432h.p() && c0432h.Z(0L) == b6;
    }
}
