package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import c2.AbstractC0733p;
import d2.AbstractC1375a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class G extends AbstractC1375a {
    public static final Parcelable.Creator<G> CREATOR = new H();

    /* renamed from: m, reason: collision with root package name */
    public final String f12396m;

    /* renamed from: n, reason: collision with root package name */
    public final E f12397n;

    /* renamed from: o, reason: collision with root package name */
    public final String f12398o;

    /* renamed from: p, reason: collision with root package name */
    public final long f12399p;

    G(G g6, long j6) {
        AbstractC0733p.l(g6);
        this.f12396m = g6.f12396m;
        this.f12397n = g6.f12397n;
        this.f12398o = g6.f12398o;
        this.f12399p = j6;
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.f12397n);
        String str = this.f12398o;
        int length = String.valueOf(str).length();
        String str2 = this.f12396m;
        StringBuilder sb = new StringBuilder(length + 13 + String.valueOf(str2).length() + 8 + strValueOf.length());
        sb.append("origin=");
        sb.append(str);
        sb.append(",name=");
        sb.append(str2);
        sb.append(",params=");
        sb.append(strValueOf);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        H.a(this, parcel, i6);
    }

    public G(String str, E e6, String str2, long j6) {
        this.f12396m = str;
        this.f12397n = e6;
        this.f12398o = str2;
        this.f12399p = j6;
    }
}
