package W1;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import d2.AbstractC1375a;
import d2.AbstractC1376b;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class a extends AbstractC1375a {
    public static final Parcelable.Creator<a> CREATOR = new d();

    /* renamed from: m, reason: collision with root package name */
    final int f5043m;

    /* renamed from: n, reason: collision with root package name */
    private int f5044n;

    /* renamed from: o, reason: collision with root package name */
    private Bundle f5045o;

    a(int i6, int i7, Bundle bundle) {
        this.f5043m = i6;
        this.f5044n = i7;
        this.f5045o = bundle;
    }

    public int d() {
        return this.f5044n;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int iA = AbstractC1376b.a(parcel);
        AbstractC1376b.j(parcel, 1, this.f5043m);
        AbstractC1376b.j(parcel, 2, d());
        AbstractC1376b.e(parcel, 3, this.f5045o, false);
        AbstractC1376b.b(parcel, iA);
    }
}
