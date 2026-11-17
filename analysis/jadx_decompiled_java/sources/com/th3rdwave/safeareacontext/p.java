package com.th3rdwave.safeareacontext;

import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.ReadableType;
import com.facebook.react.uimanager.LayoutShadowNode;
import com.facebook.react.uimanager.NativeViewHierarchyOptimizer;
import com.facebook.react.uimanager.PixelUtil;
import com.facebook.react.uimanager.ViewProps;
import com.facebook.react.uimanager.annotations.ReactPropGroup;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class p extends LayoutShadowNode {

    /* renamed from: a, reason: collision with root package name */
    private n f14368a;

    /* renamed from: b, reason: collision with root package name */
    private final float[] f14369b;

    /* renamed from: c, reason: collision with root package name */
    private final float[] f14370c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f14371d;

    public p() {
        int[] iArr = ViewProps.PADDING_MARGIN_SPACING_TYPES;
        this.f14369b = new float[iArr.length];
        this.f14370c = new float[iArr.length];
        int length = iArr.length;
        for (int i6 = 0; i6 < length; i6++) {
            this.f14369b[i6] = Float.NaN;
            this.f14370c[i6] = Float.NaN;
        }
    }

    private final float a(l lVar, float f6, float f7) {
        return lVar == l.f14352m ? f7 : lVar == l.f14354o ? Math.max(f6, f7) : f6 + f7;
    }

    private final void b(o oVar) {
        if (oVar == o.f14364m) {
            super.setPadding(1, this.f14369b[1]);
            super.setPadding(2, this.f14369b[2]);
            super.setPadding(3, this.f14369b[3]);
            super.setPadding(0, this.f14369b[0]);
        } else {
            super.setMargin(1, this.f14370c[1]);
            super.setMargin(2, this.f14370c[2]);
            super.setMargin(3, this.f14370c[3]);
            super.setMargin(0, this.f14370c[0]);
        }
        markUpdated();
    }

    private final void c() {
        n nVar = this.f14368a;
        if (nVar == null) {
            return;
        }
        o oVarC = nVar.c();
        o oVar = o.f14364m;
        float[] fArr = oVarC == oVar ? this.f14369b : this.f14370c;
        float f6 = fArr[8];
        if (Float.isNaN(f6)) {
            f6 = 0.0f;
        }
        float f7 = f6;
        float f8 = f7;
        float f9 = f8;
        float f10 = fArr[7];
        if (!Float.isNaN(f10)) {
            f6 = f10;
            f8 = f6;
        }
        float f11 = fArr[6];
        if (!Float.isNaN(f11)) {
            f7 = f11;
            f9 = f7;
        }
        float f12 = fArr[1];
        if (!Float.isNaN(f12)) {
            f6 = f12;
        }
        float f13 = fArr[2];
        if (!Float.isNaN(f13)) {
            f7 = f13;
        }
        float f14 = fArr[3];
        if (!Float.isNaN(f14)) {
            f8 = f14;
        }
        float f15 = fArr[0];
        if (!Float.isNaN(f15)) {
            f9 = f15;
        }
        float pixelFromDIP = PixelUtil.toPixelFromDIP(f6);
        float pixelFromDIP2 = PixelUtil.toPixelFromDIP(f7);
        float pixelFromDIP3 = PixelUtil.toPixelFromDIP(f8);
        float pixelFromDIP4 = PixelUtil.toPixelFromDIP(f9);
        m mVarA = nVar.a();
        a aVarB = nVar.b();
        if (nVar.c() == oVar) {
            super.setPadding(1, a(mVarA.d(), aVarB.d(), pixelFromDIP));
            super.setPadding(2, a(mVarA.c(), aVarB.c(), pixelFromDIP2));
            super.setPadding(3, a(mVarA.a(), aVarB.a(), pixelFromDIP3));
            super.setPadding(0, a(mVarA.b(), aVarB.b(), pixelFromDIP4));
            return;
        }
        super.setMargin(1, a(mVarA.d(), aVarB.d(), pixelFromDIP));
        super.setMargin(2, a(mVarA.c(), aVarB.c(), pixelFromDIP2));
        super.setMargin(3, a(mVarA.a(), aVarB.a(), pixelFromDIP3));
        super.setMargin(0, a(mVarA.b(), aVarB.b(), pixelFromDIP4));
    }

    @Override // com.facebook.react.uimanager.ReactShadowNodeImpl, com.facebook.react.uimanager.ReactShadowNode
    public void onBeforeLayout(NativeViewHierarchyOptimizer nativeViewHierarchyOptimizer) {
        kotlin.jvm.internal.m.f(nativeViewHierarchyOptimizer, "nativeViewHierarchyOptimizer");
        if (this.f14371d) {
            this.f14371d = false;
            c();
        }
    }

    @Override // com.facebook.react.uimanager.ReactShadowNodeImpl, com.facebook.react.uimanager.ReactShadowNode
    public void setLocalData(Object data) {
        kotlin.jvm.internal.m.f(data, "data");
        if (data instanceof n) {
            n nVar = this.f14368a;
            if (nVar != null && nVar.c() != ((n) data).c()) {
                b(nVar.c());
            }
            this.f14368a = (n) data;
            this.f14371d = false;
            c();
        }
    }

    @Override // com.facebook.react.uimanager.LayoutShadowNode
    @ReactPropGroup(names = {ViewProps.MARGIN, ViewProps.MARGIN_VERTICAL, ViewProps.MARGIN_HORIZONTAL, ViewProps.MARGIN_START, ViewProps.MARGIN_END, ViewProps.MARGIN_TOP, ViewProps.MARGIN_BOTTOM, ViewProps.MARGIN_LEFT, ViewProps.MARGIN_RIGHT})
    public void setMargins(int i6, Dynamic margin) {
        kotlin.jvm.internal.m.f(margin, "margin");
        this.f14370c[ViewProps.PADDING_MARGIN_SPACING_TYPES[i6]] = margin.getType() == ReadableType.Number ? (float) margin.asDouble() : Float.NaN;
        super.setMargins(i6, margin);
        this.f14371d = true;
    }

    @Override // com.facebook.react.uimanager.LayoutShadowNode
    @ReactPropGroup(names = {ViewProps.PADDING, ViewProps.PADDING_VERTICAL, ViewProps.PADDING_HORIZONTAL, ViewProps.PADDING_START, ViewProps.PADDING_END, ViewProps.PADDING_TOP, ViewProps.PADDING_BOTTOM, ViewProps.PADDING_LEFT, ViewProps.PADDING_RIGHT})
    public void setPaddings(int i6, Dynamic padding) {
        kotlin.jvm.internal.m.f(padding, "padding");
        this.f14369b[ViewProps.PADDING_MARGIN_SPACING_TYPES[i6]] = padding.getType() == ReadableType.Number ? (float) padding.asDouble() : Float.NaN;
        super.setPaddings(i6, padding);
        this.f14371d = true;
    }
}
