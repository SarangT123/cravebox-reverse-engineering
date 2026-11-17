package Q3;

import a4.AbstractC0513e;
import a4.C0511c;
import java.net.URI;
import java.security.KeyStore;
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
public class j extends d {

    /* renamed from: F, reason: collision with root package name */
    public static final Set f4129F = Collections.unmodifiableSet(new HashSet(Arrays.asList(a.f4078u, a.f4079v, a.f4080w, a.f4081x)));

    /* renamed from: A, reason: collision with root package name */
    private final a f4130A;

    /* renamed from: B, reason: collision with root package name */
    private final C0511c f4131B;

    /* renamed from: C, reason: collision with root package name */
    private final byte[] f4132C;

    /* renamed from: D, reason: collision with root package name */
    private final C0511c f4133D;

    /* renamed from: E, reason: collision with root package name */
    private final byte[] f4134E;

    public j(a aVar, C0511c c0511c, h hVar, Set set, L3.a aVar2, String str, URI uri, C0511c c0511c2, C0511c c0511c3, List list, Date date, Date date2, Date date3, KeyStore keyStore) {
        super(g.f4122r, hVar, set, aVar2, str, uri, c0511c2, c0511c3, list, date, date2, date3, keyStore);
        if (aVar == null) {
            throw new IllegalArgumentException("The curve must not be null");
        }
        if (!f4129F.contains(aVar)) {
            throw new IllegalArgumentException("Unknown / unsupported curve: " + aVar);
        }
        this.f4130A = aVar;
        if (c0511c == null) {
            throw new IllegalArgumentException("The 'x' parameter must not be null");
        }
        this.f4131B = c0511c;
        this.f4132C = c0511c.a();
        this.f4133D = null;
        this.f4134E = null;
    }

    public static j e(Map map) throws ParseException {
        g gVar = g.f4122r;
        if (!gVar.equals(e.f(map))) {
            throw new ParseException("The key type kty must be " + gVar.a(), 0);
        }
        try {
            a aVarB = a.b(AbstractC0513e.g(map, "crv"));
            C0511c c0511cA = AbstractC0513e.a(map, "x");
            C0511c c0511cA2 = AbstractC0513e.a(map, "d");
            try {
                return c0511cA2 == null ? new j(aVarB, c0511cA, e.g(map), e.e(map), e.a(map), e.d(map), e.l(map), e.k(map), e.j(map), e.i(map), e.b(map), e.h(map), e.c(map), null) : new j(aVarB, c0511cA, c0511cA2, e.g(map), e.e(map), e.a(map), e.d(map), e.l(map), e.k(map), e.j(map), e.i(map), e.b(map), e.h(map), e.c(map), null);
            } catch (IllegalArgumentException e6) {
                throw new ParseException(e6.getMessage(), 0);
            }
        } catch (IllegalArgumentException e7) {
            throw new ParseException(e7.getMessage(), 0);
        }
    }

    @Override // Q3.d
    public boolean b() {
        return this.f4133D != null;
    }

    @Override // Q3.d
    public Map d() {
        Map mapD = super.d();
        mapD.put("crv", this.f4130A.toString());
        mapD.put("x", this.f4131B.toString());
        C0511c c0511c = this.f4133D;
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
        if (!(obj instanceof j) || !super.equals(obj)) {
            return false;
        }
        j jVar = (j) obj;
        return Objects.equals(this.f4130A, jVar.f4130A) && Objects.equals(this.f4131B, jVar.f4131B) && Arrays.equals(this.f4132C, jVar.f4132C) && Objects.equals(this.f4133D, jVar.f4133D) && Arrays.equals(this.f4134E, jVar.f4134E);
    }

    @Override // Q3.d
    public int hashCode() {
        return (((Objects.hash(Integer.valueOf(super.hashCode()), this.f4130A, this.f4131B, this.f4133D) * 31) + Arrays.hashCode(this.f4132C)) * 31) + Arrays.hashCode(this.f4134E);
    }

    public j(a aVar, C0511c c0511c, C0511c c0511c2, h hVar, Set set, L3.a aVar2, String str, URI uri, C0511c c0511c3, C0511c c0511c4, List list, Date date, Date date2, Date date3, KeyStore keyStore) {
        super(g.f4122r, hVar, set, aVar2, str, uri, c0511c3, c0511c4, list, date, date2, date3, keyStore);
        if (aVar != null) {
            if (f4129F.contains(aVar)) {
                this.f4130A = aVar;
                if (c0511c != null) {
                    this.f4131B = c0511c;
                    this.f4132C = c0511c.a();
                    if (c0511c2 != null) {
                        this.f4133D = c0511c2;
                        this.f4134E = c0511c2.a();
                        return;
                    }
                    throw new IllegalArgumentException("The 'd' parameter must not be null");
                }
                throw new IllegalArgumentException("The 'x' parameter must not be null");
            }
            throw new IllegalArgumentException("Unknown / unsupported curve: " + aVar);
        }
        throw new IllegalArgumentException("The curve must not be null");
    }
}
