package D2;

import java.util.Arrays;
import java.util.Objects;
import java.util.Set;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class k extends h implements Set {

    /* renamed from: n, reason: collision with root package name */
    private transient i f333n;

    k() {
    }

    static int l(int i6) {
        int iMax = Math.max(i6, 2);
        if (iMax >= 751619276) {
            C2.h.e(iMax < 1073741824, "collection too large");
            return 1073741824;
        }
        int iHighestOneBit = Integer.highestOneBit(iMax - 1) << 1;
        while (iHighestOneBit * 0.7d < iMax) {
            iHighestOneBit <<= 1;
        }
        return iHighestOneBit;
    }

    private static k m(int i6, Object... objArr) {
        if (i6 == 0) {
            return r();
        }
        if (i6 == 1) {
            Object obj = objArr[0];
            Objects.requireNonNull(obj);
            return t(obj);
        }
        int iL = l(i6);
        Object[] objArr2 = new Object[iL];
        int i7 = iL - 1;
        int i8 = 0;
        int i9 = 0;
        for (int i10 = 0; i10 < i6; i10++) {
            Object objA = q.a(objArr[i10], i10);
            int iHashCode = objA.hashCode();
            int iA = g.a(iHashCode);
            while (true) {
                int i11 = iA & i7;
                Object obj2 = objArr2[i11];
                if (obj2 == null) {
                    objArr[i9] = objA;
                    objArr2[i11] = objA;
                    i8 += iHashCode;
                    i9++;
                    break;
                }
                if (obj2.equals(objA)) {
                    break;
                }
                iA++;
            }
        }
        Arrays.fill(objArr, i9, i6, (Object) null);
        if (i9 == 1) {
            Object obj3 = objArr[0];
            Objects.requireNonNull(obj3);
            return new x(obj3);
        }
        if (l(i9) < iL / 2) {
            return m(i9, objArr);
        }
        if (x(i9, objArr.length)) {
            objArr = Arrays.copyOf(objArr, i9);
        }
        return new v(objArr, i8, objArr2, i7, i9);
    }

    public static k r() {
        return v.f357u;
    }

    public static k t(Object obj) {
        return new x(obj);
    }

    public static k v(Object obj, Object obj2, Object obj3) {
        return m(3, obj, obj2, obj3);
    }

    public static k w(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object... objArr) {
        C2.h.e(objArr.length <= 2147483641, "the total number of elements must fit in an int");
        int length = objArr.length + 6;
        Object[] objArr2 = new Object[length];
        objArr2[0] = obj;
        objArr2[1] = obj2;
        objArr2[2] = obj3;
        objArr2[3] = obj4;
        objArr2[4] = obj5;
        objArr2[5] = obj6;
        System.arraycopy(objArr, 0, objArr2, 6, objArr.length);
        return m(length, objArr2);
    }

    private static boolean x(int i6, int i7) {
        return i6 < (i7 >> 1) + (i7 >> 2);
    }

    @Override // java.util.Collection, java.util.Set
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof k) && o() && ((k) obj).o() && hashCode() != obj.hashCode()) {
            return false;
        }
        return w.a(this, obj);
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        return w.b(this);
    }

    public i i() {
        i iVar = this.f333n;
        if (iVar != null) {
            return iVar;
        }
        i iVarN = n();
        this.f333n = iVarN;
        return iVarN;
    }

    i n() {
        return i.i(toArray());
    }

    boolean o() {
        return false;
    }

    /* renamed from: q */
    public abstract z iterator();
}
