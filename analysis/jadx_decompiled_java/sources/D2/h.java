package D2;

import com.facebook.react.uimanager.ViewDefaults;
import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.Arrays;
import java.util.Collection;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class h extends AbstractCollection implements Serializable {

    /* renamed from: m, reason: collision with root package name */
    private static final Object[] f312m = new Object[0];

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static abstract class a extends b {

        /* renamed from: a, reason: collision with root package name */
        Object[] f313a;

        /* renamed from: b, reason: collision with root package name */
        int f314b;

        /* renamed from: c, reason: collision with root package name */
        boolean f315c;

        a(int i6) {
            d.b(i6, "initialCapacity");
            this.f313a = new Object[i6];
            this.f314b = 0;
        }

        private void d(int i6) {
            Object[] objArr = this.f313a;
            if (objArr.length < i6) {
                this.f313a = Arrays.copyOf(objArr, b.a(objArr.length, i6));
                this.f315c = false;
            } else if (this.f315c) {
                this.f313a = (Object[]) objArr.clone();
                this.f315c = false;
            }
        }

        public b b(Object... objArr) {
            c(objArr, objArr.length);
            return this;
        }

        final void c(Object[] objArr, int i6) {
            q.c(objArr, i6);
            d(this.f314b + i6);
            System.arraycopy(objArr, 0, this.f313a, this.f314b, i6);
            this.f314b += i6;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static abstract class b {
        b() {
        }

        static int a(int i6, int i7) {
            if (i7 < 0) {
                throw new AssertionError("cannot store more than MAX_VALUE elements");
            }
            int iHighestOneBit = i6 + (i6 >> 1) + 1;
            if (iHighestOneBit < i7) {
                iHighestOneBit = Integer.highestOneBit(i7 - 1) << 1;
            }
            return iHighestOneBit < 0 ? ViewDefaults.NUMBER_OF_LINES : iHighestOneBit;
        }
    }

    h() {
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    abstract int c(Object[] objArr, int i6);

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public abstract boolean contains(Object obj);

    Object[] d() {
        return null;
    }

    int e() {
        throw new UnsupportedOperationException();
    }

    int f() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean remove(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean removeAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean retainAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final Object[] toArray() {
        return toArray(f312m);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        C2.h.h(objArr);
        int size = size();
        if (objArr.length < size) {
            Object[] objArrD = d();
            if (objArrD != null) {
                return s.a(objArrD, f(), e(), objArr);
            }
            objArr = q.d(objArr, size);
        } else if (objArr.length > size) {
            objArr[size] = null;
        }
        c(objArr, 0);
        return objArr;
    }
}
