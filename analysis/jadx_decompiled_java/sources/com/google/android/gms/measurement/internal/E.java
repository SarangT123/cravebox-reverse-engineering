package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import d2.AbstractC1375a;
import d2.AbstractC1376b;
import java.util.Iterator;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class E extends AbstractC1375a implements Iterable {
    public static final Parcelable.Creator<E> CREATOR = new F();

    /* renamed from: m, reason: collision with root package name */
    private final Bundle f12343m;

    E(Bundle bundle) {
        this.f12343m = bundle;
    }

    final Object d(String str) {
        return this.f12343m.get(str);
    }

    final Long e(String str) {
        return Long.valueOf(this.f12343m.getLong(str));
    }

    final Double f(String str) {
        return Double.valueOf(this.f12343m.getDouble("value"));
    }

    final String i(String str) {
        return this.f12343m.getString(str);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new D(this);
    }

    public final int l() {
        return this.f12343m.size();
    }

    public final Bundle m() {
        return new Bundle(this.f12343m);
    }

    final /* synthetic */ Bundle n() {
        return this.f12343m;
    }

    public final String toString() {
        return this.f12343m.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int iA = AbstractC1376b.a(parcel);
        AbstractC1376b.e(parcel, 2, m(), false);
        AbstractC1376b.b(parcel, iA);
    }
}
