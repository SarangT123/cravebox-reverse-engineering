package D2;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class x extends k {

    /* renamed from: o, reason: collision with root package name */
    final transient Object f368o;

    x(Object obj) {
        this.f368o = C2.h.h(obj);
    }

    @Override // D2.h
    int c(Object[] objArr, int i6) {
        objArr[i6] = this.f368o;
        return i6 + 1;
    }

    @Override // D2.h, java.util.AbstractCollection, java.util.Collection
    public boolean contains(Object obj) {
        return this.f368o.equals(obj);
    }

    @Override // D2.k, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.f368o.hashCode();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* renamed from: q */
    public z iterator() {
        return l.b(this.f368o);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return 1;
    }

    @Override // java.util.AbstractCollection
    public String toString() {
        String string = this.f368o.toString();
        StringBuilder sb = new StringBuilder(String.valueOf(string).length() + 2);
        sb.append('[');
        sb.append(string);
        sb.append(']');
        return sb.toString();
    }
}
