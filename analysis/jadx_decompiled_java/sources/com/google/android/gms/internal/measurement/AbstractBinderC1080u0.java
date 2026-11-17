package com.google.android.gms.internal.measurement;

import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import com.facebook.react.uimanager.drawable.OutsetBoxShadowDrawableKt;
import com.facebook.react.views.text.TextAttributeProps;
import j2.InterfaceC1596a;
import java.util.HashMap;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.google.android.gms.internal.measurement.u0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractBinderC1080u0 extends P implements InterfaceC1088v0 {
    public AbstractBinderC1080u0() {
        super("com.google.android.gms.measurement.api.internal.IAppMeasurementDynamiteService");
    }

    public static InterfaceC1088v0 asInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.measurement.api.internal.IAppMeasurementDynamiteService");
        return iInterfaceQueryLocalInterface instanceof InterfaceC1088v0 ? (InterfaceC1088v0) iInterfaceQueryLocalInterface : new C1072t0(iBinder);
    }

    @Override // com.google.android.gms.internal.measurement.P
    protected final boolean a(int i6, Parcel parcel, Parcel parcel2, int i7) {
        InterfaceC1112y0 c1096w0 = null;
        B0 c1120z0 = null;
        InterfaceC1112y0 c1096w02 = null;
        InterfaceC1112y0 c1096w03 = null;
        InterfaceC1112y0 c1096w04 = null;
        InterfaceC1112y0 c1096w05 = null;
        E0 c02 = null;
        E0 c03 = null;
        E0 c04 = null;
        InterfaceC1112y0 c1096w06 = null;
        InterfaceC1112y0 c1096w07 = null;
        InterfaceC1112y0 c1096w08 = null;
        InterfaceC1112y0 c1096w09 = null;
        InterfaceC1112y0 c1096w010 = null;
        InterfaceC1112y0 c1096w011 = null;
        G0 f02 = null;
        InterfaceC1112y0 c1096w012 = null;
        InterfaceC1112y0 c1096w013 = null;
        InterfaceC1112y0 c1096w014 = null;
        InterfaceC1112y0 c1096w015 = null;
        InterfaceC1112y0 c1096w016 = null;
        switch (i6) {
            case 1:
                InterfaceC1596a interfaceC1596aG = InterfaceC1596a.AbstractBinderC0234a.g(parcel.readStrongBinder());
                H0 h02 = (H0) Q.b(parcel, H0.CREATOR);
                long j6 = parcel.readLong();
                Q.f(parcel);
                initialize(interfaceC1596aG, h02, j6);
                break;
            case 2:
                String string = parcel.readString();
                String string2 = parcel.readString();
                Bundle bundle = (Bundle) Q.b(parcel, Bundle.CREATOR);
                boolean zA = Q.a(parcel);
                boolean zA2 = Q.a(parcel);
                long j7 = parcel.readLong();
                Q.f(parcel);
                logEvent(string, string2, bundle, zA, zA2, j7);
                break;
            case 3:
                String string3 = parcel.readString();
                String string4 = parcel.readString();
                Bundle bundle2 = (Bundle) Q.b(parcel, Bundle.CREATOR);
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder != null) {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    c1096w0 = iInterfaceQueryLocalInterface instanceof InterfaceC1112y0 ? (InterfaceC1112y0) iInterfaceQueryLocalInterface : new C1096w0(strongBinder);
                }
                long j8 = parcel.readLong();
                Q.f(parcel);
                logEventAndBundle(string3, string4, bundle2, c1096w0, j8);
                break;
            case 4:
                String string5 = parcel.readString();
                String string6 = parcel.readString();
                InterfaceC1596a interfaceC1596aG2 = InterfaceC1596a.AbstractBinderC0234a.g(parcel.readStrongBinder());
                boolean zA3 = Q.a(parcel);
                long j9 = parcel.readLong();
                Q.f(parcel);
                setUserProperty(string5, string6, interfaceC1596aG2, zA3, j9);
                break;
            case 5:
                String string7 = parcel.readString();
                String string8 = parcel.readString();
                boolean zA4 = Q.a(parcel);
                IBinder strongBinder2 = parcel.readStrongBinder();
                if (strongBinder2 != null) {
                    IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    c1096w016 = iInterfaceQueryLocalInterface2 instanceof InterfaceC1112y0 ? (InterfaceC1112y0) iInterfaceQueryLocalInterface2 : new C1096w0(strongBinder2);
                }
                Q.f(parcel);
                getUserProperties(string7, string8, zA4, c1096w016);
                break;
            case 6:
                String string9 = parcel.readString();
                IBinder strongBinder3 = parcel.readStrongBinder();
                if (strongBinder3 != null) {
                    IInterface iInterfaceQueryLocalInterface3 = strongBinder3.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    c1096w015 = iInterfaceQueryLocalInterface3 instanceof InterfaceC1112y0 ? (InterfaceC1112y0) iInterfaceQueryLocalInterface3 : new C1096w0(strongBinder3);
                }
                Q.f(parcel);
                getMaxUserProperties(string9, c1096w015);
                break;
            case 7:
                String string10 = parcel.readString();
                long j10 = parcel.readLong();
                Q.f(parcel);
                setUserId(string10, j10);
                break;
            case 8:
                Bundle bundle3 = (Bundle) Q.b(parcel, Bundle.CREATOR);
                long j11 = parcel.readLong();
                Q.f(parcel);
                setConditionalUserProperty(bundle3, j11);
                break;
            case 9:
                String string11 = parcel.readString();
                String string12 = parcel.readString();
                Bundle bundle4 = (Bundle) Q.b(parcel, Bundle.CREATOR);
                Q.f(parcel);
                clearConditionalUserProperty(string11, string12, bundle4);
                break;
            case 10:
                String string13 = parcel.readString();
                String string14 = parcel.readString();
                IBinder strongBinder4 = parcel.readStrongBinder();
                if (strongBinder4 != null) {
                    IInterface iInterfaceQueryLocalInterface4 = strongBinder4.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    c1096w014 = iInterfaceQueryLocalInterface4 instanceof InterfaceC1112y0 ? (InterfaceC1112y0) iInterfaceQueryLocalInterface4 : new C1096w0(strongBinder4);
                }
                Q.f(parcel);
                getConditionalUserProperties(string13, string14, c1096w014);
                break;
            case 11:
                boolean zA5 = Q.a(parcel);
                long j12 = parcel.readLong();
                Q.f(parcel);
                setMeasurementEnabled(zA5, j12);
                break;
            case TextAttributeProps.TA_KEY_ALIGNMENT /* 12 */:
                long j13 = parcel.readLong();
                Q.f(parcel);
                resetAnalyticsData(j13);
                break;
            case TextAttributeProps.TA_KEY_BEST_WRITING_DIRECTION /* 13 */:
                long j14 = parcel.readLong();
                Q.f(parcel);
                setMinimumSessionDuration(j14);
                break;
            case TextAttributeProps.TA_KEY_TEXT_DECORATION_COLOR /* 14 */:
                long j15 = parcel.readLong();
                Q.f(parcel);
                setSessionTimeoutDuration(j15);
                break;
            case TextAttributeProps.TA_KEY_TEXT_DECORATION_LINE /* 15 */:
                InterfaceC1596a interfaceC1596aG3 = InterfaceC1596a.AbstractBinderC0234a.g(parcel.readStrongBinder());
                String string15 = parcel.readString();
                String string16 = parcel.readString();
                long j16 = parcel.readLong();
                Q.f(parcel);
                setCurrentScreen(interfaceC1596aG3, string15, string16, j16);
                break;
            case 16:
                IBinder strongBinder5 = parcel.readStrongBinder();
                if (strongBinder5 != null) {
                    IInterface iInterfaceQueryLocalInterface5 = strongBinder5.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    c1096w013 = iInterfaceQueryLocalInterface5 instanceof InterfaceC1112y0 ? (InterfaceC1112y0) iInterfaceQueryLocalInterface5 : new C1096w0(strongBinder5);
                }
                Q.f(parcel);
                getCurrentScreenName(c1096w013);
                break;
            case 17:
                IBinder strongBinder6 = parcel.readStrongBinder();
                if (strongBinder6 != null) {
                    IInterface iInterfaceQueryLocalInterface6 = strongBinder6.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    c1096w012 = iInterfaceQueryLocalInterface6 instanceof InterfaceC1112y0 ? (InterfaceC1112y0) iInterfaceQueryLocalInterface6 : new C1096w0(strongBinder6);
                }
                Q.f(parcel);
                getCurrentScreenClass(c1096w012);
                break;
            case TextAttributeProps.TA_KEY_TEXT_SHADOW_RADIUS /* 18 */:
                IBinder strongBinder7 = parcel.readStrongBinder();
                if (strongBinder7 != null) {
                    IInterface iInterfaceQueryLocalInterface7 = strongBinder7.queryLocalInterface("com.google.android.gms.measurement.api.internal.IStringProvider");
                    f02 = iInterfaceQueryLocalInterface7 instanceof G0 ? (G0) iInterfaceQueryLocalInterface7 : new F0(strongBinder7);
                }
                Q.f(parcel);
                setInstanceIdProvider(f02);
                break;
            case TextAttributeProps.TA_KEY_TEXT_SHADOW_COLOR /* 19 */:
                IBinder strongBinder8 = parcel.readStrongBinder();
                if (strongBinder8 != null) {
                    IInterface iInterfaceQueryLocalInterface8 = strongBinder8.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    c1096w011 = iInterfaceQueryLocalInterface8 instanceof InterfaceC1112y0 ? (InterfaceC1112y0) iInterfaceQueryLocalInterface8 : new C1096w0(strongBinder8);
                }
                Q.f(parcel);
                getCachedAppInstanceId(c1096w011);
                break;
            case TextAttributeProps.TA_KEY_TEXT_SHADOW_OFFSET_DX /* 20 */:
                IBinder strongBinder9 = parcel.readStrongBinder();
                if (strongBinder9 != null) {
                    IInterface iInterfaceQueryLocalInterface9 = strongBinder9.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    c1096w010 = iInterfaceQueryLocalInterface9 instanceof InterfaceC1112y0 ? (InterfaceC1112y0) iInterfaceQueryLocalInterface9 : new C1096w0(strongBinder9);
                }
                Q.f(parcel);
                getAppInstanceId(c1096w010);
                break;
            case TextAttributeProps.TA_KEY_TEXT_SHADOW_OFFSET_DY /* 21 */:
                IBinder strongBinder10 = parcel.readStrongBinder();
                if (strongBinder10 != null) {
                    IInterface iInterfaceQueryLocalInterface10 = strongBinder10.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    c1096w09 = iInterfaceQueryLocalInterface10 instanceof InterfaceC1112y0 ? (InterfaceC1112y0) iInterfaceQueryLocalInterface10 : new C1096w0(strongBinder10);
                }
                Q.f(parcel);
                getGmpAppId(c1096w09);
                break;
            case TextAttributeProps.TA_KEY_IS_HIGHLIGHTED /* 22 */:
                IBinder strongBinder11 = parcel.readStrongBinder();
                if (strongBinder11 != null) {
                    IInterface iInterfaceQueryLocalInterface11 = strongBinder11.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    c1096w08 = iInterfaceQueryLocalInterface11 instanceof InterfaceC1112y0 ? (InterfaceC1112y0) iInterfaceQueryLocalInterface11 : new C1096w0(strongBinder11);
                }
                Q.f(parcel);
                generateEventId(c1096w08);
                break;
            case TextAttributeProps.TA_KEY_LAYOUT_DIRECTION /* 23 */:
                String string17 = parcel.readString();
                long j17 = parcel.readLong();
                Q.f(parcel);
                beginAdUnitExposure(string17, j17);
                break;
            case TextAttributeProps.TA_KEY_ACCESSIBILITY_ROLE /* 24 */:
                String string18 = parcel.readString();
                long j18 = parcel.readLong();
                Q.f(parcel);
                endAdUnitExposure(string18, j18);
                break;
            case TextAttributeProps.TA_KEY_LINE_BREAK_STRATEGY /* 25 */:
                InterfaceC1596a interfaceC1596aG4 = InterfaceC1596a.AbstractBinderC0234a.g(parcel.readStrongBinder());
                long j19 = parcel.readLong();
                Q.f(parcel);
                onActivityStarted(interfaceC1596aG4, j19);
                break;
            case TextAttributeProps.TA_KEY_ROLE /* 26 */:
                InterfaceC1596a interfaceC1596aG5 = InterfaceC1596a.AbstractBinderC0234a.g(parcel.readStrongBinder());
                long j20 = parcel.readLong();
                Q.f(parcel);
                onActivityStopped(interfaceC1596aG5, j20);
                break;
            case TextAttributeProps.TA_KEY_TEXT_TRANSFORM /* 27 */:
                InterfaceC1596a interfaceC1596aG6 = InterfaceC1596a.AbstractBinderC0234a.g(parcel.readStrongBinder());
                Bundle bundle5 = (Bundle) Q.b(parcel, Bundle.CREATOR);
                long j21 = parcel.readLong();
                Q.f(parcel);
                onActivityCreated(interfaceC1596aG6, bundle5, j21);
                break;
            case OutsetBoxShadowDrawableKt.MIN_OUTSET_BOX_SHADOW_SDK_VERSION /* 28 */:
                InterfaceC1596a interfaceC1596aG7 = InterfaceC1596a.AbstractBinderC0234a.g(parcel.readStrongBinder());
                long j22 = parcel.readLong();
                Q.f(parcel);
                onActivityDestroyed(interfaceC1596aG7, j22);
                break;
            case 29:
                InterfaceC1596a interfaceC1596aG8 = InterfaceC1596a.AbstractBinderC0234a.g(parcel.readStrongBinder());
                long j23 = parcel.readLong();
                Q.f(parcel);
                onActivityPaused(interfaceC1596aG8, j23);
                break;
            case 30:
                InterfaceC1596a interfaceC1596aG9 = InterfaceC1596a.AbstractBinderC0234a.g(parcel.readStrongBinder());
                long j24 = parcel.readLong();
                Q.f(parcel);
                onActivityResumed(interfaceC1596aG9, j24);
                break;
            case 31:
                InterfaceC1596a interfaceC1596aG10 = InterfaceC1596a.AbstractBinderC0234a.g(parcel.readStrongBinder());
                IBinder strongBinder12 = parcel.readStrongBinder();
                if (strongBinder12 != null) {
                    IInterface iInterfaceQueryLocalInterface12 = strongBinder12.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    c1096w07 = iInterfaceQueryLocalInterface12 instanceof InterfaceC1112y0 ? (InterfaceC1112y0) iInterfaceQueryLocalInterface12 : new C1096w0(strongBinder12);
                }
                long j25 = parcel.readLong();
                Q.f(parcel);
                onActivitySaveInstanceState(interfaceC1596aG10, c1096w07, j25);
                break;
            case IntBufferBatchMountItem.INSTRUCTION_UPDATE_PROPS /* 32 */:
                Bundle bundle6 = (Bundle) Q.b(parcel, Bundle.CREATOR);
                IBinder strongBinder13 = parcel.readStrongBinder();
                if (strongBinder13 != null) {
                    IInterface iInterfaceQueryLocalInterface13 = strongBinder13.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    c1096w06 = iInterfaceQueryLocalInterface13 instanceof InterfaceC1112y0 ? (InterfaceC1112y0) iInterfaceQueryLocalInterface13 : new C1096w0(strongBinder13);
                }
                long j26 = parcel.readLong();
                Q.f(parcel);
                performAction(bundle6, c1096w06, j26);
                break;
            case 33:
                int i8 = parcel.readInt();
                String string19 = parcel.readString();
                InterfaceC1596a interfaceC1596aG11 = InterfaceC1596a.AbstractBinderC0234a.g(parcel.readStrongBinder());
                InterfaceC1596a interfaceC1596aG12 = InterfaceC1596a.AbstractBinderC0234a.g(parcel.readStrongBinder());
                InterfaceC1596a interfaceC1596aG13 = InterfaceC1596a.AbstractBinderC0234a.g(parcel.readStrongBinder());
                Q.f(parcel);
                logHealthData(i8, string19, interfaceC1596aG11, interfaceC1596aG12, interfaceC1596aG13);
                break;
            case 34:
                IBinder strongBinder14 = parcel.readStrongBinder();
                if (strongBinder14 != null) {
                    IInterface iInterfaceQueryLocalInterface14 = strongBinder14.queryLocalInterface("com.google.android.gms.measurement.api.internal.IEventHandlerProxy");
                    c04 = iInterfaceQueryLocalInterface14 instanceof E0 ? (E0) iInterfaceQueryLocalInterface14 : new C0(strongBinder14);
                }
                Q.f(parcel);
                setEventInterceptor(c04);
                break;
            case 35:
                IBinder strongBinder15 = parcel.readStrongBinder();
                if (strongBinder15 != null) {
                    IInterface iInterfaceQueryLocalInterface15 = strongBinder15.queryLocalInterface("com.google.android.gms.measurement.api.internal.IEventHandlerProxy");
                    c03 = iInterfaceQueryLocalInterface15 instanceof E0 ? (E0) iInterfaceQueryLocalInterface15 : new C0(strongBinder15);
                }
                Q.f(parcel);
                registerOnMeasurementEventListener(c03);
                break;
            case 36:
                IBinder strongBinder16 = parcel.readStrongBinder();
                if (strongBinder16 != null) {
                    IInterface iInterfaceQueryLocalInterface16 = strongBinder16.queryLocalInterface("com.google.android.gms.measurement.api.internal.IEventHandlerProxy");
                    c02 = iInterfaceQueryLocalInterface16 instanceof E0 ? (E0) iInterfaceQueryLocalInterface16 : new C0(strongBinder16);
                }
                Q.f(parcel);
                unregisterOnMeasurementEventListener(c02);
                break;
            case 37:
                HashMap mapE = Q.e(parcel);
                Q.f(parcel);
                initForTests(mapE);
                break;
            case 38:
                IBinder strongBinder17 = parcel.readStrongBinder();
                if (strongBinder17 != null) {
                    IInterface iInterfaceQueryLocalInterface17 = strongBinder17.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    c1096w05 = iInterfaceQueryLocalInterface17 instanceof InterfaceC1112y0 ? (InterfaceC1112y0) iInterfaceQueryLocalInterface17 : new C1096w0(strongBinder17);
                }
                int i9 = parcel.readInt();
                Q.f(parcel);
                getTestFlag(c1096w05, i9);
                break;
            case 39:
                boolean zA6 = Q.a(parcel);
                Q.f(parcel);
                setDataCollectionEnabled(zA6);
                break;
            case 40:
                IBinder strongBinder18 = parcel.readStrongBinder();
                if (strongBinder18 != null) {
                    IInterface iInterfaceQueryLocalInterface18 = strongBinder18.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    c1096w04 = iInterfaceQueryLocalInterface18 instanceof InterfaceC1112y0 ? (InterfaceC1112y0) iInterfaceQueryLocalInterface18 : new C1096w0(strongBinder18);
                }
                Q.f(parcel);
                isDataCollectionEnabled(c1096w04);
                break;
            case 41:
            case 47:
            case 49:
            default:
                return false;
            case 42:
                Bundle bundle7 = (Bundle) Q.b(parcel, Bundle.CREATOR);
                Q.f(parcel);
                setDefaultEventParameters(bundle7);
                break;
            case 43:
                long j27 = parcel.readLong();
                Q.f(parcel);
                clearMeasurementEnabled(j27);
                break;
            case 44:
                Bundle bundle8 = (Bundle) Q.b(parcel, Bundle.CREATOR);
                long j28 = parcel.readLong();
                Q.f(parcel);
                setConsent(bundle8, j28);
                break;
            case 45:
                Bundle bundle9 = (Bundle) Q.b(parcel, Bundle.CREATOR);
                long j29 = parcel.readLong();
                Q.f(parcel);
                setConsentThirdParty(bundle9, j29);
                break;
            case 46:
                IBinder strongBinder19 = parcel.readStrongBinder();
                if (strongBinder19 != null) {
                    IInterface iInterfaceQueryLocalInterface19 = strongBinder19.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    c1096w03 = iInterfaceQueryLocalInterface19 instanceof InterfaceC1112y0 ? (InterfaceC1112y0) iInterfaceQueryLocalInterface19 : new C1096w0(strongBinder19);
                }
                Q.f(parcel);
                getSessionId(c1096w03);
                break;
            case 48:
                Intent intent = (Intent) Q.b(parcel, Intent.CREATOR);
                Q.f(parcel);
                setSgtmDebugInfo(intent);
                break;
            case 50:
                J0 j02 = (J0) Q.b(parcel, J0.CREATOR);
                String string20 = parcel.readString();
                String string21 = parcel.readString();
                long j30 = parcel.readLong();
                Q.f(parcel);
                setCurrentScreenByScionActivityInfo(j02, string20, string21, j30);
                break;
            case 51:
                J0 j03 = (J0) Q.b(parcel, J0.CREATOR);
                long j31 = parcel.readLong();
                Q.f(parcel);
                onActivityStartedByScionActivityInfo(j03, j31);
                break;
            case 52:
                J0 j04 = (J0) Q.b(parcel, J0.CREATOR);
                long j32 = parcel.readLong();
                Q.f(parcel);
                onActivityStoppedByScionActivityInfo(j04, j32);
                break;
            case 53:
                J0 j05 = (J0) Q.b(parcel, J0.CREATOR);
                Bundle bundle10 = (Bundle) Q.b(parcel, Bundle.CREATOR);
                long j33 = parcel.readLong();
                Q.f(parcel);
                onActivityCreatedByScionActivityInfo(j05, bundle10, j33);
                break;
            case 54:
                J0 j06 = (J0) Q.b(parcel, J0.CREATOR);
                long j34 = parcel.readLong();
                Q.f(parcel);
                onActivityDestroyedByScionActivityInfo(j06, j34);
                break;
            case 55:
                J0 j07 = (J0) Q.b(parcel, J0.CREATOR);
                long j35 = parcel.readLong();
                Q.f(parcel);
                onActivityPausedByScionActivityInfo(j07, j35);
                break;
            case 56:
                J0 j08 = (J0) Q.b(parcel, J0.CREATOR);
                long j36 = parcel.readLong();
                Q.f(parcel);
                onActivityResumedByScionActivityInfo(j08, j36);
                break;
            case 57:
                J0 j09 = (J0) Q.b(parcel, J0.CREATOR);
                IBinder strongBinder20 = parcel.readStrongBinder();
                if (strongBinder20 != null) {
                    IInterface iInterfaceQueryLocalInterface20 = strongBinder20.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    c1096w02 = iInterfaceQueryLocalInterface20 instanceof InterfaceC1112y0 ? (InterfaceC1112y0) iInterfaceQueryLocalInterface20 : new C1096w0(strongBinder20);
                }
                long j37 = parcel.readLong();
                Q.f(parcel);
                onActivitySaveInstanceStateByScionActivityInfo(j09, c1096w02, j37);
                break;
            case 58:
                IBinder strongBinder21 = parcel.readStrongBinder();
                if (strongBinder21 != null) {
                    IInterface iInterfaceQueryLocalInterface21 = strongBinder21.queryLocalInterface("com.google.android.gms.measurement.api.internal.IDynamiteUploadBatchesCallback");
                    c1120z0 = iInterfaceQueryLocalInterface21 instanceof B0 ? (B0) iInterfaceQueryLocalInterface21 : new C1120z0(strongBinder21);
                }
                Q.f(parcel);
                retrieveAndUploadBatches(c1120z0);
                break;
        }
        parcel2.writeNoException();
        return true;
    }
}
