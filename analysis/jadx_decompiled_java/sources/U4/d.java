package U4;

import T4.AbstractC0378c;
import h5.InterfaceC1569a;
import h5.InterfaceC1570b;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.m;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class d implements Map, Serializable, InterfaceC1570b {

    /* renamed from: A, reason: collision with root package name */
    private static final d f4804A;

    /* renamed from: z, reason: collision with root package name */
    public static final a f4805z = new a(null);

    /* renamed from: m, reason: collision with root package name */
    private Object[] f4806m;

    /* renamed from: n, reason: collision with root package name */
    private Object[] f4807n;

    /* renamed from: o, reason: collision with root package name */
    private int[] f4808o;

    /* renamed from: p, reason: collision with root package name */
    private int[] f4809p;

    /* renamed from: q, reason: collision with root package name */
    private int f4810q;

    /* renamed from: r, reason: collision with root package name */
    private int f4811r;

    /* renamed from: s, reason: collision with root package name */
    private int f4812s;

    /* renamed from: t, reason: collision with root package name */
    private int f4813t;

    /* renamed from: u, reason: collision with root package name */
    private int f4814u;

    /* renamed from: v, reason: collision with root package name */
    private U4.f f4815v;

    /* renamed from: w, reason: collision with root package name */
    private g f4816w;

    /* renamed from: x, reason: collision with root package name */
    private U4.e f4817x;

    /* renamed from: y, reason: collision with root package name */
    private boolean f4818y;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final int c(int i6) {
            return Integer.highestOneBit(j5.d.c(i6, 1) * 3);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final int d(int i6) {
            return Integer.numberOfLeadingZeros(i6) + 1;
        }

        private a() {
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class b extends C0100d implements Iterator, InterfaceC1569a {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(d map) {
            super(map);
            m.f(map, "map");
        }

        @Override // java.util.Iterator
        /* renamed from: j, reason: merged with bridge method [inline-methods] */
        public c next() {
            c();
            if (d() >= f().f4811r) {
                throw new NoSuchElementException();
            }
            int iD = d();
            h(iD + 1);
            i(iD);
            c cVar = new c(f(), e());
            g();
            return cVar;
        }

        public final void k(StringBuilder sb) {
            m.f(sb, "sb");
            if (d() >= f().f4811r) {
                throw new NoSuchElementException();
            }
            int iD = d();
            h(iD + 1);
            i(iD);
            Object obj = f().f4806m[e()];
            if (obj == f()) {
                sb.append("(this Map)");
            } else {
                sb.append(obj);
            }
            sb.append('=');
            Object[] objArr = f().f4807n;
            m.c(objArr);
            Object obj2 = objArr[e()];
            if (obj2 == f()) {
                sb.append("(this Map)");
            } else {
                sb.append(obj2);
            }
            g();
        }

        public final int l() {
            if (d() >= f().f4811r) {
                throw new NoSuchElementException();
            }
            int iD = d();
            h(iD + 1);
            i(iD);
            Object obj = f().f4806m[e()];
            int iHashCode = obj != null ? obj.hashCode() : 0;
            Object[] objArr = f().f4807n;
            m.c(objArr);
            Object obj2 = objArr[e()];
            int iHashCode2 = iHashCode ^ (obj2 != null ? obj2.hashCode() : 0);
            g();
            return iHashCode2;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class c implements Map.Entry, InterfaceC1569a {

        /* renamed from: m, reason: collision with root package name */
        private final d f4819m;

        /* renamed from: n, reason: collision with root package name */
        private final int f4820n;

        /* renamed from: o, reason: collision with root package name */
        private final int f4821o;

        public c(d map, int i6) {
            m.f(map, "map");
            this.f4819m = map;
            this.f4820n = i6;
            this.f4821o = map.f4813t;
        }

        private final void a() {
            if (this.f4819m.f4813t != this.f4821o) {
                throw new ConcurrentModificationException("The backing map has been modified after this entry was obtained.");
            }
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            return m.b(entry.getKey(), getKey()) && m.b(entry.getValue(), getValue());
        }

        @Override // java.util.Map.Entry
        public Object getKey() {
            a();
            return this.f4819m.f4806m[this.f4820n];
        }

        @Override // java.util.Map.Entry
        public Object getValue() {
            a();
            Object[] objArr = this.f4819m.f4807n;
            m.c(objArr);
            return objArr[this.f4820n];
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            Object key = getKey();
            int iHashCode = key != null ? key.hashCode() : 0;
            Object value = getValue();
            return iHashCode ^ (value != null ? value.hashCode() : 0);
        }

        @Override // java.util.Map.Entry
        public Object setValue(Object obj) {
            a();
            this.f4819m.k();
            Object[] objArrI = this.f4819m.i();
            int i6 = this.f4820n;
            Object obj2 = objArrI[i6];
            objArrI[i6] = obj;
            return obj2;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append(getKey());
            sb.append('=');
            sb.append(getValue());
            return sb.toString();
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: U4.d$d, reason: collision with other inner class name */
    public static class C0100d {

        /* renamed from: m, reason: collision with root package name */
        private final d f4822m;

        /* renamed from: n, reason: collision with root package name */
        private int f4823n;

        /* renamed from: o, reason: collision with root package name */
        private int f4824o;

        /* renamed from: p, reason: collision with root package name */
        private int f4825p;

        public C0100d(d map) {
            m.f(map, "map");
            this.f4822m = map;
            this.f4824o = -1;
            this.f4825p = map.f4813t;
            g();
        }

        public final void c() {
            if (this.f4822m.f4813t != this.f4825p) {
                throw new ConcurrentModificationException();
            }
        }

        public final int d() {
            return this.f4823n;
        }

        public final int e() {
            return this.f4824o;
        }

        public final d f() {
            return this.f4822m;
        }

        public final void g() {
            while (this.f4823n < this.f4822m.f4811r) {
                int[] iArr = this.f4822m.f4808o;
                int i6 = this.f4823n;
                if (iArr[i6] >= 0) {
                    return;
                } else {
                    this.f4823n = i6 + 1;
                }
            }
        }

        public final void h(int i6) {
            this.f4823n = i6;
        }

        public final boolean hasNext() {
            return this.f4823n < this.f4822m.f4811r;
        }

        public final void i(int i6) {
            this.f4824o = i6;
        }

        public final void remove() {
            c();
            if (this.f4824o == -1) {
                throw new IllegalStateException("Call next() before removing element from the iterator.");
            }
            this.f4822m.k();
            this.f4822m.I(this.f4824o);
            this.f4824o = -1;
            this.f4825p = this.f4822m.f4813t;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class e extends C0100d implements Iterator, InterfaceC1569a {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(d map) {
            super(map);
            m.f(map, "map");
        }

        @Override // java.util.Iterator
        public Object next() {
            c();
            if (d() >= f().f4811r) {
                throw new NoSuchElementException();
            }
            int iD = d();
            h(iD + 1);
            i(iD);
            Object obj = f().f4806m[e()];
            g();
            return obj;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class f extends C0100d implements Iterator, InterfaceC1569a {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(d map) {
            super(map);
            m.f(map, "map");
        }

        @Override // java.util.Iterator
        public Object next() {
            c();
            if (d() >= f().f4811r) {
                throw new NoSuchElementException();
            }
            int iD = d();
            h(iD + 1);
            i(iD);
            Object[] objArr = f().f4807n;
            m.c(objArr);
            Object obj = objArr[e()];
            g();
            return obj;
        }
    }

    static {
        d dVar = new d(0);
        dVar.f4818y = true;
        f4804A = dVar;
    }

    private d(Object[] objArr, Object[] objArr2, int[] iArr, int[] iArr2, int i6, int i7) {
        this.f4806m = objArr;
        this.f4807n = objArr2;
        this.f4808o = iArr;
        this.f4809p = iArr2;
        this.f4810q = i6;
        this.f4811r = i7;
        this.f4812s = f4805z.d(w());
    }

    private final int A(Object obj) {
        return ((obj != null ? obj.hashCode() : 0) * (-1640531527)) >>> this.f4812s;
    }

    private final boolean C(Collection collection) {
        boolean z6 = false;
        if (collection.isEmpty()) {
            return false;
        }
        q(collection.size());
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (D((Map.Entry) it.next())) {
                z6 = true;
            }
        }
        return z6;
    }

    private final boolean D(Map.Entry entry) {
        int iH = h(entry.getKey());
        Object[] objArrI = i();
        if (iH >= 0) {
            objArrI[iH] = entry.getValue();
            return true;
        }
        int i6 = (-iH) - 1;
        if (m.b(entry.getValue(), objArrI[i6])) {
            return false;
        }
        objArrI[i6] = entry.getValue();
        return true;
    }

    private final boolean E(int i6) {
        int iA = A(this.f4806m[i6]);
        int i7 = this.f4810q;
        while (true) {
            int[] iArr = this.f4809p;
            if (iArr[iA] == 0) {
                iArr[iA] = i6 + 1;
                this.f4808o[i6] = iA;
                return true;
            }
            i7--;
            if (i7 < 0) {
                return false;
            }
            iA = iA == 0 ? w() - 1 : iA - 1;
        }
    }

    private final void F() {
        this.f4813t++;
    }

    private final void G(int i6) {
        F();
        int i7 = 0;
        if (this.f4811r > size()) {
            l(false);
        }
        this.f4809p = new int[i6];
        this.f4812s = f4805z.d(i6);
        while (i7 < this.f4811r) {
            int i8 = i7 + 1;
            if (!E(i7)) {
                throw new IllegalStateException("This cannot happen with fixed magic multiplier and grow-only hash array. Have object hashCodes changed?");
            }
            i7 = i8;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void I(int i6) {
        U4.c.f(this.f4806m, i6);
        Object[] objArr = this.f4807n;
        if (objArr != null) {
            U4.c.f(objArr, i6);
        }
        J(this.f4808o[i6]);
        this.f4808o[i6] = -1;
        this.f4814u = size() - 1;
        F();
    }

    private final void J(int i6) {
        int iF = j5.d.f(this.f4810q * 2, w() / 2);
        int i7 = 0;
        int i8 = i6;
        do {
            i6 = i6 == 0 ? w() - 1 : i6 - 1;
            i7++;
            if (i7 > this.f4810q) {
                this.f4809p[i8] = 0;
                return;
            }
            int[] iArr = this.f4809p;
            int i9 = iArr[i6];
            if (i9 == 0) {
                iArr[i8] = 0;
                return;
            }
            if (i9 < 0) {
                iArr[i8] = -1;
            } else {
                int i10 = i9 - 1;
                if (((A(this.f4806m[i10]) - i6) & (w() - 1)) >= i7) {
                    this.f4809p[i8] = i9;
                    this.f4808o[i10] = i8;
                }
                iF--;
            }
            i8 = i6;
            i7 = 0;
            iF--;
        } while (iF >= 0);
        this.f4809p[i8] = -1;
    }

    private final boolean M(int i6) {
        int iU = u();
        int i7 = this.f4811r;
        int i8 = iU - i7;
        int size = i7 - size();
        return i8 < i6 && i8 + size >= i6 && size >= u() / 4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object[] i() {
        Object[] objArr = this.f4807n;
        if (objArr != null) {
            return objArr;
        }
        Object[] objArrD = U4.c.d(u());
        this.f4807n = objArrD;
        return objArrD;
    }

    private final void l(boolean z6) {
        int i6;
        Object[] objArr = this.f4807n;
        int i7 = 0;
        int i8 = 0;
        while (true) {
            i6 = this.f4811r;
            if (i7 >= i6) {
                break;
            }
            int[] iArr = this.f4808o;
            int i9 = iArr[i7];
            if (i9 >= 0) {
                Object[] objArr2 = this.f4806m;
                objArr2[i8] = objArr2[i7];
                if (objArr != null) {
                    objArr[i8] = objArr[i7];
                }
                if (z6) {
                    iArr[i8] = i9;
                    this.f4809p[i9] = i8 + 1;
                }
                i8++;
            }
            i7++;
        }
        U4.c.g(this.f4806m, i8, i6);
        if (objArr != null) {
            U4.c.g(objArr, i8, this.f4811r);
        }
        this.f4811r = i8;
    }

    private final boolean o(Map map) {
        return size() == map.size() && m(map.entrySet());
    }

    private final void p(int i6) {
        if (i6 < 0) {
            throw new OutOfMemoryError();
        }
        if (i6 > u()) {
            int iE = AbstractC0378c.f4585m.e(u(), i6);
            this.f4806m = U4.c.e(this.f4806m, iE);
            Object[] objArr = this.f4807n;
            this.f4807n = objArr != null ? U4.c.e(objArr, iE) : null;
            int[] iArrCopyOf = Arrays.copyOf(this.f4808o, iE);
            m.e(iArrCopyOf, "copyOf(...)");
            this.f4808o = iArrCopyOf;
            int iC = f4805z.c(iE);
            if (iC > w()) {
                G(iC);
            }
        }
    }

    private final void q(int i6) {
        if (M(i6)) {
            l(true);
        } else {
            p(this.f4811r + i6);
        }
    }

    private final int s(Object obj) {
        int iA = A(obj);
        int i6 = this.f4810q;
        while (true) {
            int i7 = this.f4809p[iA];
            if (i7 == 0) {
                return -1;
            }
            if (i7 > 0) {
                int i8 = i7 - 1;
                if (m.b(this.f4806m[i8], obj)) {
                    return i8;
                }
            }
            i6--;
            if (i6 < 0) {
                return -1;
            }
            iA = iA == 0 ? w() - 1 : iA - 1;
        }
    }

    private final int t(Object obj) {
        int i6 = this.f4811r;
        while (true) {
            i6--;
            if (i6 < 0) {
                return -1;
            }
            if (this.f4808o[i6] >= 0) {
                Object[] objArr = this.f4807n;
                m.c(objArr);
                if (m.b(objArr[i6], obj)) {
                    return i6;
                }
            }
        }
    }

    private final int w() {
        return this.f4809p.length;
    }

    public final e B() {
        return new e(this);
    }

    public final boolean H(Map.Entry entry) {
        m.f(entry, "entry");
        k();
        int iS = s(entry.getKey());
        if (iS < 0) {
            return false;
        }
        Object[] objArr = this.f4807n;
        m.c(objArr);
        if (!m.b(objArr[iS], entry.getValue())) {
            return false;
        }
        I(iS);
        return true;
    }

    public final boolean K(Object obj) {
        k();
        int iS = s(obj);
        if (iS < 0) {
            return false;
        }
        I(iS);
        return true;
    }

    public final boolean L(Object obj) {
        k();
        int iT = t(obj);
        if (iT < 0) {
            return false;
        }
        I(iT);
        return true;
    }

    public final f N() {
        return new f(this);
    }

    @Override // java.util.Map
    public void clear() {
        k();
        int i6 = this.f4811r - 1;
        if (i6 >= 0) {
            int i7 = 0;
            while (true) {
                int[] iArr = this.f4808o;
                int i8 = iArr[i7];
                if (i8 >= 0) {
                    this.f4809p[i8] = 0;
                    iArr[i7] = -1;
                }
                if (i7 == i6) {
                    break;
                } else {
                    i7++;
                }
            }
        }
        U4.c.g(this.f4806m, 0, this.f4811r);
        Object[] objArr = this.f4807n;
        if (objArr != null) {
            U4.c.g(objArr, 0, this.f4811r);
        }
        this.f4814u = 0;
        this.f4811r = 0;
        F();
    }

    @Override // java.util.Map
    public boolean containsKey(Object obj) {
        return s(obj) >= 0;
    }

    @Override // java.util.Map
    public boolean containsValue(Object obj) {
        return t(obj) >= 0;
    }

    @Override // java.util.Map
    public final /* bridge */ Set entrySet() {
        return v();
    }

    @Override // java.util.Map
    public boolean equals(Object obj) {
        if (obj != this) {
            return (obj instanceof Map) && o((Map) obj);
        }
        return true;
    }

    @Override // java.util.Map
    public Object get(Object obj) {
        int iS = s(obj);
        if (iS < 0) {
            return null;
        }
        Object[] objArr = this.f4807n;
        m.c(objArr);
        return objArr[iS];
    }

    public final int h(Object obj) {
        k();
        while (true) {
            int iA = A(obj);
            int iF = j5.d.f(this.f4810q * 2, w() / 2);
            int i6 = 0;
            while (true) {
                int i7 = this.f4809p[iA];
                if (i7 <= 0) {
                    if (this.f4811r < u()) {
                        int i8 = this.f4811r;
                        int i9 = i8 + 1;
                        this.f4811r = i9;
                        this.f4806m[i8] = obj;
                        this.f4808o[i8] = iA;
                        this.f4809p[iA] = i9;
                        this.f4814u = size() + 1;
                        F();
                        if (i6 > this.f4810q) {
                            this.f4810q = i6;
                        }
                        return i8;
                    }
                    q(1);
                } else {
                    if (m.b(this.f4806m[i7 - 1], obj)) {
                        return -i7;
                    }
                    i6++;
                    if (i6 > iF) {
                        G(w() * 2);
                        break;
                    }
                    iA = iA == 0 ? w() - 1 : iA - 1;
                }
            }
        }
    }

    @Override // java.util.Map
    public int hashCode() {
        b bVarR = r();
        int iL = 0;
        while (bVarR.hasNext()) {
            iL += bVarR.l();
        }
        return iL;
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        return size() == 0;
    }

    public final Map j() {
        k();
        this.f4818y = true;
        if (size() > 0) {
            return this;
        }
        d dVar = f4804A;
        m.d(dVar, "null cannot be cast to non-null type kotlin.collections.Map<K of kotlin.collections.builders.MapBuilder, V of kotlin.collections.builders.MapBuilder>");
        return dVar;
    }

    public final void k() {
        if (this.f4818y) {
            throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.Map
    public final /* bridge */ Set keySet() {
        return x();
    }

    public final boolean m(Collection m6) {
        m.f(m6, "m");
        for (Object obj : m6) {
            if (obj != null) {
                try {
                    if (!n((Map.Entry) obj)) {
                    }
                } catch (ClassCastException unused) {
                }
            }
            return false;
        }
        return true;
    }

    public final boolean n(Map.Entry entry) {
        m.f(entry, "entry");
        int iS = s(entry.getKey());
        if (iS < 0) {
            return false;
        }
        Object[] objArr = this.f4807n;
        m.c(objArr);
        return m.b(objArr[iS], entry.getValue());
    }

    @Override // java.util.Map
    public Object put(Object obj, Object obj2) {
        k();
        int iH = h(obj);
        Object[] objArrI = i();
        if (iH >= 0) {
            objArrI[iH] = obj2;
            return null;
        }
        int i6 = (-iH) - 1;
        Object obj3 = objArrI[i6];
        objArrI[i6] = obj2;
        return obj3;
    }

    @Override // java.util.Map
    public void putAll(Map from) {
        m.f(from, "from");
        k();
        C(from.entrySet());
    }

    public final b r() {
        return new b(this);
    }

    @Override // java.util.Map
    public Object remove(Object obj) {
        k();
        int iS = s(obj);
        if (iS < 0) {
            return null;
        }
        Object[] objArr = this.f4807n;
        m.c(objArr);
        Object obj2 = objArr[iS];
        I(iS);
        return obj2;
    }

    @Override // java.util.Map
    public final /* bridge */ int size() {
        return y();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder((size() * 3) + 2);
        sb.append("{");
        b bVarR = r();
        int i6 = 0;
        while (bVarR.hasNext()) {
            if (i6 > 0) {
                sb.append(", ");
            }
            bVarR.k(sb);
            i6++;
        }
        sb.append("}");
        String string = sb.toString();
        m.e(string, "toString(...)");
        return string;
    }

    public final int u() {
        return this.f4806m.length;
    }

    public Set v() {
        U4.e eVar = this.f4817x;
        if (eVar != null) {
            return eVar;
        }
        U4.e eVar2 = new U4.e(this);
        this.f4817x = eVar2;
        return eVar2;
    }

    @Override // java.util.Map
    public final /* bridge */ Collection values() {
        return z();
    }

    public Set x() {
        U4.f fVar = this.f4815v;
        if (fVar != null) {
            return fVar;
        }
        U4.f fVar2 = new U4.f(this);
        this.f4815v = fVar2;
        return fVar2;
    }

    public int y() {
        return this.f4814u;
    }

    public Collection z() {
        g gVar = this.f4816w;
        if (gVar != null) {
            return gVar;
        }
        g gVar2 = new g(this);
        this.f4816w = gVar2;
        return gVar2;
    }

    public d() {
        this(8);
    }

    public d(int i6) {
        this(U4.c.d(i6), null, new int[i6], new int[f4805z.c(i6)], 2, 0);
    }
}
