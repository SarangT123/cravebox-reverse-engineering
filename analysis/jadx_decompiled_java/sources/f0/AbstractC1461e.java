package f0;

import java.util.HashMap;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: f0.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1461e {

    /* renamed from: a, reason: collision with root package name */
    private static HashMap f15352a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    private static int f15353b = 0;

    public static void a() {
        f15352a.clear();
        f15353b = 0;
    }

    public static int b(C1462f c1462f) {
        Integer num = (Integer) f15352a.get(c1462f);
        if (num != null) {
            return num.intValue();
        }
        HashMap map = f15352a;
        int i6 = f15353b + 1;
        f15353b = i6;
        map.put(c1462f, Integer.valueOf(i6));
        return f15353b;
    }
}
