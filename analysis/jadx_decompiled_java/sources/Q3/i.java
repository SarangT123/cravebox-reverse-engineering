package Q3;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
abstract class i {

    /* renamed from: a, reason: collision with root package name */
    static final Map f4128a;

    static {
        HashMap map = new HashMap();
        map.put(h.f4125n, new HashSet(Arrays.asList(f.SIGN, f.VERIFY)));
        map.put(h.f4126o, new HashSet(Arrays.asList(f.ENCRYPT, f.DECRYPT, f.WRAP_KEY, f.UNWRAP_KEY)));
        f4128a = Collections.unmodifiableMap(map);
    }

    static boolean a(h hVar, Set set) {
        if (hVar != null && set != null) {
            Map map = f4128a;
            if (map.containsKey(hVar) && !((Set) map.get(hVar)).containsAll(set)) {
                return false;
            }
        }
        return true;
    }
}
