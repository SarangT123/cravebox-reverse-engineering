package D2;

import D2.h;
import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class j implements Map, Serializable {

    /* renamed from: p, reason: collision with root package name */
    static final Map.Entry[] f321p = new Map.Entry[0];

    /* renamed from: m, reason: collision with root package name */
    private transient k f322m;

    /* renamed from: n, reason: collision with root package name */
    private transient k f323n;

    /* renamed from: o, reason: collision with root package name */
    private transient h f324o;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static class a {

        /* renamed from: a, reason: collision with root package name */
        Comparator f325a;

        /* renamed from: b, reason: collision with root package name */
        Object[] f326b;

        /* renamed from: c, reason: collision with root package name */
        int f327c;

        /* renamed from: d, reason: collision with root package name */
        boolean f328d;

        /* renamed from: e, reason: collision with root package name */
        C0010a f329e;

        /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
        /* renamed from: D2.j$a$a, reason: collision with other inner class name */
        static final class C0010a {

            /* renamed from: a, reason: collision with root package name */
            private final Object f330a;

            /* renamed from: b, reason: collision with root package name */
            private final Object f331b;

            /* renamed from: c, reason: collision with root package name */
            private final Object f332c;

            C0010a(Object obj, Object obj2, Object obj3) {
                this.f330a = obj;
                this.f331b = obj2;
                this.f332c = obj3;
            }

            IllegalArgumentException a() {
                String strValueOf = String.valueOf(this.f330a);
                String strValueOf2 = String.valueOf(this.f331b);
                String strValueOf3 = String.valueOf(this.f330a);
                String strValueOf4 = String.valueOf(this.f332c);
                StringBuilder sb = new StringBuilder(strValueOf.length() + 39 + strValueOf2.length() + strValueOf3.length() + strValueOf4.length());
                sb.append("Multiple entries with same key: ");
                sb.append(strValueOf);
                sb.append("=");
                sb.append(strValueOf2);
                sb.append(" and ");
                sb.append(strValueOf3);
                sb.append("=");
                sb.append(strValueOf4);
                return new IllegalArgumentException(sb.toString());
            }
        }

        public a() {
            this(4);
        }

        private j b(boolean z6) {
            Object[] objArrE;
            C0010a c0010a;
            C0010a c0010a2;
            if (z6 && (c0010a2 = this.f329e) != null) {
                throw c0010a2.a();
            }
            int length = this.f327c;
            if (this.f325a == null) {
                objArrE = this.f326b;
            } else {
                if (this.f328d) {
                    this.f326b = Arrays.copyOf(this.f326b, length * 2);
                }
                objArrE = this.f326b;
                if (!z6) {
                    objArrE = e(objArrE, this.f327c);
                    if (objArrE.length < this.f326b.length) {
                        length = objArrE.length >>> 1;
                    }
                }
                j(objArrE, length, this.f325a);
            }
            this.f328d = true;
            u uVarN = u.n(length, objArrE, this);
            if (!z6 || (c0010a = this.f329e) == null) {
                return uVarN;
            }
            throw c0010a.a();
        }

        private void d(int i6) {
            int i7 = i6 * 2;
            Object[] objArr = this.f326b;
            if (i7 > objArr.length) {
                this.f326b = Arrays.copyOf(objArr, h.b.a(objArr.length, i7));
                this.f328d = false;
            }
        }

        private Object[] e(Object[] objArr, int i6) {
            HashSet hashSet = new HashSet();
            BitSet bitSet = new BitSet();
            for (int i7 = i6 - 1; i7 >= 0; i7--) {
                Object obj = objArr[i7 * 2];
                Objects.requireNonNull(obj);
                if (!hashSet.add(obj)) {
                    bitSet.set(i7);
                }
            }
            if (bitSet.isEmpty()) {
                return objArr;
            }
            Object[] objArr2 = new Object[(i6 - bitSet.cardinality()) * 2];
            int i8 = 0;
            int i9 = 0;
            while (i8 < i6 * 2) {
                if (bitSet.get(i8 >>> 1)) {
                    i8 += 2;
                } else {
                    int i10 = i9 + 1;
                    int i11 = i8 + 1;
                    Object obj2 = objArr[i8];
                    Objects.requireNonNull(obj2);
                    objArr2[i9] = obj2;
                    i9 += 2;
                    i8 += 2;
                    Object obj3 = objArr[i11];
                    Objects.requireNonNull(obj3);
                    objArr2[i10] = obj3;
                }
            }
            return objArr2;
        }

        static void j(Object[] objArr, int i6, Comparator comparator) {
            Map.Entry[] entryArr = new Map.Entry[i6];
            for (int i7 = 0; i7 < i6; i7++) {
                int i8 = i7 * 2;
                Object obj = objArr[i8];
                Objects.requireNonNull(obj);
                Object obj2 = objArr[i8 + 1];
                Objects.requireNonNull(obj2);
                entryArr[i7] = new AbstractMap.SimpleImmutableEntry(obj, obj2);
            }
            Arrays.sort(entryArr, 0, i6, r.a(comparator).b(o.c()));
            for (int i9 = 0; i9 < i6; i9++) {
                int i10 = i9 * 2;
                objArr[i10] = entryArr[i9].getKey();
                objArr[i10 + 1] = entryArr[i9].getValue();
            }
        }

        public j a() {
            return c();
        }

        public j c() {
            return b(true);
        }

        public a f(Object obj, Object obj2) {
            d(this.f327c + 1);
            d.a(obj, obj2);
            Object[] objArr = this.f326b;
            int i6 = this.f327c;
            objArr[i6 * 2] = obj;
            objArr[(i6 * 2) + 1] = obj2;
            this.f327c = i6 + 1;
            return this;
        }

        public a g(Map.Entry entry) {
            return f(entry.getKey(), entry.getValue());
        }

        public a h(Iterable iterable) {
            if (iterable instanceof Collection) {
                d(this.f327c + ((Collection) iterable).size());
            }
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                g((Map.Entry) it.next());
            }
            return this;
        }

        public a i(Map map) {
            return h(map.entrySet());
        }

        a(int i6) {
            this.f326b = new Object[i6 * 2];
            this.f327c = 0;
            this.f328d = false;
        }
    }

    j() {
    }

    public static a a() {
        return new a();
    }

    public static j b(Iterable iterable) {
        a aVar = new a(iterable instanceof Collection ? ((Collection) iterable).size() : 4);
        aVar.h(iterable);
        return aVar.a();
    }

    public static j h() {
        return u.f342t;
    }

    public static j i(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8) {
        d.a(obj, obj2);
        d.a(obj3, obj4);
        d.a(obj5, obj6);
        d.a(obj7, obj8);
        return u.m(4, new Object[]{obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8});
    }

    public static j j(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10) {
        d.a(obj, obj2);
        d.a(obj3, obj4);
        d.a(obj5, obj6);
        d.a(obj7, obj8);
        d.a(obj9, obj10);
        return u.m(5, new Object[]{obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8, obj9, obj10});
    }

    public static j k(Map.Entry... entryArr) {
        return b(Arrays.asList(entryArr));
    }

    abstract k c();

    @Override // java.util.Map
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public boolean containsKey(Object obj) {
        return get(obj) != null;
    }

    @Override // java.util.Map
    public boolean containsValue(Object obj) {
        return values().contains(obj);
    }

    abstract k d();

    abstract h e();

    @Override // java.util.Map
    public boolean equals(Object obj) {
        return o.a(this, obj);
    }

    @Override // java.util.Map
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public k entrySet() {
        k kVar = this.f322m;
        if (kVar != null) {
            return kVar;
        }
        k kVarC = c();
        this.f322m = kVarC;
        return kVarC;
    }

    @Override // java.util.Map
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public k keySet() {
        k kVar = this.f323n;
        if (kVar != null) {
            return kVar;
        }
        k kVarD = d();
        this.f323n = kVarD;
        return kVarD;
    }

    @Override // java.util.Map
    public abstract Object get(Object obj);

    @Override // java.util.Map
    public final Object getOrDefault(Object obj, Object obj2) {
        Object obj3 = get(obj);
        return obj3 != null ? obj3 : obj2;
    }

    @Override // java.util.Map
    public int hashCode() {
        return w.b(entrySet());
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.Map
    /* renamed from: l, reason: merged with bridge method [inline-methods] */
    public h values() {
        h hVar = this.f324o;
        if (hVar != null) {
            return hVar;
        }
        h hVarE = e();
        this.f324o = hVarE;
        return hVarE;
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        throw new UnsupportedOperationException();
    }

    public String toString() {
        return o.b(this);
    }
}
