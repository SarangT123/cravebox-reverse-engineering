package k;

import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: k.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1618b implements Iterable {

    /* renamed from: m, reason: collision with root package name */
    c f15990m;

    /* renamed from: n, reason: collision with root package name */
    private c f15991n;

    /* renamed from: o, reason: collision with root package name */
    private final WeakHashMap f15992o = new WeakHashMap();

    /* renamed from: p, reason: collision with root package name */
    private int f15993p = 0;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: k.b$a */
    static class a extends e {
        a(c cVar, c cVar2) {
            super(cVar, cVar2);
        }

        @Override // k.C1618b.e
        c d(c cVar) {
            return cVar.f15997p;
        }

        @Override // k.C1618b.e
        c e(c cVar) {
            return cVar.f15996o;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: k.b$b, reason: collision with other inner class name */
    private static class C0238b extends e {
        C0238b(c cVar, c cVar2) {
            super(cVar, cVar2);
        }

        @Override // k.C1618b.e
        c d(c cVar) {
            return cVar.f15996o;
        }

        @Override // k.C1618b.e
        c e(c cVar) {
            return cVar.f15997p;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: k.b$c */
    static class c implements Map.Entry {

        /* renamed from: m, reason: collision with root package name */
        final Object f15994m;

        /* renamed from: n, reason: collision with root package name */
        final Object f15995n;

        /* renamed from: o, reason: collision with root package name */
        c f15996o;

        /* renamed from: p, reason: collision with root package name */
        c f15997p;

        c(Object obj, Object obj2) {
            this.f15994m = obj;
            this.f15995n = obj2;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return this.f15994m.equals(cVar.f15994m) && this.f15995n.equals(cVar.f15995n);
        }

        @Override // java.util.Map.Entry
        public Object getKey() {
            return this.f15994m;
        }

        @Override // java.util.Map.Entry
        public Object getValue() {
            return this.f15995n;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            return this.f15994m.hashCode() ^ this.f15995n.hashCode();
        }

        @Override // java.util.Map.Entry
        public Object setValue(Object obj) {
            throw new UnsupportedOperationException("An entry modification is not supported");
        }

        public String toString() {
            return this.f15994m + "=" + this.f15995n;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: k.b$d */
    public class d extends f implements Iterator {

        /* renamed from: m, reason: collision with root package name */
        private c f15998m;

        /* renamed from: n, reason: collision with root package name */
        private boolean f15999n = true;

        d() {
        }

        @Override // k.C1618b.f
        void c(c cVar) {
            c cVar2 = this.f15998m;
            if (cVar == cVar2) {
                c cVar3 = cVar2.f15997p;
                this.f15998m = cVar3;
                this.f15999n = cVar3 == null;
            }
        }

        @Override // java.util.Iterator
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public Map.Entry next() {
            if (this.f15999n) {
                this.f15999n = false;
                this.f15998m = C1618b.this.f15990m;
            } else {
                c cVar = this.f15998m;
                this.f15998m = cVar != null ? cVar.f15996o : null;
            }
            return this.f15998m;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f15999n) {
                return C1618b.this.f15990m != null;
            }
            c cVar = this.f15998m;
            return (cVar == null || cVar.f15996o == null) ? false : true;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: k.b$e */
    private static abstract class e extends f implements Iterator {

        /* renamed from: m, reason: collision with root package name */
        c f16001m;

        /* renamed from: n, reason: collision with root package name */
        c f16002n;

        e(c cVar, c cVar2) {
            this.f16001m = cVar2;
            this.f16002n = cVar;
        }

        private c g() {
            c cVar = this.f16002n;
            c cVar2 = this.f16001m;
            if (cVar == cVar2 || cVar2 == null) {
                return null;
            }
            return e(cVar);
        }

        @Override // k.C1618b.f
        public void c(c cVar) {
            if (this.f16001m == cVar && cVar == this.f16002n) {
                this.f16002n = null;
                this.f16001m = null;
            }
            c cVar2 = this.f16001m;
            if (cVar2 == cVar) {
                this.f16001m = d(cVar2);
            }
            if (this.f16002n == cVar) {
                this.f16002n = g();
            }
        }

        abstract c d(c cVar);

        abstract c e(c cVar);

        @Override // java.util.Iterator
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public Map.Entry next() {
            c cVar = this.f16002n;
            this.f16002n = g();
            return cVar;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f16002n != null;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: k.b$f */
    public static abstract class f {
        abstract void c(c cVar);
    }

    public Map.Entry c() {
        return this.f15990m;
    }

    protected c d(Object obj) {
        c cVar = this.f15990m;
        while (cVar != null && !cVar.f15994m.equals(obj)) {
            cVar = cVar.f15996o;
        }
        return cVar;
    }

    public Iterator descendingIterator() {
        C0238b c0238b = new C0238b(this.f15991n, this.f15990m);
        this.f15992o.put(c0238b, Boolean.FALSE);
        return c0238b;
    }

    public d e() {
        d dVar = new d();
        this.f15992o.put(dVar, Boolean.FALSE);
        return dVar;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C1618b)) {
            return false;
        }
        C1618b c1618b = (C1618b) obj;
        if (size() != c1618b.size()) {
            return false;
        }
        Iterator it = iterator();
        Iterator it2 = c1618b.iterator();
        while (it.hasNext() && it2.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Object next = it2.next();
            if ((entry == null && next != null) || (entry != null && !entry.equals(next))) {
                return false;
            }
        }
        return (it.hasNext() || it2.hasNext()) ? false : true;
    }

    public Map.Entry f() {
        return this.f15991n;
    }

    public int hashCode() {
        Iterator it = iterator();
        int iHashCode = 0;
        while (it.hasNext()) {
            iHashCode += ((Map.Entry) it.next()).hashCode();
        }
        return iHashCode;
    }

    c i(Object obj, Object obj2) {
        c cVar = new c(obj, obj2);
        this.f15993p++;
        c cVar2 = this.f15991n;
        if (cVar2 == null) {
            this.f15990m = cVar;
            this.f15991n = cVar;
            return cVar;
        }
        cVar2.f15996o = cVar;
        cVar.f15997p = cVar2;
        this.f15991n = cVar;
        return cVar;
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        a aVar = new a(this.f15990m, this.f15991n);
        this.f15992o.put(aVar, Boolean.FALSE);
        return aVar;
    }

    public Object l(Object obj, Object obj2) {
        c cVarD = d(obj);
        if (cVarD != null) {
            return cVarD.f15995n;
        }
        i(obj, obj2);
        return null;
    }

    public Object m(Object obj) {
        c cVarD = d(obj);
        if (cVarD == null) {
            return null;
        }
        this.f15993p--;
        if (!this.f15992o.isEmpty()) {
            Iterator it = this.f15992o.keySet().iterator();
            while (it.hasNext()) {
                ((f) it.next()).c(cVarD);
            }
        }
        c cVar = cVarD.f15997p;
        if (cVar != null) {
            cVar.f15996o = cVarD.f15996o;
        } else {
            this.f15990m = cVarD.f15996o;
        }
        c cVar2 = cVarD.f15996o;
        if (cVar2 != null) {
            cVar2.f15997p = cVar;
        } else {
            this.f15991n = cVar;
        }
        cVarD.f15996o = null;
        cVarD.f15997p = null;
        return cVarD.f15995n;
    }

    public int size() {
        return this.f15993p;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        Iterator it = iterator();
        while (it.hasNext()) {
            sb.append(((Map.Entry) it.next()).toString());
            if (it.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append("]");
        return sb.toString();
    }
}
