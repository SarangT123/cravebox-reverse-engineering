package m;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: m.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1680b implements Collection, Set {

    /* renamed from: q, reason: collision with root package name */
    private static final int[] f16342q = new int[0];

    /* renamed from: r, reason: collision with root package name */
    private static final Object[] f16343r = new Object[0];

    /* renamed from: s, reason: collision with root package name */
    private static Object[] f16344s;

    /* renamed from: t, reason: collision with root package name */
    private static int f16345t;

    /* renamed from: u, reason: collision with root package name */
    private static Object[] f16346u;

    /* renamed from: v, reason: collision with root package name */
    private static int f16347v;

    /* renamed from: m, reason: collision with root package name */
    private int[] f16348m;

    /* renamed from: n, reason: collision with root package name */
    Object[] f16349n;

    /* renamed from: o, reason: collision with root package name */
    int f16350o;

    /* renamed from: p, reason: collision with root package name */
    private f f16351p;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: m.b$a */
    class a extends f {
        a() {
        }

        @Override // m.f
        protected void a() {
            C1680b.this.clear();
        }

        @Override // m.f
        protected Object b(int i6, int i7) {
            return C1680b.this.f16349n[i6];
        }

        @Override // m.f
        protected Map c() {
            throw new UnsupportedOperationException("not a map");
        }

        @Override // m.f
        protected int d() {
            return C1680b.this.f16350o;
        }

        @Override // m.f
        protected int e(Object obj) {
            return C1680b.this.indexOf(obj);
        }

        @Override // m.f
        protected int f(Object obj) {
            return C1680b.this.indexOf(obj);
        }

        @Override // m.f
        protected void g(Object obj, Object obj2) {
            C1680b.this.add(obj);
        }

        @Override // m.f
        protected void h(int i6) {
            C1680b.this.m(i6);
        }

        @Override // m.f
        protected Object i(int i6, Object obj) {
            throw new UnsupportedOperationException("not a map");
        }
    }

    public C1680b() {
        this(0);
    }

    private void c(int i6) {
        if (i6 == 8) {
            synchronized (C1680b.class) {
                try {
                    Object[] objArr = f16346u;
                    if (objArr != null) {
                        this.f16349n = objArr;
                        f16346u = (Object[]) objArr[0];
                        this.f16348m = (int[]) objArr[1];
                        objArr[1] = null;
                        objArr[0] = null;
                        f16347v--;
                        return;
                    }
                } finally {
                }
            }
        } else if (i6 == 4) {
            synchronized (C1680b.class) {
                try {
                    Object[] objArr2 = f16344s;
                    if (objArr2 != null) {
                        this.f16349n = objArr2;
                        f16344s = (Object[]) objArr2[0];
                        this.f16348m = (int[]) objArr2[1];
                        objArr2[1] = null;
                        objArr2[0] = null;
                        f16345t--;
                        return;
                    }
                } finally {
                }
            }
        }
        this.f16348m = new int[i6];
        this.f16349n = new Object[i6];
    }

    private static void e(int[] iArr, Object[] objArr, int i6) {
        if (iArr.length == 8) {
            synchronized (C1680b.class) {
                try {
                    if (f16347v < 10) {
                        objArr[0] = f16346u;
                        objArr[1] = iArr;
                        for (int i7 = i6 - 1; i7 >= 2; i7--) {
                            objArr[i7] = null;
                        }
                        f16346u = objArr;
                        f16347v++;
                    }
                } finally {
                }
            }
            return;
        }
        if (iArr.length == 4) {
            synchronized (C1680b.class) {
                try {
                    if (f16345t < 10) {
                        objArr[0] = f16344s;
                        objArr[1] = iArr;
                        for (int i8 = i6 - 1; i8 >= 2; i8--) {
                            objArr[i8] = null;
                        }
                        f16344s = objArr;
                        f16345t++;
                    }
                } finally {
                }
            }
        }
    }

    private f f() {
        if (this.f16351p == null) {
            this.f16351p = new a();
        }
        return this.f16351p;
    }

    private int i(Object obj, int i6) {
        int i7 = this.f16350o;
        if (i7 == 0) {
            return -1;
        }
        int iA = AbstractC1681c.a(this.f16348m, i7, i6);
        if (iA < 0 || obj.equals(this.f16349n[iA])) {
            return iA;
        }
        int i8 = iA + 1;
        while (i8 < i7 && this.f16348m[i8] == i6) {
            if (obj.equals(this.f16349n[i8])) {
                return i8;
            }
            i8++;
        }
        for (int i9 = iA - 1; i9 >= 0 && this.f16348m[i9] == i6; i9--) {
            if (obj.equals(this.f16349n[i9])) {
                return i9;
            }
        }
        return ~i8;
    }

    private int l() {
        int i6 = this.f16350o;
        if (i6 == 0) {
            return -1;
        }
        int iA = AbstractC1681c.a(this.f16348m, i6, 0);
        if (iA < 0 || this.f16349n[iA] == null) {
            return iA;
        }
        int i7 = iA + 1;
        while (i7 < i6 && this.f16348m[i7] == 0) {
            if (this.f16349n[i7] == null) {
                return i7;
            }
            i7++;
        }
        for (int i8 = iA - 1; i8 >= 0 && this.f16348m[i8] == 0; i8--) {
            if (this.f16349n[i8] == null) {
                return i8;
            }
        }
        return ~i7;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean add(Object obj) {
        int i6;
        int i7;
        if (obj == null) {
            i7 = l();
            i6 = 0;
        } else {
            int iHashCode = obj.hashCode();
            i6 = iHashCode;
            i7 = i(obj, iHashCode);
        }
        if (i7 >= 0) {
            return false;
        }
        int i8 = ~i7;
        int i9 = this.f16350o;
        int[] iArr = this.f16348m;
        if (i9 >= iArr.length) {
            int i10 = 8;
            if (i9 >= 8) {
                i10 = (i9 >> 1) + i9;
            } else if (i9 < 4) {
                i10 = 4;
            }
            Object[] objArr = this.f16349n;
            c(i10);
            int[] iArr2 = this.f16348m;
            if (iArr2.length > 0) {
                System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
                System.arraycopy(objArr, 0, this.f16349n, 0, objArr.length);
            }
            e(iArr, objArr, this.f16350o);
        }
        int i11 = this.f16350o;
        if (i8 < i11) {
            int[] iArr3 = this.f16348m;
            int i12 = i8 + 1;
            System.arraycopy(iArr3, i8, iArr3, i12, i11 - i8);
            Object[] objArr2 = this.f16349n;
            System.arraycopy(objArr2, i8, objArr2, i12, this.f16350o - i8);
        }
        this.f16348m[i8] = i6;
        this.f16349n[i8] = obj;
        this.f16350o++;
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean addAll(Collection collection) {
        d(this.f16350o + collection.size());
        Iterator it = collection.iterator();
        boolean zAdd = false;
        while (it.hasNext()) {
            zAdd |= add(it.next());
        }
        return zAdd;
    }

    @Override // java.util.Collection, java.util.Set
    public void clear() {
        int i6 = this.f16350o;
        if (i6 != 0) {
            e(this.f16348m, this.f16349n, i6);
            this.f16348m = f16342q;
            this.f16349n = f16343r;
            this.f16350o = 0;
        }
    }

    @Override // java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean containsAll(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    public void d(int i6) {
        int[] iArr = this.f16348m;
        if (iArr.length < i6) {
            Object[] objArr = this.f16349n;
            c(i6);
            int i7 = this.f16350o;
            if (i7 > 0) {
                System.arraycopy(iArr, 0, this.f16348m, 0, i7);
                System.arraycopy(objArr, 0, this.f16349n, 0, this.f16350o);
            }
            e(iArr, objArr, this.f16350o);
        }
    }

    @Override // java.util.Collection, java.util.Set
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Set) {
            Set set = (Set) obj;
            if (size() != set.size()) {
                return false;
            }
            for (int i6 = 0; i6 < this.f16350o; i6++) {
                try {
                    if (!set.contains(n(i6))) {
                        return false;
                    }
                } catch (ClassCastException | NullPointerException unused) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        int[] iArr = this.f16348m;
        int i6 = this.f16350o;
        int i7 = 0;
        for (int i8 = 0; i8 < i6; i8++) {
            i7 += iArr[i8];
        }
        return i7;
    }

    public int indexOf(Object obj) {
        return obj == null ? l() : i(obj, obj.hashCode());
    }

    @Override // java.util.Collection, java.util.Set
    public boolean isEmpty() {
        return this.f16350o <= 0;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator iterator() {
        return f().m().iterator();
    }

    public Object m(int i6) {
        Object[] objArr = this.f16349n;
        Object obj = objArr[i6];
        int i7 = this.f16350o;
        if (i7 <= 1) {
            e(this.f16348m, objArr, i7);
            this.f16348m = f16342q;
            this.f16349n = f16343r;
            this.f16350o = 0;
            return obj;
        }
        int[] iArr = this.f16348m;
        if (iArr.length <= 8 || i7 >= iArr.length / 3) {
            int i8 = i7 - 1;
            this.f16350o = i8;
            if (i6 < i8) {
                int i9 = i6 + 1;
                System.arraycopy(iArr, i9, iArr, i6, i8 - i6);
                Object[] objArr2 = this.f16349n;
                System.arraycopy(objArr2, i9, objArr2, i6, this.f16350o - i6);
            }
            this.f16349n[this.f16350o] = null;
            return obj;
        }
        c(i7 > 8 ? i7 + (i7 >> 1) : 8);
        this.f16350o--;
        if (i6 > 0) {
            System.arraycopy(iArr, 0, this.f16348m, 0, i6);
            System.arraycopy(objArr, 0, this.f16349n, 0, i6);
        }
        int i10 = this.f16350o;
        if (i6 < i10) {
            int i11 = i6 + 1;
            System.arraycopy(iArr, i11, this.f16348m, i6, i10 - i6);
            System.arraycopy(objArr, i11, this.f16349n, i6, this.f16350o - i6);
        }
        return obj;
    }

    public Object n(int i6) {
        return this.f16349n[i6];
    }

    @Override // java.util.Collection, java.util.Set
    public boolean remove(Object obj) {
        int iIndexOf = indexOf(obj);
        if (iIndexOf < 0) {
            return false;
        }
        m(iIndexOf);
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean removeAll(Collection collection) {
        Iterator it = collection.iterator();
        boolean zRemove = false;
        while (it.hasNext()) {
            zRemove |= remove(it.next());
        }
        return zRemove;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean retainAll(Collection collection) {
        boolean z6 = false;
        for (int i6 = this.f16350o - 1; i6 >= 0; i6--) {
            if (!collection.contains(this.f16349n[i6])) {
                m(i6);
                z6 = true;
            }
        }
        return z6;
    }

    @Override // java.util.Collection, java.util.Set
    public int size() {
        return this.f16350o;
    }

    @Override // java.util.Collection, java.util.Set
    public Object[] toArray() {
        int i6 = this.f16350o;
        Object[] objArr = new Object[i6];
        System.arraycopy(this.f16349n, 0, objArr, 0, i6);
        return objArr;
    }

    public String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f16350o * 14);
        sb.append('{');
        for (int i6 = 0; i6 < this.f16350o; i6++) {
            if (i6 > 0) {
                sb.append(", ");
            }
            Object objN = n(i6);
            if (objN != this) {
                sb.append(objN);
            } else {
                sb.append("(this Set)");
            }
        }
        sb.append('}');
        return sb.toString();
    }

    public C1680b(int i6) {
        if (i6 == 0) {
            this.f16348m = f16342q;
            this.f16349n = f16343r;
        } else {
            c(i6);
        }
        this.f16350o = 0;
    }

    @Override // java.util.Collection, java.util.Set
    public Object[] toArray(Object[] objArr) {
        if (objArr.length < this.f16350o) {
            objArr = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), this.f16350o);
        }
        System.arraycopy(this.f16349n, 0, objArr, 0, this.f16350o);
        int length = objArr.length;
        int i6 = this.f16350o;
        if (length > i6) {
            objArr[i6] = null;
        }
        return objArr;
    }
}
