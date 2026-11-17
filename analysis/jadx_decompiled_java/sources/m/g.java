package m;

import java.util.ConcurrentModificationException;
import java.util.Map;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class g {

    /* renamed from: p, reason: collision with root package name */
    static Object[] f16384p;

    /* renamed from: q, reason: collision with root package name */
    static int f16385q;

    /* renamed from: r, reason: collision with root package name */
    static Object[] f16386r;

    /* renamed from: s, reason: collision with root package name */
    static int f16387s;

    /* renamed from: m, reason: collision with root package name */
    int[] f16388m;

    /* renamed from: n, reason: collision with root package name */
    Object[] f16389n;

    /* renamed from: o, reason: collision with root package name */
    int f16390o;

    public g() {
        this.f16388m = AbstractC1681c.f16353a;
        this.f16389n = AbstractC1681c.f16355c;
        this.f16390o = 0;
    }

    private void a(int i6) {
        if (i6 == 8) {
            synchronized (g.class) {
                try {
                    Object[] objArr = f16386r;
                    if (objArr != null) {
                        this.f16389n = objArr;
                        f16386r = (Object[]) objArr[0];
                        this.f16388m = (int[]) objArr[1];
                        objArr[1] = null;
                        objArr[0] = null;
                        f16387s--;
                        return;
                    }
                } finally {
                }
            }
        } else if (i6 == 4) {
            synchronized (g.class) {
                try {
                    Object[] objArr2 = f16384p;
                    if (objArr2 != null) {
                        this.f16389n = objArr2;
                        f16384p = (Object[]) objArr2[0];
                        this.f16388m = (int[]) objArr2[1];
                        objArr2[1] = null;
                        objArr2[0] = null;
                        f16385q--;
                        return;
                    }
                } finally {
                }
            }
        }
        this.f16388m = new int[i6];
        this.f16389n = new Object[i6 << 1];
    }

    private static int b(int[] iArr, int i6, int i7) {
        try {
            return AbstractC1681c.a(iArr, i6, i7);
        } catch (ArrayIndexOutOfBoundsException unused) {
            throw new ConcurrentModificationException();
        }
    }

    private static void d(int[] iArr, Object[] objArr, int i6) {
        if (iArr.length == 8) {
            synchronized (g.class) {
                try {
                    if (f16387s < 10) {
                        objArr[0] = f16386r;
                        objArr[1] = iArr;
                        for (int i7 = (i6 << 1) - 1; i7 >= 2; i7--) {
                            objArr[i7] = null;
                        }
                        f16386r = objArr;
                        f16387s++;
                    }
                } finally {
                }
            }
            return;
        }
        if (iArr.length == 4) {
            synchronized (g.class) {
                try {
                    if (f16385q < 10) {
                        objArr[0] = f16384p;
                        objArr[1] = iArr;
                        for (int i8 = (i6 << 1) - 1; i8 >= 2; i8--) {
                            objArr[i8] = null;
                        }
                        f16384p = objArr;
                        f16385q++;
                    }
                } finally {
                }
            }
        }
    }

    public void c(int i6) {
        int i7 = this.f16390o;
        int[] iArr = this.f16388m;
        if (iArr.length < i6) {
            Object[] objArr = this.f16389n;
            a(i6);
            if (this.f16390o > 0) {
                System.arraycopy(iArr, 0, this.f16388m, 0, i7);
                System.arraycopy(objArr, 0, this.f16389n, 0, i7 << 1);
            }
            d(iArr, objArr, i7);
        }
        if (this.f16390o != i7) {
            throw new ConcurrentModificationException();
        }
    }

    public void clear() {
        int i6 = this.f16390o;
        if (i6 > 0) {
            int[] iArr = this.f16388m;
            Object[] objArr = this.f16389n;
            this.f16388m = AbstractC1681c.f16353a;
            this.f16389n = AbstractC1681c.f16355c;
            this.f16390o = 0;
            d(iArr, objArr, i6);
        }
        if (this.f16390o > 0) {
            throw new ConcurrentModificationException();
        }
    }

    public boolean containsKey(Object obj) {
        return f(obj) >= 0;
    }

    public boolean containsValue(Object obj) {
        return h(obj) >= 0;
    }

    int e(Object obj, int i6) {
        int i7 = this.f16390o;
        if (i7 == 0) {
            return -1;
        }
        int iB = b(this.f16388m, i7, i6);
        if (iB < 0 || obj.equals(this.f16389n[iB << 1])) {
            return iB;
        }
        int i8 = iB + 1;
        while (i8 < i7 && this.f16388m[i8] == i6) {
            if (obj.equals(this.f16389n[i8 << 1])) {
                return i8;
            }
            i8++;
        }
        for (int i9 = iB - 1; i9 >= 0 && this.f16388m[i9] == i6; i9--) {
            if (obj.equals(this.f16389n[i9 << 1])) {
                return i9;
            }
        }
        return ~i8;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof g) {
            g gVar = (g) obj;
            if (size() != gVar.size()) {
                return false;
            }
            for (int i6 = 0; i6 < this.f16390o; i6++) {
                try {
                    Object objI = i(i6);
                    Object objL = l(i6);
                    Object obj2 = gVar.get(objI);
                    if (objL == null) {
                        if (obj2 != null || !gVar.containsKey(objI)) {
                            return false;
                        }
                    } else if (!objL.equals(obj2)) {
                        return false;
                    }
                } catch (ClassCastException | NullPointerException unused) {
                    return false;
                }
            }
            return true;
        }
        if (obj instanceof Map) {
            Map map = (Map) obj;
            if (size() != map.size()) {
                return false;
            }
            for (int i7 = 0; i7 < this.f16390o; i7++) {
                try {
                    Object objI2 = i(i7);
                    Object objL2 = l(i7);
                    Object obj3 = map.get(objI2);
                    if (objL2 == null) {
                        if (obj3 != null || !map.containsKey(objI2)) {
                            return false;
                        }
                    } else if (!objL2.equals(obj3)) {
                        return false;
                    }
                } catch (ClassCastException | NullPointerException unused2) {
                }
            }
            return true;
        }
        return false;
    }

    public int f(Object obj) {
        return obj == null ? g() : e(obj, obj.hashCode());
    }

    int g() {
        int i6 = this.f16390o;
        if (i6 == 0) {
            return -1;
        }
        int iB = b(this.f16388m, i6, 0);
        if (iB < 0 || this.f16389n[iB << 1] == null) {
            return iB;
        }
        int i7 = iB + 1;
        while (i7 < i6 && this.f16388m[i7] == 0) {
            if (this.f16389n[i7 << 1] == null) {
                return i7;
            }
            i7++;
        }
        for (int i8 = iB - 1; i8 >= 0 && this.f16388m[i8] == 0; i8--) {
            if (this.f16389n[i8 << 1] == null) {
                return i8;
            }
        }
        return ~i7;
    }

    public Object get(Object obj) {
        return getOrDefault(obj, null);
    }

    public Object getOrDefault(Object obj, Object obj2) {
        int iF = f(obj);
        return iF >= 0 ? this.f16389n[(iF << 1) + 1] : obj2;
    }

    int h(Object obj) {
        int i6 = this.f16390o * 2;
        Object[] objArr = this.f16389n;
        if (obj == null) {
            for (int i7 = 1; i7 < i6; i7 += 2) {
                if (objArr[i7] == null) {
                    return i7 >> 1;
                }
            }
            return -1;
        }
        for (int i8 = 1; i8 < i6; i8 += 2) {
            if (obj.equals(objArr[i8])) {
                return i8 >> 1;
            }
        }
        return -1;
    }

    public int hashCode() {
        int[] iArr = this.f16388m;
        Object[] objArr = this.f16389n;
        int i6 = this.f16390o;
        int i7 = 1;
        int i8 = 0;
        int iHashCode = 0;
        while (i8 < i6) {
            Object obj = objArr[i7];
            iHashCode += (obj == null ? 0 : obj.hashCode()) ^ iArr[i8];
            i8++;
            i7 += 2;
        }
        return iHashCode;
    }

    public Object i(int i6) {
        return this.f16389n[i6 << 1];
    }

    public boolean isEmpty() {
        return this.f16390o <= 0;
    }

    public Object j(int i6) {
        Object[] objArr = this.f16389n;
        int i7 = i6 << 1;
        Object obj = objArr[i7 + 1];
        int i8 = this.f16390o;
        int i9 = 0;
        if (i8 <= 1) {
            d(this.f16388m, objArr, i8);
            this.f16388m = AbstractC1681c.f16353a;
            this.f16389n = AbstractC1681c.f16355c;
        } else {
            int i10 = i8 - 1;
            int[] iArr = this.f16388m;
            if (iArr.length <= 8 || i8 >= iArr.length / 3) {
                if (i6 < i10) {
                    int i11 = i6 + 1;
                    int i12 = i10 - i6;
                    System.arraycopy(iArr, i11, iArr, i6, i12);
                    Object[] objArr2 = this.f16389n;
                    System.arraycopy(objArr2, i11 << 1, objArr2, i7, i12 << 1);
                }
                Object[] objArr3 = this.f16389n;
                int i13 = i10 << 1;
                objArr3[i13] = null;
                objArr3[i13 + 1] = null;
            } else {
                a(i8 > 8 ? i8 + (i8 >> 1) : 8);
                if (i8 != this.f16390o) {
                    throw new ConcurrentModificationException();
                }
                if (i6 > 0) {
                    System.arraycopy(iArr, 0, this.f16388m, 0, i6);
                    System.arraycopy(objArr, 0, this.f16389n, 0, i7);
                }
                if (i6 < i10) {
                    int i14 = i6 + 1;
                    int i15 = i10 - i6;
                    System.arraycopy(iArr, i14, this.f16388m, i6, i15);
                    System.arraycopy(objArr, i14 << 1, this.f16389n, i7, i15 << 1);
                }
            }
            i9 = i10;
        }
        if (i8 != this.f16390o) {
            throw new ConcurrentModificationException();
        }
        this.f16390o = i9;
        return obj;
    }

    public Object k(int i6, Object obj) {
        int i7 = (i6 << 1) + 1;
        Object[] objArr = this.f16389n;
        Object obj2 = objArr[i7];
        objArr[i7] = obj;
        return obj2;
    }

    public Object l(int i6) {
        return this.f16389n[(i6 << 1) + 1];
    }

    public Object put(Object obj, Object obj2) {
        int i6;
        int iE;
        int i7 = this.f16390o;
        if (obj == null) {
            iE = g();
            i6 = 0;
        } else {
            int iHashCode = obj.hashCode();
            i6 = iHashCode;
            iE = e(obj, iHashCode);
        }
        if (iE >= 0) {
            int i8 = (iE << 1) + 1;
            Object[] objArr = this.f16389n;
            Object obj3 = objArr[i8];
            objArr[i8] = obj2;
            return obj3;
        }
        int i9 = ~iE;
        int[] iArr = this.f16388m;
        if (i7 >= iArr.length) {
            int i10 = 8;
            if (i7 >= 8) {
                i10 = (i7 >> 1) + i7;
            } else if (i7 < 4) {
                i10 = 4;
            }
            Object[] objArr2 = this.f16389n;
            a(i10);
            if (i7 != this.f16390o) {
                throw new ConcurrentModificationException();
            }
            int[] iArr2 = this.f16388m;
            if (iArr2.length > 0) {
                System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
                System.arraycopy(objArr2, 0, this.f16389n, 0, objArr2.length);
            }
            d(iArr, objArr2, i7);
        }
        if (i9 < i7) {
            int[] iArr3 = this.f16388m;
            int i11 = i9 + 1;
            System.arraycopy(iArr3, i9, iArr3, i11, i7 - i9);
            Object[] objArr3 = this.f16389n;
            System.arraycopy(objArr3, i9 << 1, objArr3, i11 << 1, (this.f16390o - i9) << 1);
        }
        int i12 = this.f16390o;
        if (i7 == i12) {
            int[] iArr4 = this.f16388m;
            if (i9 < iArr4.length) {
                iArr4[i9] = i6;
                Object[] objArr4 = this.f16389n;
                int i13 = i9 << 1;
                objArr4[i13] = obj;
                objArr4[i13 + 1] = obj2;
                this.f16390o = i12 + 1;
                return null;
            }
        }
        throw new ConcurrentModificationException();
    }

    public Object putIfAbsent(Object obj, Object obj2) {
        Object obj3 = get(obj);
        return obj3 == null ? put(obj, obj2) : obj3;
    }

    public Object remove(Object obj) {
        int iF = f(obj);
        if (iF >= 0) {
            return j(iF);
        }
        return null;
    }

    public Object replace(Object obj, Object obj2) {
        int iF = f(obj);
        if (iF >= 0) {
            return k(iF, obj2);
        }
        return null;
    }

    public int size() {
        return this.f16390o;
    }

    public String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f16390o * 28);
        sb.append('{');
        for (int i6 = 0; i6 < this.f16390o; i6++) {
            if (i6 > 0) {
                sb.append(", ");
            }
            Object objI = i(i6);
            if (objI != this) {
                sb.append(objI);
            } else {
                sb.append("(this Map)");
            }
            sb.append('=');
            Object objL = l(i6);
            if (objL != this) {
                sb.append(objL);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }

    public boolean remove(Object obj, Object obj2) {
        int iF = f(obj);
        if (iF < 0) {
            return false;
        }
        Object objL = l(iF);
        if (obj2 != objL && (obj2 == null || !obj2.equals(objL))) {
            return false;
        }
        j(iF);
        return true;
    }

    public boolean replace(Object obj, Object obj2, Object obj3) {
        int iF = f(obj);
        if (iF < 0) {
            return false;
        }
        Object objL = l(iF);
        if (objL != obj2 && (obj2 == null || !obj2.equals(objL))) {
            return false;
        }
        k(iF, obj3);
        return true;
    }

    public g(int i6) {
        if (i6 == 0) {
            this.f16388m = AbstractC1681c.f16353a;
            this.f16389n = AbstractC1681c.f16355c;
        } else {
            a(i6);
        }
        this.f16390o = 0;
    }
}
