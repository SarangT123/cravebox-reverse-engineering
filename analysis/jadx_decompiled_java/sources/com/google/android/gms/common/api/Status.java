package com.google.android.gms.common.api;

import Z1.C0460b;
import a2.AbstractC0498a;
import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import c2.AbstractC0731n;
import com.google.android.gms.common.internal.ReflectedParcelable;
import d2.AbstractC1375a;
import d2.AbstractC1376b;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class Status extends AbstractC1375a implements a2.e, ReflectedParcelable {

    /* renamed from: m, reason: collision with root package name */
    private final int f11345m;

    /* renamed from: n, reason: collision with root package name */
    private final String f11346n;

    /* renamed from: o, reason: collision with root package name */
    private final PendingIntent f11347o;

    /* renamed from: p, reason: collision with root package name */
    private final C0460b f11348p;

    /* renamed from: q, reason: collision with root package name */
    public static final Status f11337q = new Status(-1);

    /* renamed from: r, reason: collision with root package name */
    public static final Status f11338r = new Status(0);

    /* renamed from: s, reason: collision with root package name */
    public static final Status f11339s = new Status(14);

    /* renamed from: t, reason: collision with root package name */
    public static final Status f11340t = new Status(8);

    /* renamed from: u, reason: collision with root package name */
    public static final Status f11341u = new Status(15);

    /* renamed from: v, reason: collision with root package name */
    public static final Status f11342v = new Status(16);

    /* renamed from: w, reason: collision with root package name */
    public static final Status f11343w = new Status(17);

    /* renamed from: x, reason: collision with root package name */
    public static final Status f11344x = new Status(18);
    public static final Parcelable.Creator<Status> CREATOR = new e();

    Status(int i6, String str, PendingIntent pendingIntent, C0460b c0460b) {
        this.f11345m = i6;
        this.f11346n = str;
        this.f11347o = pendingIntent;
        this.f11348p = c0460b;
    }

    public C0460b d() {
        return this.f11348p;
    }

    public int e() {
        return this.f11345m;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Status)) {
            return false;
        }
        Status status = (Status) obj;
        return this.f11345m == status.f11345m && AbstractC0731n.a(this.f11346n, status.f11346n) && AbstractC0731n.a(this.f11347o, status.f11347o) && AbstractC0731n.a(this.f11348p, status.f11348p);
    }

    public String f() {
        return this.f11346n;
    }

    public int hashCode() {
        return AbstractC0731n.b(Integer.valueOf(this.f11345m), this.f11346n, this.f11347o, this.f11348p);
    }

    public boolean i() {
        return this.f11347o != null;
    }

    public boolean l() {
        return this.f11345m <= 0;
    }

    public final String m() {
        String str = this.f11346n;
        return str != null ? str : AbstractC0498a.a(this.f11345m);
    }

    public String toString() {
        AbstractC0731n.a aVarC = AbstractC0731n.c(this);
        aVarC.a("statusCode", m());
        aVarC.a("resolution", this.f11347o);
        return aVarC.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i6) {
        int iA = AbstractC1376b.a(parcel);
        AbstractC1376b.j(parcel, 1, e());
        AbstractC1376b.q(parcel, 2, f(), false);
        AbstractC1376b.p(parcel, 3, this.f11347o, i6, false);
        AbstractC1376b.p(parcel, 4, d(), i6, false);
        AbstractC1376b.b(parcel, iA);
    }

    public Status(int i6) {
        this(i6, (String) null);
    }

    public Status(C0460b c0460b, String str) {
        this(c0460b, str, 17);
    }

    public Status(int i6, String str) {
        this(i6, str, (PendingIntent) null);
    }

    public Status(C0460b c0460b, String str, int i6) {
        this(i6, str, c0460b.i(), c0460b);
    }

    public Status(int i6, String str, PendingIntent pendingIntent) {
        this(i6, str, pendingIntent, null);
    }

    @Override // a2.e
    public Status c() {
        return this;
    }
}
