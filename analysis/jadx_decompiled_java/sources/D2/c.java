package D2;

import java.io.Serializable;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class c extends r implements Serializable {

    /* renamed from: m, reason: collision with root package name */
    final C2.c f309m;

    /* renamed from: n, reason: collision with root package name */
    final r f310n;

    c(C2.c cVar, r rVar) {
        this.f309m = (C2.c) C2.h.h(cVar);
        this.f310n = (r) C2.h.h(rVar);
    }

    @Override // D2.r, java.util.Comparator
    public int compare(Object obj, Object obj2) {
        return this.f310n.compare(this.f309m.apply(obj), this.f309m.apply(obj2));
    }

    @Override // java.util.Comparator
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof c) {
            c cVar = (c) obj;
            if (this.f309m.equals(cVar.f309m) && this.f310n.equals(cVar.f310n)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return C2.f.b(this.f309m, this.f310n);
    }

    public String toString() {
        String strValueOf = String.valueOf(this.f310n);
        String strValueOf2 = String.valueOf(this.f309m);
        StringBuilder sb = new StringBuilder(strValueOf.length() + 13 + strValueOf2.length());
        sb.append(strValueOf);
        sb.append(".onResultOf(");
        sb.append(strValueOf2);
        sb.append(")");
        return sb.toString();
    }
}
