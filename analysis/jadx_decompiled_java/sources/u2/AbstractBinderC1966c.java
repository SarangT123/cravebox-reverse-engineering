package u2;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.facebook.react.uimanager.drawable.OutsetBoxShadowDrawableKt;
import com.facebook.react.views.text.TextAttributeProps;
import com.google.android.gms.internal.measurement.P;
import com.google.android.gms.internal.measurement.Q;
import com.google.android.gms.measurement.internal.B6;
import com.google.android.gms.measurement.internal.C1175g;
import com.google.android.gms.measurement.internal.C1191i;
import com.google.android.gms.measurement.internal.v6;
import java.util.List;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: u2.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractBinderC1966c extends P implements InterfaceC1967d {
    public AbstractBinderC1966c() {
        super("com.google.android.gms.measurement.internal.IMeasurementService");
    }

    @Override // com.google.android.gms.internal.measurement.P
    protected final boolean a(int i6, Parcel parcel, Parcel parcel2, int i7) {
        InterfaceC1973j c1971h = null;
        InterfaceC1970g c1968e = null;
        switch (i6) {
            case 1:
                com.google.android.gms.measurement.internal.G g6 = (com.google.android.gms.measurement.internal.G) Q.b(parcel, com.google.android.gms.measurement.internal.G.CREATOR);
                B6 b6 = (B6) Q.b(parcel, B6.CREATOR);
                Q.f(parcel);
                D(g6, b6);
                parcel2.writeNoException();
                return true;
            case 2:
                v6 v6Var = (v6) Q.b(parcel, v6.CREATOR);
                B6 b62 = (B6) Q.b(parcel, B6.CREATOR);
                Q.f(parcel);
                O(v6Var, b62);
                parcel2.writeNoException();
                return true;
            case 3:
            case 8:
            case TextAttributeProps.TA_KEY_IS_HIGHLIGHTED /* 22 */:
            case TextAttributeProps.TA_KEY_LAYOUT_DIRECTION /* 23 */:
            case OutsetBoxShadowDrawableKt.MIN_OUTSET_BOX_SHADOW_SDK_VERSION /* 28 */:
            default:
                return false;
            case 4:
                B6 b63 = (B6) Q.b(parcel, B6.CREATOR);
                Q.f(parcel);
                U(b63);
                parcel2.writeNoException();
                return true;
            case 5:
                com.google.android.gms.measurement.internal.G g7 = (com.google.android.gms.measurement.internal.G) Q.b(parcel, com.google.android.gms.measurement.internal.G.CREATOR);
                String string = parcel.readString();
                String string2 = parcel.readString();
                Q.f(parcel);
                p(g7, string, string2);
                parcel2.writeNoException();
                return true;
            case 6:
                B6 b64 = (B6) Q.b(parcel, B6.CREATOR);
                Q.f(parcel);
                E(b64);
                parcel2.writeNoException();
                return true;
            case 7:
                B6 b65 = (B6) Q.b(parcel, B6.CREATOR);
                boolean zA = Q.a(parcel);
                Q.f(parcel);
                List listD0 = d0(b65, zA);
                parcel2.writeNoException();
                parcel2.writeTypedList(listD0);
                return true;
            case 9:
                com.google.android.gms.measurement.internal.G g8 = (com.google.android.gms.measurement.internal.G) Q.b(parcel, com.google.android.gms.measurement.internal.G.CREATOR);
                String string3 = parcel.readString();
                Q.f(parcel);
                byte[] bArrJ = J(g8, string3);
                parcel2.writeNoException();
                parcel2.writeByteArray(bArrJ);
                return true;
            case 10:
                long j6 = parcel.readLong();
                String string4 = parcel.readString();
                String string5 = parcel.readString();
                String string6 = parcel.readString();
                Q.f(parcel);
                r(j6, string4, string5, string6);
                parcel2.writeNoException();
                return true;
            case 11:
                B6 b66 = (B6) Q.b(parcel, B6.CREATOR);
                Q.f(parcel);
                String strA0 = a0(b66);
                parcel2.writeNoException();
                parcel2.writeString(strA0);
                return true;
            case TextAttributeProps.TA_KEY_ALIGNMENT /* 12 */:
                C1191i c1191i = (C1191i) Q.b(parcel, C1191i.CREATOR);
                B6 b67 = (B6) Q.b(parcel, B6.CREATOR);
                Q.f(parcel);
                l(c1191i, b67);
                parcel2.writeNoException();
                return true;
            case TextAttributeProps.TA_KEY_BEST_WRITING_DIRECTION /* 13 */:
                C1191i c1191i2 = (C1191i) Q.b(parcel, C1191i.CREATOR);
                Q.f(parcel);
                K(c1191i2);
                parcel2.writeNoException();
                return true;
            case TextAttributeProps.TA_KEY_TEXT_DECORATION_COLOR /* 14 */:
                String string7 = parcel.readString();
                String string8 = parcel.readString();
                boolean zA2 = Q.a(parcel);
                B6 b68 = (B6) Q.b(parcel, B6.CREATOR);
                Q.f(parcel);
                List listZ = Z(string7, string8, zA2, b68);
                parcel2.writeNoException();
                parcel2.writeTypedList(listZ);
                return true;
            case TextAttributeProps.TA_KEY_TEXT_DECORATION_LINE /* 15 */:
                String string9 = parcel.readString();
                String string10 = parcel.readString();
                String string11 = parcel.readString();
                boolean zA3 = Q.a(parcel);
                Q.f(parcel);
                List listJ = j(string9, string10, string11, zA3);
                parcel2.writeNoException();
                parcel2.writeTypedList(listJ);
                return true;
            case 16:
                String string12 = parcel.readString();
                String string13 = parcel.readString();
                B6 b69 = (B6) Q.b(parcel, B6.CREATOR);
                Q.f(parcel);
                List listB0 = b0(string12, string13, b69);
                parcel2.writeNoException();
                parcel2.writeTypedList(listB0);
                return true;
            case 17:
                String string14 = parcel.readString();
                String string15 = parcel.readString();
                String string16 = parcel.readString();
                Q.f(parcel);
                List listW = w(string14, string15, string16);
                parcel2.writeNoException();
                parcel2.writeTypedList(listW);
                return true;
            case TextAttributeProps.TA_KEY_TEXT_SHADOW_RADIUS /* 18 */:
                B6 b610 = (B6) Q.b(parcel, B6.CREATOR);
                Q.f(parcel);
                t(b610);
                parcel2.writeNoException();
                return true;
            case TextAttributeProps.TA_KEY_TEXT_SHADOW_COLOR /* 19 */:
                Bundle bundle = (Bundle) Q.b(parcel, Bundle.CREATOR);
                B6 b611 = (B6) Q.b(parcel, B6.CREATOR);
                Q.f(parcel);
                Q(bundle, b611);
                parcel2.writeNoException();
                return true;
            case TextAttributeProps.TA_KEY_TEXT_SHADOW_OFFSET_DX /* 20 */:
                B6 b612 = (B6) Q.b(parcel, B6.CREATOR);
                Q.f(parcel);
                c0(b612);
                parcel2.writeNoException();
                return true;
            case TextAttributeProps.TA_KEY_TEXT_SHADOW_OFFSET_DY /* 21 */:
                B6 b613 = (B6) Q.b(parcel, B6.CREATOR);
                Q.f(parcel);
                C1964a c1964aP = P(b613);
                parcel2.writeNoException();
                if (c1964aP == null) {
                    parcel2.writeInt(0);
                } else {
                    parcel2.writeInt(1);
                    c1964aP.writeToParcel(parcel2, 1);
                }
                return true;
            case TextAttributeProps.TA_KEY_ACCESSIBILITY_ROLE /* 24 */:
                B6 b614 = (B6) Q.b(parcel, B6.CREATOR);
                Bundle bundle2 = (Bundle) Q.b(parcel, Bundle.CREATOR);
                Q.f(parcel);
                List listB = B(b614, bundle2);
                parcel2.writeNoException();
                parcel2.writeTypedList(listB);
                return true;
            case TextAttributeProps.TA_KEY_LINE_BREAK_STRATEGY /* 25 */:
                B6 b615 = (B6) Q.b(parcel, B6.CREATOR);
                Q.f(parcel);
                A(b615);
                parcel2.writeNoException();
                return true;
            case TextAttributeProps.TA_KEY_ROLE /* 26 */:
                B6 b616 = (B6) Q.b(parcel, B6.CREATOR);
                Q.f(parcel);
                F(b616);
                parcel2.writeNoException();
                return true;
            case TextAttributeProps.TA_KEY_TEXT_TRANSFORM /* 27 */:
                B6 b617 = (B6) Q.b(parcel, B6.CREATOR);
                Q.f(parcel);
                W(b617);
                parcel2.writeNoException();
                return true;
            case 29:
                B6 b618 = (B6) Q.b(parcel, B6.CREATOR);
                J j7 = (J) Q.b(parcel, J.CREATOR);
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder != null) {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.measurement.internal.IUploadBatchesCallback");
                    c1971h = iInterfaceQueryLocalInterface instanceof InterfaceC1973j ? (InterfaceC1973j) iInterfaceQueryLocalInterface : new C1971h(strongBinder);
                }
                Q.f(parcel);
                S(b618, j7, c1971h);
                parcel2.writeNoException();
                return true;
            case 30:
                B6 b619 = (B6) Q.b(parcel, B6.CREATOR);
                C1175g c1175g = (C1175g) Q.b(parcel, C1175g.CREATOR);
                Q.f(parcel);
                I(b619, c1175g);
                parcel2.writeNoException();
                return true;
            case 31:
                B6 b620 = (B6) Q.b(parcel, B6.CREATOR);
                Bundle bundle3 = (Bundle) Q.b(parcel, Bundle.CREATOR);
                IBinder strongBinder2 = parcel.readStrongBinder();
                if (strongBinder2 != null) {
                    IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface("com.google.android.gms.measurement.internal.ITriggerUrisCallback");
                    c1968e = iInterfaceQueryLocalInterface2 instanceof InterfaceC1970g ? (InterfaceC1970g) iInterfaceQueryLocalInterface2 : new C1968e(strongBinder2);
                }
                Q.f(parcel);
                H(b620, bundle3, c1968e);
                parcel2.writeNoException();
                return true;
        }
    }
}
