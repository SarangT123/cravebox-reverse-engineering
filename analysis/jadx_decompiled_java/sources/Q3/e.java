package Q3;

import a4.AbstractC0513e;
import a4.AbstractC0515g;
import a4.C0511c;
import c4.AbstractC0744a;
import java.net.URI;
import java.text.ParseException;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
abstract class e {
    static L3.a a(Map map) {
        return L3.a.b(AbstractC0513e.g(map, "alg"));
    }

    static Date b(Map map) {
        if (map.get("exp") == null) {
            return null;
        }
        return AbstractC0744a.a(AbstractC0513e.f(map, "exp"));
    }

    static Date c(Map map) {
        if (map.get("iat") == null) {
            return null;
        }
        return AbstractC0744a.a(AbstractC0513e.f(map, "iat"));
    }

    static String d(Map map) {
        return AbstractC0513e.g(map, "kid");
    }

    static Set e(Map map) {
        return f.i(AbstractC0513e.i(map, "key_ops"));
    }

    static g f(Map map) throws ParseException {
        try {
            return g.b(AbstractC0513e.g(map, "kty"));
        } catch (IllegalArgumentException e6) {
            throw new ParseException(e6.getMessage(), 0);
        }
    }

    static h g(Map map) {
        return h.b(AbstractC0513e.g(map, "use"));
    }

    static Date h(Map map) {
        if (map.get("nbf") == null) {
            return null;
        }
        return AbstractC0744a.a(AbstractC0513e.f(map, "nbf"));
    }

    static List i(Map map) throws ParseException {
        List listB = AbstractC0515g.b(AbstractC0513e.d(map, "x5c"));
        if (listB == null || !listB.isEmpty()) {
            return listB;
        }
        return null;
    }

    static C0511c j(Map map) {
        return AbstractC0513e.a(map, "x5t#S256");
    }

    static C0511c k(Map map) {
        return AbstractC0513e.a(map, "x5t");
    }

    static URI l(Map map) {
        return AbstractC0513e.j(map, "x5u");
    }
}
