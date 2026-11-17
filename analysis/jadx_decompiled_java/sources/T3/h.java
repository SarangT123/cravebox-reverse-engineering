package T3;

import java.io.Serializable;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Comparator;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Set;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class h extends AbstractMap implements Serializable {

    /* renamed from: u, reason: collision with root package name */
    private static final Comparator f4540u = new a();

    /* renamed from: m, reason: collision with root package name */
    private final Comparator f4541m;

    /* renamed from: n, reason: collision with root package name */
    private final boolean f4542n;

    /* renamed from: o, reason: collision with root package name */
    e f4543o;

    /* renamed from: p, reason: collision with root package name */
    int f4544p;

    /* renamed from: q, reason: collision with root package name */
    int f4545q;

    /* renamed from: r, reason: collision with root package name */
    final e f4546r;

    /* renamed from: s, reason: collision with root package name */
    private b f4547s;

    /* renamed from: t, reason: collision with root package name */
    private c f4548t;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class a implements Comparator {
        a() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(Comparable comparable, Comparable comparable2) {
            return comparable.compareTo(comparable2);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class b extends AbstractSet {

        /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
        class a extends d {
            a() {
                super();
            }

            @Override // java.util.Iterator
            /* renamed from: d, reason: merged with bridge method [inline-methods] */
            public Map.Entry next() {
                return c();
            }
        }

        b() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            h.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return (obj instanceof Map.Entry) && h.this.c((Map.Entry) obj) != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return new a();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            e eVarC;
            if (!(obj instanceof Map.Entry) || (eVarC = h.this.c((Map.Entry) obj)) == null) {
                return false;
            }
            h.this.f(eVarC, true);
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return h.this.f4544p;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    final class c extends AbstractSet {

        /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
        class a extends d {
            a() {
                super();
            }

            @Override // java.util.Iterator
            public Object next() {
                return c().f4562r;
            }
        }

        c() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            h.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return h.this.containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return new a();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            return h.this.g(obj) != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return h.this.f4544p;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private abstract class d implements Iterator {

        /* renamed from: m, reason: collision with root package name */
        e f4553m;

        /* renamed from: n, reason: collision with root package name */
        e f4554n = null;

        /* renamed from: o, reason: collision with root package name */
        int f4555o;

        d() {
            this.f4553m = h.this.f4546r.f4560p;
            this.f4555o = h.this.f4545q;
        }

        final e c() {
            e eVar = this.f4553m;
            h hVar = h.this;
            if (eVar == hVar.f4546r) {
                throw new NoSuchElementException();
            }
            if (hVar.f4545q != this.f4555o) {
                throw new ConcurrentModificationException();
            }
            this.f4553m = eVar.f4560p;
            this.f4554n = eVar;
            return eVar;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f4553m != h.this.f4546r;
        }

        @Override // java.util.Iterator
        public final void remove() {
            e eVar = this.f4554n;
            if (eVar == null) {
                throw new IllegalStateException();
            }
            h.this.f(eVar, true);
            this.f4554n = null;
            this.f4555o = h.this.f4545q;
        }
    }

    public h() {
        this(f4540u, true);
    }

    private boolean a(Object obj, Object obj2) {
        return Objects.equals(obj, obj2);
    }

    private void e(e eVar, boolean z6) {
        while (eVar != null) {
            e eVar2 = eVar.f4558n;
            e eVar3 = eVar.f4559o;
            int i6 = eVar2 != null ? eVar2.f4565u : 0;
            int i7 = eVar3 != null ? eVar3.f4565u : 0;
            int i8 = i6 - i7;
            if (i8 == -2) {
                e eVar4 = eVar3.f4558n;
                e eVar5 = eVar3.f4559o;
                int i9 = (eVar4 != null ? eVar4.f4565u : 0) - (eVar5 != null ? eVar5.f4565u : 0);
                if (i9 == -1 || (i9 == 0 && !z6)) {
                    i(eVar);
                } else {
                    j(eVar3);
                    i(eVar);
                }
                if (z6) {
                    return;
                }
            } else if (i8 == 2) {
                e eVar6 = eVar2.f4558n;
                e eVar7 = eVar2.f4559o;
                int i10 = (eVar6 != null ? eVar6.f4565u : 0) - (eVar7 != null ? eVar7.f4565u : 0);
                if (i10 == 1 || (i10 == 0 && !z6)) {
                    j(eVar);
                } else {
                    i(eVar2);
                    j(eVar);
                }
                if (z6) {
                    return;
                }
            } else if (i8 == 0) {
                eVar.f4565u = i6 + 1;
                if (z6) {
                    return;
                }
            } else {
                eVar.f4565u = Math.max(i6, i7) + 1;
                if (!z6) {
                    return;
                }
            }
            eVar = eVar.f4557m;
        }
    }

    private void h(e eVar, e eVar2) {
        e eVar3 = eVar.f4557m;
        eVar.f4557m = null;
        if (eVar2 != null) {
            eVar2.f4557m = eVar3;
        }
        if (eVar3 == null) {
            this.f4543o = eVar2;
        } else if (eVar3.f4558n == eVar) {
            eVar3.f4558n = eVar2;
        } else {
            eVar3.f4559o = eVar2;
        }
    }

    private void i(e eVar) {
        e eVar2 = eVar.f4558n;
        e eVar3 = eVar.f4559o;
        e eVar4 = eVar3.f4558n;
        e eVar5 = eVar3.f4559o;
        eVar.f4559o = eVar4;
        if (eVar4 != null) {
            eVar4.f4557m = eVar;
        }
        h(eVar, eVar3);
        eVar3.f4558n = eVar;
        eVar.f4557m = eVar3;
        int iMax = Math.max(eVar2 != null ? eVar2.f4565u : 0, eVar4 != null ? eVar4.f4565u : 0) + 1;
        eVar.f4565u = iMax;
        eVar3.f4565u = Math.max(iMax, eVar5 != null ? eVar5.f4565u : 0) + 1;
    }

    private void j(e eVar) {
        e eVar2 = eVar.f4558n;
        e eVar3 = eVar.f4559o;
        e eVar4 = eVar2.f4558n;
        e eVar5 = eVar2.f4559o;
        eVar.f4558n = eVar5;
        if (eVar5 != null) {
            eVar5.f4557m = eVar;
        }
        h(eVar, eVar2);
        eVar2.f4559o = eVar;
        eVar.f4557m = eVar2;
        int iMax = Math.max(eVar3 != null ? eVar3.f4565u : 0, eVar5 != null ? eVar5.f4565u : 0) + 1;
        eVar.f4565u = iMax;
        eVar2.f4565u = Math.max(iMax, eVar4 != null ? eVar4.f4565u : 0) + 1;
    }

    e b(Object obj, boolean z6) {
        int iCompareTo;
        e eVar;
        Comparator comparator = this.f4541m;
        e eVar2 = this.f4543o;
        if (eVar2 != null) {
            Comparable comparable = comparator == f4540u ? (Comparable) obj : null;
            while (true) {
                iCompareTo = comparable != null ? comparable.compareTo(eVar2.f4562r) : comparator.compare(obj, eVar2.f4562r);
                if (iCompareTo == 0) {
                    return eVar2;
                }
                e eVar3 = iCompareTo < 0 ? eVar2.f4558n : eVar2.f4559o;
                if (eVar3 == null) {
                    break;
                }
                eVar2 = eVar3;
            }
        } else {
            iCompareTo = 0;
        }
        e eVar4 = eVar2;
        if (!z6) {
            return null;
        }
        e eVar5 = this.f4546r;
        if (eVar4 != null) {
            eVar = new e(this.f4542n, eVar4, obj, eVar5, eVar5.f4561q);
            if (iCompareTo < 0) {
                eVar4.f4558n = eVar;
            } else {
                eVar4.f4559o = eVar;
            }
            e(eVar4, true);
        } else {
            if (comparator == f4540u && !(obj instanceof Comparable)) {
                throw new ClassCastException(obj.getClass().getName() + " is not Comparable");
            }
            eVar = new e(this.f4542n, eVar4, obj, eVar5, eVar5.f4561q);
            this.f4543o = eVar;
        }
        this.f4544p++;
        this.f4545q++;
        return eVar;
    }

    e c(Map.Entry entry) {
        e eVarD = d(entry.getKey());
        if (eVarD == null || !a(eVarD.f4564t, entry.getValue())) {
            return null;
        }
        return eVarD;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        this.f4543o = null;
        this.f4544p = 0;
        this.f4545q++;
        e eVar = this.f4546r;
        eVar.f4561q = eVar;
        eVar.f4560p = eVar;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        return d(obj) != null;
    }

    e d(Object obj) {
        if (obj != null) {
            try {
                return b(obj, false);
            } catch (ClassCastException unused) {
            }
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set entrySet() {
        b bVar = this.f4547s;
        if (bVar != null) {
            return bVar;
        }
        b bVar2 = new b();
        this.f4547s = bVar2;
        return bVar2;
    }

    void f(e eVar, boolean z6) {
        int i6;
        if (z6) {
            e eVar2 = eVar.f4561q;
            eVar2.f4560p = eVar.f4560p;
            eVar.f4560p.f4561q = eVar2;
        }
        e eVar3 = eVar.f4558n;
        e eVar4 = eVar.f4559o;
        e eVar5 = eVar.f4557m;
        int i7 = 0;
        if (eVar3 == null || eVar4 == null) {
            if (eVar3 != null) {
                h(eVar, eVar3);
                eVar.f4558n = null;
            } else if (eVar4 != null) {
                h(eVar, eVar4);
                eVar.f4559o = null;
            } else {
                h(eVar, null);
            }
            e(eVar5, false);
            this.f4544p--;
            this.f4545q++;
            return;
        }
        e eVarB = eVar3.f4565u > eVar4.f4565u ? eVar3.b() : eVar4.a();
        f(eVarB, false);
        e eVar6 = eVar.f4558n;
        if (eVar6 != null) {
            i6 = eVar6.f4565u;
            eVarB.f4558n = eVar6;
            eVar6.f4557m = eVarB;
            eVar.f4558n = null;
        } else {
            i6 = 0;
        }
        e eVar7 = eVar.f4559o;
        if (eVar7 != null) {
            i7 = eVar7.f4565u;
            eVarB.f4559o = eVar7;
            eVar7.f4557m = eVarB;
            eVar.f4559o = null;
        }
        eVarB.f4565u = Math.max(i6, i7) + 1;
        h(eVar, eVarB);
    }

    e g(Object obj) {
        e eVarD = d(obj);
        if (eVarD != null) {
            f(eVarD, true);
        }
        return eVarD;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object get(Object obj) {
        e eVarD = d(obj);
        if (eVarD != null) {
            return eVarD.f4564t;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set keySet() {
        c cVar = this.f4548t;
        if (cVar != null) {
            return cVar;
        }
        c cVar2 = new c();
        this.f4548t = cVar2;
        return cVar2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object put(Object obj, Object obj2) {
        if (obj == null) {
            throw new NullPointerException("key == null");
        }
        if (obj2 == null && !this.f4542n) {
            throw new NullPointerException("value == null");
        }
        e eVarB = b(obj, true);
        Object obj3 = eVarB.f4564t;
        eVarB.f4564t = obj2;
        return obj3;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object remove(Object obj) {
        e eVarG = g(obj);
        if (eVarG != null) {
            return eVarG.f4564t;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.f4544p;
    }

    public h(boolean z6) {
        this(f4540u, z6);
    }

    public h(Comparator comparator, boolean z6) {
        this.f4544p = 0;
        this.f4545q = 0;
        this.f4541m = comparator == null ? f4540u : comparator;
        this.f4542n = z6;
        this.f4546r = new e(z6);
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class e implements Map.Entry {

        /* renamed from: m, reason: collision with root package name */
        e f4557m;

        /* renamed from: n, reason: collision with root package name */
        e f4558n;

        /* renamed from: o, reason: collision with root package name */
        e f4559o;

        /* renamed from: p, reason: collision with root package name */
        e f4560p;

        /* renamed from: q, reason: collision with root package name */
        e f4561q;

        /* renamed from: r, reason: collision with root package name */
        final Object f4562r;

        /* renamed from: s, reason: collision with root package name */
        final boolean f4563s;

        /* renamed from: t, reason: collision with root package name */
        Object f4564t;

        /* renamed from: u, reason: collision with root package name */
        int f4565u;

        e(boolean z6) {
            this.f4562r = null;
            this.f4563s = z6;
            this.f4561q = this;
            this.f4560p = this;
        }

        public e a() {
            e eVar = this;
            for (e eVar2 = this.f4558n; eVar2 != null; eVar2 = eVar2.f4558n) {
                eVar = eVar2;
            }
            return eVar;
        }

        public e b() {
            e eVar = this;
            for (e eVar2 = this.f4559o; eVar2 != null; eVar2 = eVar2.f4559o) {
                eVar = eVar2;
            }
            return eVar;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (obj instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) obj;
                Object obj2 = this.f4562r;
                if (obj2 != null ? obj2.equals(entry.getKey()) : entry.getKey() == null) {
                    Object obj3 = this.f4564t;
                    if (obj3 == null) {
                        if (entry.getValue() == null) {
                            return true;
                        }
                    } else if (obj3.equals(entry.getValue())) {
                        return true;
                    }
                }
            }
            return false;
        }

        @Override // java.util.Map.Entry
        public Object getKey() {
            return this.f4562r;
        }

        @Override // java.util.Map.Entry
        public Object getValue() {
            return this.f4564t;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            Object obj = this.f4562r;
            int iHashCode = obj == null ? 0 : obj.hashCode();
            Object obj2 = this.f4564t;
            return iHashCode ^ (obj2 != null ? obj2.hashCode() : 0);
        }

        @Override // java.util.Map.Entry
        public Object setValue(Object obj) {
            if (obj == null && !this.f4563s) {
                throw new NullPointerException("value == null");
            }
            Object obj2 = this.f4564t;
            this.f4564t = obj;
            return obj2;
        }

        public String toString() {
            return this.f4562r + "=" + this.f4564t;
        }

        e(boolean z6, e eVar, Object obj, e eVar2, e eVar3) {
            this.f4557m = eVar;
            this.f4562r = obj;
            this.f4563s = z6;
            this.f4565u = 1;
            this.f4560p = eVar2;
            this.f4561q = eVar3;
            eVar3.f4560p = this;
            eVar2.f4561q = this;
        }
    }
}
