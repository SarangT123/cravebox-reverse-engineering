package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import j2.InterfaceC1596a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.google.android.gms.internal.measurement.t0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1072t0 extends O implements InterfaceC1088v0 {
    C1072t0(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.measurement.api.internal.IAppMeasurementDynamiteService");
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1088v0
    public final void beginAdUnitExposure(String str, long j6) {
        Parcel parcelG = g();
        parcelG.writeString(str);
        parcelG.writeLong(j6);
        h(23, parcelG);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1088v0
    public final void clearConditionalUserProperty(String str, String str2, Bundle bundle) {
        Parcel parcelG = g();
        parcelG.writeString(str);
        parcelG.writeString(str2);
        Q.c(parcelG, bundle);
        h(9, parcelG);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1088v0
    public final void endAdUnitExposure(String str, long j6) {
        Parcel parcelG = g();
        parcelG.writeString(str);
        parcelG.writeLong(j6);
        h(24, parcelG);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1088v0
    public final void generateEventId(InterfaceC1112y0 interfaceC1112y0) {
        Parcel parcelG = g();
        Q.d(parcelG, interfaceC1112y0);
        h(22, parcelG);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1088v0
    public final void getCachedAppInstanceId(InterfaceC1112y0 interfaceC1112y0) {
        Parcel parcelG = g();
        Q.d(parcelG, interfaceC1112y0);
        h(19, parcelG);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1088v0
    public final void getConditionalUserProperties(String str, String str2, InterfaceC1112y0 interfaceC1112y0) {
        Parcel parcelG = g();
        parcelG.writeString(str);
        parcelG.writeString(str2);
        Q.d(parcelG, interfaceC1112y0);
        h(10, parcelG);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1088v0
    public final void getCurrentScreenClass(InterfaceC1112y0 interfaceC1112y0) {
        Parcel parcelG = g();
        Q.d(parcelG, interfaceC1112y0);
        h(17, parcelG);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1088v0
    public final void getCurrentScreenName(InterfaceC1112y0 interfaceC1112y0) {
        Parcel parcelG = g();
        Q.d(parcelG, interfaceC1112y0);
        h(16, parcelG);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1088v0
    public final void getGmpAppId(InterfaceC1112y0 interfaceC1112y0) {
        Parcel parcelG = g();
        Q.d(parcelG, interfaceC1112y0);
        h(21, parcelG);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1088v0
    public final void getMaxUserProperties(String str, InterfaceC1112y0 interfaceC1112y0) {
        Parcel parcelG = g();
        parcelG.writeString(str);
        Q.d(parcelG, interfaceC1112y0);
        h(6, parcelG);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1088v0
    public final void getUserProperties(String str, String str2, boolean z6, InterfaceC1112y0 interfaceC1112y0) {
        Parcel parcelG = g();
        parcelG.writeString(str);
        parcelG.writeString(str2);
        int i6 = Q.f11724b;
        parcelG.writeInt(z6 ? 1 : 0);
        Q.d(parcelG, interfaceC1112y0);
        h(5, parcelG);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1088v0
    public final void initialize(InterfaceC1596a interfaceC1596a, H0 h02, long j6) {
        Parcel parcelG = g();
        Q.d(parcelG, interfaceC1596a);
        Q.c(parcelG, h02);
        parcelG.writeLong(j6);
        h(1, parcelG);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1088v0
    public final void logEvent(String str, String str2, Bundle bundle, boolean z6, boolean z7, long j6) {
        Parcel parcelG = g();
        parcelG.writeString(str);
        parcelG.writeString(str2);
        Q.c(parcelG, bundle);
        parcelG.writeInt(z6 ? 1 : 0);
        parcelG.writeInt(z7 ? 1 : 0);
        parcelG.writeLong(j6);
        h(2, parcelG);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1088v0
    public final void logHealthData(int i6, String str, InterfaceC1596a interfaceC1596a, InterfaceC1596a interfaceC1596a2, InterfaceC1596a interfaceC1596a3) {
        Parcel parcelG = g();
        parcelG.writeInt(5);
        parcelG.writeString(str);
        Q.d(parcelG, interfaceC1596a);
        Q.d(parcelG, interfaceC1596a2);
        Q.d(parcelG, interfaceC1596a3);
        h(33, parcelG);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1088v0
    public final void onActivityCreatedByScionActivityInfo(J0 j02, Bundle bundle, long j6) {
        Parcel parcelG = g();
        Q.c(parcelG, j02);
        Q.c(parcelG, bundle);
        parcelG.writeLong(j6);
        h(53, parcelG);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1088v0
    public final void onActivityDestroyedByScionActivityInfo(J0 j02, long j6) {
        Parcel parcelG = g();
        Q.c(parcelG, j02);
        parcelG.writeLong(j6);
        h(54, parcelG);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1088v0
    public final void onActivityPausedByScionActivityInfo(J0 j02, long j6) {
        Parcel parcelG = g();
        Q.c(parcelG, j02);
        parcelG.writeLong(j6);
        h(55, parcelG);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1088v0
    public final void onActivityResumedByScionActivityInfo(J0 j02, long j6) {
        Parcel parcelG = g();
        Q.c(parcelG, j02);
        parcelG.writeLong(j6);
        h(56, parcelG);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1088v0
    public final void onActivitySaveInstanceStateByScionActivityInfo(J0 j02, InterfaceC1112y0 interfaceC1112y0, long j6) {
        Parcel parcelG = g();
        Q.c(parcelG, j02);
        Q.d(parcelG, interfaceC1112y0);
        parcelG.writeLong(j6);
        h(57, parcelG);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1088v0
    public final void onActivityStartedByScionActivityInfo(J0 j02, long j6) {
        Parcel parcelG = g();
        Q.c(parcelG, j02);
        parcelG.writeLong(j6);
        h(51, parcelG);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1088v0
    public final void onActivityStoppedByScionActivityInfo(J0 j02, long j6) {
        Parcel parcelG = g();
        Q.c(parcelG, j02);
        parcelG.writeLong(j6);
        h(52, parcelG);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1088v0
    public final void registerOnMeasurementEventListener(E0 e02) {
        Parcel parcelG = g();
        Q.d(parcelG, e02);
        h(35, parcelG);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1088v0
    public final void retrieveAndUploadBatches(B0 b02) {
        Parcel parcelG = g();
        Q.d(parcelG, b02);
        h(58, parcelG);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1088v0
    public final void setConditionalUserProperty(Bundle bundle, long j6) {
        Parcel parcelG = g();
        Q.c(parcelG, bundle);
        parcelG.writeLong(j6);
        h(8, parcelG);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1088v0
    public final void setCurrentScreenByScionActivityInfo(J0 j02, String str, String str2, long j6) {
        Parcel parcelG = g();
        Q.c(parcelG, j02);
        parcelG.writeString(str);
        parcelG.writeString(str2);
        parcelG.writeLong(j6);
        h(50, parcelG);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1088v0
    public final void setDataCollectionEnabled(boolean z6) {
        Parcel parcelG = g();
        int i6 = Q.f11724b;
        parcelG.writeInt(z6 ? 1 : 0);
        h(39, parcelG);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1088v0
    public final void setUserProperty(String str, String str2, InterfaceC1596a interfaceC1596a, boolean z6, long j6) {
        Parcel parcelG = g();
        parcelG.writeString(str);
        parcelG.writeString(str2);
        Q.d(parcelG, interfaceC1596a);
        parcelG.writeInt(z6 ? 1 : 0);
        parcelG.writeLong(j6);
        h(4, parcelG);
    }
}
