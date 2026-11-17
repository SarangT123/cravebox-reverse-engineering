package com.google.android.gms.common.api;

import android.os.Parcel;
import android.os.Parcelable;
import c2.AbstractC0733p;
import com.google.android.gms.common.internal.ReflectedParcelable;
import d2.AbstractC1375a;
import d2.AbstractC1376b;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class Scope extends AbstractC1375a implements ReflectedParcelable {
    public static final Parcelable.Creator<Scope> CREATOR = new d();

    /* renamed from: m, reason: collision with root package name */
    final int f11335m;

    /* renamed from: n, reason: collision with root package name */
    private final String f11336n;

    Scope(int i6, String str) {
        AbstractC0733p.g(str, "scopeUri must not be null or empty");
        this.f11335m = i6;
        this.f11336n = str;
    }

    public String d() {
        return this.f11336n;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Scope) {
            return this.f11336n.equals(((Scope) obj).f11336n);
        }
        return false;
    }

    public int hashCode() {
        return this.f11336n.hashCode();
    }

    public String toString() {
        return this.f11336n;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i6) {
        int i7 = this.f11335m;
        int iA = AbstractC1376b.a(parcel);
        AbstractC1376b.j(parcel, 1, i7);
        AbstractC1376b.q(parcel, 2, d(), false);
        AbstractC1376b.b(parcel, iA);
    }

    public Scope(String str) {
        this(1, str);
    }
}
