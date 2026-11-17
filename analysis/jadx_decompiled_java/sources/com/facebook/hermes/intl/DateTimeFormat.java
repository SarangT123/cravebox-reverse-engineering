package com.facebook.hermes.intl;

import com.facebook.hermes.intl.b;
import com.facebook.hermes.intl.g;
import com.facebook.react.uimanager.events.PointerEventHelper;
import com.microsoft.codepush.react.CodePushConstants;
import java.text.AttributedCharacterIterator;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TimeZone;
import r1.InterfaceC1858a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
@InterfaceC1858a
/* loaded from: classes.dex */
public class DateTimeFormat {

    /* renamed from: d, reason: collision with root package name */
    private boolean f10040d;

    /* renamed from: e, reason: collision with root package name */
    private String f10041e;

    /* renamed from: f, reason: collision with root package name */
    private boolean f10042f;

    /* renamed from: g, reason: collision with root package name */
    private String f10043g;

    /* renamed from: h, reason: collision with root package name */
    private Object f10044h;

    /* renamed from: i, reason: collision with root package name */
    private b.g f10045i;

    /* renamed from: j, reason: collision with root package name */
    private b.e f10046j;

    /* renamed from: k, reason: collision with root package name */
    private b.m f10047k;

    /* renamed from: l, reason: collision with root package name */
    private b.d f10048l;

    /* renamed from: m, reason: collision with root package name */
    private b.n f10049m;

    /* renamed from: n, reason: collision with root package name */
    private b.i f10050n;

    /* renamed from: o, reason: collision with root package name */
    private b.c f10051o;

    /* renamed from: p, reason: collision with root package name */
    private b.f f10052p;

    /* renamed from: q, reason: collision with root package name */
    private b.h f10053q;

    /* renamed from: r, reason: collision with root package name */
    private b.j f10054r;

    /* renamed from: s, reason: collision with root package name */
    private b.l f10055s;

    /* renamed from: t, reason: collision with root package name */
    private b.EnumC0200b f10056t;

    /* renamed from: u, reason: collision with root package name */
    private b.k f10057u;

    /* renamed from: b, reason: collision with root package name */
    private S0.b f10038b = null;

    /* renamed from: c, reason: collision with root package name */
    private S0.b f10039c = null;

    /* renamed from: v, reason: collision with root package name */
    private Object f10058v = null;

    /* renamed from: a, reason: collision with root package name */
    b f10037a = new i();

    @InterfaceC1858a
    public DateTimeFormat(List<String> list, Map<String, Object> map) throws JSRangeErrorException {
        c(list, map);
        b bVar = this.f10037a;
        S0.b bVar2 = this.f10038b;
        boolean z6 = this.f10040d;
        String str = PointerEventHelper.POINTER_TYPE_UNKNOWN;
        bVar.e(bVar2, z6 ? PointerEventHelper.POINTER_TYPE_UNKNOWN : this.f10041e, this.f10042f ? str : this.f10043g, this.f10046j, this.f10047k, this.f10048l, this.f10049m, this.f10050n, this.f10051o, this.f10052p, this.f10053q, this.f10054r, this.f10055s, this.f10045i, this.f10058v, this.f10056t, this.f10057u, this.f10044h);
    }

    private Object a() {
        return this.f10037a.f(this.f10038b);
    }

    private Object b(Object obj, String str, String str2) throws JSRangeErrorException {
        if (!S0.d.l(obj)) {
            throw new JSRangeErrorException("Invalid options object !");
        }
        boolean z6 = true;
        if (str.equals("date") || str.equals("any")) {
            String[] strArr = {"weekday", "year", "month", "day"};
            for (int i6 = 0; i6 < 4; i6++) {
                if (!S0.d.n(S0.d.a(obj, strArr[i6]))) {
                    z6 = false;
                }
            }
        }
        if (str.equals(CodePushConstants.LATEST_ROLLBACK_TIME_KEY) || str.equals("any")) {
            String[] strArr2 = {"hour", "minute", "second"};
            for (int i7 = 0; i7 < 3; i7++) {
                if (!S0.d.n(S0.d.a(obj, strArr2[i7]))) {
                    z6 = false;
                }
            }
        }
        if (!S0.d.n(S0.d.a(obj, "dateStyle")) || !S0.d.n(S0.d.a(obj, "timeStyle"))) {
            z6 = false;
        }
        if (z6 && (str2.equals("date") || str2.equals("all"))) {
            String[] strArr3 = {"year", "month", "day"};
            for (int i8 = 0; i8 < 3; i8++) {
                S0.d.c(obj, strArr3[i8], "numeric");
            }
        }
        if (z6 && (str2.equals(CodePushConstants.LATEST_ROLLBACK_TIME_KEY) || str2.equals("all"))) {
            String[] strArr4 = {"hour", "minute", "second"};
            for (int i9 = 0; i9 < 3; i9++) {
                S0.d.c(obj, strArr4[i9], "numeric");
            }
        }
        return obj;
    }

    private void c(List list, Map map) throws JSRangeErrorException {
        List listAsList = Arrays.asList("ca", "nu", "hc");
        Object objB = b(map, "any", "date");
        Object objQ = S0.d.q();
        g.a aVar = g.a.STRING;
        S0.d.c(objQ, "localeMatcher", g.c(objB, "localeMatcher", aVar, S0.a.f4350a, "best fit"));
        Object objC = g.c(objB, "calendar", aVar, S0.d.d(), S0.d.d());
        if (!S0.d.n(objC) && !d(S0.d.h(objC))) {
            throw new JSRangeErrorException("Invalid calendar option !");
        }
        S0.d.c(objQ, "ca", objC);
        Object objC2 = g.c(objB, "numberingSystem", aVar, S0.d.d(), S0.d.d());
        if (!S0.d.n(objC2) && !d(S0.d.h(objC2))) {
            throw new JSRangeErrorException("Invalid numbering system !");
        }
        S0.d.c(objQ, "nu", objC2);
        Object objC3 = g.c(objB, "hour12", g.a.BOOLEAN, S0.d.d(), S0.d.d());
        Object objC4 = g.c(objB, "hourCycle", aVar, new String[]{"h11", "h12", "h23", "h24"}, S0.d.d());
        if (!S0.d.n(objC3)) {
            objC4 = S0.d.b();
        }
        S0.d.c(objQ, "hc", objC4);
        HashMap mapA = f.a(list, objQ, listAsList);
        S0.b bVar = (S0.b) S0.d.g(mapA).get("locale");
        this.f10038b = bVar;
        this.f10039c = bVar.e();
        Object objA = S0.d.a(mapA, "ca");
        if (S0.d.j(objA)) {
            this.f10040d = true;
            this.f10041e = this.f10037a.d(this.f10038b);
        } else {
            this.f10040d = false;
            this.f10041e = S0.d.h(objA);
        }
        Object objA2 = S0.d.a(mapA, "nu");
        if (S0.d.j(objA2)) {
            this.f10042f = true;
            this.f10043g = this.f10037a.c(this.f10038b);
        } else {
            this.f10042f = false;
            this.f10043g = S0.d.h(objA2);
        }
        Object objA3 = S0.d.a(mapA, "hc");
        Object objA4 = S0.d.a(objB, "timeZone");
        this.f10058v = S0.d.n(objA4) ? a() : e(objA4.toString());
        this.f10046j = (b.e) g.d(b.e.class, S0.d.h(g.c(objB, "formatMatcher", aVar, new String[]{"basic", "best fit"}, "best fit")));
        this.f10047k = (b.m) g.d(b.m.class, g.c(objB, "weekday", aVar, new String[]{"long", "short", "narrow"}, S0.d.d()));
        this.f10048l = (b.d) g.d(b.d.class, g.c(objB, "era", aVar, new String[]{"long", "short", "narrow"}, S0.d.d()));
        this.f10049m = (b.n) g.d(b.n.class, g.c(objB, "year", aVar, new String[]{"numeric", "2-digit"}, S0.d.d()));
        this.f10050n = (b.i) g.d(b.i.class, g.c(objB, "month", aVar, new String[]{"numeric", "2-digit", "long", "short", "narrow"}, S0.d.d()));
        this.f10051o = (b.c) g.d(b.c.class, g.c(objB, "day", aVar, new String[]{"numeric", "2-digit"}, S0.d.d()));
        Object objC5 = g.c(objB, "hour", aVar, new String[]{"numeric", "2-digit"}, S0.d.d());
        this.f10052p = (b.f) g.d(b.f.class, objC5);
        this.f10053q = (b.h) g.d(b.h.class, g.c(objB, "minute", aVar, new String[]{"numeric", "2-digit"}, S0.d.d()));
        this.f10054r = (b.j) g.d(b.j.class, g.c(objB, "second", aVar, new String[]{"numeric", "2-digit"}, S0.d.d()));
        this.f10055s = (b.l) g.d(b.l.class, g.c(objB, "timeZoneName", aVar, new String[]{"long", "longOffset", "longGeneric", "short", "shortOffset", "shortGeneric"}, S0.d.d()));
        this.f10056t = (b.EnumC0200b) g.d(b.EnumC0200b.class, g.c(objB, "dateStyle", aVar, new String[]{"full", "long", "medium", "short"}, S0.d.d()));
        Object objC6 = g.c(objB, "timeStyle", aVar, new String[]{"full", "long", "medium", "short"}, S0.d.d());
        this.f10057u = (b.k) g.d(b.k.class, objC6);
        if (S0.d.n(objC5) && S0.d.n(objC6)) {
            this.f10045i = b.g.UNDEFINED;
        } else {
            b.g gVarH = this.f10037a.h(this.f10038b);
            b.g gVar = S0.d.j(objA3) ? gVarH : (b.g) g.d(b.g.class, objA3);
            if (!S0.d.n(objC3)) {
                if (S0.d.e(objC3)) {
                    gVar = b.g.H11;
                    if (gVarH != gVar && gVarH != b.g.H23) {
                        gVar = b.g.H12;
                    }
                } else {
                    gVar = (gVarH == b.g.H11 || gVarH == b.g.H23) ? b.g.H23 : b.g.H24;
                }
            }
            this.f10045i = gVar;
        }
        this.f10044h = objC3;
    }

    private boolean d(String str) {
        return S0.c.e(str, 0, str.length() - 1);
    }

    @InterfaceC1858a
    public static List<String> supportedLocalesOf(List<String> list, Map<String, Object> map) {
        String strH = S0.d.h(g.c(map, "localeMatcher", g.a.STRING, S0.a.f4350a, "best fit"));
        String[] strArr = new String[list.size()];
        return strH.equals("best fit") ? Arrays.asList(e.d((String[]) list.toArray(strArr))) : Arrays.asList(e.h((String[]) list.toArray(strArr)));
    }

    public String e(String str) throws JSRangeErrorException {
        for (String str2 : TimeZone.getAvailableIDs()) {
            if (f(str2).equals(f(str))) {
                return str2;
            }
        }
        throw new JSRangeErrorException("Invalid timezone name!");
    }

    public String f(String str) {
        StringBuilder sb = new StringBuilder(str.length());
        for (int i6 = 0; i6 < str.length(); i6++) {
            char cCharAt = str.charAt(i6);
            if (cCharAt < 'A' || cCharAt > 'Z') {
                sb.append(cCharAt);
            } else {
                sb.append((char) (cCharAt + ' '));
            }
        }
        return sb.toString();
    }

    @InterfaceC1858a
    public String format(double d6) {
        return this.f10037a.b(d6);
    }

    @InterfaceC1858a
    public List<Map<String, String>> formatToParts(double d6) {
        ArrayList arrayList = new ArrayList();
        AttributedCharacterIterator attributedCharacterIteratorA = this.f10037a.a(d6);
        StringBuilder sb = new StringBuilder();
        for (char cFirst = attributedCharacterIteratorA.first(); cFirst != 65535; cFirst = attributedCharacterIteratorA.next()) {
            sb.append(cFirst);
            if (attributedCharacterIteratorA.getIndex() + 1 == attributedCharacterIteratorA.getRunLimit()) {
                Iterator<AttributedCharacterIterator.Attribute> it = attributedCharacterIteratorA.getAttributes().keySet().iterator();
                String strG = it.hasNext() ? this.f10037a.g(it.next(), sb.toString()) : "literal";
                String string = sb.toString();
                sb.setLength(0);
                HashMap map = new HashMap();
                map.put("type", strG);
                map.put("value", string);
                arrayList.add(map);
            }
        }
        return arrayList;
    }

    @InterfaceC1858a
    public Map<String, Object> resolvedOptions() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("locale", this.f10039c.a());
        linkedHashMap.put("numberingSystem", this.f10043g);
        linkedHashMap.put("calendar", this.f10041e);
        linkedHashMap.put("timeZone", this.f10058v);
        b.g gVar = this.f10045i;
        if (gVar != b.g.UNDEFINED) {
            linkedHashMap.put("hourCycle", gVar.toString());
            b.g gVar2 = this.f10045i;
            if (gVar2 == b.g.H11 || gVar2 == b.g.H12) {
                linkedHashMap.put("hour12", Boolean.TRUE);
            } else {
                linkedHashMap.put("hour12", Boolean.FALSE);
            }
        }
        b.m mVar = this.f10047k;
        if (mVar != b.m.UNDEFINED) {
            linkedHashMap.put("weekday", mVar.toString());
        }
        b.d dVar = this.f10048l;
        if (dVar != b.d.UNDEFINED) {
            linkedHashMap.put("era", dVar.toString());
        }
        b.n nVar = this.f10049m;
        if (nVar != b.n.UNDEFINED) {
            linkedHashMap.put("year", nVar.toString());
        }
        b.i iVar = this.f10050n;
        if (iVar != b.i.UNDEFINED) {
            linkedHashMap.put("month", iVar.toString());
        }
        b.c cVar = this.f10051o;
        if (cVar != b.c.UNDEFINED) {
            linkedHashMap.put("day", cVar.toString());
        }
        b.f fVar = this.f10052p;
        if (fVar != b.f.UNDEFINED) {
            linkedHashMap.put("hour", fVar.toString());
        }
        b.h hVar = this.f10053q;
        if (hVar != b.h.UNDEFINED) {
            linkedHashMap.put("minute", hVar.toString());
        }
        b.j jVar = this.f10054r;
        if (jVar != b.j.UNDEFINED) {
            linkedHashMap.put("second", jVar.toString());
        }
        b.l lVar = this.f10055s;
        if (lVar != b.l.UNDEFINED) {
            linkedHashMap.put("timeZoneName", lVar.toString());
        }
        b.EnumC0200b enumC0200b = this.f10056t;
        if (enumC0200b != b.EnumC0200b.UNDEFINED) {
            linkedHashMap.put("dateStyle", enumC0200b.toString());
        }
        b.k kVar = this.f10057u;
        if (kVar != b.k.UNDEFINED) {
            linkedHashMap.put("timeStyle", kVar.toString());
        }
        return linkedHashMap;
    }
}
