package com.google.android.gms.internal.measurement;

import com.facebook.react.uimanager.ViewDefaults;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class W4 extends AbstractC1037o4 implements RandomAccess, Z4, A5 {

    /* renamed from: p, reason: collision with root package name */
    private static final int[] f11777p;

    /* renamed from: q, reason: collision with root package name */
    private static final W4 f11778q;

    /* renamed from: n, reason: collision with root package name */
    private int[] f11779n;

    /* renamed from: o, reason: collision with root package name */
    private int f11780o;

    static {
        int[] iArr = new int[0];
        f11777p = iArr;
        f11778q = new W4(iArr, 0, false);
    }

    private W4(int[] iArr, int i6, boolean z6) {
        super(z6);
        this.f11779n = iArr;
        this.f11780o = i6;
    }

    public static W4 d() {
        return f11778q;
    }

    private static int l(int i6) {
        return Math.max(((i6 * 3) / 2) + 1, 10);
    }

    private final void m(int i6) {
        if (i6 < 0 || i6 >= this.f11780o) {
            throw new IndexOutOfBoundsException(n(i6));
        }
    }

    private final String n(int i6) {
        return C1053q4.a(this.f11780o, i6, (byte) 13, "Index:", ", Size:");
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i6, Object obj) {
        int i7;
        int iIntValue = ((Integer) obj).intValue();
        c();
        if (i6 < 0 || i6 > (i7 = this.f11780o)) {
            throw new IndexOutOfBoundsException(n(i6));
        }
        int i8 = i6 + 1;
        int[] iArr = this.f11779n;
        int length = iArr.length;
        if (i7 < length) {
            System.arraycopy(iArr, i6, iArr, i8, i7 - i6);
        } else {
            int[] iArr2 = new int[l(length)];
            System.arraycopy(this.f11779n, 0, iArr2, 0, i6);
            System.arraycopy(this.f11779n, i6, iArr2, i8, this.f11780o - i6);
            this.f11779n = iArr2;
        }
        this.f11779n[i6] = iIntValue;
        this.f11780o++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1037o4, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        c();
        byte[] bArr = AbstractC0934c5.f11869b;
        collection.getClass();
        if (!(collection instanceof W4)) {
            return super.addAll(collection);
        }
        W4 w42 = (W4) collection;
        int i6 = w42.f11780o;
        if (i6 == 0) {
            return false;
        }
        int i7 = this.f11780o;
        if (ViewDefaults.NUMBER_OF_LINES - i7 < i6) {
            throw new OutOfMemoryError();
        }
        int i8 = i7 + i6;
        int[] iArr = this.f11779n;
        if (i8 > iArr.length) {
            this.f11779n = Arrays.copyOf(iArr, i8);
        }
        System.arraycopy(w42.f11779n, 0, this.f11779n, this.f11780o, w42.f11780o);
        this.f11780o = i8;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    public final int e(int i6) {
        m(i6);
        return this.f11779n[i6];
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1037o4, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof W4)) {
            return super.equals(obj);
        }
        W4 w42 = (W4) obj;
        if (this.f11780o != w42.f11780o) {
            return false;
        }
        int[] iArr = w42.f11779n;
        for (int i6 = 0; i6 < this.f11780o; i6++) {
            if (this.f11779n[i6] != iArr[i6]) {
                return false;
            }
        }
        return true;
    }

    public final void f(int i6) {
        c();
        int i7 = this.f11780o;
        int length = this.f11779n.length;
        if (i7 == length) {
            int[] iArr = new int[l(length)];
            System.arraycopy(this.f11779n, 0, iArr, 0, this.f11780o);
            this.f11779n = iArr;
        }
        int[] iArr2 = this.f11779n;
        int i8 = this.f11780o;
        this.f11780o = i8 + 1;
        iArr2[i8] = i6;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i6) {
        m(i6);
        return Integer.valueOf(this.f11779n[i6]);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1037o4, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i6 = 1;
        for (int i7 = 0; i7 < this.f11780o; i7++) {
            i6 = (i6 * 31) + this.f11779n[i7];
        }
        return i6;
    }

    final void i(int i6) {
        int length = this.f11779n.length;
        if (i6 <= length) {
            return;
        }
        if (length == 0) {
            this.f11779n = new int[Math.max(i6, 10)];
            return;
        }
        while (length < i6) {
            length = l(length);
        }
        this.f11779n = Arrays.copyOf(this.f11779n, length);
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Integer)) {
            return -1;
        }
        int iIntValue = ((Integer) obj).intValue();
        int i6 = this.f11780o;
        for (int i7 = 0; i7 < i6; i7++) {
            if (this.f11779n[i7] == iIntValue) {
                return i7;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0925b5
    /* renamed from: j, reason: merged with bridge method [inline-methods] */
    public final Z4 s(int i6) {
        if (i6 >= this.f11780o) {
            return new W4(i6 == 0 ? f11777p : Arrays.copyOf(this.f11779n, i6), this.f11780o, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1037o4, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i6) {
        c();
        m(i6);
        int[] iArr = this.f11779n;
        int i7 = iArr[i6];
        if (i6 < this.f11780o - 1) {
            System.arraycopy(iArr, i6 + 1, iArr, i6, (r2 - i6) - 1);
        }
        this.f11780o--;
        ((AbstractList) this).modCount++;
        return Integer.valueOf(i7);
    }

    @Override // java.util.AbstractList
    protected final void removeRange(int i6, int i7) {
        c();
        if (i7 < i6) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        int[] iArr = this.f11779n;
        System.arraycopy(iArr, i7, iArr, i6, this.f11780o - i7);
        this.f11780o -= i7 - i6;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i6, Object obj) {
        int iIntValue = ((Integer) obj).intValue();
        c();
        m(i6);
        int[] iArr = this.f11779n;
        int i7 = iArr[i6];
        iArr[i6] = iIntValue;
        return Integer.valueOf(i7);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f11780o;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        f(((Integer) obj).intValue());
        return true;
    }
}
