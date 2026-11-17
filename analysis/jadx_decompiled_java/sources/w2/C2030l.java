package w2;

import Z1.C0460b;
import android.os.Parcel;
import android.os.Parcelable;
import c2.O;
import d2.AbstractC1375a;
import d2.AbstractC1376b;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: w2.l, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2030l extends AbstractC1375a {
    public static final Parcelable.Creator<C2030l> CREATOR = new C2031m();

    /* renamed from: m, reason: collision with root package name */
    final int f17660m;

    /* renamed from: n, reason: collision with root package name */
    private final C0460b f17661n;

    /* renamed from: o, reason: collision with root package name */
    private final O f17662o;

    C2030l(int i6, C0460b c0460b, O o6) {
        this.f17660m = i6;
        this.f17661n = c0460b;
        this.f17662o = o6;
    }

    public final C0460b d() {
        return this.f17661n;
    }

    public final O e() {
        return this.f17662o;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int iA = AbstractC1376b.a(parcel);
        AbstractC1376b.j(parcel, 1, this.f17660m);
        AbstractC1376b.p(parcel, 2, this.f17661n, i6, false);
        AbstractC1376b.p(parcel, 3, this.f17662o, i6, false);
        AbstractC1376b.b(parcel, iA);
    }
}
