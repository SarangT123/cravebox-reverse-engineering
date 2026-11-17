package androidx.datastore.preferences.protobuf;

import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
abstract class Z extends AbstractMap {

    /* renamed from: m, reason: collision with root package name */
    private List f8372m;

    /* renamed from: n, reason: collision with root package name */
    private Map f8373n;

    /* renamed from: o, reason: collision with root package name */
    private boolean f8374o;

    /* renamed from: p, reason: collision with root package name */
    private volatile f f8375p;

    /* renamed from: q, reason: collision with root package name */
    private Map f8376q;

    /* renamed from: r, reason: collision with root package name */
    private volatile c f8377r;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class a extends Z {
        a() {
            super(null);
        }

        @Override // androidx.datastore.preferences.protobuf.Z
        public void p() {
            if (!o()) {
                if (k() > 0) {
                    androidx.appcompat.app.y.a(j(0).getKey());
                    throw null;
                }
                Iterator it = m().iterator();
                if (it.hasNext()) {
                    androidx.appcompat.app.y.a(((Map.Entry) it.next()).getKey());
                    throw null;
                }
            }
            super.p();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public /* bridge */ /* synthetic */ Object put(Object obj, Object obj2) {
            return super.r((Comparable) obj, obj2);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private class c extends f {
        private c() {
            super(Z.this, null);
        }

        @Override // androidx.datastore.preferences.protobuf.Z.f, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return new b(Z.this, null);
        }

        /* synthetic */ c(Z z6, a aVar) {
            this();
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private class d implements Map.Entry, Comparable {

        /* renamed from: m, reason: collision with root package name */
        private final Comparable f8382m;

        /* renamed from: n, reason: collision with root package name */
        private Object f8383n;

        d(Z z6, Map.Entry entry) {
            this((Comparable) entry.getKey(), entry.getValue());
        }

        private boolean i(Object obj, Object obj2) {
            return obj == null ? obj2 == null : obj.equals(obj2);
        }

        @Override // java.lang.Comparable
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public int compareTo(d dVar) {
            return getKey().compareTo(dVar.getKey());
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            return i(this.f8382m, entry.getKey()) && i(this.f8383n, entry.getValue());
        }

        @Override // java.util.Map.Entry
        public Object getValue() {
            return this.f8383n;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            Comparable comparable = this.f8382m;
            int iHashCode = comparable == null ? 0 : comparable.hashCode();
            Object obj = this.f8383n;
            return iHashCode ^ (obj != null ? obj.hashCode() : 0);
        }

        @Override // java.util.Map.Entry
        /* renamed from: j, reason: merged with bridge method [inline-methods] */
        public Comparable getKey() {
            return this.f8382m;
        }

        @Override // java.util.Map.Entry
        public Object setValue(Object obj) {
            Z.this.g();
            Object obj2 = this.f8383n;
            this.f8383n = obj;
            return obj2;
        }

        public String toString() {
            return this.f8382m + "=" + this.f8383n;
        }

        d(Comparable comparable, Object obj) {
            this.f8382m = comparable;
            this.f8383n = obj;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private class f extends AbstractSet {
        private f() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public boolean add(Map.Entry entry) {
            if (contains(entry)) {
                return false;
            }
            Z.this.r((Comparable) entry.getKey(), entry.getValue());
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            Z.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            Map.Entry entry = (Map.Entry) obj;
            Object obj2 = Z.this.get(entry.getKey());
            Object value = entry.getValue();
            if (obj2 != value) {
                return obj2 != null && obj2.equals(value);
            }
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return new e(Z.this, null);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            Map.Entry entry = (Map.Entry) obj;
            if (!contains(entry)) {
                return false;
            }
            Z.this.remove(entry.getKey());
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return Z.this.size();
        }

        /* synthetic */ f(Z z6, a aVar) {
            this();
        }
    }

    /* synthetic */ Z(a aVar) {
        this();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private int f(java.lang.Comparable r5) {
        /*
            r4 = this;
            java.util.List r0 = r4.f8372m
            int r0 = r0.size()
            int r1 = r0 + (-1)
            if (r1 < 0) goto L23
            java.util.List r2 = r4.f8372m
            java.lang.Object r2 = r2.get(r1)
            androidx.datastore.preferences.protobuf.Z$d r2 = (androidx.datastore.preferences.protobuf.Z.d) r2
            java.lang.Comparable r2 = r2.getKey()
            int r2 = r5.compareTo(r2)
            if (r2 <= 0) goto L20
            int r0 = r0 + 1
        L1e:
            int r5 = -r0
            return r5
        L20:
            if (r2 != 0) goto L23
            return r1
        L23:
            r0 = 0
        L24:
            if (r0 > r1) goto L47
            int r2 = r0 + r1
            int r2 = r2 / 2
            java.util.List r3 = r4.f8372m
            java.lang.Object r3 = r3.get(r2)
            androidx.datastore.preferences.protobuf.Z$d r3 = (androidx.datastore.preferences.protobuf.Z.d) r3
            java.lang.Comparable r3 = r3.getKey()
            int r3 = r5.compareTo(r3)
            if (r3 >= 0) goto L40
            int r2 = r2 + (-1)
            r1 = r2
            goto L24
        L40:
            if (r3 <= 0) goto L46
            int r2 = r2 + 1
            r0 = r2
            goto L24
        L46:
            return r2
        L47:
            int r0 = r0 + 1
            goto L1e
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.Z.f(java.lang.Comparable):int");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        if (this.f8374o) {
            throw new UnsupportedOperationException();
        }
    }

    private void i() {
        g();
        if (!this.f8372m.isEmpty() || (this.f8372m instanceof ArrayList)) {
            return;
        }
        this.f8372m = new ArrayList(16);
    }

    private SortedMap n() {
        g();
        if (this.f8373n.isEmpty() && !(this.f8373n instanceof TreeMap)) {
            TreeMap treeMap = new TreeMap();
            this.f8373n = treeMap;
            this.f8376q = treeMap.descendingMap();
        }
        return (SortedMap) this.f8373n;
    }

    static Z q() {
        return new a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Object s(int i6) {
        g();
        Object value = ((d) this.f8372m.remove(i6)).getValue();
        if (!this.f8373n.isEmpty()) {
            Iterator it = n().entrySet().iterator();
            this.f8372m.add(new d(this, (Map.Entry) it.next()));
            it.remove();
        }
        return value;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        g();
        if (!this.f8372m.isEmpty()) {
            this.f8372m.clear();
        }
        if (this.f8373n.isEmpty()) {
            return;
        }
        this.f8373n.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        return f(comparable) >= 0 || this.f8373n.containsKey(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set entrySet() {
        if (this.f8375p == null) {
            this.f8375p = new f(this, null);
        }
        return this.f8375p;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Z)) {
            return super.equals(obj);
        }
        Z z6 = (Z) obj;
        int size = size();
        if (size != z6.size()) {
            return false;
        }
        int iK = k();
        if (iK != z6.k()) {
            return entrySet().equals(z6.entrySet());
        }
        for (int i6 = 0; i6 < iK; i6++) {
            if (!j(i6).equals(z6.j(i6))) {
                return false;
            }
        }
        if (iK != size) {
            return this.f8373n.equals(z6.f8373n);
        }
        return true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int iF = f(comparable);
        return iF >= 0 ? ((d) this.f8372m.get(iF)).getValue() : this.f8373n.get(comparable);
    }

    Set h() {
        if (this.f8377r == null) {
            this.f8377r = new c(this, null);
        }
        return this.f8377r;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int hashCode() {
        int iK = k();
        int iHashCode = 0;
        for (int i6 = 0; i6 < iK; i6++) {
            iHashCode += ((d) this.f8372m.get(i6)).hashCode();
        }
        return l() > 0 ? iHashCode + this.f8373n.hashCode() : iHashCode;
    }

    public Map.Entry j(int i6) {
        return (Map.Entry) this.f8372m.get(i6);
    }

    public int k() {
        return this.f8372m.size();
    }

    public int l() {
        return this.f8373n.size();
    }

    public Iterable m() {
        return this.f8373n.isEmpty() ? Collections.EMPTY_SET : this.f8373n.entrySet();
    }

    public boolean o() {
        return this.f8374o;
    }

    public void p() {
        if (this.f8374o) {
            return;
        }
        this.f8373n = this.f8373n.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(this.f8373n);
        this.f8376q = this.f8376q.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(this.f8376q);
        this.f8374o = true;
    }

    public Object r(Comparable comparable, Object obj) {
        g();
        int iF = f(comparable);
        if (iF >= 0) {
            return ((d) this.f8372m.get(iF)).setValue(obj);
        }
        i();
        int i6 = -(iF + 1);
        if (i6 >= 16) {
            return n().put(comparable, obj);
        }
        if (this.f8372m.size() == 16) {
            d dVar = (d) this.f8372m.remove(15);
            n().put(dVar.getKey(), dVar.getValue());
        }
        this.f8372m.add(i6, new d(comparable, obj));
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object remove(Object obj) {
        g();
        Comparable comparable = (Comparable) obj;
        int iF = f(comparable);
        if (iF >= 0) {
            return s(iF);
        }
        if (this.f8373n.isEmpty()) {
            return null;
        }
        return this.f8373n.remove(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.f8372m.size() + this.f8373n.size();
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private class b implements Iterator {

        /* renamed from: m, reason: collision with root package name */
        private int f8378m;

        /* renamed from: n, reason: collision with root package name */
        private Iterator f8379n;

        private b() {
            this.f8378m = Z.this.f8372m.size();
        }

        private Iterator c() {
            if (this.f8379n == null) {
                this.f8379n = Z.this.f8376q.entrySet().iterator();
            }
            return this.f8379n;
        }

        @Override // java.util.Iterator
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public Map.Entry next() {
            if (c().hasNext()) {
                return (Map.Entry) c().next();
            }
            List list = Z.this.f8372m;
            int i6 = this.f8378m - 1;
            this.f8378m = i6;
            return (Map.Entry) list.get(i6);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            int i6 = this.f8378m;
            return (i6 > 0 && i6 <= Z.this.f8372m.size()) || c().hasNext();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }

        /* synthetic */ b(Z z6, a aVar) {
            this();
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private class e implements Iterator {

        /* renamed from: m, reason: collision with root package name */
        private int f8385m;

        /* renamed from: n, reason: collision with root package name */
        private boolean f8386n;

        /* renamed from: o, reason: collision with root package name */
        private Iterator f8387o;

        private e() {
            this.f8385m = -1;
        }

        private Iterator c() {
            if (this.f8387o == null) {
                this.f8387o = Z.this.f8373n.entrySet().iterator();
            }
            return this.f8387o;
        }

        @Override // java.util.Iterator
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public Map.Entry next() {
            this.f8386n = true;
            int i6 = this.f8385m + 1;
            this.f8385m = i6;
            return i6 < Z.this.f8372m.size() ? (Map.Entry) Z.this.f8372m.get(this.f8385m) : (Map.Entry) c().next();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f8385m + 1 < Z.this.f8372m.size() || (!Z.this.f8373n.isEmpty() && c().hasNext());
        }

        @Override // java.util.Iterator
        public void remove() {
            if (!this.f8386n) {
                throw new IllegalStateException("remove() was called before next()");
            }
            this.f8386n = false;
            Z.this.g();
            if (this.f8385m >= Z.this.f8372m.size()) {
                c().remove();
                return;
            }
            Z z6 = Z.this;
            int i6 = this.f8385m;
            this.f8385m = i6 - 1;
            z6.s(i6);
        }

        /* synthetic */ e(Z z6, a aVar) {
            this();
        }
    }

    private Z() {
        this.f8372m = Collections.EMPTY_LIST;
        Map map = Collections.EMPTY_MAP;
        this.f8373n = map;
        this.f8376q = map;
    }
}
