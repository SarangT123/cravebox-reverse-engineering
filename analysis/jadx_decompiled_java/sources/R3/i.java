package R3;

import java.util.Set;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class i extends g {

    /* renamed from: m, reason: collision with root package name */
    private final T3.h f4257m = new T3.h(false);

    public boolean equals(Object obj) {
        if (obj != this) {
            return (obj instanceof i) && ((i) obj).f4257m.equals(this.f4257m);
        }
        return true;
    }

    public int hashCode() {
        return this.f4257m.hashCode();
    }

    public void n(String str, g gVar) {
        T3.h hVar = this.f4257m;
        if (gVar == null) {
            gVar = h.f4256m;
        }
        hVar.put(str, gVar);
    }

    public Set o() {
        return this.f4257m.entrySet();
    }
}
