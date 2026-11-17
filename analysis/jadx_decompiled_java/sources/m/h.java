package m;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class h implements Cloneable {

    /* renamed from: q, reason: collision with root package name */
    private static final Object f16391q = new Object();

    /* renamed from: m, reason: collision with root package name */
    private boolean f16392m;

    /* renamed from: n, reason: collision with root package name */
    private int[] f16393n;

    /* renamed from: o, reason: collision with root package name */
    private Object[] f16394o;

    /* renamed from: p, reason: collision with root package name */
    private int f16395p;

    public h() {
        this(10);
    }

    private void e() {
        int i6 = this.f16395p;
        int[] iArr = this.f16393n;
        Object[] objArr = this.f16394o;
        int i7 = 0;
        for (int i8 = 0; i8 < i6; i8++) {
            Object obj = objArr[i8];
            if (obj != f16391q) {
                if (i8 != i7) {
                    iArr[i7] = iArr[i8];
                    objArr[i7] = obj;
                    objArr[i8] = null;
                }
                i7++;
            }
        }
        this.f16392m = false;
        this.f16395p = i7;
    }

    public void a(int i6, Object obj) {
        int i7 = this.f16395p;
        if (i7 != 0 && i6 <= this.f16393n[i7 - 1]) {
            m(i6, obj);
            return;
        }
        if (this.f16392m && i7 >= this.f16393n.length) {
            e();
        }
        int i8 = this.f16395p;
        if (i8 >= this.f16393n.length) {
            int iE = AbstractC1681c.e(i8 + 1);
            int[] iArr = new int[iE];
            Object[] objArr = new Object[iE];
            int[] iArr2 = this.f16393n;
            System.arraycopy(iArr2, 0, iArr, 0, iArr2.length);
            Object[] objArr2 = this.f16394o;
            System.arraycopy(objArr2, 0, objArr, 0, objArr2.length);
            this.f16393n = iArr;
            this.f16394o = objArr;
        }
        this.f16393n[i8] = i6;
        this.f16394o[i8] = obj;
        this.f16395p = i8 + 1;
    }

    public void b() {
        int i6 = this.f16395p;
        Object[] objArr = this.f16394o;
        for (int i7 = 0; i7 < i6; i7++) {
            objArr[i7] = null;
        }
        this.f16395p = 0;
        this.f16392m = false;
    }

    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public h clone() {
        try {
            h hVar = (h) super.clone();
            hVar.f16393n = (int[]) this.f16393n.clone();
            hVar.f16394o = (Object[]) this.f16394o.clone();
            return hVar;
        } catch (CloneNotSupportedException e6) {
            throw new AssertionError(e6);
        }
    }

    public boolean d(int i6) {
        return j(i6) >= 0;
    }

    public Object g(int i6) {
        return h(i6, null);
    }

    public Object h(int i6, Object obj) {
        Object obj2;
        int iA = AbstractC1681c.a(this.f16393n, this.f16395p, i6);
        return (iA < 0 || (obj2 = this.f16394o[iA]) == f16391q) ? obj : obj2;
    }

    public int j(int i6) {
        if (this.f16392m) {
            e();
        }
        return AbstractC1681c.a(this.f16393n, this.f16395p, i6);
    }

    public int k(Object obj) {
        if (this.f16392m) {
            e();
        }
        for (int i6 = 0; i6 < this.f16395p; i6++) {
            if (this.f16394o[i6] == obj) {
                return i6;
            }
        }
        return -1;
    }

    public int l(int i6) {
        if (this.f16392m) {
            e();
        }
        return this.f16393n[i6];
    }

    public void m(int i6, Object obj) {
        int iA = AbstractC1681c.a(this.f16393n, this.f16395p, i6);
        if (iA >= 0) {
            this.f16394o[iA] = obj;
            return;
        }
        int i7 = ~iA;
        int i8 = this.f16395p;
        if (i7 < i8) {
            Object[] objArr = this.f16394o;
            if (objArr[i7] == f16391q) {
                this.f16393n[i7] = i6;
                objArr[i7] = obj;
                return;
            }
        }
        if (this.f16392m && i8 >= this.f16393n.length) {
            e();
            i7 = ~AbstractC1681c.a(this.f16393n, this.f16395p, i6);
        }
        int i9 = this.f16395p;
        if (i9 >= this.f16393n.length) {
            int iE = AbstractC1681c.e(i9 + 1);
            int[] iArr = new int[iE];
            Object[] objArr2 = new Object[iE];
            int[] iArr2 = this.f16393n;
            System.arraycopy(iArr2, 0, iArr, 0, iArr2.length);
            Object[] objArr3 = this.f16394o;
            System.arraycopy(objArr3, 0, objArr2, 0, objArr3.length);
            this.f16393n = iArr;
            this.f16394o = objArr2;
        }
        int i10 = this.f16395p;
        if (i10 - i7 != 0) {
            int[] iArr3 = this.f16393n;
            int i11 = i7 + 1;
            System.arraycopy(iArr3, i7, iArr3, i11, i10 - i7);
            Object[] objArr4 = this.f16394o;
            System.arraycopy(objArr4, i7, objArr4, i11, this.f16395p - i7);
        }
        this.f16393n[i7] = i6;
        this.f16394o[i7] = obj;
        this.f16395p++;
    }

    public void n(int i6) {
        int iA = AbstractC1681c.a(this.f16393n, this.f16395p, i6);
        if (iA >= 0) {
            Object[] objArr = this.f16394o;
            Object obj = objArr[iA];
            Object obj2 = f16391q;
            if (obj != obj2) {
                objArr[iA] = obj2;
                this.f16392m = true;
            }
        }
    }

    public int o() {
        if (this.f16392m) {
            e();
        }
        return this.f16395p;
    }

    public Object p(int i6) {
        if (this.f16392m) {
            e();
        }
        return this.f16394o[i6];
    }

    public String toString() {
        if (o() <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f16395p * 28);
        sb.append('{');
        for (int i6 = 0; i6 < this.f16395p; i6++) {
            if (i6 > 0) {
                sb.append(", ");
            }
            sb.append(l(i6));
            sb.append('=');
            Object objP = p(i6);
            if (objP != this) {
                sb.append(objP);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }

    public h(int i6) {
        this.f16392m = false;
        if (i6 == 0) {
            this.f16393n = AbstractC1681c.f16353a;
            this.f16394o = AbstractC1681c.f16355c;
        } else {
            int iE = AbstractC1681c.e(i6);
            this.f16393n = new int[iE];
            this.f16394o = new Object[iE];
        }
    }
}
