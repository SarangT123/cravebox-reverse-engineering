package L3;

import a4.AbstractC0513e;
import a4.AbstractC0515g;
import a4.C0511c;
import java.net.URI;
import java.text.ParseException;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class h extends b {

    /* renamed from: B, reason: collision with root package name */
    private static final Set f3077B;

    /* renamed from: A, reason: collision with root package name */
    private final boolean f3078A;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private final g f3079a;

        /* renamed from: b, reason: collision with root package name */
        private e f3080b;

        /* renamed from: c, reason: collision with root package name */
        private String f3081c;

        /* renamed from: d, reason: collision with root package name */
        private Set f3082d;

        /* renamed from: e, reason: collision with root package name */
        private URI f3083e;

        /* renamed from: f, reason: collision with root package name */
        private Q3.d f3084f;

        /* renamed from: g, reason: collision with root package name */
        private URI f3085g;

        /* renamed from: h, reason: collision with root package name */
        private C0511c f3086h;

        /* renamed from: i, reason: collision with root package name */
        private C0511c f3087i;

        /* renamed from: j, reason: collision with root package name */
        private List f3088j;

        /* renamed from: k, reason: collision with root package name */
        private String f3089k;

        /* renamed from: l, reason: collision with root package name */
        private boolean f3090l = true;

        /* renamed from: m, reason: collision with root package name */
        private Map f3091m;

        /* renamed from: n, reason: collision with root package name */
        private C0511c f3092n;

        public a(g gVar) {
            if (gVar.a().equals(L3.a.f3017o.a())) {
                throw new IllegalArgumentException("The JWS algorithm \"alg\" cannot be \"none\"");
            }
            this.f3079a = gVar;
        }

        public a a(boolean z6) {
            this.f3090l = z6;
            return this;
        }

        public h b() {
            return new h(this.f3079a, this.f3080b, this.f3081c, this.f3082d, this.f3083e, this.f3084f, this.f3085g, this.f3086h, this.f3087i, this.f3088j, this.f3089k, this.f3090l, this.f3091m, this.f3092n);
        }

        public a c(String str) {
            this.f3081c = str;
            return this;
        }

        public a d(Set set) {
            this.f3082d = set;
            return this;
        }

        public a e(String str, Object obj) {
            if (!h.h().contains(str)) {
                if (this.f3091m == null) {
                    this.f3091m = new HashMap();
                }
                this.f3091m.put(str, obj);
                return this;
            }
            throw new IllegalArgumentException("The parameter name \"" + str + "\" matches a registered name");
        }

        public a f(Q3.d dVar) {
            if (dVar != null && dVar.b()) {
                throw new IllegalArgumentException("The JWK must be public");
            }
            this.f3084f = dVar;
            return this;
        }

        public a g(URI uri) {
            this.f3083e = uri;
            return this;
        }

        public a h(String str) {
            this.f3089k = str;
            return this;
        }

        public a i(C0511c c0511c) {
            this.f3092n = c0511c;
            return this;
        }

        public a j(e eVar) {
            this.f3080b = eVar;
            return this;
        }

        public a k(List list) {
            this.f3088j = list;
            return this;
        }

        public a l(C0511c c0511c) {
            this.f3087i = c0511c;
            return this;
        }

        public a m(C0511c c0511c) {
            this.f3086h = c0511c;
            return this;
        }

        public a n(URI uri) {
            this.f3085g = uri;
            return this;
        }
    }

    static {
        HashSet hashSet = new HashSet();
        hashSet.add("alg");
        hashSet.add("jku");
        hashSet.add("jwk");
        hashSet.add("x5u");
        hashSet.add("x5t");
        hashSet.add("x5t#S256");
        hashSet.add("x5c");
        hashSet.add("kid");
        hashSet.add("typ");
        hashSet.add("cty");
        hashSet.add("crit");
        hashSet.add("b64");
        f3077B = Collections.unmodifiableSet(hashSet);
    }

    public h(g gVar, e eVar, String str, Set set, URI uri, Q3.d dVar, URI uri2, C0511c c0511c, C0511c c0511c2, List list, String str2, boolean z6, Map map, C0511c c0511c3) {
        super(gVar, eVar, str, set, uri, dVar, uri2, c0511c, c0511c2, list, str2, map, c0511c3);
        if (gVar == null) {
            throw new IllegalArgumentException("The algorithm \"alg\" header parameter must not be null");
        }
        if (gVar.a().equals(L3.a.f3017o.a())) {
            throw new IllegalArgumentException("The JWS algorithm \"alg\" cannot be \"none\"");
        }
        this.f3078A = z6;
    }

    public static Set h() {
        return f3077B;
    }

    public static h j(C0511c c0511c) {
        return k(c0511c.c(), c0511c);
    }

    public static h k(String str, C0511c c0511c) {
        return l(AbstractC0513e.m(str, 20000), c0511c);
    }

    public static h l(Map map, C0511c c0511c) throws ParseException {
        L3.a aVarC = c.c(map);
        if (!(aVarC instanceof g)) {
            throw new ParseException("Not a JWS header", 0);
        }
        a aVarI = new a((g) aVarC).i(c0511c);
        for (String str : map.keySet()) {
            if (!"alg".equals(str)) {
                if ("typ".equals(str)) {
                    String strG = AbstractC0513e.g(map, str);
                    if (strG != null) {
                        aVarI = aVarI.j(new e(strG));
                    }
                } else if ("cty".equals(str)) {
                    aVarI = aVarI.c(AbstractC0513e.g(map, str));
                } else if ("crit".equals(str)) {
                    List listI = AbstractC0513e.i(map, str);
                    if (listI != null) {
                        aVarI = aVarI.d(new HashSet(listI));
                    }
                } else {
                    aVarI = "jku".equals(str) ? aVarI.g(AbstractC0513e.j(map, str)) : "jwk".equals(str) ? aVarI.f(b.f(AbstractC0513e.e(map, str))) : "x5u".equals(str) ? aVarI.n(AbstractC0513e.j(map, str)) : "x5t".equals(str) ? aVarI.m(C0511c.f(AbstractC0513e.g(map, str))) : "x5t#S256".equals(str) ? aVarI.l(C0511c.f(AbstractC0513e.g(map, str))) : "x5c".equals(str) ? aVarI.k(AbstractC0515g.b(AbstractC0513e.d(map, str))) : "kid".equals(str) ? aVarI.h(AbstractC0513e.g(map, str)) : "b64".equals(str) ? aVarI.a(AbstractC0513e.b(map, str)) : aVarI.e(str, map.get(str));
                }
            }
        }
        return aVarI.b();
    }

    @Override // L3.b, L3.c
    public Map e() {
        Map mapE = super.e();
        if (!i()) {
            mapE.put("b64", Boolean.FALSE);
        }
        return mapE;
    }

    public g g() {
        return (g) super.a();
    }

    public boolean i() {
        return this.f3078A;
    }
}
