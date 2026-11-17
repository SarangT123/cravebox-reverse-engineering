package D2;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class v extends k {

    /* renamed from: t, reason: collision with root package name */
    private static final Object[] f356t;

    /* renamed from: u, reason: collision with root package name */
    static final v f357u;

    /* renamed from: o, reason: collision with root package name */
    final transient Object[] f358o;

    /* renamed from: p, reason: collision with root package name */
    private final transient int f359p;

    /* renamed from: q, reason: collision with root package name */
    final transient Object[] f360q;

    /* renamed from: r, reason: collision with root package name */
    private final transient int f361r;

    /* renamed from: s, reason: collision with root package name */
    private final transient int f362s;

    static {
        Object[] objArr = new Object[0];
        f356t = objArr;
        f357u = new v(objArr, 0, objArr, 0, 0);
    }

    v(Object[] objArr, int i6, Object[] objArr2, int i7, int i8) {
        this.f358o = objArr;
        this.f359p = i6;
        this.f360q = objArr2;
        this.f361r = i7;
        this.f362s = i8;
    }

    @Override // D2.h
    int c(Object[] objArr, int i6) {
        System.arraycopy(this.f358o, 0, objArr, i6, this.f362s);
        return i6 + this.f362s;
    }

    @Override // D2.h, java.util.AbstractCollection, java.util.Collection
    public boolean contains(Object obj) {
        Object[] objArr = this.f360q;
        if (obj == null || objArr.length == 0) {
            return false;
        }
        int iB = g.b(obj);
        while (true) {
            int i6 = iB & this.f361r;
            Object obj2 = objArr[i6];
            if (obj2 == null) {
                return false;
            }
            if (obj2.equals(obj)) {
                return true;
            }
            iB = i6 + 1;
        }
    }

    @Override // D2.h
    Object[] d() {
        return this.f358o;
    }

    @Override // D2.h
    int e() {
        return this.f362s;
    }

    @Override // D2.h
    int f() {
        return 0;
    }

    @Override // D2.k, java.util.Collection, java.util.Set
    public int hashCode() {
        return this.f359p;
    }

    @Override // D2.k
    i n() {
        return i.l(this.f358o, this.f362s);
    }

    @Override // D2.k
    boolean o() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* renamed from: q, reason: merged with bridge method [inline-methods] */
    public z iterator() {
        return i().iterator();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return this.f362s;
    }
}
