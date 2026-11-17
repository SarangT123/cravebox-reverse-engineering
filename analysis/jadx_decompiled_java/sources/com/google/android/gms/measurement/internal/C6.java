package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import com.facebook.react.uimanager.drawable.OutsetBoxShadowDrawableKt;
import com.facebook.react.uimanager.events.PointerEventHelper;
import com.facebook.react.views.text.TextAttributeProps;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import java.util.ArrayList;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class C6 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iX = SafeParcelReader.x(parcel);
        boolean zL = false;
        int iR = 0;
        boolean zL2 = false;
        boolean zL3 = false;
        int iR2 = 0;
        int iR3 = 0;
        long jT = 0;
        long jT2 = 0;
        long jT3 = 0;
        long jT4 = 0;
        long jT5 = 0;
        long jT6 = 0;
        long jT7 = 0;
        String strF = PointerEventHelper.POINTER_TYPE_UNKNOWN;
        String strF2 = strF;
        String strF3 = strF2;
        String strF4 = strF3;
        String strF5 = null;
        String strF6 = null;
        String strF7 = null;
        String strF8 = null;
        String strF9 = null;
        String strF10 = null;
        Boolean boolM = null;
        ArrayList arrayListG = null;
        String strF11 = null;
        String strF12 = null;
        int iR4 = 100;
        boolean zL4 = true;
        boolean zL5 = true;
        long jT8 = -2147483648L;
        while (parcel.dataPosition() < iX) {
            int iP = SafeParcelReader.p(parcel);
            switch (SafeParcelReader.k(iP)) {
                case 2:
                    strF5 = SafeParcelReader.f(parcel, iP);
                    break;
                case 3:
                    strF6 = SafeParcelReader.f(parcel, iP);
                    break;
                case 4:
                    strF7 = SafeParcelReader.f(parcel, iP);
                    break;
                case 5:
                    strF8 = SafeParcelReader.f(parcel, iP);
                    break;
                case 6:
                    jT = SafeParcelReader.t(parcel, iP);
                    break;
                case 7:
                    jT2 = SafeParcelReader.t(parcel, iP);
                    break;
                case 8:
                    strF9 = SafeParcelReader.f(parcel, iP);
                    break;
                case 9:
                    zL4 = SafeParcelReader.l(parcel, iP);
                    break;
                case 10:
                    zL = SafeParcelReader.l(parcel, iP);
                    break;
                case 11:
                    jT8 = SafeParcelReader.t(parcel, iP);
                    break;
                case TextAttributeProps.TA_KEY_ALIGNMENT /* 12 */:
                    strF10 = SafeParcelReader.f(parcel, iP);
                    break;
                case TextAttributeProps.TA_KEY_BEST_WRITING_DIRECTION /* 13 */:
                case 17:
                case TextAttributeProps.TA_KEY_TEXT_SHADOW_COLOR /* 19 */:
                case TextAttributeProps.TA_KEY_TEXT_SHADOW_OFFSET_DX /* 20 */:
                case TextAttributeProps.TA_KEY_ACCESSIBILITY_ROLE /* 24 */:
                case 33:
                default:
                    SafeParcelReader.w(parcel, iP);
                    break;
                case TextAttributeProps.TA_KEY_TEXT_DECORATION_COLOR /* 14 */:
                    jT3 = SafeParcelReader.t(parcel, iP);
                    break;
                case TextAttributeProps.TA_KEY_TEXT_DECORATION_LINE /* 15 */:
                    iR = SafeParcelReader.r(parcel, iP);
                    break;
                case 16:
                    zL5 = SafeParcelReader.l(parcel, iP);
                    break;
                case TextAttributeProps.TA_KEY_TEXT_SHADOW_RADIUS /* 18 */:
                    zL2 = SafeParcelReader.l(parcel, iP);
                    break;
                case TextAttributeProps.TA_KEY_TEXT_SHADOW_OFFSET_DY /* 21 */:
                    boolM = SafeParcelReader.m(parcel, iP);
                    break;
                case TextAttributeProps.TA_KEY_IS_HIGHLIGHTED /* 22 */:
                    jT4 = SafeParcelReader.t(parcel, iP);
                    break;
                case TextAttributeProps.TA_KEY_LAYOUT_DIRECTION /* 23 */:
                    arrayListG = SafeParcelReader.g(parcel, iP);
                    break;
                case TextAttributeProps.TA_KEY_LINE_BREAK_STRATEGY /* 25 */:
                    strF = SafeParcelReader.f(parcel, iP);
                    break;
                case TextAttributeProps.TA_KEY_ROLE /* 26 */:
                    strF2 = SafeParcelReader.f(parcel, iP);
                    break;
                case TextAttributeProps.TA_KEY_TEXT_TRANSFORM /* 27 */:
                    strF11 = SafeParcelReader.f(parcel, iP);
                    break;
                case OutsetBoxShadowDrawableKt.MIN_OUTSET_BOX_SHADOW_SDK_VERSION /* 28 */:
                    zL3 = SafeParcelReader.l(parcel, iP);
                    break;
                case 29:
                    jT5 = SafeParcelReader.t(parcel, iP);
                    break;
                case 30:
                    iR4 = SafeParcelReader.r(parcel, iP);
                    break;
                case 31:
                    strF3 = SafeParcelReader.f(parcel, iP);
                    break;
                case IntBufferBatchMountItem.INSTRUCTION_UPDATE_PROPS /* 32 */:
                    iR2 = SafeParcelReader.r(parcel, iP);
                    break;
                case 34:
                    jT6 = SafeParcelReader.t(parcel, iP);
                    break;
                case 35:
                    strF12 = SafeParcelReader.f(parcel, iP);
                    break;
                case 36:
                    strF4 = SafeParcelReader.f(parcel, iP);
                    break;
                case 37:
                    jT7 = SafeParcelReader.t(parcel, iP);
                    break;
                case 38:
                    iR3 = SafeParcelReader.r(parcel, iP);
                    break;
            }
        }
        SafeParcelReader.j(parcel, iX);
        return new B6(strF5, strF6, strF7, strF8, jT, jT2, strF9, zL4, zL, jT8, strF10, jT3, iR, zL5, zL2, boolM, jT4, arrayListG, strF, strF2, strF11, zL3, jT5, iR4, strF3, iR2, jT6, strF12, strF4, jT7, iR3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i6) {
        return new B6[i6];
    }
}
