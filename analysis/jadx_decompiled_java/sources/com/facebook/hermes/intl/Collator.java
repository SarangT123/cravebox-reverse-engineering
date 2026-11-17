package com.facebook.hermes.intl;

import com.facebook.hermes.intl.a;
import com.facebook.hermes.intl.g;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import r1.InterfaceC1858a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
@InterfaceC1858a
/* loaded from: classes.dex */
public class Collator {

    /* renamed from: a, reason: collision with root package name */
    private a.d f10028a;

    /* renamed from: b, reason: collision with root package name */
    private a.c f10029b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f10030c;

    /* renamed from: e, reason: collision with root package name */
    private boolean f10032e;

    /* renamed from: f, reason: collision with root package name */
    private a.b f10033f;

    /* renamed from: g, reason: collision with root package name */
    private S0.b f10034g;

    /* renamed from: h, reason: collision with root package name */
    private S0.b f10035h;

    /* renamed from: d, reason: collision with root package name */
    private String f10031d = "default";

    /* renamed from: i, reason: collision with root package name */
    private a f10036i = new h();

    @InterfaceC1858a
    public Collator(List<String> list, Map<String, Object> map) throws JSRangeErrorException {
        a(list, map);
        this.f10036i.a(this.f10034g).e(this.f10032e).d(this.f10033f).f(this.f10029b).g(this.f10030c);
    }

    private void a(List list, Map map) throws JSRangeErrorException {
        g.a aVar = g.a.STRING;
        this.f10028a = (a.d) g.d(a.d.class, S0.d.h(g.c(map, "usage", aVar, S0.a.f4354e, "sort")));
        Object objQ = S0.d.q();
        S0.d.c(objQ, "localeMatcher", g.c(map, "localeMatcher", aVar, S0.a.f4350a, "best fit"));
        Object objC = g.c(map, "numeric", g.a.BOOLEAN, S0.d.d(), S0.d.d());
        if (!S0.d.n(objC)) {
            objC = S0.d.r(String.valueOf(S0.d.e(objC)));
        }
        S0.d.c(objQ, "kn", objC);
        S0.d.c(objQ, "kf", g.c(map, "caseFirst", aVar, S0.a.f4353d, S0.d.d()));
        HashMap mapA = f.a(list, objQ, Arrays.asList("co", "kf", "kn"));
        S0.b bVar = (S0.b) S0.d.g(mapA).get("locale");
        this.f10034g = bVar;
        this.f10035h = bVar.e();
        Object objA = S0.d.a(mapA, "co");
        if (S0.d.j(objA)) {
            objA = S0.d.r("default");
        }
        this.f10031d = S0.d.h(objA);
        Object objA2 = S0.d.a(mapA, "kn");
        int i6 = 0;
        if (S0.d.j(objA2)) {
            this.f10032e = false;
        } else {
            this.f10032e = Boolean.parseBoolean(S0.d.h(objA2));
        }
        Object objA3 = S0.d.a(mapA, "kf");
        if (S0.d.j(objA3)) {
            objA3 = S0.d.r("false");
        }
        this.f10033f = (a.b) g.d(a.b.class, S0.d.h(objA3));
        if (this.f10028a == a.d.SEARCH) {
            ArrayList arrayListC = this.f10034g.c("collation");
            ArrayList arrayList = new ArrayList();
            int size = arrayListC.size();
            while (i6 < size) {
                Object obj = arrayListC.get(i6);
                i6++;
                arrayList.add(S0.i.e((String) obj));
            }
            arrayList.add(S0.i.e("search"));
            this.f10034g.g("co", arrayList);
        }
        Object objC2 = g.c(map, "sensitivity", g.a.STRING, S0.a.f4352c, S0.d.d());
        if (!S0.d.n(objC2)) {
            this.f10029b = (a.c) g.d(a.c.class, S0.d.h(objC2));
        } else if (this.f10028a == a.d.SORT) {
            this.f10029b = a.c.VARIANT;
        } else {
            this.f10029b = a.c.LOCALE;
        }
        this.f10030c = S0.d.e(g.c(map, "ignorePunctuation", g.a.BOOLEAN, S0.d.d(), Boolean.FALSE));
    }

    @InterfaceC1858a
    public static List<String> supportedLocalesOf(List<String> list, Map<String, Object> map) {
        return S0.d.h(g.c(map, "localeMatcher", g.a.STRING, S0.a.f4350a, "best fit")).equals("best fit") ? Arrays.asList(e.d((String[]) list.toArray(new String[list.size()]))) : Arrays.asList(e.h((String[]) list.toArray(new String[list.size()])));
    }

    @InterfaceC1858a
    public double compare(String str, String str2) {
        return this.f10036i.b(str, str2);
    }

    @InterfaceC1858a
    public Map<String, Object> resolvedOptions() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("locale", this.f10035h.a().replace("-kn-true", "-kn"));
        linkedHashMap.put("usage", this.f10028a.toString());
        a.c cVar = this.f10029b;
        if (cVar == a.c.LOCALE) {
            linkedHashMap.put("sensitivity", this.f10036i.c().toString());
        } else {
            linkedHashMap.put("sensitivity", cVar.toString());
        }
        linkedHashMap.put("ignorePunctuation", Boolean.valueOf(this.f10030c));
        linkedHashMap.put("collation", this.f10031d);
        linkedHashMap.put("numeric", Boolean.valueOf(this.f10032e));
        linkedHashMap.put("caseFirst", this.f10033f.toString());
        return linkedHashMap;
    }
}
