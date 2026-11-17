package m;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class d implements Cloneable {

    /* renamed from: q, reason: collision with root package name */
    private static final Object f16356q = new Object();

    /* renamed from: m, reason: collision with root package name */
    private boolean f16357m;

    /* renamed from: n, reason: collision with root package name */
    private long[] f16358n;

    /* renamed from: o, reason: collision with root package name */
    private Object[] f16359o;

    /* renamed from: p, reason: collision with root package name */
    private int f16360p;

    public d() {
        this(10);
    }

    private void c() {
        int i6 = this.f16360p;
        long[] jArr = this.f16358n;
        Object[] objArr = this.f16359o;
        int i7 = 0;
        for (int i8 = 0; i8 < i6; i8++) {
            Object obj = objArr[i8];
            if (obj != f16356q) {
                if (i8 != i7) {
                    jArr[i7] = jArr[i8];
                    objArr[i7] = obj;
                    objArr[i8] = null;
                }
                i7++;
            }
        }
        this.f16357m = false;
        this.f16360p = i7;
    }

    public void a() {
        int i6 = this.f16360p;
        Object[] objArr = this.f16359o;
        for (int i7 = 0; i7 < i6; i7++) {
            objArr[i7] = null;
        }
        this.f16360p = 0;
        this.f16357m = false;
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public d clone() {
        try {
            d dVar = (d) super.clone();
            dVar.f16358n = (long[]) this.f16358n.clone();
            dVar.f16359o = (Object[]) this.f16359o.clone();
            return dVar;
        } catch (CloneNotSupportedException e6) {
            throw new AssertionError(e6);
        }
    }

    public Object d(long j6) {
        return e(j6, null);
    }

    public Object e(long j6, Object obj) {
        Object obj2;
        int iB = AbstractC1681c.b(this.f16358n, this.f16360p, j6);
        return (iB < 0 || (obj2 = this.f16359o[iB]) == f16356q) ? obj : obj2;
    }

    public long g(int i6) {
        if (this.f16357m) {
            c();
        }
        return this.f16358n[i6];
    }

    public void h(long j6, Object obj) {
        int iB = AbstractC1681c.b(this.f16358n, this.f16360p, j6);
        if (iB >= 0) {
            this.f16359o[iB] = obj;
            return;
        }
        int i6 = ~iB;
        int i7 = this.f16360p;
        if (i6 < i7) {
            Object[] objArr = this.f16359o;
            if (objArr[i6] == f16356q) {
                this.f16358n[i6] = j6;
                objArr[i6] = obj;
                return;
            }
        }
        if (this.f16357m && i7 >= this.f16358n.length) {
            c();
            i6 = ~AbstractC1681c.b(this.f16358n, this.f16360p, j6);
        }
        int i8 = this.f16360p;
        if (i8 >= this.f16358n.length) {
            int iF = AbstractC1681c.f(i8 + 1);
            long[] jArr = new long[iF];
            Object[] objArr2 = new Object[iF];
            long[] jArr2 = this.f16358n;
            System.arraycopy(jArr2, 0, jArr, 0, jArr2.length);
            Object[] objArr3 = this.f16359o;
            System.arraycopy(objArr3, 0, objArr2, 0, objArr3.length);
            this.f16358n = jArr;
            this.f16359o = objArr2;
        }
        int i9 = this.f16360p;
        if (i9 - i6 != 0) {
            long[] jArr3 = this.f16358n;
            int i10 = i6 + 1;
            System.arraycopy(jArr3, i6, jArr3, i10, i9 - i6);
            Object[] objArr4 = this.f16359o;
            System.arraycopy(objArr4, i6, objArr4, i10, this.f16360p - i6);
        }
        this.f16358n[i6] = j6;
        this.f16359o[i6] = obj;
        this.f16360p++;
    }

    public void j(long j6) {
        int iB = AbstractC1681c.b(this.f16358n, this.f16360p, j6);
        if (iB >= 0) {
            Object[] objArr = this.f16359o;
            Object obj = objArr[iB];
            Object obj2 = f16356q;
            if (obj != obj2) {
                objArr[iB] = obj2;
                this.f16357m = true;
            }
        }
    }

    public int k() {
        if (this.f16357m) {
            c();
        }
        return this.f16360p;
    }

    public Object l(int i6) {
        if (this.f16357m) {
            c();
        }
        return this.f16359o[i6];
    }

    public String toString() {
        if (k() <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f16360p * 28);
        sb.append('{');
        for (int i6 = 0; i6 < this.f16360p; i6++) {
            if (i6 > 0) {
                sb.append(", ");
            }
            sb.append(g(i6));
            sb.append('=');
            Object objL = l(i6);
            if (objL != this) {
                sb.append(objL);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }

    public d(int i6) {
        this.f16357m = false;
        if (i6 == 0) {
            this.f16358n = AbstractC1681c.f16354b;
            this.f16359o = AbstractC1681c.f16355c;
        } else {
            int iF = AbstractC1681c.f(i6);
            this.f16358n = new long[iF];
            this.f16359o = new Object[iF];
        }
    }
}
