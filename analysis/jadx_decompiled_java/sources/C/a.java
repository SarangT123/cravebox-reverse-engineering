package C;

import T4.AbstractC0390o;
import java.util.Collections;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.m;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class a {
    public static final Set a(Set set) {
        m.f(set, "set");
        Set setUnmodifiableSet = Collections.unmodifiableSet(AbstractC0390o.j0(set));
        m.e(setUnmodifiableSet, "unmodifiableSet(set.toSet())");
        return setUnmodifiableSet;
    }

    public static final Map b(Map map) {
        m.f(map, "map");
        Map mapUnmodifiableMap = Collections.unmodifiableMap(map);
        m.e(mapUnmodifiableMap, "unmodifiableMap(map)");
        return mapUnmodifiableMap;
    }
}
