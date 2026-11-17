package D2;

import java.io.Serializable;
import java.util.Comparator;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class f extends r implements Serializable {

    /* renamed from: m, reason: collision with root package name */
    final Comparator f311m;

    f(Comparator comparator) {
        this.f311m = (Comparator) C2.h.h(comparator);
    }

    @Override // D2.r, java.util.Comparator
    public int compare(Object obj, Object obj2) {
        return this.f311m.compare(obj, obj2);
    }

    @Override // java.util.Comparator
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof f) {
            return this.f311m.equals(((f) obj).f311m);
        }
        return false;
    }

    public int hashCode() {
        return this.f311m.hashCode();
    }

    public String toString() {
        return this.f311m.toString();
    }
}
