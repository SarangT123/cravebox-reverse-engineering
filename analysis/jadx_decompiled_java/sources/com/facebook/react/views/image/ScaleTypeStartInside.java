package com.facebook.react.views.image;

import android.graphics.Matrix;
import android.graphics.Rect;
import com.facebook.drawee.drawable.p;
import com.facebook.drawee.drawable.q;
import j5.d;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.m;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class ScaleTypeStartInside extends p {
    public static final Companion Companion = new Companion(null);
    private static final q INSTANCE = new ScaleTypeStartInside();

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final q getINSTANCE() {
            return ScaleTypeStartInside.INSTANCE;
        }

        private Companion() {
        }
    }

    @Override // com.facebook.drawee.drawable.p
    public void getTransformImpl(Matrix outTransform, Rect parentRect, int i6, int i7, float f6, float f7, float f8, float f9) {
        m.f(outTransform, "outTransform");
        m.f(parentRect, "parentRect");
        float fE = d.e(Math.min(f8, f9), 1.0f);
        float f10 = parentRect.left;
        float f11 = parentRect.top;
        outTransform.setScale(fE, fE);
        outTransform.postTranslate(Math.round(f10), Math.round(f11));
    }

    public String toString() {
        return "start_inside";
    }
}
