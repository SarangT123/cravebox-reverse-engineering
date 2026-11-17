package t5;

import java.util.Arrays;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class L {

    /* renamed from: b, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f17379b = AtomicIntegerFieldUpdater.newUpdater(L.class, "_size$volatile");
    private volatile /* synthetic */ int _size$volatile;

    /* renamed from: a, reason: collision with root package name */
    private M[] f17380a;

    private final M[] g() {
        M[] mArr = this.f17380a;
        if (mArr == null) {
            M[] mArr2 = new M[4];
            this.f17380a = mArr2;
            return mArr2;
        }
        if (c() < mArr.length) {
            return mArr;
        }
        Object[] objArrCopyOf = Arrays.copyOf(mArr, c() * 2);
        kotlin.jvm.internal.m.e(objArrCopyOf, "copyOf(...)");
        M[] mArr3 = (M[]) objArrCopyOf;
        this.f17380a = mArr3;
        return mArr3;
    }

    private final void k(int i6) {
        f17379b.set(this, i6);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void l(int r6) {
        /*
            r5 = this;
        L0:
            int r0 = r6 * 2
            int r1 = r0 + 1
            int r2 = r5.c()
            if (r1 < r2) goto Lb
            goto L3e
        Lb:
            t5.M[] r2 = r5.f17380a
            kotlin.jvm.internal.m.c(r2)
            int r0 = r0 + 2
            int r3 = r5.c()
            if (r0 >= r3) goto L2b
            r3 = r2[r0]
            kotlin.jvm.internal.m.c(r3)
            java.lang.Comparable r3 = (java.lang.Comparable) r3
            r4 = r2[r1]
            kotlin.jvm.internal.m.c(r4)
            int r3 = r3.compareTo(r4)
            if (r3 >= 0) goto L2b
            goto L2c
        L2b:
            r0 = r1
        L2c:
            r1 = r2[r6]
            kotlin.jvm.internal.m.c(r1)
            java.lang.Comparable r1 = (java.lang.Comparable) r1
            r2 = r2[r0]
            kotlin.jvm.internal.m.c(r2)
            int r1 = r1.compareTo(r2)
            if (r1 > 0) goto L3f
        L3e:
            return
        L3f:
            r5.n(r6, r0)
            r6 = r0
            goto L0
        */
        throw new UnsupportedOperationException("Method not decompiled: t5.L.l(int):void");
    }

    private final void m(int i6) {
        while (i6 > 0) {
            M[] mArr = this.f17380a;
            kotlin.jvm.internal.m.c(mArr);
            int i7 = (i6 - 1) / 2;
            M m6 = mArr[i7];
            kotlin.jvm.internal.m.c(m6);
            M m7 = mArr[i6];
            kotlin.jvm.internal.m.c(m7);
            if (((Comparable) m6).compareTo(m7) <= 0) {
                return;
            }
            n(i6, i7);
            i6 = i7;
        }
    }

    private final void n(int i6, int i7) {
        M[] mArr = this.f17380a;
        kotlin.jvm.internal.m.c(mArr);
        M m6 = mArr[i7];
        kotlin.jvm.internal.m.c(m6);
        M m7 = mArr[i6];
        kotlin.jvm.internal.m.c(m7);
        mArr[i6] = m6;
        mArr[i7] = m7;
        m6.setIndex(i6);
        m7.setIndex(i7);
    }

    public final void a(M m6) {
        m6.j(this);
        M[] mArrG = g();
        int iC = c();
        k(iC + 1);
        mArrG[iC] = m6;
        m6.setIndex(iC);
        m(iC);
    }

    public final M b() {
        M[] mArr = this.f17380a;
        if (mArr != null) {
            return mArr[0];
        }
        return null;
    }

    public final int c() {
        return f17379b.get(this);
    }

    public final boolean e() {
        return c() == 0;
    }

    public final M f() {
        M mB;
        synchronized (this) {
            mB = b();
        }
        return mB;
    }

    public final boolean h(M m6) {
        boolean z6;
        synchronized (this) {
            if (m6.i() == null) {
                z6 = false;
            } else {
                i(m6.getIndex());
                z6 = true;
            }
        }
        return z6;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x003a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final t5.M i(int r6) {
        /*
            r5 = this;
            t5.M[] r0 = r5.f17380a
            kotlin.jvm.internal.m.c(r0)
            int r1 = r5.c()
            r2 = -1
            int r1 = r1 + r2
            r5.k(r1)
            int r1 = r5.c()
            if (r6 >= r1) goto L3d
            int r1 = r5.c()
            r5.n(r6, r1)
            int r1 = r6 + (-1)
            int r1 = r1 / 2
            if (r6 <= 0) goto L3a
            r3 = r0[r6]
            kotlin.jvm.internal.m.c(r3)
            java.lang.Comparable r3 = (java.lang.Comparable) r3
            r4 = r0[r1]
            kotlin.jvm.internal.m.c(r4)
            int r3 = r3.compareTo(r4)
            if (r3 >= 0) goto L3a
            r5.n(r6, r1)
            r5.m(r1)
            goto L3d
        L3a:
            r5.l(r6)
        L3d:
            int r6 = r5.c()
            r6 = r0[r6]
            kotlin.jvm.internal.m.c(r6)
            r1 = 0
            r6.j(r1)
            r6.setIndex(r2)
            int r2 = r5.c()
            r0[r2] = r1
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: t5.L.i(int):t5.M");
    }

    public final M j() {
        M mI;
        synchronized (this) {
            mI = c() > 0 ? i(0) : null;
        }
        return mI;
    }
}
