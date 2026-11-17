package com.facebook.yoga;

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
@D1.a
/* loaded from: classes.dex */
public abstract class YogaNodeJNIBase extends r implements Cloneable {

    @D1.a
    private float[] arr;

    /* renamed from: m, reason: collision with root package name */
    private YogaNodeJNIBase f11115m;

    @D1.a
    private int mLayoutDirection;

    /* renamed from: n, reason: collision with root package name */
    private c f11116n;

    /* renamed from: o, reason: collision with root package name */
    private List f11117o;

    /* renamed from: p, reason: collision with root package name */
    private o f11118p;

    /* renamed from: q, reason: collision with root package name */
    private b f11119q;

    /* renamed from: r, reason: collision with root package name */
    protected long f11120r;

    /* renamed from: s, reason: collision with root package name */
    private Object f11121s;

    /* renamed from: t, reason: collision with root package name */
    private boolean f11122t;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f11123a;

        static {
            int[] iArr = new int[j.values().length];
            f11123a = iArr;
            try {
                iArr[j.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f11123a[j.TOP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f11123a[j.RIGHT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f11123a[j.BOTTOM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f11123a[j.START.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f11123a[j.END.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    private YogaNodeJNIBase(long j6) {
        this.arr = null;
        this.mLayoutDirection = 0;
        this.f11122t = true;
        if (j6 == 0) {
            throw new IllegalStateException("Failed to allocate native memory");
        }
        this.f11120r = j6;
    }

    @D1.a
    private final long replaceChild(YogaNodeJNIBase yogaNodeJNIBase, int i6) {
        List list = this.f11117o;
        if (list == null) {
            throw new IllegalStateException("Cannot replace child. YogaNode does not have children");
        }
        list.remove(i6);
        this.f11117o.add(i6, yogaNodeJNIBase);
        yogaNodeJNIBase.f11115m = this;
        return yogaNodeJNIBase.f11120r;
    }

    private void s0(r rVar) {
        t0();
    }

    private static YogaValue v0(long j6) {
        return new YogaValue(Float.intBitsToFloat((int) j6), (int) (j6 >> 32));
    }

    @Override // com.facebook.yoga.r
    public void A(com.facebook.yoga.a aVar) {
        YogaNative.jni_YGNodeStyleSetAlignSelfJNI(this.f11120r, aVar.i());
    }

    @Override // com.facebook.yoga.r
    public void B(float f6) {
        YogaNative.jni_YGNodeStyleSetAspectRatioJNI(this.f11120r, f6);
    }

    @Override // com.facebook.yoga.r
    public void C(b bVar) {
        this.f11119q = bVar;
        YogaNative.jni_YGNodeSetHasBaselineFuncJNI(this.f11120r, bVar != null);
    }

    @Override // com.facebook.yoga.r
    public void E(j jVar, float f6) {
        YogaNative.jni_YGNodeStyleSetBorderJNI(this.f11120r, jVar.j(), f6);
    }

    @Override // com.facebook.yoga.r
    public void G(Object obj) {
        this.f11121s = obj;
    }

    @Override // com.facebook.yoga.r
    public void H(h hVar) {
        YogaNative.jni_YGNodeStyleSetDirectionJNI(this.f11120r, hVar.j());
    }

    @Override // com.facebook.yoga.r
    public void I(i iVar) {
        YogaNative.jni_YGNodeStyleSetDisplayJNI(this.f11120r, iVar.i());
    }

    @Override // com.facebook.yoga.r
    public void J(float f6) {
        YogaNative.jni_YGNodeStyleSetFlexJNI(this.f11120r, f6);
    }

    @Override // com.facebook.yoga.r
    public void K(float f6) {
        YogaNative.jni_YGNodeStyleSetFlexBasisJNI(this.f11120r, f6);
    }

    @Override // com.facebook.yoga.r
    public void L() {
        YogaNative.jni_YGNodeStyleSetFlexBasisAutoJNI(this.f11120r);
    }

    @Override // com.facebook.yoga.r
    public void M(float f6) {
        YogaNative.jni_YGNodeStyleSetFlexBasisPercentJNI(this.f11120r, f6);
    }

    @Override // com.facebook.yoga.r
    public void N(l lVar) {
        YogaNative.jni_YGNodeStyleSetFlexDirectionJNI(this.f11120r, lVar.i());
    }

    @Override // com.facebook.yoga.r
    public void O(float f6) {
        YogaNative.jni_YGNodeStyleSetFlexGrowJNI(this.f11120r, f6);
    }

    @Override // com.facebook.yoga.r
    public void P(float f6) {
        YogaNative.jni_YGNodeStyleSetFlexShrinkJNI(this.f11120r, f6);
    }

    @Override // com.facebook.yoga.r
    public void Q(m mVar, float f6) {
        YogaNative.jni_YGNodeStyleSetGapJNI(this.f11120r, mVar.i(), f6);
    }

    @Override // com.facebook.yoga.r
    public void R(m mVar, float f6) {
        YogaNative.jni_YGNodeStyleSetGapPercentJNI(this.f11120r, mVar.i(), f6);
    }

    @Override // com.facebook.yoga.r
    public void S(float f6) {
        YogaNative.jni_YGNodeStyleSetHeightJNI(this.f11120r, f6);
    }

    @Override // com.facebook.yoga.r
    public void T() {
        YogaNative.jni_YGNodeStyleSetHeightAutoJNI(this.f11120r);
    }

    @Override // com.facebook.yoga.r
    public void U(float f6) {
        YogaNative.jni_YGNodeStyleSetHeightPercentJNI(this.f11120r, f6);
    }

    @Override // com.facebook.yoga.r
    public void V(n nVar) {
        YogaNative.jni_YGNodeStyleSetJustifyContentJNI(this.f11120r, nVar.i());
    }

    @Override // com.facebook.yoga.r
    public void W(j jVar, float f6) {
        YogaNative.jni_YGNodeStyleSetMarginJNI(this.f11120r, jVar.j(), f6);
    }

    @Override // com.facebook.yoga.r
    public void X(j jVar) {
        YogaNative.jni_YGNodeStyleSetMarginAutoJNI(this.f11120r, jVar.j());
    }

    @Override // com.facebook.yoga.r
    public void Y(j jVar, float f6) {
        YogaNative.jni_YGNodeStyleSetMarginPercentJNI(this.f11120r, jVar.j(), f6);
    }

    @Override // com.facebook.yoga.r
    public void Z(float f6) {
        YogaNative.jni_YGNodeStyleSetMaxHeightJNI(this.f11120r, f6);
    }

    @Override // com.facebook.yoga.r
    public void a(r rVar, int i6) {
        if (rVar instanceof YogaNodeJNIBase) {
            YogaNodeJNIBase yogaNodeJNIBase = (YogaNodeJNIBase) rVar;
            if (yogaNodeJNIBase.f11115m != null) {
                throw new IllegalStateException("Child already has a parent, it must be removed first.");
            }
            if (this.f11117o == null) {
                this.f11117o = new ArrayList(4);
            }
            this.f11117o.add(i6, yogaNodeJNIBase);
            yogaNodeJNIBase.f11115m = this;
            YogaNative.jni_YGNodeInsertChildJNI(this.f11120r, yogaNodeJNIBase.f11120r, i6);
        }
    }

    @Override // com.facebook.yoga.r
    public void a0(float f6) {
        YogaNative.jni_YGNodeStyleSetMaxHeightPercentJNI(this.f11120r, f6);
    }

    @Override // com.facebook.yoga.r
    public void b(float f6, float f7) {
        s0(null);
        ArrayList arrayList = new ArrayList();
        arrayList.add(this);
        for (int i6 = 0; i6 < arrayList.size(); i6++) {
            YogaNodeJNIBase yogaNodeJNIBase = (YogaNodeJNIBase) arrayList.get(i6);
            List<YogaNodeJNIBase> list = yogaNodeJNIBase.f11117o;
            if (list != null) {
                for (YogaNodeJNIBase yogaNodeJNIBase2 : list) {
                    yogaNodeJNIBase2.s0(yogaNodeJNIBase);
                    arrayList.add(yogaNodeJNIBase2);
                }
            }
        }
        YogaNodeJNIBase[] yogaNodeJNIBaseArr = (YogaNodeJNIBase[]) arrayList.toArray(new YogaNodeJNIBase[arrayList.size()]);
        long[] jArr = new long[yogaNodeJNIBaseArr.length];
        for (int i7 = 0; i7 < yogaNodeJNIBaseArr.length; i7++) {
            jArr[i7] = yogaNodeJNIBaseArr[i7].f11120r;
        }
        YogaNative.jni_YGNodeCalculateLayoutJNI(this.f11120r, f6, f7, jArr, yogaNodeJNIBaseArr);
    }

    @Override // com.facebook.yoga.r
    public void b0(float f6) {
        YogaNative.jni_YGNodeStyleSetMaxWidthJNI(this.f11120r, f6);
    }

    @D1.a
    public final float baseline(float f6, float f7) {
        return this.f11119q.a(this, f6, f7);
    }

    @Override // com.facebook.yoga.r
    public void c() {
        YogaNative.jni_YGNodeMarkDirtyJNI(this.f11120r);
    }

    @Override // com.facebook.yoga.r
    public void c0(float f6) {
        YogaNative.jni_YGNodeStyleSetMaxWidthPercentJNI(this.f11120r, f6);
    }

    @Override // com.facebook.yoga.r
    public float d() {
        return YogaNative.jni_YGNodeStyleGetFlexJNI(this.f11120r);
    }

    @Override // com.facebook.yoga.r
    public void d0(o oVar) {
        this.f11118p = oVar;
        YogaNative.jni_YGNodeSetHasMeasureFuncJNI(this.f11120r, oVar != null);
    }

    @Override // com.facebook.yoga.r
    public YogaValue e() {
        return v0(YogaNative.jni_YGNodeStyleGetHeightJNI(this.f11120r));
    }

    @Override // com.facebook.yoga.r
    public void e0(float f6) {
        YogaNative.jni_YGNodeStyleSetMinHeightJNI(this.f11120r, f6);
    }

    @Override // com.facebook.yoga.r
    public void f0(float f6) {
        YogaNative.jni_YGNodeStyleSetMinHeightPercentJNI(this.f11120r, f6);
    }

    @Override // com.facebook.yoga.r
    public h g() {
        float[] fArr = this.arr;
        return h.i(fArr != null ? (int) fArr[5] : this.mLayoutDirection);
    }

    @Override // com.facebook.yoga.r
    public void g0(float f6) {
        YogaNative.jni_YGNodeStyleSetMinWidthJNI(this.f11120r, f6);
    }

    @Override // com.facebook.yoga.r
    public float h() {
        float[] fArr = this.arr;
        if (fArr != null) {
            return fArr[2];
        }
        return 0.0f;
    }

    @Override // com.facebook.yoga.r
    public void h0(float f6) {
        YogaNative.jni_YGNodeStyleSetMinWidthPercentJNI(this.f11120r, f6);
    }

    @Override // com.facebook.yoga.r
    public void i0(u uVar) {
        YogaNative.jni_YGNodeStyleSetOverflowJNI(this.f11120r, uVar.i());
    }

    @Override // com.facebook.yoga.r
    public float j(j jVar) {
        float[] fArr = this.arr;
        if (fArr == null) {
            return 0.0f;
        }
        float f6 = fArr[0];
        if ((((int) f6) & 2) != 2) {
            return 0.0f;
        }
        int i6 = (((int) f6) & 1) != 1 ? 4 : 0;
        int i7 = 10 - i6;
        switch (a.f11123a[jVar.ordinal()]) {
            case 1:
                return this.arr[i7];
            case 2:
                return this.arr[11 - i6];
            case 3:
                return this.arr[12 - i6];
            case 4:
                return this.arr[13 - i6];
            case 5:
                return g() == h.RTL ? this.arr[12 - i6] : this.arr[i7];
            case 6:
                return g() == h.RTL ? this.arr[i7] : this.arr[12 - i6];
            default:
                throw new IllegalArgumentException("Cannot get layout paddings of multi-edge shorthands");
        }
    }

    @Override // com.facebook.yoga.r
    public void j0(j jVar, float f6) {
        YogaNative.jni_YGNodeStyleSetPaddingJNI(this.f11120r, jVar.j(), f6);
    }

    @Override // com.facebook.yoga.r
    public float k() {
        float[] fArr = this.arr;
        if (fArr != null) {
            return fArr[1];
        }
        return 0.0f;
    }

    @Override // com.facebook.yoga.r
    public void k0(j jVar, float f6) {
        YogaNative.jni_YGNodeStyleSetPaddingPercentJNI(this.f11120r, jVar.j(), f6);
    }

    @Override // com.facebook.yoga.r
    public float l() {
        float[] fArr = this.arr;
        if (fArr != null) {
            return fArr[3];
        }
        return 0.0f;
    }

    @Override // com.facebook.yoga.r
    public void l0(j jVar, float f6) {
        YogaNative.jni_YGNodeStyleSetPositionJNI(this.f11120r, jVar.j(), f6);
    }

    @Override // com.facebook.yoga.r
    public float m() {
        float[] fArr = this.arr;
        if (fArr != null) {
            return fArr[4];
        }
        return 0.0f;
    }

    @Override // com.facebook.yoga.r
    public void m0(j jVar, float f6) {
        YogaNative.jni_YGNodeStyleSetPositionPercentJNI(this.f11120r, jVar.j(), f6);
    }

    @D1.a
    public final long measure(float f6, int i6, float f7, int i7) {
        if (r()) {
            return this.f11118p.measure(this, f6, p.i(i6), f7, p.i(i7));
        }
        throw new RuntimeException("Measure function isn't defined!");
    }

    @Override // com.facebook.yoga.r
    public YogaValue n(j jVar) {
        return v0(YogaNative.jni_YGNodeStyleGetPaddingJNI(this.f11120r, jVar.j()));
    }

    @Override // com.facebook.yoga.r
    public void n0(v vVar) {
        YogaNative.jni_YGNodeStyleSetPositionTypeJNI(this.f11120r, vVar.i());
    }

    @Override // com.facebook.yoga.r
    public YogaValue o() {
        return v0(YogaNative.jni_YGNodeStyleGetWidthJNI(this.f11120r));
    }

    @Override // com.facebook.yoga.r
    public void o0(float f6) {
        YogaNative.jni_YGNodeStyleSetWidthJNI(this.f11120r, f6);
    }

    @Override // com.facebook.yoga.r
    public boolean p() {
        float[] fArr = this.arr;
        return fArr != null ? (((int) fArr[0]) & 16) == 16 : this.f11122t;
    }

    @Override // com.facebook.yoga.r
    public void p0() {
        YogaNative.jni_YGNodeStyleSetWidthAutoJNI(this.f11120r);
    }

    @Override // com.facebook.yoga.r
    public boolean q() {
        return YogaNative.jni_YGNodeIsDirtyJNI(this.f11120r);
    }

    @Override // com.facebook.yoga.r
    public void q0(float f6) {
        YogaNative.jni_YGNodeStyleSetWidthPercentJNI(this.f11120r, f6);
    }

    @Override // com.facebook.yoga.r
    public boolean r() {
        return this.f11118p != null;
    }

    @Override // com.facebook.yoga.r
    public void r0(x xVar) {
        YogaNative.jni_YGNodeStyleSetFlexWrapJNI(this.f11120r, xVar.i());
    }

    @Override // com.facebook.yoga.r
    public void s() {
        float[] fArr = this.arr;
        if (fArr != null) {
            fArr[0] = ((int) fArr[0]) & (-17);
        }
        this.f11122t = false;
    }

    public Object t0() {
        return this.f11121s;
    }

    @Override // com.facebook.yoga.r
    /* renamed from: u0, reason: merged with bridge method [inline-methods] */
    public YogaNodeJNIBase u(int i6) {
        List list = this.f11117o;
        if (list == null) {
            throw new IllegalStateException("Trying to remove a child of a YogaNode that does not have children");
        }
        YogaNodeJNIBase yogaNodeJNIBase = (YogaNodeJNIBase) list.remove(i6);
        yogaNodeJNIBase.f11115m = null;
        YogaNative.jni_YGNodeRemoveChildJNI(this.f11120r, yogaNodeJNIBase.f11120r);
        return yogaNodeJNIBase;
    }

    @Override // com.facebook.yoga.r
    public void v() {
        this.f11118p = null;
        this.f11119q = null;
        this.f11121s = null;
        this.arr = null;
        this.f11122t = true;
        this.mLayoutDirection = 0;
        YogaNative.jni_YGNodeResetJNI(this.f11120r);
    }

    @Override // com.facebook.yoga.r
    public void w(com.facebook.yoga.a aVar) {
        YogaNative.jni_YGNodeStyleSetAlignContentJNI(this.f11120r, aVar.i());
    }

    @Override // com.facebook.yoga.r
    public void z(com.facebook.yoga.a aVar) {
        YogaNative.jni_YGNodeStyleSetAlignItemsJNI(this.f11120r, aVar.i());
    }

    YogaNodeJNIBase() {
        this(YogaNative.jni_YGNodeNewJNI());
    }

    YogaNodeJNIBase(c cVar) {
        this(YogaNative.jni_YGNodeNewWithConfigJNI(((e) cVar).f11145c));
        this.f11116n = cVar;
    }
}
