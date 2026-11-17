package Q3;

import a4.AbstractC0512d;
import a4.AbstractC0513e;
import a4.C0511c;
import java.io.Serializable;
import java.security.PrivateKey;
import java.security.cert.X509Certificate;
import java.security.interfaces.RSAPublicKey;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class l extends d {

    /* renamed from: A, reason: collision with root package name */
    private final C0511c f4136A;

    /* renamed from: B, reason: collision with root package name */
    private final C0511c f4137B;

    /* renamed from: C, reason: collision with root package name */
    private final C0511c f4138C;

    /* renamed from: D, reason: collision with root package name */
    private final C0511c f4139D;

    /* renamed from: E, reason: collision with root package name */
    private final C0511c f4140E;

    /* renamed from: F, reason: collision with root package name */
    private final C0511c f4141F;

    /* renamed from: G, reason: collision with root package name */
    private final C0511c f4142G;

    /* renamed from: H, reason: collision with root package name */
    private final C0511c f4143H;

    /* renamed from: I, reason: collision with root package name */
    private final List f4144I;

    /* renamed from: J, reason: collision with root package name */
    private final PrivateKey f4145J;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static class a implements Serializable {

        /* renamed from: m, reason: collision with root package name */
        private final C0511c f4146m;

        /* renamed from: n, reason: collision with root package name */
        private final C0511c f4147n;

        /* renamed from: o, reason: collision with root package name */
        private final C0511c f4148o;

        public a(C0511c c0511c, C0511c c0511c2, C0511c c0511c3) {
            if (c0511c == null) {
                throw new IllegalArgumentException("The prime factor must not be null");
            }
            this.f4146m = c0511c;
            if (c0511c2 == null) {
                throw new IllegalArgumentException("The factor CRT exponent must not be null");
            }
            this.f4147n = c0511c2;
            if (c0511c3 == null) {
                throw new IllegalArgumentException("The factor CRT coefficient must not be null");
            }
            this.f4148o = c0511c3;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00e4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public l(a4.C0511c r17, a4.C0511c r18, a4.C0511c r19, a4.C0511c r20, a4.C0511c r21, a4.C0511c r22, a4.C0511c r23, a4.C0511c r24, java.util.List r25, java.security.PrivateKey r26, Q3.h r27, java.util.Set r28, L3.a r29, java.lang.String r30, java.net.URI r31, a4.C0511c r32, a4.C0511c r33, java.util.List r34, java.util.Date r35, java.util.Date r36, java.util.Date r37, java.security.KeyStore r38) {
        /*
            Method dump skipped, instructions count: 252
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Q3.l.<init>(a4.c, a4.c, a4.c, a4.c, a4.c, a4.c, a4.c, a4.c, java.util.List, java.security.PrivateKey, Q3.h, java.util.Set, L3.a, java.lang.String, java.net.URI, a4.c, a4.c, java.util.List, java.util.Date, java.util.Date, java.util.Date, java.security.KeyStore):void");
    }

    public static l f(Map map) throws ParseException {
        ArrayList arrayList;
        List listD;
        if (!g.f4120p.equals(e.f(map))) {
            throw new ParseException("The key type \"kty\" must be RSA", 0);
        }
        C0511c c0511cA = AbstractC0513e.a(map, "n");
        C0511c c0511cA2 = AbstractC0513e.a(map, "e");
        C0511c c0511cA3 = AbstractC0513e.a(map, "d");
        C0511c c0511cA4 = AbstractC0513e.a(map, "p");
        C0511c c0511cA5 = AbstractC0513e.a(map, "q");
        C0511c c0511cA6 = AbstractC0513e.a(map, "dp");
        C0511c c0511cA7 = AbstractC0513e.a(map, "dq");
        C0511c c0511cA8 = AbstractC0513e.a(map, "qi");
        if (!map.containsKey("oth") || (listD = AbstractC0513e.d(map, "oth")) == null) {
            arrayList = null;
        } else {
            arrayList = new ArrayList(listD.size());
            for (Object obj : listD) {
                if (obj instanceof Map) {
                    Map map2 = (Map) obj;
                    try {
                        arrayList.add(new a(AbstractC0513e.a(map2, "r"), AbstractC0513e.a(map2, "dq"), AbstractC0513e.a(map2, "t")));
                    } catch (IllegalArgumentException e6) {
                        throw new ParseException(e6.getMessage(), 0);
                    }
                }
            }
        }
        try {
            return new l(c0511cA, c0511cA2, c0511cA3, c0511cA4, c0511cA5, c0511cA6, c0511cA7, c0511cA8, arrayList, null, e.g(map), e.e(map), e.a(map), e.d(map), e.l(map), e.k(map), e.j(map), e.i(map), e.b(map), e.h(map), e.c(map), null);
        } catch (IllegalArgumentException e7) {
            throw new ParseException(e7.getMessage(), 0);
        }
    }

    @Override // Q3.d
    public boolean b() {
        return (this.f4138C == null && this.f4139D == null && this.f4145J == null) ? false : true;
    }

    @Override // Q3.d
    public Map d() {
        Map mapD = super.d();
        mapD.put("n", this.f4136A.toString());
        mapD.put("e", this.f4137B.toString());
        C0511c c0511c = this.f4138C;
        if (c0511c != null) {
            mapD.put("d", c0511c.toString());
        }
        C0511c c0511c2 = this.f4139D;
        if (c0511c2 != null) {
            mapD.put("p", c0511c2.toString());
        }
        C0511c c0511c3 = this.f4140E;
        if (c0511c3 != null) {
            mapD.put("q", c0511c3.toString());
        }
        C0511c c0511c4 = this.f4141F;
        if (c0511c4 != null) {
            mapD.put("dp", c0511c4.toString());
        }
        C0511c c0511c5 = this.f4142G;
        if (c0511c5 != null) {
            mapD.put("dq", c0511c5.toString());
        }
        C0511c c0511c6 = this.f4143H;
        if (c0511c6 != null) {
            mapD.put("qi", c0511c6.toString());
        }
        List list = this.f4144I;
        if (list != null && !list.isEmpty()) {
            List listA = AbstractC0512d.a();
            for (a aVar : this.f4144I) {
                Map mapK = AbstractC0513e.k();
                mapK.put("r", aVar.f4146m.toString());
                mapK.put("d", aVar.f4147n.toString());
                mapK.put("t", aVar.f4148o.toString());
                listA.add(mapK);
            }
            mapD.put("oth", listA);
        }
        return mapD;
    }

    public boolean e(X509Certificate x509Certificate) {
        try {
            RSAPublicKey rSAPublicKey = (RSAPublicKey) ((X509Certificate) a().get(0)).getPublicKey();
            if (this.f4137B.b().equals(rSAPublicKey.getPublicExponent())) {
                return this.f4136A.b().equals(rSAPublicKey.getModulus());
            }
            return false;
        } catch (ClassCastException unused) {
            return false;
        }
    }

    @Override // Q3.d
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l) || !super.equals(obj)) {
            return false;
        }
        l lVar = (l) obj;
        return Objects.equals(this.f4136A, lVar.f4136A) && Objects.equals(this.f4137B, lVar.f4137B) && Objects.equals(this.f4138C, lVar.f4138C) && Objects.equals(this.f4139D, lVar.f4139D) && Objects.equals(this.f4140E, lVar.f4140E) && Objects.equals(this.f4141F, lVar.f4141F) && Objects.equals(this.f4142G, lVar.f4142G) && Objects.equals(this.f4143H, lVar.f4143H) && Objects.equals(this.f4144I, lVar.f4144I) && Objects.equals(this.f4145J, lVar.f4145J);
    }

    @Override // Q3.d
    public int hashCode() {
        return Objects.hash(Integer.valueOf(super.hashCode()), this.f4136A, this.f4137B, this.f4138C, this.f4139D, this.f4140E, this.f4141F, this.f4142G, this.f4143H, this.f4144I, this.f4145J);
    }
}
