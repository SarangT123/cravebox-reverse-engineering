package M4;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    final float f3240a;

    /* renamed from: b, reason: collision with root package name */
    int f3241b;

    /* renamed from: c, reason: collision with root package name */
    int f3242c;

    /* renamed from: d, reason: collision with root package name */
    int f3243d;

    /* renamed from: e, reason: collision with root package name */
    Object[] f3244e;

    public i() {
        this(16, 0.75f);
    }

    static int c(int i6) {
        int i7 = i6 * (-1640531527);
        return i7 ^ (i7 >>> 16);
    }

    public boolean a(Object obj) {
        Object obj2;
        Object[] objArr = this.f3244e;
        int i6 = this.f3241b;
        int iC = c(obj.hashCode()) & i6;
        Object obj3 = objArr[iC];
        if (obj3 != null) {
            if (obj3.equals(obj)) {
                return false;
            }
            do {
                iC = (iC + 1) & i6;
                obj2 = objArr[iC];
                if (obj2 == null) {
                }
            } while (!obj2.equals(obj));
            return false;
        }
        objArr[iC] = obj;
        int i7 = this.f3242c + 1;
        this.f3242c = i7;
        if (i7 >= this.f3243d) {
            d();
        }
        return true;
    }

    public Object[] b() {
        return this.f3244e;
    }

    void d() {
        Object obj;
        Object[] objArr = this.f3244e;
        int length = objArr.length;
        int i6 = length << 1;
        int i7 = i6 - 1;
        Object[] objArr2 = new Object[i6];
        int i8 = this.f3242c;
        while (true) {
            int i9 = i8 - 1;
            if (i8 == 0) {
                this.f3241b = i7;
                this.f3243d = (int) (i6 * this.f3240a);
                this.f3244e = objArr2;
                return;
            }
            do {
                length--;
                obj = objArr[length];
            } while (obj == null);
            int iC = c(obj.hashCode()) & i7;
            if (objArr2[iC] != null) {
                do {
                    iC = (iC + 1) & i7;
                } while (objArr2[iC] != null);
            }
            objArr2[iC] = objArr[length];
            i8 = i9;
        }
    }

    public boolean e(Object obj) {
        Object obj2;
        Object[] objArr = this.f3244e;
        int i6 = this.f3241b;
        int iC = c(obj.hashCode()) & i6;
        Object obj3 = objArr[iC];
        if (obj3 == null) {
            return false;
        }
        if (obj3.equals(obj)) {
            return f(iC, objArr, i6);
        }
        do {
            iC = (iC + 1) & i6;
            obj2 = objArr[iC];
            if (obj2 == null) {
                return false;
            }
        } while (!obj2.equals(obj));
        return f(iC, objArr, i6);
    }

    boolean f(int i6, Object[] objArr, int i7) {
        int i8;
        Object obj;
        this.f3242c--;
        while (true) {
            int i9 = i6 + 1;
            while (true) {
                i8 = i9 & i7;
                obj = objArr[i8];
                if (obj == null) {
                    objArr[i6] = null;
                    return true;
                }
                int iC = c(obj.hashCode()) & i7;
                if (i6 <= i8) {
                    if (i6 >= iC || iC > i8) {
                        break;
                    }
                    i9 = i8 + 1;
                } else if (i6 < iC || iC <= i8) {
                    i9 = i8 + 1;
                }
            }
            objArr[i6] = obj;
            i6 = i8;
        }
    }

    public i(int i6, float f6) {
        this.f3240a = f6;
        int iA = j.a(i6);
        this.f3241b = iA - 1;
        this.f3243d = (int) (f6 * iA);
        this.f3244e = new Object[iA];
    }
}
