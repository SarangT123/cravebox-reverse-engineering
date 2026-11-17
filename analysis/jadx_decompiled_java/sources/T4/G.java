package T4;

import com.facebook.react.uimanager.ViewDefaults;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class G extends F {
    public static Map b(Map builder) {
        kotlin.jvm.internal.m.f(builder, "builder");
        return ((U4.d) builder).j();
    }

    public static Map c() {
        return new U4.d();
    }

    public static int d(int i6) {
        return i6 < 0 ? i6 : i6 < 3 ? i6 + 1 : i6 < 1073741824 ? (int) ((i6 / 0.75f) + 1.0f) : ViewDefaults.NUMBER_OF_LINES;
    }

    public static Map e(S4.j pair) {
        kotlin.jvm.internal.m.f(pair, "pair");
        Map mapSingletonMap = Collections.singletonMap(pair.c(), pair.d());
        kotlin.jvm.internal.m.e(mapSingletonMap, "singletonMap(...)");
        return mapSingletonMap;
    }

    public static final Map f(Map map) {
        kotlin.jvm.internal.m.f(map, "<this>");
        Map.Entry entry = (Map.Entry) map.entrySet().iterator().next();
        Map mapSingletonMap = Collections.singletonMap(entry.getKey(), entry.getValue());
        kotlin.jvm.internal.m.e(mapSingletonMap, "with(...)");
        return mapSingletonMap;
    }
}
