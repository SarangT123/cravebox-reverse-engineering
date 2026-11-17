package U4;

import T4.AbstractC0378c;
import T4.AbstractC0380e;
import T4.AbstractC0384i;
import T4.AbstractC0390o;
import h5.InterfaceC1569a;
import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.RandomAccess;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.m;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class b extends AbstractC0380e implements List, RandomAccess, Serializable, InterfaceC1569a {

    /* renamed from: p, reason: collision with root package name */
    private static final C0099b f4786p = new C0099b(null);

    /* renamed from: q, reason: collision with root package name */
    private static final b f4787q;

    /* renamed from: m, reason: collision with root package name */
    private Object[] f4788m;

    /* renamed from: n, reason: collision with root package name */
    private int f4789n;

    /* renamed from: o, reason: collision with root package name */
    private boolean f4790o;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class a extends AbstractC0380e implements List, RandomAccess, Serializable, InterfaceC1569a {

        /* renamed from: m, reason: collision with root package name */
        private Object[] f4791m;

        /* renamed from: n, reason: collision with root package name */
        private final int f4792n;

        /* renamed from: o, reason: collision with root package name */
        private int f4793o;

        /* renamed from: p, reason: collision with root package name */
        private final a f4794p;

        /* renamed from: q, reason: collision with root package name */
        private final b f4795q;

        /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
        /* renamed from: U4.b$a$a, reason: collision with other inner class name */
        private static final class C0098a implements ListIterator, InterfaceC1569a {

            /* renamed from: m, reason: collision with root package name */
            private final a f4796m;

            /* renamed from: n, reason: collision with root package name */
            private int f4797n;

            /* renamed from: o, reason: collision with root package name */
            private int f4798o;

            /* renamed from: p, reason: collision with root package name */
            private int f4799p;

            public C0098a(a list, int i6) {
                m.f(list, "list");
                this.f4796m = list;
                this.f4797n = i6;
                this.f4798o = -1;
                this.f4799p = ((AbstractList) list).modCount;
            }

            private final void c() {
                if (((AbstractList) this.f4796m.f4795q).modCount != this.f4799p) {
                    throw new ConcurrentModificationException();
                }
            }

            @Override // java.util.ListIterator
            public void add(Object obj) {
                c();
                a aVar = this.f4796m;
                int i6 = this.f4797n;
                this.f4797n = i6 + 1;
                aVar.add(i6, obj);
                this.f4798o = -1;
                this.f4799p = ((AbstractList) this.f4796m).modCount;
            }

            @Override // java.util.ListIterator, java.util.Iterator
            public boolean hasNext() {
                return this.f4797n < this.f4796m.f4793o;
            }

            @Override // java.util.ListIterator
            public boolean hasPrevious() {
                return this.f4797n > 0;
            }

            @Override // java.util.ListIterator, java.util.Iterator
            public Object next() {
                c();
                if (this.f4797n >= this.f4796m.f4793o) {
                    throw new NoSuchElementException();
                }
                int i6 = this.f4797n;
                this.f4797n = i6 + 1;
                this.f4798o = i6;
                return this.f4796m.f4791m[this.f4796m.f4792n + this.f4798o];
            }

            @Override // java.util.ListIterator
            public int nextIndex() {
                return this.f4797n;
            }

            @Override // java.util.ListIterator
            public Object previous() {
                c();
                int i6 = this.f4797n;
                if (i6 <= 0) {
                    throw new NoSuchElementException();
                }
                int i7 = i6 - 1;
                this.f4797n = i7;
                this.f4798o = i7;
                return this.f4796m.f4791m[this.f4796m.f4792n + this.f4798o];
            }

            @Override // java.util.ListIterator
            public int previousIndex() {
                return this.f4797n - 1;
            }

            @Override // java.util.ListIterator, java.util.Iterator
            public void remove() {
                c();
                int i6 = this.f4798o;
                if (i6 == -1) {
                    throw new IllegalStateException("Call next() or previous() before removing element from the iterator.");
                }
                this.f4796m.remove(i6);
                this.f4797n = this.f4798o;
                this.f4798o = -1;
                this.f4799p = ((AbstractList) this.f4796m).modCount;
            }

            @Override // java.util.ListIterator
            public void set(Object obj) {
                c();
                int i6 = this.f4798o;
                if (i6 == -1) {
                    throw new IllegalStateException("Call next() or previous() before replacing element from the iterator.");
                }
                this.f4796m.set(i6, obj);
            }
        }

        public a(Object[] backing, int i6, int i7, a aVar, b root) {
            m.f(backing, "backing");
            m.f(root, "root");
            this.f4791m = backing;
            this.f4792n = i6;
            this.f4793o = i7;
            this.f4794p = aVar;
            this.f4795q = root;
            ((AbstractList) this).modCount = ((AbstractList) root).modCount;
        }

        private final void n(int i6, Collection collection, int i7) {
            w();
            a aVar = this.f4794p;
            if (aVar != null) {
                aVar.n(i6, collection, i7);
            } else {
                this.f4795q.t(i6, collection, i7);
            }
            this.f4791m = this.f4795q.f4788m;
            this.f4793o += i7;
        }

        private final void o(int i6, Object obj) {
            w();
            a aVar = this.f4794p;
            if (aVar != null) {
                aVar.o(i6, obj);
            } else {
                this.f4795q.v(i6, obj);
            }
            this.f4791m = this.f4795q.f4788m;
            this.f4793o++;
        }

        private final void q() {
            if (((AbstractList) this.f4795q).modCount != ((AbstractList) this).modCount) {
                throw new ConcurrentModificationException();
            }
        }

        private final void r() {
            if (v()) {
                throw new UnsupportedOperationException();
            }
        }

        private final boolean t(List list) {
            return U4.c.h(this.f4791m, this.f4792n, this.f4793o, list);
        }

        private final boolean v() {
            return this.f4795q.f4790o;
        }

        private final void w() {
            ((AbstractList) this).modCount++;
        }

        private final Object x(int i6) {
            w();
            a aVar = this.f4794p;
            this.f4793o--;
            return aVar != null ? aVar.x(i6) : this.f4795q.D(i6);
        }

        private final void y(int i6, int i7) {
            if (i7 > 0) {
                w();
            }
            a aVar = this.f4794p;
            if (aVar != null) {
                aVar.y(i6, i7);
            } else {
                this.f4795q.E(i6, i7);
            }
            this.f4793o -= i7;
        }

        private final int z(int i6, int i7, Collection collection, boolean z6) {
            a aVar = this.f4794p;
            int iZ = aVar != null ? aVar.z(i6, i7, collection, z6) : this.f4795q.F(i6, i7, collection, z6);
            if (iZ > 0) {
                w();
            }
            this.f4793o -= iZ;
            return iZ;
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean add(Object obj) {
            r();
            q();
            o(this.f4792n + this.f4793o, obj);
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean addAll(Collection elements) {
            m.f(elements, "elements");
            r();
            q();
            int size = elements.size();
            n(this.f4792n + this.f4793o, elements, size);
            return size > 0;
        }

        @Override // T4.AbstractC0380e
        public int c() {
            q();
            return this.f4793o;
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
        public void clear() {
            r();
            q();
            y(this.f4792n, this.f4793o);
        }

        @Override // T4.AbstractC0380e
        public Object d(int i6) {
            r();
            q();
            AbstractC0378c.f4585m.b(i6, this.f4793o);
            return x(this.f4792n + i6);
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public boolean equals(Object obj) {
            q();
            if (obj != this) {
                return (obj instanceof List) && t((List) obj);
            }
            return true;
        }

        @Override // java.util.AbstractList, java.util.List
        public Object get(int i6) {
            q();
            AbstractC0378c.f4585m.b(i6, this.f4793o);
            return this.f4791m[this.f4792n + i6];
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public int hashCode() {
            q();
            return U4.c.i(this.f4791m, this.f4792n, this.f4793o);
        }

        @Override // java.util.AbstractList, java.util.List
        public int indexOf(Object obj) {
            q();
            for (int i6 = 0; i6 < this.f4793o; i6++) {
                if (m.b(this.f4791m[this.f4792n + i6], obj)) {
                    return i6;
                }
            }
            return -1;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean isEmpty() {
            q();
            return this.f4793o == 0;
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
        public Iterator iterator() {
            return listIterator(0);
        }

        @Override // java.util.AbstractList, java.util.List
        public int lastIndexOf(Object obj) {
            q();
            for (int i6 = this.f4793o - 1; i6 >= 0; i6--) {
                if (m.b(this.f4791m[this.f4792n + i6], obj)) {
                    return i6;
                }
            }
            return -1;
        }

        @Override // java.util.AbstractList, java.util.List
        public ListIterator listIterator() {
            return listIterator(0);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean remove(Object obj) {
            r();
            q();
            int iIndexOf = indexOf(obj);
            if (iIndexOf >= 0) {
                remove(iIndexOf);
            }
            return iIndexOf >= 0;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean removeAll(Collection elements) {
            m.f(elements, "elements");
            r();
            q();
            return z(this.f4792n, this.f4793o, elements, false) > 0;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean retainAll(Collection elements) {
            m.f(elements, "elements");
            r();
            q();
            return z(this.f4792n, this.f4793o, elements, true) > 0;
        }

        @Override // java.util.AbstractList, java.util.List
        public Object set(int i6, Object obj) {
            r();
            q();
            AbstractC0378c.f4585m.b(i6, this.f4793o);
            Object[] objArr = this.f4791m;
            int i7 = this.f4792n;
            Object obj2 = objArr[i7 + i6];
            objArr[i7 + i6] = obj;
            return obj2;
        }

        @Override // java.util.AbstractList, java.util.List
        public List subList(int i6, int i7) {
            AbstractC0378c.f4585m.d(i6, i7, this.f4793o);
            return new a(this.f4791m, this.f4792n + i6, i7 - i6, this, this.f4795q);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public Object[] toArray(Object[] array) {
            m.f(array, "array");
            q();
            int length = array.length;
            int i6 = this.f4793o;
            if (length >= i6) {
                Object[] objArr = this.f4791m;
                int i7 = this.f4792n;
                AbstractC0384i.f(objArr, array, 0, i7, i6 + i7);
                return AbstractC0390o.e(this.f4793o, array);
            }
            Object[] objArr2 = this.f4791m;
            int i8 = this.f4792n;
            Object[] objArrCopyOfRange = Arrays.copyOfRange(objArr2, i8, i6 + i8, array.getClass());
            m.e(objArrCopyOfRange, "copyOfRange(...)");
            return objArrCopyOfRange;
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            q();
            return U4.c.j(this.f4791m, this.f4792n, this.f4793o, this);
        }

        @Override // java.util.AbstractList, java.util.List
        public ListIterator listIterator(int i6) {
            q();
            AbstractC0378c.f4585m.c(i6, this.f4793o);
            return new C0098a(this, i6);
        }

        @Override // java.util.AbstractList, java.util.List
        public void add(int i6, Object obj) {
            r();
            q();
            AbstractC0378c.f4585m.c(i6, this.f4793o);
            o(this.f4792n + i6, obj);
        }

        @Override // java.util.AbstractList, java.util.List
        public boolean addAll(int i6, Collection elements) {
            m.f(elements, "elements");
            r();
            q();
            AbstractC0378c.f4585m.c(i6, this.f4793o);
            int size = elements.size();
            n(this.f4792n + i6, elements, size);
            return size > 0;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public Object[] toArray() {
            q();
            Object[] objArr = this.f4791m;
            int i6 = this.f4792n;
            return AbstractC0384i.j(objArr, i6, this.f4793o + i6);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: U4.b$b, reason: collision with other inner class name */
    private static final class C0099b {
        public /* synthetic */ C0099b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private C0099b() {
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private static final class c implements ListIterator, InterfaceC1569a {

        /* renamed from: m, reason: collision with root package name */
        private final b f4800m;

        /* renamed from: n, reason: collision with root package name */
        private int f4801n;

        /* renamed from: o, reason: collision with root package name */
        private int f4802o;

        /* renamed from: p, reason: collision with root package name */
        private int f4803p;

        public c(b list, int i6) {
            m.f(list, "list");
            this.f4800m = list;
            this.f4801n = i6;
            this.f4802o = -1;
            this.f4803p = ((AbstractList) list).modCount;
        }

        private final void c() {
            if (((AbstractList) this.f4800m).modCount != this.f4803p) {
                throw new ConcurrentModificationException();
            }
        }

        @Override // java.util.ListIterator
        public void add(Object obj) {
            c();
            b bVar = this.f4800m;
            int i6 = this.f4801n;
            this.f4801n = i6 + 1;
            bVar.add(i6, obj);
            this.f4802o = -1;
            this.f4803p = ((AbstractList) this.f4800m).modCount;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public boolean hasNext() {
            return this.f4801n < this.f4800m.f4789n;
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            return this.f4801n > 0;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public Object next() {
            c();
            if (this.f4801n >= this.f4800m.f4789n) {
                throw new NoSuchElementException();
            }
            int i6 = this.f4801n;
            this.f4801n = i6 + 1;
            this.f4802o = i6;
            return this.f4800m.f4788m[this.f4802o];
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            return this.f4801n;
        }

        @Override // java.util.ListIterator
        public Object previous() {
            c();
            int i6 = this.f4801n;
            if (i6 <= 0) {
                throw new NoSuchElementException();
            }
            int i7 = i6 - 1;
            this.f4801n = i7;
            this.f4802o = i7;
            return this.f4800m.f4788m[this.f4802o];
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            return this.f4801n - 1;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public void remove() {
            c();
            int i6 = this.f4802o;
            if (i6 == -1) {
                throw new IllegalStateException("Call next() or previous() before removing element from the iterator.");
            }
            this.f4800m.remove(i6);
            this.f4801n = this.f4802o;
            this.f4802o = -1;
            this.f4803p = ((AbstractList) this.f4800m).modCount;
        }

        @Override // java.util.ListIterator
        public void set(Object obj) {
            c();
            int i6 = this.f4802o;
            if (i6 == -1) {
                throw new IllegalStateException("Call next() or previous() before replacing element from the iterator.");
            }
            this.f4800m.set(i6, obj);
        }
    }

    static {
        b bVar = new b(0);
        bVar.f4790o = true;
        f4787q = bVar;
    }

    public b(int i6) {
        this.f4788m = U4.c.d(i6);
    }

    private final void A(int i6) {
        z(this.f4789n + i6);
    }

    private final void B(int i6, int i7) {
        A(i7);
        Object[] objArr = this.f4788m;
        AbstractC0384i.f(objArr, objArr, i6 + i7, i6, this.f4789n);
        this.f4789n += i7;
    }

    private final void C() {
        ((AbstractList) this).modCount++;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object D(int i6) {
        C();
        Object[] objArr = this.f4788m;
        Object obj = objArr[i6];
        AbstractC0384i.f(objArr, objArr, i6, i6 + 1, this.f4789n);
        U4.c.f(this.f4788m, this.f4789n - 1);
        this.f4789n--;
        return obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void E(int i6, int i7) {
        if (i7 > 0) {
            C();
        }
        Object[] objArr = this.f4788m;
        AbstractC0384i.f(objArr, objArr, i6, i6 + i7, this.f4789n);
        Object[] objArr2 = this.f4788m;
        int i8 = this.f4789n;
        U4.c.g(objArr2, i8 - i7, i8);
        this.f4789n -= i7;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int F(int i6, int i7, Collection collection, boolean z6) {
        int i8 = 0;
        int i9 = 0;
        while (i8 < i7) {
            int i10 = i6 + i8;
            if (collection.contains(this.f4788m[i10]) == z6) {
                Object[] objArr = this.f4788m;
                i8++;
                objArr[i9 + i6] = objArr[i10];
                i9++;
            } else {
                i8++;
            }
        }
        int i11 = i7 - i9;
        Object[] objArr2 = this.f4788m;
        AbstractC0384i.f(objArr2, objArr2, i6 + i9, i7 + i6, this.f4789n);
        Object[] objArr3 = this.f4788m;
        int i12 = this.f4789n;
        U4.c.g(objArr3, i12 - i11, i12);
        if (i11 > 0) {
            C();
        }
        this.f4789n -= i11;
        return i11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void t(int i6, Collection collection, int i7) {
        C();
        B(i6, i7);
        Iterator it = collection.iterator();
        for (int i8 = 0; i8 < i7; i8++) {
            this.f4788m[i6 + i8] = it.next();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void v(int i6, Object obj) {
        C();
        B(i6, 1);
        this.f4788m[i6] = obj;
    }

    private final void x() {
        if (this.f4790o) {
            throw new UnsupportedOperationException();
        }
    }

    private final boolean y(List list) {
        return U4.c.h(this.f4788m, 0, this.f4789n, list);
    }

    private final void z(int i6) {
        if (i6 < 0) {
            throw new OutOfMemoryError();
        }
        Object[] objArr = this.f4788m;
        if (i6 > objArr.length) {
            this.f4788m = U4.c.e(this.f4788m, AbstractC0378c.f4585m.e(objArr.length, i6));
        }
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(Object obj) {
        x();
        v(this.f4789n, obj);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection elements) {
        m.f(elements, "elements");
        x();
        int size = elements.size();
        t(this.f4789n, elements, size);
        return size > 0;
    }

    @Override // T4.AbstractC0380e
    public int c() {
        return this.f4789n;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        x();
        E(0, this.f4789n);
    }

    @Override // T4.AbstractC0380e
    public Object d(int i6) {
        x();
        AbstractC0378c.f4585m.b(i6, this.f4789n);
        return D(i6);
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        if (obj != this) {
            return (obj instanceof List) && y((List) obj);
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public Object get(int i6) {
        AbstractC0378c.f4585m.b(i6, this.f4789n);
        return this.f4788m[i6];
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        return U4.c.i(this.f4788m, 0, this.f4789n);
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object obj) {
        for (int i6 = 0; i6 < this.f4789n; i6++) {
            if (m.b(this.f4788m[i6], obj)) {
                return i6;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean isEmpty() {
        return this.f4789n == 0;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator iterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractList, java.util.List
    public int lastIndexOf(Object obj) {
        for (int i6 = this.f4789n - 1; i6 >= 0; i6--) {
            if (m.b(this.f4788m[i6], obj)) {
                return i6;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    public ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean remove(Object obj) {
        x();
        int iIndexOf = indexOf(obj);
        if (iIndexOf >= 0) {
            remove(iIndexOf);
        }
        return iIndexOf >= 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean removeAll(Collection elements) {
        m.f(elements, "elements");
        x();
        return F(0, this.f4789n, elements, false) > 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean retainAll(Collection elements) {
        m.f(elements, "elements");
        x();
        return F(0, this.f4789n, elements, true) > 0;
    }

    @Override // java.util.AbstractList, java.util.List
    public Object set(int i6, Object obj) {
        x();
        AbstractC0378c.f4585m.b(i6, this.f4789n);
        Object[] objArr = this.f4788m;
        Object obj2 = objArr[i6];
        objArr[i6] = obj;
        return obj2;
    }

    @Override // java.util.AbstractList, java.util.List
    public List subList(int i6, int i7) {
        AbstractC0378c.f4585m.d(i6, i7, this.f4789n);
        return new a(this.f4788m, i6, i7 - i6, null, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public Object[] toArray(Object[] array) {
        m.f(array, "array");
        int length = array.length;
        int i6 = this.f4789n;
        if (length >= i6) {
            AbstractC0384i.f(this.f4788m, array, 0, 0, i6);
            return AbstractC0390o.e(this.f4789n, array);
        }
        Object[] objArrCopyOfRange = Arrays.copyOfRange(this.f4788m, 0, i6, array.getClass());
        m.e(objArrCopyOfRange, "copyOfRange(...)");
        return objArrCopyOfRange;
    }

    @Override // java.util.AbstractCollection
    public String toString() {
        return U4.c.j(this.f4788m, 0, this.f4789n, this);
    }

    public final List w() {
        x();
        this.f4790o = true;
        return this.f4789n > 0 ? this : f4787q;
    }

    @Override // java.util.AbstractList, java.util.List
    public ListIterator listIterator(int i6) {
        AbstractC0378c.f4585m.c(i6, this.f4789n);
        return new c(this, i6);
    }

    public /* synthetic */ b(int i6, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this((i7 & 1) != 0 ? 10 : i6);
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i6, Object obj) {
        x();
        AbstractC0378c.f4585m.c(i6, this.f4789n);
        v(i6, obj);
    }

    @Override // java.util.AbstractList, java.util.List
    public boolean addAll(int i6, Collection elements) {
        m.f(elements, "elements");
        x();
        AbstractC0378c.f4585m.c(i6, this.f4789n);
        int size = elements.size();
        t(i6, elements, size);
        return size > 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public Object[] toArray() {
        return AbstractC0384i.j(this.f4788m, 0, this.f4789n);
    }
}
