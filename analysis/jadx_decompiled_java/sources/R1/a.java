package R1;

import E1.f;
import android.util.SparseArray;
import java.util.HashMap;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    private static SparseArray f4170a = new SparseArray();

    /* renamed from: b, reason: collision with root package name */
    private static HashMap f4171b;

    static {
        HashMap map = new HashMap();
        f4171b = map;
        map.put(f.DEFAULT, 0);
        f4171b.put(f.VERY_LOW, 1);
        f4171b.put(f.HIGHEST, 2);
        for (f fVar : f4171b.keySet()) {
            f4170a.append(((Integer) f4171b.get(fVar)).intValue(), fVar);
        }
    }

    public static int a(f fVar) {
        Integer num = (Integer) f4171b.get(fVar);
        if (num != null) {
            return num.intValue();
        }
        throw new IllegalStateException("PriorityMapping is missing known Priority value " + fVar);
    }

    public static f b(int i6) {
        f fVar = (f) f4170a.get(i6);
        if (fVar != null) {
            return fVar;
        }
        throw new IllegalArgumentException("Unknown Priority for value " + i6);
    }
}
