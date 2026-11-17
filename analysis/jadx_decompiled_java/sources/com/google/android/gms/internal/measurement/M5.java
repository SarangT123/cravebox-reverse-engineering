package com.google.android.gms.internal.measurement;

import java.util.AbstractMap;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
abstract class M5 extends AbstractMap {

    /* renamed from: m, reason: collision with root package name */
    private Object[] f11565m;

    /* renamed from: n, reason: collision with root package name */
    private int f11566n;

    /* renamed from: o, reason: collision with root package name */
    private Map f11567o;

    /* renamed from: p, reason: collision with root package name */
    private boolean f11568p;

    /* renamed from: q, reason: collision with root package name */
    private volatile L5 f11569q;

    /* renamed from: r, reason: collision with root package name */
    private Map f11570r;

    /* synthetic */ M5(byte[] bArr) {
        Map map = Collections.EMPTY_MAP;
        this.f11567o = map;
        this.f11570r = map;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: l, reason: merged with bridge method [inline-methods] */
    public final Object g(int i6) {
        h();
        Object value = ((J5) this.f11565m[i6]).getValue();
        Object[] objArr = this.f11565m;
        System.arraycopy(objArr, i6 + 1, objArr, i6, (this.f11566n - i6) - 1);
        this.f11566n--;
        if (!this.f11567o.isEmpty()) {
            Iterator it = o().entrySet().iterator();
            Object[] objArr2 = this.f11565m;
            int i7 = this.f11566n;
            Map.Entry entry = (Map.Entry) it.next();
            objArr2[i7] = new J5(this, (Comparable) entry.getKey(), entry.getValue());
            this.f11566n++;
            it.remove();
        }
        return value;
    }

    private final int m(Comparable comparable) {
        int i6 = this.f11566n;
        int i7 = i6 - 1;
        int i8 = 0;
        if (i7 >= 0) {
            int iCompareTo = comparable.compareTo(((J5) this.f11565m[i7]).e());
            if (iCompareTo > 0) {
                return -(i6 + 1);
            }
            if (iCompareTo == 0) {
                return i7;
            }
        }
        while (i8 <= i7) {
            int i9 = (i8 + i7) / 2;
            int iCompareTo2 = comparable.compareTo(((J5) this.f11565m[i9]).e());
            if (iCompareTo2 < 0) {
                i7 = i9 - 1;
            } else {
                if (iCompareTo2 <= 0) {
                    return i9;
                }
                i8 = i9 + 1;
            }
        }
        return -(i8 + 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    public final void h() {
        if (this.f11568p) {
            throw new UnsupportedOperationException();
        }
    }

    private final SortedMap o() {
        h();
        if (this.f11567o.isEmpty() && !(this.f11567o instanceof TreeMap)) {
            TreeMap treeMap = new TreeMap();
            this.f11567o = treeMap;
            this.f11570r = treeMap.descendingMap();
        }
        return (SortedMap) this.f11567o;
    }

    public void a() {
        if (this.f11568p) {
            return;
        }
        this.f11567o = this.f11567o.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(this.f11567o);
        this.f11570r = this.f11570r.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(this.f11570r);
        this.f11568p = true;
    }

    public final boolean b() {
        return this.f11568p;
    }

    public final int c() {
        return this.f11566n;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        h();
        if (this.f11566n != 0) {
            this.f11565m = null;
            this.f11566n = 0;
        }
        if (this.f11567o.isEmpty()) {
            return;
        }
        this.f11567o.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        return m(comparable) >= 0 || this.f11567o.containsKey(comparable);
    }

    public final Map.Entry d(int i6) {
        if (i6 < this.f11566n) {
            return (J5) this.f11565m[i6];
        }
        throw new ArrayIndexOutOfBoundsException(i6);
    }

    public final Iterable e() {
        return this.f11567o.isEmpty() ? Collections.EMPTY_SET : this.f11567o.entrySet();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        if (this.f11569q == null) {
            this.f11569q = new L5(this, null);
        }
        return this.f11569q;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof M5)) {
            return super.equals(obj);
        }
        M5 m52 = (M5) obj;
        int size = size();
        if (size != m52.size()) {
            return false;
        }
        int i6 = this.f11566n;
        if (i6 != m52.f11566n) {
            return entrySet().equals(m52.entrySet());
        }
        for (int i7 = 0; i7 < i6; i7++) {
            if (!d(i7).equals(m52.d(i7))) {
                return false;
            }
        }
        if (i6 != size) {
            return this.f11567o.equals(m52.f11567o);
        }
        return true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public final Object put(Comparable comparable, Object obj) {
        h();
        int iM = m(comparable);
        if (iM >= 0) {
            return ((J5) this.f11565m[iM]).setValue(obj);
        }
        h();
        if (this.f11565m == null) {
            this.f11565m = new Object[16];
        }
        int i6 = -(iM + 1);
        if (i6 >= 16) {
            return o().put(comparable, obj);
        }
        if (this.f11566n == 16) {
            J5 j52 = (J5) this.f11565m[15];
            this.f11566n = 15;
            o().put(j52.e(), j52.getValue());
        }
        Object[] objArr = this.f11565m;
        int length = objArr.length;
        System.arraycopy(objArr, i6, objArr, i6 + 1, 15 - i6);
        this.f11565m[i6] = new J5(this, comparable, obj);
        this.f11566n++;
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int iM = m(comparable);
        return iM >= 0 ? ((J5) this.f11565m[iM]).getValue() : this.f11567o.get(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        int i6 = this.f11566n;
        int iHashCode = 0;
        for (int i7 = 0; i7 < i6; i7++) {
            iHashCode += this.f11565m[i7].hashCode();
        }
        return this.f11567o.size() > 0 ? iHashCode + this.f11567o.hashCode() : iHashCode;
    }

    final /* synthetic */ Object[] i() {
        return this.f11565m;
    }

    final /* synthetic */ int j() {
        return this.f11566n;
    }

    final /* synthetic */ Map k() {
        return this.f11567o;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        h();
        Comparable comparable = (Comparable) obj;
        int iM = m(comparable);
        if (iM >= 0) {
            return g(iM);
        }
        if (this.f11567o.isEmpty()) {
            return null;
        }
        return this.f11567o.remove(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.f11566n + this.f11567o.size();
    }
}
