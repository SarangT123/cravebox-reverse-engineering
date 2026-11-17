package u2;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import d2.AbstractC1375a;
import d2.AbstractC1376b;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: u2.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1964a extends AbstractC1375a {
    public static final Parcelable.Creator<C1964a> CREATOR = new C1965b();

    /* renamed from: m, reason: collision with root package name */
    public final Bundle f17453m;

    public C1964a(Bundle bundle) {
        this.f17453m = bundle;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        Bundle bundle = this.f17453m;
        int iA = AbstractC1376b.a(parcel);
        AbstractC1376b.e(parcel, 1, bundle, false);
        AbstractC1376b.b(parcel, iA);
    }
}
