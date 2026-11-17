package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import java.util.ArrayList;
import java.util.List;
import u2.C1964a;
import u2.InterfaceC1967d;
import u2.InterfaceC1970g;
import u2.InterfaceC1973j;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.google.android.gms.measurement.internal.e2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1162e2 extends com.google.android.gms.internal.measurement.O implements InterfaceC1967d {
    C1162e2(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.measurement.internal.IMeasurementService");
    }

    @Override // u2.InterfaceC1967d
    public final void A(B6 b6) {
        Parcel parcelG = g();
        com.google.android.gms.internal.measurement.Q.c(parcelG, b6);
        h(25, parcelG);
    }

    @Override // u2.InterfaceC1967d
    public final void D(G g6, B6 b6) {
        Parcel parcelG = g();
        com.google.android.gms.internal.measurement.Q.c(parcelG, g6);
        com.google.android.gms.internal.measurement.Q.c(parcelG, b6);
        h(1, parcelG);
    }

    @Override // u2.InterfaceC1967d
    public final void E(B6 b6) {
        Parcel parcelG = g();
        com.google.android.gms.internal.measurement.Q.c(parcelG, b6);
        h(6, parcelG);
    }

    @Override // u2.InterfaceC1967d
    public final void F(B6 b6) {
        Parcel parcelG = g();
        com.google.android.gms.internal.measurement.Q.c(parcelG, b6);
        h(26, parcelG);
    }

    @Override // u2.InterfaceC1967d
    public final void H(B6 b6, Bundle bundle, InterfaceC1970g interfaceC1970g) {
        Parcel parcelG = g();
        com.google.android.gms.internal.measurement.Q.c(parcelG, b6);
        com.google.android.gms.internal.measurement.Q.c(parcelG, bundle);
        com.google.android.gms.internal.measurement.Q.d(parcelG, interfaceC1970g);
        h(31, parcelG);
    }

    @Override // u2.InterfaceC1967d
    public final void I(B6 b6, C1175g c1175g) {
        Parcel parcelG = g();
        com.google.android.gms.internal.measurement.Q.c(parcelG, b6);
        com.google.android.gms.internal.measurement.Q.c(parcelG, c1175g);
        h(30, parcelG);
    }

    @Override // u2.InterfaceC1967d
    public final byte[] J(G g6, String str) {
        Parcel parcelG = g();
        com.google.android.gms.internal.measurement.Q.c(parcelG, g6);
        parcelG.writeString(str);
        Parcel parcelA = a(9, parcelG);
        byte[] bArrCreateByteArray = parcelA.createByteArray();
        parcelA.recycle();
        return bArrCreateByteArray;
    }

    @Override // u2.InterfaceC1967d
    public final void O(v6 v6Var, B6 b6) {
        Parcel parcelG = g();
        com.google.android.gms.internal.measurement.Q.c(parcelG, v6Var);
        com.google.android.gms.internal.measurement.Q.c(parcelG, b6);
        h(2, parcelG);
    }

    @Override // u2.InterfaceC1967d
    public final C1964a P(B6 b6) {
        Parcel parcelG = g();
        com.google.android.gms.internal.measurement.Q.c(parcelG, b6);
        Parcel parcelA = a(21, parcelG);
        C1964a c1964a = (C1964a) com.google.android.gms.internal.measurement.Q.b(parcelA, C1964a.CREATOR);
        parcelA.recycle();
        return c1964a;
    }

    @Override // u2.InterfaceC1967d
    public final void Q(Bundle bundle, B6 b6) {
        Parcel parcelG = g();
        com.google.android.gms.internal.measurement.Q.c(parcelG, bundle);
        com.google.android.gms.internal.measurement.Q.c(parcelG, b6);
        h(19, parcelG);
    }

    @Override // u2.InterfaceC1967d
    public final void S(B6 b6, u2.J j6, InterfaceC1973j interfaceC1973j) {
        Parcel parcelG = g();
        com.google.android.gms.internal.measurement.Q.c(parcelG, b6);
        com.google.android.gms.internal.measurement.Q.c(parcelG, j6);
        com.google.android.gms.internal.measurement.Q.d(parcelG, interfaceC1973j);
        h(29, parcelG);
    }

    @Override // u2.InterfaceC1967d
    public final void U(B6 b6) {
        Parcel parcelG = g();
        com.google.android.gms.internal.measurement.Q.c(parcelG, b6);
        h(4, parcelG);
    }

    @Override // u2.InterfaceC1967d
    public final void W(B6 b6) {
        Parcel parcelG = g();
        com.google.android.gms.internal.measurement.Q.c(parcelG, b6);
        h(27, parcelG);
    }

    @Override // u2.InterfaceC1967d
    public final List Z(String str, String str2, boolean z6, B6 b6) {
        Parcel parcelG = g();
        parcelG.writeString(str);
        parcelG.writeString(str2);
        int i6 = com.google.android.gms.internal.measurement.Q.f11724b;
        parcelG.writeInt(z6 ? 1 : 0);
        com.google.android.gms.internal.measurement.Q.c(parcelG, b6);
        Parcel parcelA = a(14, parcelG);
        ArrayList arrayListCreateTypedArrayList = parcelA.createTypedArrayList(v6.CREATOR);
        parcelA.recycle();
        return arrayListCreateTypedArrayList;
    }

    @Override // u2.InterfaceC1967d
    public final String a0(B6 b6) {
        Parcel parcelG = g();
        com.google.android.gms.internal.measurement.Q.c(parcelG, b6);
        Parcel parcelA = a(11, parcelG);
        String string = parcelA.readString();
        parcelA.recycle();
        return string;
    }

    @Override // u2.InterfaceC1967d
    public final List b0(String str, String str2, B6 b6) {
        Parcel parcelG = g();
        parcelG.writeString(str);
        parcelG.writeString(str2);
        com.google.android.gms.internal.measurement.Q.c(parcelG, b6);
        Parcel parcelA = a(16, parcelG);
        ArrayList arrayListCreateTypedArrayList = parcelA.createTypedArrayList(C1191i.CREATOR);
        parcelA.recycle();
        return arrayListCreateTypedArrayList;
    }

    @Override // u2.InterfaceC1967d
    public final void c0(B6 b6) {
        Parcel parcelG = g();
        com.google.android.gms.internal.measurement.Q.c(parcelG, b6);
        h(20, parcelG);
    }

    @Override // u2.InterfaceC1967d
    public final List j(String str, String str2, String str3, boolean z6) {
        Parcel parcelG = g();
        parcelG.writeString(null);
        parcelG.writeString(str2);
        parcelG.writeString(str3);
        int i6 = com.google.android.gms.internal.measurement.Q.f11724b;
        parcelG.writeInt(z6 ? 1 : 0);
        Parcel parcelA = a(15, parcelG);
        ArrayList arrayListCreateTypedArrayList = parcelA.createTypedArrayList(v6.CREATOR);
        parcelA.recycle();
        return arrayListCreateTypedArrayList;
    }

    @Override // u2.InterfaceC1967d
    public final void l(C1191i c1191i, B6 b6) {
        Parcel parcelG = g();
        com.google.android.gms.internal.measurement.Q.c(parcelG, c1191i);
        com.google.android.gms.internal.measurement.Q.c(parcelG, b6);
        h(12, parcelG);
    }

    @Override // u2.InterfaceC1967d
    public final void r(long j6, String str, String str2, String str3) {
        Parcel parcelG = g();
        parcelG.writeLong(j6);
        parcelG.writeString(str);
        parcelG.writeString(str2);
        parcelG.writeString(str3);
        h(10, parcelG);
    }

    @Override // u2.InterfaceC1967d
    public final void t(B6 b6) {
        Parcel parcelG = g();
        com.google.android.gms.internal.measurement.Q.c(parcelG, b6);
        h(18, parcelG);
    }

    @Override // u2.InterfaceC1967d
    public final List w(String str, String str2, String str3) {
        Parcel parcelG = g();
        parcelG.writeString(null);
        parcelG.writeString(str2);
        parcelG.writeString(str3);
        Parcel parcelA = a(17, parcelG);
        ArrayList arrayListCreateTypedArrayList = parcelA.createTypedArrayList(C1191i.CREATOR);
        parcelA.recycle();
        return arrayListCreateTypedArrayList;
    }
}
