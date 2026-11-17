package F5;

import S4.k;
import m5.AbstractC1715h;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class c {

    /* renamed from: a, reason: collision with root package name */
    private static final int f1209a;

    static {
        Object objA;
        try {
            k.a aVar = S4.k.f4417m;
            String property = System.getProperty("kotlinx.serialization.json.pool.size");
            kotlin.jvm.internal.m.e(property, "getProperty(...)");
            objA = S4.k.a(AbstractC1715h.m(property));
        } catch (Throwable th) {
            k.a aVar2 = S4.k.f4417m;
            objA = S4.k.a(S4.l.a(th));
        }
        if (S4.k.c(objA)) {
            objA = null;
        }
        Integer num = (Integer) objA;
        f1209a = num != null ? num.intValue() : 2097152;
    }
}
