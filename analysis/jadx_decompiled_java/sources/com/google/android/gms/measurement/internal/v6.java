package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import c2.AbstractC0733p;
import d2.AbstractC1375a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class v6 extends AbstractC1375a {
    public static final Parcelable.Creator<v6> CREATOR = new w6();

    /* renamed from: m, reason: collision with root package name */
    public final int f13300m;

    /* renamed from: n, reason: collision with root package name */
    public final String f13301n;

    /* renamed from: o, reason: collision with root package name */
    public final long f13302o;

    /* renamed from: p, reason: collision with root package name */
    public final Long f13303p;

    /* renamed from: q, reason: collision with root package name */
    public final String f13304q;

    /* renamed from: r, reason: collision with root package name */
    public final String f13305r;

    /* renamed from: s, reason: collision with root package name */
    public final Double f13306s;

    v6(int i6, String str, long j6, Long l6, Float f6, String str2, String str3, Double d6) {
        this.f13300m = i6;
        this.f13301n = str;
        this.f13302o = j6;
        this.f13303p = l6;
        this.f13306s = i6 == 1 ? f6 != null ? Double.valueOf(f6.doubleValue()) : null : d6;
        this.f13304q = str2;
        this.f13305r = str3;
    }

    public final Object d() {
        Long l6 = this.f13303p;
        if (l6 != null) {
            return l6;
        }
        Double d6 = this.f13306s;
        if (d6 != null) {
            return d6;
        }
        String str = this.f13304q;
        if (str != null) {
            return str;
        }
        return null;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        w6.a(this, parcel, i6);
    }

    v6(x6 x6Var) {
        this(x6Var.f13407c, x6Var.f13408d, x6Var.f13409e, x6Var.f13406b);
    }

    v6(String str, long j6, Object obj, String str2) {
        AbstractC0733p.f(str);
        this.f13300m = 2;
        this.f13301n = str;
        this.f13302o = j6;
        this.f13305r = str2;
        if (obj == null) {
            this.f13303p = null;
            this.f13306s = null;
            this.f13304q = null;
            return;
        }
        if (obj instanceof Long) {
            this.f13303p = (Long) obj;
            this.f13306s = null;
            this.f13304q = null;
        } else if (obj instanceof String) {
            this.f13303p = null;
            this.f13306s = null;
            this.f13304q = (String) obj;
        } else {
            if (obj instanceof Double) {
                this.f13303p = null;
                this.f13306s = (Double) obj;
                this.f13304q = null;
                return;
            }
            throw new IllegalArgumentException("User attribute given of un-supported type");
        }
    }
}
