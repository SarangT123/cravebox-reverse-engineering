package androidx.core.view;

import android.view.View;
import android.view.ViewParent;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class C {

    /* renamed from: a, reason: collision with root package name */
    private ViewParent f8068a;

    /* renamed from: b, reason: collision with root package name */
    private ViewParent f8069b;

    /* renamed from: c, reason: collision with root package name */
    private final View f8070c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f8071d;

    /* renamed from: e, reason: collision with root package name */
    private int[] f8072e;

    public C(View view) {
        this.f8070c = view;
    }

    private boolean h(int i6, int i7, int i8, int i9, int[] iArr, int i10, int[] iArr2) {
        ViewParent viewParentI;
        int i11;
        int i12;
        int[] iArr3;
        if (!m() || (viewParentI = i(i10)) == null) {
            return false;
        }
        if (i6 == 0 && i7 == 0 && i8 == 0 && i9 == 0) {
            if (iArr != null) {
                iArr[0] = 0;
                iArr[1] = 0;
            }
            return false;
        }
        if (iArr != null) {
            this.f8070c.getLocationInWindow(iArr);
            i11 = iArr[0];
            i12 = iArr[1];
        } else {
            i11 = 0;
            i12 = 0;
        }
        if (iArr2 == null) {
            int[] iArrJ = j();
            iArrJ[0] = 0;
            iArrJ[1] = 0;
            iArr3 = iArrJ;
        } else {
            iArr3 = iArr2;
        }
        AbstractC0555e0.d(viewParentI, this.f8070c, i6, i7, i8, i9, i10, iArr3);
        if (iArr != null) {
            this.f8070c.getLocationInWindow(iArr);
            iArr[0] = iArr[0] - i11;
            iArr[1] = iArr[1] - i12;
        }
        return true;
    }

    private ViewParent i(int i6) {
        if (i6 == 0) {
            return this.f8068a;
        }
        if (i6 != 1) {
            return null;
        }
        return this.f8069b;
    }

    private int[] j() {
        if (this.f8072e == null) {
            this.f8072e = new int[2];
        }
        return this.f8072e;
    }

    private void o(int i6, ViewParent viewParent) {
        if (i6 == 0) {
            this.f8068a = viewParent;
        } else {
            if (i6 != 1) {
                return;
            }
            this.f8069b = viewParent;
        }
    }

    public boolean a(float f6, float f7, boolean z6) {
        ViewParent viewParentI;
        if (!m() || (viewParentI = i(0)) == null) {
            return false;
        }
        return AbstractC0555e0.a(viewParentI, this.f8070c, f6, f7, z6);
    }

    public boolean b(float f6, float f7) {
        ViewParent viewParentI;
        if (!m() || (viewParentI = i(0)) == null) {
            return false;
        }
        return AbstractC0555e0.b(viewParentI, this.f8070c, f6, f7);
    }

    public boolean c(int i6, int i7, int[] iArr, int[] iArr2) {
        return d(i6, i7, iArr, iArr2, 0);
    }

    public boolean d(int i6, int i7, int[] iArr, int[] iArr2, int i8) {
        ViewParent viewParentI;
        int i9;
        int i10;
        if (!m() || (viewParentI = i(i8)) == null) {
            return false;
        }
        if (i6 == 0 && i7 == 0) {
            if (iArr2 != null) {
                iArr2[0] = 0;
                iArr2[1] = 0;
            }
            return false;
        }
        if (iArr2 != null) {
            this.f8070c.getLocationInWindow(iArr2);
            i9 = iArr2[0];
            i10 = iArr2[1];
        } else {
            i9 = 0;
            i10 = 0;
        }
        if (iArr == null) {
            iArr = j();
        }
        int[] iArr3 = iArr;
        iArr3[0] = 0;
        iArr3[1] = 0;
        AbstractC0555e0.c(viewParentI, this.f8070c, i6, i7, iArr3, i8);
        if (iArr2 != null) {
            this.f8070c.getLocationInWindow(iArr2);
            iArr2[0] = iArr2[0] - i9;
            iArr2[1] = iArr2[1] - i10;
        }
        return (iArr3[0] == 0 && iArr3[1] == 0) ? false : true;
    }

    public void e(int i6, int i7, int i8, int i9, int[] iArr, int i10, int[] iArr2) {
        h(i6, i7, i8, i9, iArr, i10, iArr2);
    }

    public boolean f(int i6, int i7, int i8, int i9, int[] iArr) {
        return h(i6, i7, i8, i9, iArr, 0, null);
    }

    public boolean g(int i6, int i7, int i8, int i9, int[] iArr, int i10) {
        return h(i6, i7, i8, i9, iArr, i10, null);
    }

    public boolean k() {
        return l(0);
    }

    public boolean l(int i6) {
        return i(i6) != null;
    }

    public boolean m() {
        return this.f8071d;
    }

    public void n(boolean z6) {
        if (this.f8071d) {
            X.n0(this.f8070c);
        }
        this.f8071d = z6;
    }

    public boolean p(int i6) {
        return q(i6, 0);
    }

    public boolean q(int i6, int i7) {
        if (l(i7)) {
            return true;
        }
        if (!m()) {
            return false;
        }
        View view = this.f8070c;
        for (ViewParent parent = this.f8070c.getParent(); parent != null; parent = parent.getParent()) {
            if (AbstractC0555e0.f(parent, view, this.f8070c, i6, i7)) {
                o(i7, parent);
                AbstractC0555e0.e(parent, view, this.f8070c, i6, i7);
                return true;
            }
            if (parent instanceof View) {
                view = (View) parent;
            }
        }
        return false;
    }

    public void r() {
        s(0);
    }

    public void s(int i6) {
        ViewParent viewParentI = i(i6);
        if (viewParentI != null) {
            AbstractC0555e0.g(viewParentI, this.f8070c, i6);
            o(i6, null);
        }
    }
}
