package com.google.android.gms.internal.measurement;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class C5 extends AbstractC1037o4 implements RandomAccess {

    /* renamed from: p, reason: collision with root package name */
    private static final Object[] f11458p;

    /* renamed from: q, reason: collision with root package name */
    private static final C5 f11459q;

    /* renamed from: n, reason: collision with root package name */
    private Object[] f11460n;

    /* renamed from: o, reason: collision with root package name */
    private int f11461o;

    static {
        Object[] objArr = new Object[0];
        f11458p = objArr;
        f11459q = new C5(objArr, 0, false);
    }

    private C5(Object[] objArr, int i6, boolean z6) {
        super(z6);
        this.f11460n = objArr;
        this.f11461o = i6;
    }

    public static C5 d() {
        return f11459q;
    }

    private static int f(int i6) {
        return Math.max(((i6 * 3) / 2) + 1, 10);
    }

    private final void i(int i6) {
        if (i6 < 0 || i6 >= this.f11461o) {
            throw new IndexOutOfBoundsException(l(i6));
        }
    }

    private final String l(int i6) {
        return C1053q4.a(this.f11461o, i6, (byte) 13, "Index:", ", Size:");
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i6, Object obj) {
        int i7;
        c();
        if (i6 < 0 || i6 > (i7 = this.f11461o)) {
            throw new IndexOutOfBoundsException(l(i6));
        }
        int i8 = i6 + 1;
        Object[] objArr = this.f11460n;
        int length = objArr.length;
        if (i7 < length) {
            System.arraycopy(objArr, i6, objArr, i8, i7 - i6);
        } else {
            Object[] objArr2 = new Object[f(length)];
            System.arraycopy(this.f11460n, 0, objArr2, 0, i6);
            System.arraycopy(this.f11460n, i6, objArr2, i8, this.f11461o - i6);
            this.f11460n = objArr2;
        }
        this.f11460n[i6] = obj;
        this.f11461o++;
        ((AbstractList) this).modCount++;
    }

    final void e(int i6) {
        int length = this.f11460n.length;
        if (i6 <= length) {
            return;
        }
        if (length == 0) {
            this.f11460n = new Object[Math.max(i6, 10)];
            return;
        }
        while (length < i6) {
            length = f(length);
        }
        this.f11460n = Arrays.copyOf(this.f11460n, length);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i6) {
        i(i6);
        return this.f11460n[i6];
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1037o4, java.util.AbstractList, java.util.List
    public final Object remove(int i6) {
        c();
        i(i6);
        Object[] objArr = this.f11460n;
        Object obj = objArr[i6];
        if (i6 < this.f11461o - 1) {
            System.arraycopy(objArr, i6 + 1, objArr, i6, (r2 - i6) - 1);
        }
        this.f11461o--;
        ((AbstractList) this).modCount++;
        return obj;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0925b5
    public final /* bridge */ /* synthetic */ InterfaceC0925b5 s(int i6) {
        if (i6 >= this.f11461o) {
            return new C5(i6 == 0 ? f11458p : Arrays.copyOf(this.f11460n, i6), this.f11461o, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i6, Object obj) {
        c();
        i(i6);
        Object[] objArr = this.f11460n;
        Object obj2 = objArr[i6];
        objArr[i6] = obj;
        ((AbstractList) this).modCount++;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f11461o;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        c();
        int i6 = this.f11461o;
        int length = this.f11460n.length;
        if (i6 == length) {
            this.f11460n = Arrays.copyOf(this.f11460n, f(length));
        }
        Object[] objArr = this.f11460n;
        int i7 = this.f11461o;
        this.f11461o = i7 + 1;
        objArr[i7] = obj;
        ((AbstractList) this).modCount++;
        return true;
    }
}
