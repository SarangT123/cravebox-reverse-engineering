package R3;

import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class f extends g implements Iterable {

    /* renamed from: m, reason: collision with root package name */
    private final ArrayList f4255m = new ArrayList();

    public boolean equals(Object obj) {
        if (obj != this) {
            return (obj instanceof f) && ((f) obj).f4255m.equals(this.f4255m);
        }
        return true;
    }

    public int hashCode() {
        return this.f4255m.hashCode();
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return this.f4255m.iterator();
    }

    public void n(g gVar) {
        if (gVar == null) {
            gVar = h.f4256m;
        }
        this.f4255m.add(gVar);
    }
}
