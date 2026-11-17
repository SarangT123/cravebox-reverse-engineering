package com.google.android.gms.internal.measurement;

import android.app.Activity;
import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import d2.AbstractC1375a;
import d2.AbstractC1376b;
import java.util.Objects;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class J0 extends AbstractC1375a {
    public static final Parcelable.Creator<J0> CREATOR = new K0();

    /* renamed from: m, reason: collision with root package name */
    public final int f11523m;

    /* renamed from: n, reason: collision with root package name */
    public final String f11524n;

    /* renamed from: o, reason: collision with root package name */
    public final Intent f11525o;

    public J0(int i6, String str, Intent intent) {
        this.f11523m = i6;
        this.f11524n = str;
        this.f11525o = intent;
    }

    public static J0 d(Activity activity) {
        return new J0(activity.hashCode(), activity.getClass().getCanonicalName(), activity.getIntent());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof J0)) {
            return false;
        }
        J0 j02 = (J0) obj;
        return this.f11523m == j02.f11523m && Objects.equals(this.f11524n, j02.f11524n) && Objects.equals(this.f11525o, j02.f11525o);
    }

    public final int hashCode() {
        return this.f11523m;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int i7 = this.f11523m;
        int iA = AbstractC1376b.a(parcel);
        AbstractC1376b.j(parcel, 1, i7);
        AbstractC1376b.q(parcel, 2, this.f11524n, false);
        AbstractC1376b.p(parcel, 3, this.f11525o, i6, false);
        AbstractC1376b.b(parcel, iA);
    }
}
