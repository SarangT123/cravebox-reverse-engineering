package Q3;

import a4.AbstractC0513e;
import a4.C0511c;
import java.net.URI;
import java.security.KeyStore;
import java.security.PrivateKey;
import java.security.cert.X509Certificate;
import java.security.interfaces.ECPublicKey;
import java.text.ParseException;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class b extends d {

    /* renamed from: F, reason: collision with root package name */
    public static final Set f4085F = Collections.unmodifiableSet(new HashSet(Arrays.asList(a.f4073p, a.f4074q, a.f4076s, a.f4077t)));

    /* renamed from: A, reason: collision with root package name */
    private final a f4086A;

    /* renamed from: B, reason: collision with root package name */
    private final C0511c f4087B;

    /* renamed from: C, reason: collision with root package name */
    private final C0511c f4088C;

    /* renamed from: D, reason: collision with root package name */
    private final C0511c f4089D;

    /* renamed from: E, reason: collision with root package name */
    private final PrivateKey f4090E;

    public b(a aVar, C0511c c0511c, C0511c c0511c2, h hVar, Set set, L3.a aVar2, String str, URI uri, C0511c c0511c3, C0511c c0511c4, List list, Date date, Date date2, Date date3, KeyStore keyStore) {
        super(g.f4119o, hVar, set, aVar2, str, uri, c0511c3, c0511c4, list, date, date2, date3, keyStore);
        if (aVar == null) {
            throw new IllegalArgumentException("The curve must not be null");
        }
        this.f4086A = aVar;
        if (c0511c == null) {
            throw new IllegalArgumentException("The 'x' coordinate must not be null");
        }
        this.f4087B = c0511c;
        if (c0511c2 == null) {
            throw new IllegalArgumentException("The 'y' coordinate must not be null");
        }
        this.f4088C = c0511c2;
        f(aVar, c0511c, c0511c2);
        e(a());
        this.f4089D = null;
        this.f4090E = null;
    }

    private void e(List list) {
        if (list != null && !i((X509Certificate) list.get(0))) {
            throw new IllegalArgumentException("The public subject key info of the first X.509 certificate in the chain must match the JWK type and public parameters");
        }
    }

    private static void f(a aVar, C0511c c0511c, C0511c c0511c2) {
        if (!f4085F.contains(aVar)) {
            throw new IllegalArgumentException("Unknown / unsupported curve: " + aVar);
        }
        if (O3.a.a(c0511c.b(), c0511c2.b(), aVar.c())) {
            return;
        }
        throw new IllegalArgumentException("Invalid EC JWK: The 'x' and 'y' public coordinates are not on the " + aVar + " curve");
    }

    public static b j(Map map) throws ParseException {
        if (!g.f4119o.equals(e.f(map))) {
            throw new ParseException("The key type \"kty\" must be EC", 0);
        }
        try {
            a aVarB = a.b(AbstractC0513e.g(map, "crv"));
            C0511c c0511cA = AbstractC0513e.a(map, "x");
            C0511c c0511cA2 = AbstractC0513e.a(map, "y");
            C0511c c0511cA3 = AbstractC0513e.a(map, "d");
            try {
                return c0511cA3 == null ? new b(aVarB, c0511cA, c0511cA2, e.g(map), e.e(map), e.a(map), e.d(map), e.l(map), e.k(map), e.j(map), e.i(map), e.b(map), e.h(map), e.c(map), null) : new b(aVarB, c0511cA, c0511cA2, c0511cA3, e.g(map), e.e(map), e.a(map), e.d(map), e.l(map), e.k(map), e.j(map), e.i(map), e.b(map), e.h(map), e.c(map), null);
            } catch (IllegalArgumentException e6) {
                throw new ParseException(e6.getMessage(), 0);
            }
        } catch (IllegalArgumentException e7) {
            throw new ParseException(e7.getMessage(), 0);
        }
    }

    @Override // Q3.d
    public boolean b() {
        return (this.f4089D == null && this.f4090E == null) ? false : true;
    }

    @Override // Q3.d
    public Map d() {
        Map mapD = super.d();
        mapD.put("crv", this.f4086A.toString());
        mapD.put("x", this.f4087B.toString());
        mapD.put("y", this.f4088C.toString());
        C0511c c0511c = this.f4089D;
        if (c0511c != null) {
            mapD.put("d", c0511c.toString());
        }
        return mapD;
    }

    @Override // Q3.d
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b) || !super.equals(obj)) {
            return false;
        }
        b bVar = (b) obj;
        return Objects.equals(this.f4086A, bVar.f4086A) && Objects.equals(this.f4087B, bVar.f4087B) && Objects.equals(this.f4088C, bVar.f4088C) && Objects.equals(this.f4089D, bVar.f4089D) && Objects.equals(this.f4090E, bVar.f4090E);
    }

    public C0511c g() {
        return this.f4087B;
    }

    public C0511c h() {
        return this.f4088C;
    }

    @Override // Q3.d
    public int hashCode() {
        return Objects.hash(Integer.valueOf(super.hashCode()), this.f4086A, this.f4087B, this.f4088C, this.f4089D, this.f4090E);
    }

    public boolean i(X509Certificate x509Certificate) {
        try {
            ECPublicKey eCPublicKey = (ECPublicKey) ((X509Certificate) a().get(0)).getPublicKey();
            if (g().b().equals(eCPublicKey.getW().getAffineX())) {
                return h().b().equals(eCPublicKey.getW().getAffineY());
            }
            return false;
        } catch (ClassCastException unused) {
            return false;
        }
    }

    public b(a aVar, C0511c c0511c, C0511c c0511c2, C0511c c0511c3, h hVar, Set set, L3.a aVar2, String str, URI uri, C0511c c0511c4, C0511c c0511c5, List list, Date date, Date date2, Date date3, KeyStore keyStore) {
        super(g.f4119o, hVar, set, aVar2, str, uri, c0511c4, c0511c5, list, date, date2, date3, keyStore);
        if (aVar != null) {
            this.f4086A = aVar;
            if (c0511c != null) {
                this.f4087B = c0511c;
                if (c0511c2 != null) {
                    this.f4088C = c0511c2;
                    f(aVar, c0511c, c0511c2);
                    e(a());
                    if (c0511c3 != null) {
                        this.f4089D = c0511c3;
                        this.f4090E = null;
                        return;
                    }
                    throw new IllegalArgumentException("The 'd' coordinate must not be null");
                }
                throw new IllegalArgumentException("The 'y' coordinate must not be null");
            }
            throw new IllegalArgumentException("The 'x' coordinate must not be null");
        }
        throw new IllegalArgumentException("The curve must not be null");
    }
}
