package com.facebook.hermes.intl;

import com.facebook.hermes.intl.c;
import com.facebook.hermes.intl.g;
import com.facebook.react.devsupport.StackTraceHelper;
import com.facebook.react.uimanager.events.PointerEventHelper;
import com.facebook.react.views.scroll.ReactScrollViewHelper;
import java.text.AttributedCharacterIterator;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import r1.InterfaceC1858a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
@InterfaceC1858a
/* loaded from: classes.dex */
public class NumberFormat {

    /* renamed from: v, reason: collision with root package name */
    private static String[] f10059v = {"acre", "bit", "byte", "celsius", "centimeter", "day", "degree", "fahrenheit", "fluid-ounce", "foot", "gallon", "gigabit", "gigabyte", "gram", "hectare", "hour", "inch", "kilobit", "kilobyte", "kilogram", "kilometer", "liter", "megabit", "megabyte", "meter", "mile", "mile-scandinavian", "milliliter", "millimeter", "millisecond", "minute", "month", "ounce", "percent", "petabyte", "pound", "second", "stone", "terabit", "terabyte", "week", "yard", "year"};

    /* renamed from: a, reason: collision with root package name */
    private c.h f10060a;

    /* renamed from: f, reason: collision with root package name */
    private c.i f10065f;

    /* renamed from: m, reason: collision with root package name */
    private c.f f10072m;

    /* renamed from: p, reason: collision with root package name */
    private boolean f10075p;

    /* renamed from: s, reason: collision with root package name */
    private c.b f10078s;

    /* renamed from: b, reason: collision with root package name */
    private String f10061b = null;

    /* renamed from: c, reason: collision with root package name */
    private c.EnumC0201c f10062c = c.EnumC0201c.SYMBOL;

    /* renamed from: d, reason: collision with root package name */
    private c.d f10063d = c.d.STANDARD;

    /* renamed from: e, reason: collision with root package name */
    private String f10064e = null;

    /* renamed from: g, reason: collision with root package name */
    private boolean f10066g = true;

    /* renamed from: h, reason: collision with root package name */
    private int f10067h = -1;

    /* renamed from: i, reason: collision with root package name */
    private int f10068i = -1;

    /* renamed from: j, reason: collision with root package name */
    private int f10069j = -1;

    /* renamed from: k, reason: collision with root package name */
    private int f10070k = -1;

    /* renamed from: l, reason: collision with root package name */
    private int f10071l = -1;

    /* renamed from: n, reason: collision with root package name */
    private c.g f10073n = c.g.AUTO;

    /* renamed from: q, reason: collision with root package name */
    private String f10076q = null;

    /* renamed from: r, reason: collision with root package name */
    private c.e f10077r = null;

    /* renamed from: t, reason: collision with root package name */
    private S0.b f10079t = null;

    /* renamed from: u, reason: collision with root package name */
    private S0.b f10080u = null;

    /* renamed from: o, reason: collision with root package name */
    private c f10074o = new j();

    @InterfaceC1858a
    public NumberFormat(List<String> list, Map<String, Object> map) throws JSRangeErrorException {
        a(list, map);
        this.f10074o.f(this.f10079t, this.f10075p ? PointerEventHelper.POINTER_TYPE_UNKNOWN : this.f10076q, this.f10060a, this.f10063d, this.f10077r, this.f10078s).g(this.f10061b, this.f10062c).k(this.f10066g).j(this.f10067h).h(this.f10072m, this.f10070k, this.f10071l).l(this.f10072m, this.f10068i, this.f10069j).e(this.f10073n).d(this.f10064e, this.f10065f);
    }

    private void a(List list, Map map) throws JSRangeErrorException {
        Object objP;
        Object objP2;
        Object objQ = S0.d.q();
        g.a aVar = g.a.STRING;
        S0.d.c(objQ, "localeMatcher", g.c(map, "localeMatcher", aVar, S0.a.f4350a, "best fit"));
        Object objC = g.c(map, "numberingSystem", aVar, S0.d.d(), S0.d.d());
        if (!S0.d.n(objC) && !b(S0.d.h(objC))) {
            throw new JSRangeErrorException("Invalid numbering system !");
        }
        S0.d.c(objQ, "nu", objC);
        HashMap mapA = f.a(list, objQ, Collections.singletonList("nu"));
        S0.b bVar = (S0.b) S0.d.g(mapA).get("locale");
        this.f10079t = bVar;
        this.f10080u = bVar.e();
        Object objA = S0.d.a(mapA, "nu");
        if (S0.d.j(objA)) {
            this.f10075p = true;
            this.f10076q = this.f10074o.c(this.f10079t);
        } else {
            this.f10075p = false;
            this.f10076q = S0.d.h(objA);
        }
        h(map);
        if (this.f10060a == c.h.CURRENCY) {
            double dN = j.n(this.f10061b);
            objP = S0.d.p(dN);
            objP2 = S0.d.p(dN);
        } else {
            objP = S0.d.p(0.0d);
            objP2 = this.f10060a == c.h.PERCENT ? S0.d.p(0.0d) : S0.d.p(3.0d);
        }
        this.f10077r = (c.e) g.d(c.e.class, S0.d.h(g.c(map, "notation", aVar, new String[]{"standard", "scientific", "engineering", "compact"}, "standard")));
        g(map, objP, objP2);
        Object objC2 = g.c(map, "compactDisplay", aVar, new String[]{"short", "long"}, "short");
        if (this.f10077r == c.e.COMPACT) {
            this.f10078s = (c.b) g.d(c.b.class, S0.d.h(objC2));
        }
        this.f10066g = S0.d.e(g.c(map, "useGrouping", g.a.BOOLEAN, S0.d.d(), S0.d.o(true)));
        this.f10073n = (c.g) g.d(c.g.class, S0.d.h(g.c(map, "signDisplay", aVar, new String[]{"auto", ReactScrollViewHelper.OVER_SCROLL_NEVER, ReactScrollViewHelper.OVER_SCROLL_ALWAYS, "exceptZero"}, "auto")));
    }

    private boolean b(String str) {
        return S0.c.e(str, 0, str.length() - 1);
    }

    private boolean c(String str) {
        return Arrays.binarySearch(f10059v, str) >= 0;
    }

    private boolean d(String str) {
        return f(str).matches("^[A-Z][A-Z][A-Z]$");
    }

    private boolean e(String str) {
        if (c(str)) {
            return true;
        }
        int iIndexOf = str.indexOf("-per-");
        return iIndexOf >= 0 && str.indexOf("-per-", iIndexOf + 1) < 0 && c(str.substring(0, iIndexOf)) && c(str.substring(iIndexOf + 5));
    }

    private String f(String str) {
        StringBuilder sb = new StringBuilder(str.length());
        for (int i6 = 0; i6 < str.length(); i6++) {
            char cCharAt = str.charAt(i6);
            if (cCharAt < 'a' || cCharAt > 'z') {
                sb.append(cCharAt);
            } else {
                sb.append((char) (cCharAt - ' '));
            }
        }
        return sb.toString();
    }

    private void g(Map map, Object obj, Object obj2) throws JSRangeErrorException {
        Object objB = g.b(map, "minimumIntegerDigits", S0.d.p(1.0d), S0.d.p(21.0d), S0.d.p(1.0d));
        Object objA = S0.d.a(map, "minimumFractionDigits");
        Object objA2 = S0.d.a(map, "maximumFractionDigits");
        Object objA3 = S0.d.a(map, "minimumSignificantDigits");
        Object objA4 = S0.d.a(map, "maximumSignificantDigits");
        this.f10067h = (int) Math.floor(S0.d.f(objB));
        if (!S0.d.n(objA3) || !S0.d.n(objA4)) {
            this.f10072m = c.f.SIGNIFICANT_DIGITS;
            Object objA5 = g.a("minimumSignificantDigits", objA3, S0.d.p(1.0d), S0.d.p(21.0d), S0.d.p(1.0d));
            Object objA6 = g.a("maximumSignificantDigits", objA4, objA5, S0.d.p(21.0d), S0.d.p(21.0d));
            this.f10070k = (int) Math.floor(S0.d.f(objA5));
            this.f10071l = (int) Math.floor(S0.d.f(objA6));
            return;
        }
        if (S0.d.n(objA) && S0.d.n(objA2)) {
            c.e eVar = this.f10077r;
            if (eVar == c.e.COMPACT) {
                this.f10072m = c.f.COMPACT_ROUNDING;
                return;
            }
            if (eVar == c.e.ENGINEERING) {
                this.f10072m = c.f.FRACTION_DIGITS;
                this.f10069j = 5;
                return;
            } else {
                this.f10072m = c.f.FRACTION_DIGITS;
                this.f10068i = (int) Math.floor(S0.d.f(obj));
                this.f10069j = (int) Math.floor(S0.d.f(obj2));
                return;
            }
        }
        this.f10072m = c.f.FRACTION_DIGITS;
        Object objA7 = g.a("minimumFractionDigits", objA, S0.d.p(0.0d), S0.d.p(20.0d), S0.d.d());
        Object objA8 = g.a("maximumFractionDigits", objA2, S0.d.p(0.0d), S0.d.p(20.0d), S0.d.d());
        if (S0.d.n(objA7)) {
            objA7 = S0.d.p(Math.min(S0.d.f(obj), S0.d.f(objA8)));
        } else if (S0.d.n(objA8)) {
            objA8 = S0.d.p(Math.max(S0.d.f(obj2), S0.d.f(objA7)));
        } else if (S0.d.f(objA7) > S0.d.f(objA8)) {
            throw new JSRangeErrorException("minimumFractionDigits is greater than maximumFractionDigits");
        }
        this.f10068i = (int) Math.floor(S0.d.f(objA7));
        this.f10069j = (int) Math.floor(S0.d.f(objA8));
    }

    private void h(Map map) throws JSRangeErrorException {
        g.a aVar = g.a.STRING;
        this.f10060a = (c.h) g.d(c.h.class, S0.d.h(g.c(map, "style", aVar, new String[]{"decimal", "percent", "currency", "unit"}, "decimal")));
        Object objC = g.c(map, "currency", aVar, S0.d.d(), S0.d.d());
        if (S0.d.n(objC)) {
            if (this.f10060a == c.h.CURRENCY) {
                throw new JSRangeErrorException("Expected currency style !");
            }
        } else if (!d(S0.d.h(objC))) {
            throw new JSRangeErrorException("Malformed currency code !");
        }
        Object objC2 = g.c(map, "currencyDisplay", aVar, new String[]{"symbol", "narrowSymbol", "code", StackTraceHelper.NAME_KEY}, "symbol");
        Object objC3 = g.c(map, "currencySign", aVar, new String[]{"accounting", "standard"}, "standard");
        Object objC4 = g.c(map, "unit", aVar, S0.d.d(), S0.d.d());
        if (S0.d.n(objC4)) {
            if (this.f10060a == c.h.UNIT) {
                throw new JSRangeErrorException("Expected unit !");
            }
        } else if (!e(S0.d.h(objC4))) {
            throw new JSRangeErrorException("Malformed unit identifier !");
        }
        Object objC5 = g.c(map, "unitDisplay", aVar, new String[]{"long", "short", "narrow"}, "short");
        c.h hVar = this.f10060a;
        if (hVar == c.h.CURRENCY) {
            this.f10061b = f(S0.d.h(objC));
            this.f10062c = (c.EnumC0201c) g.d(c.EnumC0201c.class, S0.d.h(objC2));
            this.f10063d = (c.d) g.d(c.d.class, S0.d.h(objC3));
        } else if (hVar == c.h.UNIT) {
            this.f10064e = S0.d.h(objC4);
            this.f10065f = (c.i) g.d(c.i.class, S0.d.h(objC5));
        }
    }

    @InterfaceC1858a
    public static List<String> supportedLocalesOf(List<String> list, Map<String, Object> map) {
        String strH = S0.d.h(g.c(map, "localeMatcher", g.a.STRING, S0.a.f4350a, "best fit"));
        String[] strArr = new String[list.size()];
        return strH.equals("best fit") ? Arrays.asList(e.d((String[]) list.toArray(strArr))) : Arrays.asList(e.h((String[]) list.toArray(strArr)));
    }

    @InterfaceC1858a
    public String format(double d6) {
        return this.f10074o.b(d6);
    }

    @InterfaceC1858a
    public List<Map<String, String>> formatToParts(double d6) {
        ArrayList arrayList = new ArrayList();
        AttributedCharacterIterator attributedCharacterIteratorA = this.f10074o.a(d6);
        StringBuilder sb = new StringBuilder();
        for (char cFirst = attributedCharacterIteratorA.first(); cFirst != 65535; cFirst = attributedCharacterIteratorA.next()) {
            sb.append(cFirst);
            if (attributedCharacterIteratorA.getIndex() + 1 == attributedCharacterIteratorA.getRunLimit()) {
                Iterator<AttributedCharacterIterator.Attribute> it = attributedCharacterIteratorA.getAttributes().keySet().iterator();
                String strI = it.hasNext() ? this.f10074o.i(it.next(), d6) : "literal";
                String string = sb.toString();
                sb.setLength(0);
                HashMap map = new HashMap();
                map.put("type", strI);
                map.put("value", string);
                arrayList.add(map);
            }
        }
        return arrayList;
    }

    @InterfaceC1858a
    public Map<String, Object> resolvedOptions() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("locale", this.f10080u.a());
        linkedHashMap.put("numberingSystem", this.f10076q);
        linkedHashMap.put("style", this.f10060a.toString());
        c.h hVar = this.f10060a;
        if (hVar == c.h.CURRENCY) {
            linkedHashMap.put("currency", this.f10061b);
            linkedHashMap.put("currencyDisplay", this.f10062c.toString());
            linkedHashMap.put("currencySign", this.f10063d.toString());
        } else if (hVar == c.h.UNIT) {
            linkedHashMap.put("unit", this.f10064e);
            linkedHashMap.put("unitDisplay", this.f10065f.toString());
        }
        int i6 = this.f10067h;
        if (i6 != -1) {
            linkedHashMap.put("minimumIntegerDigits", Integer.valueOf(i6));
        }
        c.f fVar = this.f10072m;
        if (fVar == c.f.SIGNIFICANT_DIGITS) {
            int i7 = this.f10071l;
            if (i7 != -1) {
                linkedHashMap.put("maximumSignificantDigits", Integer.valueOf(i7));
            }
            int i8 = this.f10070k;
            if (i8 != -1) {
                linkedHashMap.put("minimumSignificantDigits", Integer.valueOf(i8));
            }
        } else if (fVar == c.f.FRACTION_DIGITS) {
            int i9 = this.f10068i;
            if (i9 != -1) {
                linkedHashMap.put("minimumFractionDigits", Integer.valueOf(i9));
            }
            int i10 = this.f10069j;
            if (i10 != -1) {
                linkedHashMap.put("maximumFractionDigits", Integer.valueOf(i10));
            }
        }
        linkedHashMap.put("useGrouping", Boolean.valueOf(this.f10066g));
        linkedHashMap.put("notation", this.f10077r.toString());
        if (this.f10077r == c.e.COMPACT) {
            linkedHashMap.put("compactDisplay", this.f10078s.toString());
        }
        linkedHashMap.put("signDisplay", this.f10073n.toString());
        return linkedHashMap;
    }
}
