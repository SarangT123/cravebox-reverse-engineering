package Q3;

import a4.AbstractC0512d;
import a4.AbstractC0513e;
import a4.AbstractC0515g;
import a4.C0509a;
import a4.C0511c;
import c4.AbstractC0744a;
import java.io.Serializable;
import java.net.URI;
import java.security.KeyStore;
import java.text.ParseException;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class d implements Serializable {

    /* renamed from: m, reason: collision with root package name */
    private final g f4095m;

    /* renamed from: n, reason: collision with root package name */
    private final h f4096n;

    /* renamed from: o, reason: collision with root package name */
    private final Set f4097o;

    /* renamed from: p, reason: collision with root package name */
    private final L3.a f4098p;

    /* renamed from: q, reason: collision with root package name */
    private final String f4099q;

    /* renamed from: r, reason: collision with root package name */
    private final URI f4100r;

    /* renamed from: s, reason: collision with root package name */
    private final C0511c f4101s;

    /* renamed from: t, reason: collision with root package name */
    private final C0511c f4102t;

    /* renamed from: u, reason: collision with root package name */
    private final List f4103u;

    /* renamed from: v, reason: collision with root package name */
    private final Date f4104v;

    /* renamed from: w, reason: collision with root package name */
    private final Date f4105w;

    /* renamed from: x, reason: collision with root package name */
    private final Date f4106x;

    /* renamed from: y, reason: collision with root package name */
    private final List f4107y;

    /* renamed from: z, reason: collision with root package name */
    private final KeyStore f4108z;

    protected d(g gVar, h hVar, Set set, L3.a aVar, String str, URI uri, C0511c c0511c, C0511c c0511c2, List list, Date date, Date date2, Date date3, KeyStore keyStore) {
        if (gVar == null) {
            throw new IllegalArgumentException("The key type \"kty\" parameter must not be null");
        }
        this.f4095m = gVar;
        if (!i.a(hVar, set)) {
            throw new IllegalArgumentException("The key use \"use\" and key options \"key_ops\" parameters are not consistent, see RFC 7517, section 4.3");
        }
        this.f4096n = hVar;
        this.f4097o = set;
        this.f4098p = aVar;
        this.f4099q = str;
        this.f4100r = uri;
        this.f4101s = c0511c;
        this.f4102t = c0511c2;
        if (list != null && list.isEmpty()) {
            throw new IllegalArgumentException("The X.509 certificate chain \"x5c\" must not be empty");
        }
        this.f4103u = list;
        try {
            this.f4107y = AbstractC0515g.a(list);
            this.f4104v = date;
            this.f4105w = date2;
            this.f4106x = date3;
            this.f4108z = keyStore;
        } catch (ParseException e6) {
            throw new IllegalArgumentException("Invalid X.509 certificate chain \"x5c\": " + e6.getMessage(), e6);
        }
    }

    public static d c(Map map) {
        String strG = AbstractC0513e.g(map, "kty");
        if (strG == null) {
            throw new ParseException("Missing key type \"kty\" parameter", 0);
        }
        g gVarB = g.b(strG);
        if (gVarB == g.f4119o) {
            return b.j(map);
        }
        if (gVarB == g.f4120p) {
            return l.f(map);
        }
        if (gVarB == g.f4121q) {
            return k.e(map);
        }
        if (gVarB == g.f4122r) {
            return j.e(map);
        }
        throw new ParseException("Unsupported key type \"kty\" parameter: " + gVarB, 0);
    }

    public List a() {
        List list = this.f4107y;
        if (list == null) {
            return null;
        }
        return Collections.unmodifiableList(list);
    }

    public abstract boolean b();

    public Map d() {
        Map mapK = AbstractC0513e.k();
        mapK.put("kty", this.f4095m.a());
        h hVar = this.f4096n;
        if (hVar != null) {
            mapK.put("use", hVar.a());
        }
        if (this.f4097o != null) {
            List listA = AbstractC0512d.a();
            Iterator it = this.f4097o.iterator();
            while (it.hasNext()) {
                listA.add(((f) it.next()).e());
            }
            mapK.put("key_ops", listA);
        }
        L3.a aVar = this.f4098p;
        if (aVar != null) {
            mapK.put("alg", aVar.a());
        }
        String str = this.f4099q;
        if (str != null) {
            mapK.put("kid", str);
        }
        URI uri = this.f4100r;
        if (uri != null) {
            mapK.put("x5u", uri.toString());
        }
        C0511c c0511c = this.f4101s;
        if (c0511c != null) {
            mapK.put("x5t", c0511c.toString());
        }
        C0511c c0511c2 = this.f4102t;
        if (c0511c2 != null) {
            mapK.put("x5t#S256", c0511c2.toString());
        }
        if (this.f4103u != null) {
            List listA2 = AbstractC0512d.a();
            Iterator it2 = this.f4103u.iterator();
            while (it2.hasNext()) {
                listA2.add(((C0509a) it2.next()).toString());
            }
            mapK.put("x5c", listA2);
        }
        Date date = this.f4104v;
        if (date != null) {
            mapK.put("exp", Long.valueOf(AbstractC0744a.b(date)));
        }
        Date date2 = this.f4105w;
        if (date2 != null) {
            mapK.put("nbf", Long.valueOf(AbstractC0744a.b(date2)));
        }
        Date date3 = this.f4106x;
        if (date3 != null) {
            mapK.put("iat", Long.valueOf(AbstractC0744a.b(date3)));
        }
        return mapK;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Objects.equals(this.f4095m, dVar.f4095m) && Objects.equals(this.f4096n, dVar.f4096n) && Objects.equals(this.f4097o, dVar.f4097o) && Objects.equals(this.f4098p, dVar.f4098p) && Objects.equals(this.f4099q, dVar.f4099q) && Objects.equals(this.f4100r, dVar.f4100r) && Objects.equals(this.f4101s, dVar.f4101s) && Objects.equals(this.f4102t, dVar.f4102t) && Objects.equals(this.f4103u, dVar.f4103u) && Objects.equals(this.f4104v, dVar.f4104v) && Objects.equals(this.f4105w, dVar.f4105w) && Objects.equals(this.f4106x, dVar.f4106x) && Objects.equals(this.f4108z, dVar.f4108z);
    }

    public int hashCode() {
        return Objects.hash(this.f4095m, this.f4096n, this.f4097o, this.f4098p, this.f4099q, this.f4100r, this.f4101s, this.f4102t, this.f4103u, this.f4104v, this.f4105w, this.f4106x, this.f4108z);
    }

    public String toString() {
        return AbstractC0513e.n(d());
    }
}
