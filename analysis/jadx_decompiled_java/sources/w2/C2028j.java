package w2;

import android.os.Parcel;
import android.os.Parcelable;
import c2.M;
import d2.AbstractC1375a;
import d2.AbstractC1376b;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: w2.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2028j extends AbstractC1375a {
    public static final Parcelable.Creator<C2028j> CREATOR = new C2029k();

    /* renamed from: m, reason: collision with root package name */
    final int f17658m;

    /* renamed from: n, reason: collision with root package name */
    final M f17659n;

    C2028j(int i6, M m6) {
        this.f17658m = i6;
        this.f17659n = m6;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int iA = AbstractC1376b.a(parcel);
        AbstractC1376b.j(parcel, 1, this.f17658m);
        AbstractC1376b.p(parcel, 2, this.f17659n, i6, false);
        AbstractC1376b.b(parcel, iA);
    }
}
