package com.google.android.gms.internal.measurement;

import com.facebook.react.uimanager.ViewDefaults;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.google.android.gms.internal.measurement.h5, reason: case insensitive filesystem */
/* loaded from: classes.dex */
final class C0979h5 extends AbstractC1037o4 implements RandomAccess, InterfaceC0916a5, A5 {

    /* renamed from: p, reason: collision with root package name */
    private static final long[] f11944p;

    /* renamed from: q, reason: collision with root package name */
    private static final C0979h5 f11945q;

    /* renamed from: n, reason: collision with root package name */
    private long[] f11946n;

    /* renamed from: o, reason: collision with root package name */
    private int f11947o;

    static {
        long[] jArr = new long[0];
        f11944p = jArr;
        f11945q = new C0979h5(jArr, 0, false);
    }

    private C0979h5(long[] jArr, int i6, boolean z6) {
        super(z6);
        this.f11946n = jArr;
        this.f11947o = i6;
    }

    public static C0979h5 d() {
        return f11945q;
    }

    private static int i(int i6) {
        return Math.max(((i6 * 3) / 2) + 1, 10);
    }

    private final void l(int i6) {
        if (i6 < 0 || i6 >= this.f11947o) {
            throw new IndexOutOfBoundsException(m(i6));
        }
    }

    private final String m(int i6) {
        return C1053q4.a(this.f11947o, i6, (byte) 13, "Index:", ", Size:");
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i6, Object obj) {
        int i7;
        long jLongValue = ((Long) obj).longValue();
        c();
        if (i6 < 0 || i6 > (i7 = this.f11947o)) {
            throw new IndexOutOfBoundsException(m(i6));
        }
        int i8 = i6 + 1;
        long[] jArr = this.f11946n;
        int length = jArr.length;
        if (i7 < length) {
            System.arraycopy(jArr, i6, jArr, i8, i7 - i6);
        } else {
            long[] jArr2 = new long[i(length)];
            System.arraycopy(this.f11946n, 0, jArr2, 0, i6);
            System.arraycopy(this.f11946n, i6, jArr2, i8, this.f11947o - i6);
            this.f11946n = jArr2;
        }
        this.f11946n[i6] = jLongValue;
        this.f11947o++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1037o4, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        c();
        byte[] bArr = AbstractC0934c5.f11869b;
        collection.getClass();
        if (!(collection instanceof C0979h5)) {
            return super.addAll(collection);
        }
        C0979h5 c0979h5 = (C0979h5) collection;
        int i6 = c0979h5.f11947o;
        if (i6 == 0) {
            return false;
        }
        int i7 = this.f11947o;
        if (ViewDefaults.NUMBER_OF_LINES - i7 < i6) {
            throw new OutOfMemoryError();
        }
        int i8 = i7 + i6;
        long[] jArr = this.f11946n;
        if (i8 > jArr.length) {
            this.f11946n = Arrays.copyOf(jArr, i8);
        }
        System.arraycopy(c0979h5.f11946n, 0, this.f11946n, this.f11947o, c0979h5.f11947o);
        this.f11947o = i8;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    public final void e(long j6) {
        c();
        int i6 = this.f11947o;
        int length = this.f11946n.length;
        if (i6 == length) {
            long[] jArr = new long[i(length)];
            System.arraycopy(this.f11946n, 0, jArr, 0, this.f11947o);
            this.f11946n = jArr;
        }
        long[] jArr2 = this.f11946n;
        int i7 = this.f11947o;
        this.f11947o = i7 + 1;
        jArr2[i7] = j6;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1037o4, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0979h5)) {
            return super.equals(obj);
        }
        C0979h5 c0979h5 = (C0979h5) obj;
        if (this.f11947o != c0979h5.f11947o) {
            return false;
        }
        long[] jArr = c0979h5.f11946n;
        for (int i6 = 0; i6 < this.f11947o; i6++) {
            if (this.f11946n[i6] != jArr[i6]) {
                return false;
            }
        }
        return true;
    }

    final void f(int i6) {
        int length = this.f11946n.length;
        if (i6 <= length) {
            return;
        }
        if (length == 0) {
            this.f11946n = new long[Math.max(i6, 10)];
            return;
        }
        while (length < i6) {
            length = i(length);
        }
        this.f11946n = Arrays.copyOf(this.f11946n, length);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0925b5
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public final InterfaceC0916a5 s(int i6) {
        if (i6 >= this.f11947o) {
            return new C0979h5(i6 == 0 ? f11944p : Arrays.copyOf(this.f11946n, i6), this.f11947o, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i6) {
        l(i6);
        return Long.valueOf(this.f11946n[i6]);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1037o4, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i6 = 1;
        for (int i7 = 0; i7 < this.f11947o; i7++) {
            long j6 = this.f11946n[i7];
            byte[] bArr = AbstractC0934c5.f11869b;
            i6 = (i6 * 31) + ((int) (j6 ^ (j6 >>> 32)));
        }
        return i6;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Long)) {
            return -1;
        }
        long jLongValue = ((Long) obj).longValue();
        int i6 = this.f11947o;
        for (int i7 = 0; i7 < i6; i7++) {
            if (this.f11946n[i7] == jLongValue) {
                return i7;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0916a5
    public final long p(int i6) {
        l(i6);
        return this.f11946n[i6];
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1037o4, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i6) {
        c();
        l(i6);
        long[] jArr = this.f11946n;
        long j6 = jArr[i6];
        if (i6 < this.f11947o - 1) {
            System.arraycopy(jArr, i6 + 1, jArr, i6, (r3 - i6) - 1);
        }
        this.f11947o--;
        ((AbstractList) this).modCount++;
        return Long.valueOf(j6);
    }

    @Override // java.util.AbstractList
    protected final void removeRange(int i6, int i7) {
        c();
        if (i7 < i6) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        long[] jArr = this.f11946n;
        System.arraycopy(jArr, i7, jArr, i6, this.f11947o - i7);
        this.f11947o -= i7 - i6;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i6, Object obj) {
        long jLongValue = ((Long) obj).longValue();
        c();
        l(i6);
        long[] jArr = this.f11946n;
        long j6 = jArr[i6];
        jArr[i6] = jLongValue;
        return Long.valueOf(j6);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f11947o;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        e(((Long) obj).longValue());
        return true;
    }
}
