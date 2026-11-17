package z3;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class d {

    /* renamed from: b, reason: collision with root package name */
    private static volatile d f18201b;

    /* renamed from: a, reason: collision with root package name */
    private final Set f18202a = new HashSet();

    d() {
    }

    public static d a() {
        d dVar;
        d dVar2 = f18201b;
        if (dVar2 != null) {
            return dVar2;
        }
        synchronized (d.class) {
            try {
                dVar = f18201b;
                if (dVar == null) {
                    dVar = new d();
                    f18201b = dVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return dVar;
    }

    Set b() {
        Set setUnmodifiableSet;
        synchronized (this.f18202a) {
            setUnmodifiableSet = Collections.unmodifiableSet(this.f18202a);
        }
        return setUnmodifiableSet;
    }
}
