package r;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    public final Object f17077a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f17078b;

    public c(Object obj, Object obj2) {
        this.f17077a = obj;
        this.f17078b = obj2;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return b.a(cVar.f17077a, this.f17077a) && b.a(cVar.f17078b, this.f17078b);
    }

    public int hashCode() {
        Object obj = this.f17077a;
        int iHashCode = obj == null ? 0 : obj.hashCode();
        Object obj2 = this.f17078b;
        return iHashCode ^ (obj2 != null ? obj2.hashCode() : 0);
    }

    public String toString() {
        return "Pair{" + this.f17077a + " " + this.f17078b + "}";
    }
}
