package androidx.datastore.preferences.protobuf;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class T extends AbstractC0588c implements RandomAccess {

    /* renamed from: p, reason: collision with root package name */
    private static final T f8361p = new T(new Object[0], 0, false);

    /* renamed from: n, reason: collision with root package name */
    private Object[] f8362n;

    /* renamed from: o, reason: collision with root package name */
    private int f8363o;

    private T(Object[] objArr, int i6, boolean z6) {
        super(z6);
        this.f8362n = objArr;
        this.f8363o = i6;
    }

    private static Object[] d(int i6) {
        return new Object[i6];
    }

    public static T e() {
        return f8361p;
    }

    private void f(int i6) {
        if (i6 < 0 || i6 >= this.f8363o) {
            throw new IndexOutOfBoundsException(i(i6));
        }
    }

    private String i(int i6) {
        return "Index:" + i6 + ", Size:" + this.f8363o;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(Object obj) {
        c();
        int i6 = this.f8363o;
        Object[] objArr = this.f8362n;
        if (i6 == objArr.length) {
            this.f8362n = Arrays.copyOf(objArr, ((i6 * 3) / 2) + 1);
        }
        Object[] objArr2 = this.f8362n;
        int i7 = this.f8363o;
        this.f8363o = i7 + 1;
        objArr2[i7] = obj;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public Object get(int i6) {
        f(i6);
        return this.f8362n[i6];
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0604t.b
    /* renamed from: l, reason: merged with bridge method [inline-methods] */
    public T k(int i6) {
        if (i6 >= this.f8363o) {
            return new T(Arrays.copyOf(this.f8362n, i6), this.f8363o, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0588c, java.util.AbstractList, java.util.List
    public Object remove(int i6) {
        c();
        f(i6);
        Object[] objArr = this.f8362n;
        Object obj = objArr[i6];
        if (i6 < this.f8363o - 1) {
            System.arraycopy(objArr, i6 + 1, objArr, i6, (r2 - i6) - 1);
        }
        this.f8363o--;
        ((AbstractList) this).modCount++;
        return obj;
    }

    @Override // java.util.AbstractList, java.util.List
    public Object set(int i6, Object obj) {
        c();
        f(i6);
        Object[] objArr = this.f8362n;
        Object obj2 = objArr[i6];
        objArr[i6] = obj;
        ((AbstractList) this).modCount++;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f8363o;
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i6, Object obj) {
        int i7;
        c();
        if (i6 >= 0 && i6 <= (i7 = this.f8363o)) {
            Object[] objArr = this.f8362n;
            if (i7 < objArr.length) {
                System.arraycopy(objArr, i6, objArr, i6 + 1, i7 - i6);
            } else {
                Object[] objArrD = d(((i7 * 3) / 2) + 1);
                System.arraycopy(this.f8362n, 0, objArrD, 0, i6);
                System.arraycopy(this.f8362n, i6, objArrD, i6 + 1, this.f8363o - i6);
                this.f8362n = objArrD;
            }
            this.f8362n[i6] = obj;
            this.f8363o++;
            ((AbstractList) this).modCount++;
            return;
        }
        throw new IndexOutOfBoundsException(i(i6));
    }
}
