package b4;

import a4.AbstractC0512d;
import a4.AbstractC0513e;
import c4.AbstractC0744a;
import java.io.Serializable;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: b4.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0694a implements Serializable {

    /* renamed from: n, reason: collision with root package name */
    private static final Set f9515n;

    /* renamed from: m, reason: collision with root package name */
    private final Map f9516m;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: b4.a$b */
    public static class b {

        /* renamed from: a, reason: collision with root package name */
        private final Map f9517a = new LinkedHashMap();

        public b a(String str) {
            if (str == null) {
                this.f9517a.put("aud", null);
                return this;
            }
            this.f9517a.put("aud", Collections.singletonList(str));
            return this;
        }

        public b b(List list) {
            this.f9517a.put("aud", list);
            return this;
        }

        public C0694a c() {
            return new C0694a(this.f9517a);
        }

        public b d(String str, Object obj) {
            this.f9517a.put(str, obj);
            return this;
        }

        public b e(Date date) {
            this.f9517a.put("exp", date);
            return this;
        }

        public b f(Date date) {
            this.f9517a.put("iat", date);
            return this;
        }

        public b g(String str) {
            this.f9517a.put("iss", str);
            return this;
        }

        public b h(String str) {
            this.f9517a.put("jti", str);
            return this;
        }

        public b i(Date date) {
            this.f9517a.put("nbf", date);
            return this;
        }

        public b j(String str) {
            this.f9517a.put("sub", str);
            return this;
        }
    }

    static {
        HashSet hashSet = new HashSet();
        hashSet.add("iss");
        hashSet.add("sub");
        hashSet.add("aud");
        hashSet.add("exp");
        hashSet.add("nbf");
        hashSet.add("iat");
        hashSet.add("jti");
        f9515n = Collections.unmodifiableSet(hashSet);
    }

    public static C0694a g(Map map) throws ParseException {
        b bVar = new b();
        for (String str : map.keySet()) {
            str.getClass();
            switch (str) {
                case "aud":
                    Object obj = map.get("aud");
                    if (!(obj instanceof String)) {
                        if (!(obj instanceof List)) {
                            if (obj != null) {
                                throw new ParseException("Unexpected type of aud claim", 0);
                            }
                            bVar.a(null);
                            break;
                        } else {
                            bVar.b(AbstractC0513e.i(map, "aud"));
                            break;
                        }
                    } else {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(AbstractC0513e.g(map, "aud"));
                        bVar.b(arrayList);
                        break;
                    }
                case "exp":
                    bVar.e(new Date(AbstractC0513e.f(map, "exp") * 1000));
                    break;
                case "iat":
                    bVar.f(new Date(AbstractC0513e.f(map, "iat") * 1000));
                    break;
                case "iss":
                    bVar.g(AbstractC0513e.g(map, "iss"));
                    break;
                case "jti":
                    bVar.h(AbstractC0513e.g(map, "jti"));
                    break;
                case "nbf":
                    bVar.i(new Date(AbstractC0513e.f(map, "nbf") * 1000));
                    break;
                case "sub":
                    Object obj2 = map.get("sub");
                    if (!(obj2 instanceof String)) {
                        if (!(obj2 instanceof Number)) {
                            if (obj2 != null) {
                                throw new ParseException("Unexpected type of sub claim", 0);
                            }
                            bVar.j(null);
                            break;
                        } else {
                            bVar.j(String.valueOf(obj2));
                            break;
                        }
                    } else {
                        bVar.j(AbstractC0513e.g(map, "sub"));
                        break;
                    }
                default:
                    bVar.d(str, map.get(str));
                    break;
            }
        }
        return bVar.c();
    }

    public List a() {
        Object objB = b("aud");
        if (objB instanceof String) {
            return Collections.singletonList((String) objB);
        }
        try {
            List listF = f("aud");
            return listF != null ? listF : Collections.EMPTY_LIST;
        } catch (ParseException unused) {
            return Collections.EMPTY_LIST;
        }
    }

    public Object b(String str) {
        return this.f9516m.get(str);
    }

    public Map c() {
        return Collections.unmodifiableMap(this.f9516m);
    }

    public List d(String str) throws ParseException {
        if (b(str) == null) {
            return null;
        }
        try {
            return (List) b(str);
        } catch (ClassCastException unused) {
            throw new ParseException("The " + str + " claim is not a list / JSON array", 0);
        }
    }

    public String[] e(String str) throws ParseException {
        List listD = d(str);
        if (listD == null) {
            return null;
        }
        int size = listD.size();
        String[] strArr = new String[size];
        for (int i6 = 0; i6 < size; i6++) {
            try {
                strArr[i6] = (String) listD.get(i6);
            } catch (ClassCastException unused) {
                throw new ParseException("The " + str + " claim is not a list / JSON array of strings", 0);
            }
        }
        return strArr;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0694a) {
            return Objects.equals(this.f9516m, ((C0694a) obj).f9516m);
        }
        return false;
    }

    public List f(String str) throws ParseException {
        String[] strArrE = e(str);
        if (strArrE == null) {
            return null;
        }
        return Collections.unmodifiableList(Arrays.asList(strArrE));
    }

    public Map h() {
        return i(false);
    }

    public int hashCode() {
        return Objects.hash(this.f9516m);
    }

    public Map i(boolean z6) {
        Map mapK = AbstractC0513e.k();
        for (Map.Entry entry : this.f9516m.entrySet()) {
            if (entry.getValue() instanceof Date) {
                mapK.put(entry.getKey(), Long.valueOf(AbstractC0744a.b((Date) entry.getValue())));
            } else if ("aud".equals(entry.getKey())) {
                List listA = a();
                if (listA == null || listA.isEmpty()) {
                    if (z6) {
                        mapK.put("aud", null);
                    }
                } else if (listA.size() == 1) {
                    mapK.put("aud", listA.get(0));
                } else {
                    List listA2 = AbstractC0512d.a();
                    listA2.addAll(listA);
                    mapK.put("aud", listA2);
                }
            } else if (entry.getValue() != null) {
                mapK.put(entry.getKey(), entry.getValue());
            } else if (z6) {
                mapK.put(entry.getKey(), null);
            }
        }
        return mapK;
    }

    public String toString() {
        return AbstractC0513e.n(h());
    }

    private C0694a(Map map) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.f9516m = linkedHashMap;
        linkedHashMap.putAll(map);
    }
}
