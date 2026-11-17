package w2;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import d2.AbstractC1375a;
import d2.AbstractC1376b;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: w2.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2020b extends AbstractC1375a implements a2.e {
    public static final Parcelable.Creator<C2020b> CREATOR = new C2021c();

    /* renamed from: m, reason: collision with root package name */
    final int f17653m;

    /* renamed from: n, reason: collision with root package name */
    private int f17654n;

    /* renamed from: o, reason: collision with root package name */
    private Intent f17655o;

    C2020b(int i6, int i7, Intent intent) {
        this.f17653m = i6;
        this.f17654n = i7;
        this.f17655o = intent;
    }

    @Override // a2.e
    public final Status c() {
        return this.f17654n == 0 ? Status.f11338r : Status.f11342v;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int i7 = this.f17653m;
        int iA = AbstractC1376b.a(parcel);
        AbstractC1376b.j(parcel, 1, i7);
        AbstractC1376b.j(parcel, 2, this.f17654n);
        AbstractC1376b.p(parcel, 3, this.f17655o, i6, false);
        AbstractC1376b.b(parcel, iA);
    }
}
