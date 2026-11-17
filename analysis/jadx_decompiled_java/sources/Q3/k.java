package Q3;

import a4.AbstractC0513e;
import a4.C0511c;
import java.net.URI;
import java.security.KeyStore;
import java.text.ParseException;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class k extends d {

    /* renamed from: A, reason: collision with root package name */
    private final C0511c f4135A;

    public k(C0511c c0511c, h hVar, Set set, L3.a aVar, String str, URI uri, C0511c c0511c2, C0511c c0511c3, List list, Date date, Date date2, Date date3, KeyStore keyStore) {
        super(g.f4121q, hVar, set, aVar, str, uri, c0511c2, c0511c3, list, date, date2, date3, keyStore);
        if (c0511c == null) {
            throw new IllegalArgumentException("The key value must not be null");
        }
        this.f4135A = c0511c;
    }

    public static k e(Map map) throws ParseException {
        g gVar = g.f4121q;
        if (gVar.equals(e.f(map))) {
            try {
                return new k(AbstractC0513e.a(map, "k"), e.g(map), e.e(map), e.a(map), e.d(map), e.l(map), e.k(map), e.j(map), e.i(map), e.b(map), e.h(map), e.c(map), null);
            } catch (IllegalArgumentException e6) {
                throw new ParseException(e6.getMessage(), 0);
            }
        }
        throw new ParseException("The key type kty must be " + gVar.a(), 0);
    }

    @Override // Q3.d
    public boolean b() {
        return true;
    }

    @Override // Q3.d
    public Map d() {
        Map mapD = super.d();
        mapD.put("k", this.f4135A.toString());
        return mapD;
    }

    @Override // Q3.d
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof k) && super.equals(obj)) {
            return Objects.equals(this.f4135A, ((k) obj).f4135A);
        }
        return false;
    }

    @Override // Q3.d
    public int hashCode() {
        return Objects.hash(Integer.valueOf(super.hashCode()), this.f4135A);
    }
}
