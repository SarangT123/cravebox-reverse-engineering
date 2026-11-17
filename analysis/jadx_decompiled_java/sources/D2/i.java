package D2;

import D2.h;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class i extends h implements List, RandomAccess {

    /* renamed from: n, reason: collision with root package name */
    private static final A f316n = new b(t.f339q, 0);

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class a extends h.a {
        public a() {
            this(4);
        }

        public a e(Object... objArr) {
            super.b(objArr);
            return this;
        }

        public i f() {
            this.f315c = true;
            return i.l(this.f313a, this.f314b);
        }

        a(int i6) {
            super(i6);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static class b extends AbstractC0289a {

        /* renamed from: o, reason: collision with root package name */
        private final i f317o;

        b(i iVar, int i6) {
            super(iVar.size(), i6);
            this.f317o = iVar;
        }

        @Override // D2.AbstractC0289a
        protected Object c(int i6) {
            return this.f317o.get(i6);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class c extends i {

        /* renamed from: o, reason: collision with root package name */
        final transient int f318o;

        /* renamed from: p, reason: collision with root package name */
        final transient int f319p;

        c(int i6, int i7) {
            this.f318o = i6;
            this.f319p = i7;
        }

        @Override // D2.h
        Object[] d() {
            return i.this.d();
        }

        @Override // D2.h
        int e() {
            return i.this.f() + this.f318o + this.f319p;
        }

        @Override // D2.h
        int f() {
            return i.this.f() + this.f318o;
        }

        @Override // java.util.List
        public Object get(int i6) {
            C2.h.f(i6, this.f319p);
            return i.this.get(i6 + this.f318o);
        }

        @Override // D2.i, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
        public /* bridge */ /* synthetic */ Iterator iterator() {
            return super.iterator();
        }

        @Override // D2.i, java.util.List
        public /* bridge */ /* synthetic */ ListIterator listIterator() {
            return super.listIterator();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f319p;
        }

        @Override // D2.i, java.util.List
        /* renamed from: y, reason: merged with bridge method [inline-methods] */
        public i subList(int i6, int i7) {
            C2.h.l(i6, i7, this.f319p);
            i iVar = i.this;
            int i8 = this.f318o;
            return iVar.subList(i6 + i8, i7 + i8);
        }

        @Override // D2.i, java.util.List
        public /* bridge */ /* synthetic */ ListIterator listIterator(int i6) {
            return super.listIterator(i6);
        }
    }

    i() {
    }

    static i i(Object[] objArr) {
        return l(objArr, objArr.length);
    }

    static i l(Object[] objArr, int i6) {
        return i6 == 0 ? r() : new t(objArr, i6);
    }

    private static i m(Object... objArr) {
        return i(q.b(objArr));
    }

    public static i r() {
        return t.f339q;
    }

    public static i t(Object obj, Object obj2) {
        return m(obj, obj2);
    }

    public static i v(Object obj, Object obj2, Object obj3) {
        return m(obj, obj2, obj3);
    }

    public static i w(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7) {
        return m(obj, obj2, obj3, obj4, obj5, obj6, obj7);
    }

    public static i x(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10, Object obj11, Object obj12, Object... objArr) {
        C2.h.e(objArr.length <= 2147483635, "the total number of elements must fit in an int");
        Object[] objArr2 = new Object[objArr.length + 12];
        objArr2[0] = obj;
        objArr2[1] = obj2;
        objArr2[2] = obj3;
        objArr2[3] = obj4;
        objArr2[4] = obj5;
        objArr2[5] = obj6;
        objArr2[6] = obj7;
        objArr2[7] = obj8;
        objArr2[8] = obj9;
        objArr2[9] = obj10;
        objArr2[10] = obj11;
        objArr2[11] = obj12;
        System.arraycopy(objArr, 0, objArr2, 12, objArr.length);
        return m(objArr2);
    }

    @Override // java.util.List
    public final void add(int i6, Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    public final boolean addAll(int i6, Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // D2.h
    int c(Object[] objArr, int i6) {
        int size = size();
        for (int i7 = 0; i7 < size; i7++) {
            objArr[i6 + i7] = get(i7);
        }
        return i6 + size;
    }

    @Override // D2.h, java.util.AbstractCollection, java.util.Collection
    public boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        return m.a(this, obj);
    }

    @Override // java.util.Collection, java.util.List
    public int hashCode() {
        int size = size();
        int i6 = 1;
        for (int i7 = 0; i7 < size; i7++) {
            i6 = ~(~((i6 * 31) + get(i7).hashCode()));
        }
        return i6;
    }

    @Override // java.util.List
    public int indexOf(Object obj) {
        if (obj == null) {
            return -1;
        }
        return m.b(this, obj);
    }

    @Override // java.util.List
    public int lastIndexOf(Object obj) {
        if (obj == null) {
            return -1;
        }
        return m.d(this, obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    public z iterator() {
        return listIterator();
    }

    @Override // java.util.List
    /* renamed from: o, reason: merged with bridge method [inline-methods] */
    public A listIterator() {
        return listIterator(0);
    }

    @Override // java.util.List
    /* renamed from: q, reason: merged with bridge method [inline-methods] */
    public A listIterator(int i6) {
        C2.h.j(i6, size());
        return isEmpty() ? f316n : new b(this, i6);
    }

    @Override // java.util.List
    public final Object remove(int i6) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    public final Object set(int i6, Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    /* renamed from: y */
    public i subList(int i6, int i7) {
        C2.h.l(i6, i7, size());
        int i8 = i7 - i6;
        return i8 == size() ? this : i8 == 0 ? r() : z(i6, i7);
    }

    i z(int i6, int i7) {
        return new c(i6, i7 - i6);
    }
}
