package L3;

import a4.C0509a;
import a4.C0511c;
import java.net.URI;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
abstract class b extends c {

    /* renamed from: t, reason: collision with root package name */
    private final URI f3020t;

    /* renamed from: u, reason: collision with root package name */
    private final Q3.d f3021u;

    /* renamed from: v, reason: collision with root package name */
    private final URI f3022v;

    /* renamed from: w, reason: collision with root package name */
    private final C0511c f3023w;

    /* renamed from: x, reason: collision with root package name */
    private final C0511c f3024x;

    /* renamed from: y, reason: collision with root package name */
    private final List f3025y;

    /* renamed from: z, reason: collision with root package name */
    private final String f3026z;

    protected b(a aVar, e eVar, String str, Set set, URI uri, Q3.d dVar, URI uri2, C0511c c0511c, C0511c c0511c2, List list, String str2, Map map, C0511c c0511c3) {
        super(aVar, eVar, str, set, map, c0511c3);
        this.f3020t = uri;
        this.f3021u = dVar;
        this.f3022v = uri2;
        this.f3023w = c0511c;
        this.f3024x = c0511c2;
        if (list != null) {
            this.f3025y = Collections.unmodifiableList(new ArrayList(list));
        } else {
            this.f3025y = null;
        }
        this.f3026z = str2;
    }

    static Q3.d f(Map map) throws ParseException {
        if (map == null) {
            return null;
        }
        Q3.d dVarC = Q3.d.c(map);
        if (dVarC.b()) {
            throw new ParseException("Non-public key in jwk header parameter", 0);
        }
        return dVarC;
    }

    @Override // L3.c
    public Map e() {
        Map mapE = super.e();
        URI uri = this.f3020t;
        if (uri != null) {
            mapE.put("jku", uri.toString());
        }
        Q3.d dVar = this.f3021u;
        if (dVar != null) {
            mapE.put("jwk", dVar.d());
        }
        URI uri2 = this.f3022v;
        if (uri2 != null) {
            mapE.put("x5u", uri2.toString());
        }
        C0511c c0511c = this.f3023w;
        if (c0511c != null) {
            mapE.put("x5t", c0511c.toString());
        }
        C0511c c0511c2 = this.f3024x;
        if (c0511c2 != null) {
            mapE.put("x5t#S256", c0511c2.toString());
        }
        List list = this.f3025y;
        if (list != null && !list.isEmpty()) {
            ArrayList arrayList = new ArrayList(this.f3025y.size());
            Iterator it = this.f3025y.iterator();
            while (it.hasNext()) {
                arrayList.add(((C0509a) it.next()).toString());
            }
            mapE.put("x5c", arrayList);
        }
        String str = this.f3026z;
        if (str != null) {
            mapE.put("kid", str);
        }
        return mapE;
    }
}
