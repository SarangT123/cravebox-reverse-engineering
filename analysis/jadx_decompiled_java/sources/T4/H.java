package T4;

import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class H extends G {
    public static Map g() {
        B b6 = B.f4579m;
        kotlin.jvm.internal.m.d(b6, "null cannot be cast to non-null type kotlin.collections.Map<K of kotlin.collections.MapsKt__MapsKt.emptyMap, V of kotlin.collections.MapsKt__MapsKt.emptyMap>");
        return b6;
    }

    public static Object h(Map map, Object obj) {
        kotlin.jvm.internal.m.f(map, "<this>");
        return F.a(map, obj);
    }

    public static HashMap i(S4.j... pairs) {
        kotlin.jvm.internal.m.f(pairs, "pairs");
        HashMap map = new HashMap(G.d(pairs.length));
        o(map, pairs);
        return map;
    }

    public static Map j(S4.j... pairs) {
        kotlin.jvm.internal.m.f(pairs, "pairs");
        return pairs.length > 0 ? s(pairs, new LinkedHashMap(G.d(pairs.length))) : g();
    }

    public static Map k(S4.j... pairs) {
        kotlin.jvm.internal.m.f(pairs, "pairs");
        LinkedHashMap linkedHashMap = new LinkedHashMap(G.d(pairs.length));
        o(linkedHashMap, pairs);
        return linkedHashMap;
    }

    public static final Map l(Map map) {
        kotlin.jvm.internal.m.f(map, "<this>");
        int size = map.size();
        return size != 0 ? size != 1 ? map : G.f(map) : g();
    }

    public static Map m(Map map, Map map2) {
        kotlin.jvm.internal.m.f(map, "<this>");
        kotlin.jvm.internal.m.f(map2, "map");
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        linkedHashMap.putAll(map2);
        return linkedHashMap;
    }

    public static final void n(Map map, Iterable pairs) {
        kotlin.jvm.internal.m.f(map, "<this>");
        kotlin.jvm.internal.m.f(pairs, "pairs");
        Iterator it = pairs.iterator();
        while (it.hasNext()) {
            S4.j jVar = (S4.j) it.next();
            map.put(jVar.a(), jVar.b());
        }
    }

    public static final void o(Map map, S4.j[] pairs) {
        kotlin.jvm.internal.m.f(map, "<this>");
        kotlin.jvm.internal.m.f(pairs, "pairs");
        for (S4.j jVar : pairs) {
            map.put(jVar.a(), jVar.b());
        }
    }

    public static Map p(Iterable iterable) {
        kotlin.jvm.internal.m.f(iterable, "<this>");
        if (!(iterable instanceof Collection)) {
            return l(q(iterable, new LinkedHashMap()));
        }
        Collection collection = (Collection) iterable;
        int size = collection.size();
        if (size == 0) {
            return g();
        }
        if (size != 1) {
            return q(iterable, new LinkedHashMap(G.d(collection.size())));
        }
        return G.e((S4.j) (iterable instanceof List ? ((List) iterable).get(0) : collection.iterator().next()));
    }

    public static final Map q(Iterable iterable, Map destination) {
        kotlin.jvm.internal.m.f(iterable, "<this>");
        kotlin.jvm.internal.m.f(destination, "destination");
        n(destination, iterable);
        return destination;
    }

    public static Map r(Map map) {
        kotlin.jvm.internal.m.f(map, "<this>");
        int size = map.size();
        return size != 0 ? size != 1 ? t(map) : G.f(map) : g();
    }

    public static final Map s(S4.j[] jVarArr, Map destination) {
        kotlin.jvm.internal.m.f(jVarArr, "<this>");
        kotlin.jvm.internal.m.f(destination, "destination");
        o(destination, jVarArr);
        return destination;
    }

    public static Map t(Map map) {
        kotlin.jvm.internal.m.f(map, "<this>");
        return new LinkedHashMap(map);
    }
}
