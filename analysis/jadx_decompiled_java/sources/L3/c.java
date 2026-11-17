package L3;

import a4.AbstractC0513e;
import a4.C0511c;
import java.io.Serializable;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class c implements Serializable {

    /* renamed from: s, reason: collision with root package name */
    private static final Map f3027s = Collections.unmodifiableMap(new HashMap());

    /* renamed from: m, reason: collision with root package name */
    private final a f3028m;

    /* renamed from: n, reason: collision with root package name */
    private final e f3029n;

    /* renamed from: o, reason: collision with root package name */
    private final String f3030o;

    /* renamed from: p, reason: collision with root package name */
    private final Set f3031p;

    /* renamed from: q, reason: collision with root package name */
    private final Map f3032q;

    /* renamed from: r, reason: collision with root package name */
    private final C0511c f3033r;

    protected c(a aVar, e eVar, String str, Set set, Map map, C0511c c0511c) {
        this.f3028m = aVar;
        this.f3029n = eVar;
        this.f3030o = str;
        if (set != null) {
            this.f3031p = Collections.unmodifiableSet(new HashSet(set));
        } else {
            this.f3031p = null;
        }
        if (map != null) {
            this.f3032q = Collections.unmodifiableMap(new HashMap(map));
        } else {
            this.f3032q = f3027s;
        }
        this.f3033r = c0511c;
    }

    public static a c(Map map) throws ParseException {
        String strG = AbstractC0513e.g(map, "alg");
        if (strG == null) {
            throw new ParseException("Missing \"alg\" in header JSON object", 0);
        }
        a aVar = a.f3017o;
        return strG.equals(aVar.a()) ? aVar : map.containsKey("enc") ? f.c(strG) : g.c(strG);
    }

    public a a() {
        return this.f3028m;
    }

    public Set b() {
        return this.f3031p;
    }

    public C0511c d() {
        C0511c c0511c = this.f3033r;
        return c0511c == null ? C0511c.d(toString()) : c0511c;
    }

    public Map e() {
        Map mapK = AbstractC0513e.k();
        mapK.putAll(this.f3032q);
        a aVar = this.f3028m;
        if (aVar != null) {
            mapK.put("alg", aVar.toString());
        }
        e eVar = this.f3029n;
        if (eVar != null) {
            mapK.put("typ", eVar.toString());
        }
        String str = this.f3030o;
        if (str != null) {
            mapK.put("cty", str);
        }
        Set set = this.f3031p;
        if (set != null && !set.isEmpty()) {
            mapK.put("crit", new ArrayList(this.f3031p));
        }
        return mapK;
    }

    public String toString() {
        return AbstractC0513e.n(e());
    }
}
