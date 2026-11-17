package T4;

import java.util.AbstractList;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: T4.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0383h extends AbstractC0380e {

    /* renamed from: p, reason: collision with root package name */
    public static final a f4594p = new a(null);

    /* renamed from: q, reason: collision with root package name */
    private static final Object[] f4595q = new Object[0];

    /* renamed from: m, reason: collision with root package name */
    private int f4596m;

    /* renamed from: n, reason: collision with root package name */
    private Object[] f4597n = f4595q;

    /* renamed from: o, reason: collision with root package name */
    private int f4598o;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: T4.h$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    private final void e(int i6, Collection collection) {
        Iterator it = collection.iterator();
        int length = this.f4597n.length;
        while (i6 < length && it.hasNext()) {
            this.f4597n[i6] = it.next();
            i6++;
        }
        int i7 = this.f4596m;
        for (int i8 = 0; i8 < i7 && it.hasNext(); i8++) {
            this.f4597n[i8] = it.next();
        }
        this.f4598o = size() + collection.size();
    }

    private final void f(int i6) {
        Object[] objArr = new Object[i6];
        Object[] objArr2 = this.f4597n;
        AbstractC0387l.f(objArr2, objArr, 0, this.f4596m, objArr2.length);
        Object[] objArr3 = this.f4597n;
        int length = objArr3.length;
        int i7 = this.f4596m;
        AbstractC0387l.f(objArr3, objArr, length - i7, 0, i7);
        this.f4596m = 0;
        this.f4597n = objArr;
    }

    private final int i(int i6) {
        return i6 == 0 ? AbstractC0388m.w(this.f4597n) : i6 - 1;
    }

    private final void l(int i6) {
        if (i6 < 0) {
            throw new IllegalStateException("Deque is too big.");
        }
        Object[] objArr = this.f4597n;
        if (i6 <= objArr.length) {
            return;
        }
        if (objArr == f4595q) {
            this.f4597n = new Object[j5.d.c(i6, 10)];
        } else {
            f(AbstractC0378c.f4585m.e(objArr.length, i6));
        }
    }

    private final int m(int i6) {
        if (i6 == AbstractC0388m.w(this.f4597n)) {
            return 0;
        }
        return i6 + 1;
    }

    private final int n(int i6) {
        return i6 < 0 ? i6 + this.f4597n.length : i6;
    }

    private final void o(int i6, int i7) {
        if (i6 < i7) {
            AbstractC0387l.l(this.f4597n, null, i6, i7);
            return;
        }
        Object[] objArr = this.f4597n;
        AbstractC0387l.l(objArr, null, i6, objArr.length);
        AbstractC0387l.l(this.f4597n, null, 0, i7);
    }

    private final int q(int i6) {
        Object[] objArr = this.f4597n;
        return i6 >= objArr.length ? i6 - objArr.length : i6;
    }

    private final void r() {
        ((AbstractList) this).modCount++;
    }

    private final void w(int i6, int i7) {
        int iQ = q(this.f4596m + (i6 - 1));
        int iQ2 = q(this.f4596m + (i7 - 1));
        while (i6 > 0) {
            int i8 = iQ + 1;
            int iMin = Math.min(i6, Math.min(i8, iQ2 + 1));
            Object[] objArr = this.f4597n;
            int i9 = iQ2 - iMin;
            int i10 = iQ - iMin;
            AbstractC0387l.f(objArr, objArr, i9 + 1, i10 + 1, i8);
            iQ = n(i10);
            iQ2 = n(i9);
            i6 -= iMin;
        }
    }

    private final void x(int i6, int i7) {
        int iQ = q(this.f4596m + i7);
        int iQ2 = q(this.f4596m + i6);
        int size = size();
        while (true) {
            size -= i7;
            if (size <= 0) {
                return;
            }
            Object[] objArr = this.f4597n;
            i7 = Math.min(size, Math.min(objArr.length - iQ, objArr.length - iQ2));
            Object[] objArr2 = this.f4597n;
            int i8 = iQ + i7;
            AbstractC0387l.f(objArr2, objArr2, iQ2, iQ, i8);
            iQ = q(i8);
            iQ2 = q(iQ2 + i7);
        }
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(Object obj) {
        addLast(obj);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection elements) {
        kotlin.jvm.internal.m.f(elements, "elements");
        if (elements.isEmpty()) {
            return false;
        }
        r();
        l(size() + elements.size());
        e(q(this.f4596m + size()), elements);
        return true;
    }

    public final void addFirst(Object obj) {
        r();
        l(size() + 1);
        int i6 = i(this.f4596m);
        this.f4596m = i6;
        this.f4597n[i6] = obj;
        this.f4598o = size() + 1;
    }

    public final void addLast(Object obj) {
        r();
        l(size() + 1);
        this.f4597n[q(this.f4596m + size())] = obj;
        this.f4598o = size() + 1;
    }

    @Override // T4.AbstractC0380e
    public int c() {
        return this.f4598o;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        if (!isEmpty()) {
            r();
            o(this.f4596m, q(this.f4596m + size()));
        }
        this.f4596m = 0;
        this.f4598o = 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // T4.AbstractC0380e
    public Object d(int i6) {
        AbstractC0378c.f4585m.b(i6, size());
        if (i6 == q.j(this)) {
            return removeLast();
        }
        if (i6 == 0) {
            return removeFirst();
        }
        r();
        int iQ = q(this.f4596m + i6);
        Object obj = this.f4597n[iQ];
        if (i6 < (size() >> 1)) {
            int i7 = this.f4596m;
            if (iQ >= i7) {
                Object[] objArr = this.f4597n;
                AbstractC0387l.f(objArr, objArr, i7 + 1, i7, iQ);
            } else {
                Object[] objArr2 = this.f4597n;
                AbstractC0387l.f(objArr2, objArr2, 1, 0, iQ);
                Object[] objArr3 = this.f4597n;
                objArr3[0] = objArr3[objArr3.length - 1];
                int i8 = this.f4596m;
                AbstractC0387l.f(objArr3, objArr3, i8 + 1, i8, objArr3.length - 1);
            }
            Object[] objArr4 = this.f4597n;
            int i9 = this.f4596m;
            objArr4[i9] = null;
            this.f4596m = m(i9);
        } else {
            int iQ2 = q(this.f4596m + q.j(this));
            if (iQ <= iQ2) {
                Object[] objArr5 = this.f4597n;
                AbstractC0387l.f(objArr5, objArr5, iQ, iQ + 1, iQ2 + 1);
            } else {
                Object[] objArr6 = this.f4597n;
                AbstractC0387l.f(objArr6, objArr6, iQ, iQ + 1, objArr6.length);
                Object[] objArr7 = this.f4597n;
                objArr7[objArr7.length - 1] = objArr7[0];
                AbstractC0387l.f(objArr7, objArr7, 0, 1, iQ2 + 1);
            }
            this.f4597n[iQ2] = null;
        }
        this.f4598o = size() - 1;
        return obj;
    }

    @Override // java.util.AbstractList, java.util.List
    public Object get(int i6) {
        AbstractC0378c.f4585m.b(i6, size());
        return this.f4597n[q(this.f4596m + i6)];
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object obj) {
        int i6;
        int iQ = q(this.f4596m + size());
        int length = this.f4596m;
        if (length < iQ) {
            while (length < iQ) {
                if (kotlin.jvm.internal.m.b(obj, this.f4597n[length])) {
                    i6 = this.f4596m;
                } else {
                    length++;
                }
            }
            return -1;
        }
        if (length < iQ) {
            return -1;
        }
        int length2 = this.f4597n.length;
        while (true) {
            if (length >= length2) {
                for (int i7 = 0; i7 < iQ; i7++) {
                    if (kotlin.jvm.internal.m.b(obj, this.f4597n[i7])) {
                        length = i7 + this.f4597n.length;
                        i6 = this.f4596m;
                    }
                }
                return -1;
            }
            if (kotlin.jvm.internal.m.b(obj, this.f4597n[length])) {
                i6 = this.f4596m;
                break;
            }
            length++;
        }
        return length - i6;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.AbstractList, java.util.List
    public int lastIndexOf(Object obj) {
        int iW;
        int i6;
        int iQ = q(this.f4596m + size());
        int i7 = this.f4596m;
        if (i7 < iQ) {
            iW = iQ - 1;
            if (i7 <= iW) {
                while (!kotlin.jvm.internal.m.b(obj, this.f4597n[iW])) {
                    if (iW != i7) {
                        iW--;
                    }
                }
                i6 = this.f4596m;
                return iW - i6;
            }
            return -1;
        }
        if (i7 > iQ) {
            int i8 = iQ - 1;
            while (true) {
                if (-1 >= i8) {
                    iW = AbstractC0388m.w(this.f4597n);
                    int i9 = this.f4596m;
                    if (i9 <= iW) {
                        while (!kotlin.jvm.internal.m.b(obj, this.f4597n[iW])) {
                            if (iW != i9) {
                                iW--;
                            }
                        }
                        i6 = this.f4596m;
                    }
                } else {
                    if (kotlin.jvm.internal.m.b(obj, this.f4597n[i8])) {
                        iW = i8 + this.f4597n.length;
                        i6 = this.f4596m;
                        break;
                    }
                    i8--;
                }
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean remove(Object obj) {
        int iIndexOf = indexOf(obj);
        if (iIndexOf == -1) {
            return false;
        }
        remove(iIndexOf);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean removeAll(Collection elements) {
        int iQ;
        kotlin.jvm.internal.m.f(elements, "elements");
        boolean z6 = false;
        z6 = false;
        z6 = false;
        if (!isEmpty() && this.f4597n.length != 0) {
            int iQ2 = q(this.f4596m + size());
            int i6 = this.f4596m;
            if (i6 < iQ2) {
                iQ = i6;
                while (i6 < iQ2) {
                    Object obj = this.f4597n[i6];
                    if (elements.contains(obj)) {
                        z6 = true;
                    } else {
                        this.f4597n[iQ] = obj;
                        iQ++;
                    }
                    i6++;
                }
                AbstractC0387l.l(this.f4597n, null, iQ, iQ2);
            } else {
                int length = this.f4597n.length;
                boolean z7 = false;
                int i7 = i6;
                while (i6 < length) {
                    Object[] objArr = this.f4597n;
                    Object obj2 = objArr[i6];
                    objArr[i6] = null;
                    if (elements.contains(obj2)) {
                        z7 = true;
                    } else {
                        this.f4597n[i7] = obj2;
                        i7++;
                    }
                    i6++;
                }
                iQ = q(i7);
                for (int i8 = 0; i8 < iQ2; i8++) {
                    Object[] objArr2 = this.f4597n;
                    Object obj3 = objArr2[i8];
                    objArr2[i8] = null;
                    if (elements.contains(obj3)) {
                        z7 = true;
                    } else {
                        this.f4597n[iQ] = obj3;
                        iQ = m(iQ);
                    }
                }
                z6 = z7;
            }
            if (z6) {
                r();
                this.f4598o = n(iQ - this.f4596m);
            }
        }
        return z6;
    }

    public final Object removeFirst() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        r();
        Object[] objArr = this.f4597n;
        int i6 = this.f4596m;
        Object obj = objArr[i6];
        objArr[i6] = null;
        this.f4596m = m(i6);
        this.f4598o = size() - 1;
        return obj;
    }

    public final Object removeLast() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        r();
        int iQ = q(this.f4596m + q.j(this));
        Object[] objArr = this.f4597n;
        Object obj = objArr[iQ];
        objArr[iQ] = null;
        this.f4598o = size() - 1;
        return obj;
    }

    @Override // java.util.AbstractList
    protected void removeRange(int i6, int i7) {
        AbstractC0378c.f4585m.d(i6, i7, size());
        int i8 = i7 - i6;
        if (i8 == 0) {
            return;
        }
        if (i8 == size()) {
            clear();
            return;
        }
        if (i8 == 1) {
            remove(i6);
            return;
        }
        r();
        if (i6 < size() - i7) {
            w(i6, i7);
            int iQ = q(this.f4596m + i8);
            o(this.f4596m, iQ);
            this.f4596m = iQ;
        } else {
            x(i6, i7);
            int iQ2 = q(this.f4596m + size());
            o(n(iQ2 - i8), iQ2);
        }
        this.f4598o = size() - i8;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean retainAll(Collection elements) {
        int iQ;
        kotlin.jvm.internal.m.f(elements, "elements");
        boolean z6 = false;
        z6 = false;
        z6 = false;
        if (!isEmpty() && this.f4597n.length != 0) {
            int iQ2 = q(this.f4596m + size());
            int i6 = this.f4596m;
            if (i6 < iQ2) {
                iQ = i6;
                while (i6 < iQ2) {
                    Object obj = this.f4597n[i6];
                    if (elements.contains(obj)) {
                        this.f4597n[iQ] = obj;
                        iQ++;
                    } else {
                        z6 = true;
                    }
                    i6++;
                }
                AbstractC0387l.l(this.f4597n, null, iQ, iQ2);
            } else {
                int length = this.f4597n.length;
                boolean z7 = false;
                int i7 = i6;
                while (i6 < length) {
                    Object[] objArr = this.f4597n;
                    Object obj2 = objArr[i6];
                    objArr[i6] = null;
                    if (elements.contains(obj2)) {
                        this.f4597n[i7] = obj2;
                        i7++;
                    } else {
                        z7 = true;
                    }
                    i6++;
                }
                iQ = q(i7);
                for (int i8 = 0; i8 < iQ2; i8++) {
                    Object[] objArr2 = this.f4597n;
                    Object obj3 = objArr2[i8];
                    objArr2[i8] = null;
                    if (elements.contains(obj3)) {
                        this.f4597n[iQ] = obj3;
                        iQ = m(iQ);
                    } else {
                        z7 = true;
                    }
                }
                z6 = z7;
            }
            if (z6) {
                r();
                this.f4598o = n(iQ - this.f4596m);
            }
        }
        return z6;
    }

    @Override // java.util.AbstractList, java.util.List
    public Object set(int i6, Object obj) {
        AbstractC0378c.f4585m.b(i6, size());
        int iQ = q(this.f4596m + i6);
        Object[] objArr = this.f4597n;
        Object obj2 = objArr[iQ];
        objArr[iQ] = obj;
        return obj2;
    }

    public final Object t() {
        if (isEmpty()) {
            return null;
        }
        return removeFirst();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public Object[] toArray(Object[] array) throws NegativeArraySizeException {
        kotlin.jvm.internal.m.f(array, "array");
        if (array.length < size()) {
            array = AbstractC0385j.a(array, size());
        }
        Object[] objArr = array;
        int iQ = q(this.f4596m + size());
        int i6 = this.f4596m;
        if (i6 < iQ) {
            AbstractC0387l.h(this.f4597n, objArr, 0, i6, iQ, 2, null);
        } else if (!isEmpty()) {
            Object[] objArr2 = this.f4597n;
            AbstractC0387l.f(objArr2, objArr, 0, this.f4596m, objArr2.length);
            Object[] objArr3 = this.f4597n;
            AbstractC0387l.f(objArr3, objArr, objArr3.length - this.f4596m, 0, iQ);
        }
        return p.e(size(), objArr);
    }

    public final Object v() {
        if (isEmpty()) {
            return null;
        }
        return removeLast();
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i6, Object obj) {
        AbstractC0378c.f4585m.c(i6, size());
        if (i6 == size()) {
            addLast(obj);
            return;
        }
        if (i6 == 0) {
            addFirst(obj);
            return;
        }
        r();
        l(size() + 1);
        int iQ = q(this.f4596m + i6);
        if (i6 < ((size() + 1) >> 1)) {
            int i7 = i(iQ);
            int i8 = i(this.f4596m);
            int i9 = this.f4596m;
            if (i7 >= i9) {
                Object[] objArr = this.f4597n;
                objArr[i8] = objArr[i9];
                AbstractC0387l.f(objArr, objArr, i9, i9 + 1, i7 + 1);
            } else {
                Object[] objArr2 = this.f4597n;
                AbstractC0387l.f(objArr2, objArr2, i9 - 1, i9, objArr2.length);
                Object[] objArr3 = this.f4597n;
                objArr3[objArr3.length - 1] = objArr3[0];
                AbstractC0387l.f(objArr3, objArr3, 0, 1, i7 + 1);
            }
            this.f4597n[i7] = obj;
            this.f4596m = i8;
        } else {
            int iQ2 = q(this.f4596m + size());
            if (iQ < iQ2) {
                Object[] objArr4 = this.f4597n;
                AbstractC0387l.f(objArr4, objArr4, iQ + 1, iQ, iQ2);
            } else {
                Object[] objArr5 = this.f4597n;
                AbstractC0387l.f(objArr5, objArr5, 1, 0, iQ2);
                Object[] objArr6 = this.f4597n;
                objArr6[0] = objArr6[objArr6.length - 1];
                AbstractC0387l.f(objArr6, objArr6, iQ + 1, iQ, objArr6.length - 1);
            }
            this.f4597n[iQ] = obj;
        }
        this.f4598o = size() + 1;
    }

    @Override // java.util.AbstractList, java.util.List
    public boolean addAll(int i6, Collection elements) {
        kotlin.jvm.internal.m.f(elements, "elements");
        AbstractC0378c.f4585m.c(i6, size());
        if (elements.isEmpty()) {
            return false;
        }
        if (i6 == size()) {
            return addAll(elements);
        }
        r();
        l(size() + elements.size());
        int iQ = q(this.f4596m + size());
        int iQ2 = q(this.f4596m + i6);
        int size = elements.size();
        if (i6 < ((size() + 1) >> 1)) {
            int i7 = this.f4596m;
            int length = i7 - size;
            if (iQ2 < i7) {
                Object[] objArr = this.f4597n;
                AbstractC0387l.f(objArr, objArr, length, i7, objArr.length);
                if (size >= iQ2) {
                    Object[] objArr2 = this.f4597n;
                    AbstractC0387l.f(objArr2, objArr2, objArr2.length - size, 0, iQ2);
                } else {
                    Object[] objArr3 = this.f4597n;
                    AbstractC0387l.f(objArr3, objArr3, objArr3.length - size, 0, size);
                    Object[] objArr4 = this.f4597n;
                    AbstractC0387l.f(objArr4, objArr4, 0, size, iQ2);
                }
            } else if (length >= 0) {
                Object[] objArr5 = this.f4597n;
                AbstractC0387l.f(objArr5, objArr5, length, i7, iQ2);
            } else {
                Object[] objArr6 = this.f4597n;
                length += objArr6.length;
                int i8 = iQ2 - i7;
                int length2 = objArr6.length - length;
                if (length2 >= i8) {
                    AbstractC0387l.f(objArr6, objArr6, length, i7, iQ2);
                } else {
                    AbstractC0387l.f(objArr6, objArr6, length, i7, i7 + length2);
                    Object[] objArr7 = this.f4597n;
                    AbstractC0387l.f(objArr7, objArr7, 0, this.f4596m + length2, iQ2);
                }
            }
            this.f4596m = length;
            e(n(iQ2 - size), elements);
        } else {
            int i9 = iQ2 + size;
            if (iQ2 < iQ) {
                int i10 = size + iQ;
                Object[] objArr8 = this.f4597n;
                if (i10 <= objArr8.length) {
                    AbstractC0387l.f(objArr8, objArr8, i9, iQ2, iQ);
                } else if (i9 >= objArr8.length) {
                    AbstractC0387l.f(objArr8, objArr8, i9 - objArr8.length, iQ2, iQ);
                } else {
                    int length3 = iQ - (i10 - objArr8.length);
                    AbstractC0387l.f(objArr8, objArr8, 0, length3, iQ);
                    Object[] objArr9 = this.f4597n;
                    AbstractC0387l.f(objArr9, objArr9, i9, iQ2, length3);
                }
            } else {
                Object[] objArr10 = this.f4597n;
                AbstractC0387l.f(objArr10, objArr10, size, 0, iQ);
                Object[] objArr11 = this.f4597n;
                if (i9 >= objArr11.length) {
                    AbstractC0387l.f(objArr11, objArr11, i9 - objArr11.length, iQ2, objArr11.length);
                } else {
                    AbstractC0387l.f(objArr11, objArr11, 0, objArr11.length - size, objArr11.length);
                    Object[] objArr12 = this.f4597n;
                    AbstractC0387l.f(objArr12, objArr12, i9, iQ2, objArr12.length - size);
                }
            }
            e(iQ2, elements);
        }
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public Object[] toArray() {
        return toArray(new Object[size()]);
    }
}
