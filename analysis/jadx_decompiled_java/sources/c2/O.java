package c2;

import Z1.C0460b;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import c2.InterfaceC0727j;
import d2.AbstractC1375a;
import d2.AbstractC1376b;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class O extends AbstractC1375a {
    public static final Parcelable.Creator<O> CREATOR = new P();

    /* renamed from: m, reason: collision with root package name */
    final int f9568m;

    /* renamed from: n, reason: collision with root package name */
    final IBinder f9569n;

    /* renamed from: o, reason: collision with root package name */
    private final C0460b f9570o;

    /* renamed from: p, reason: collision with root package name */
    private final boolean f9571p;

    /* renamed from: q, reason: collision with root package name */
    private final boolean f9572q;

    O(int i6, IBinder iBinder, C0460b c0460b, boolean z6, boolean z7) {
        this.f9568m = i6;
        this.f9569n = iBinder;
        this.f9570o = c0460b;
        this.f9571p = z6;
        this.f9572q = z7;
    }

    public final C0460b d() {
        return this.f9570o;
    }

    public final InterfaceC0727j e() {
        IBinder iBinder = this.f9569n;
        if (iBinder == null) {
            return null;
        }
        return InterfaceC0727j.a.g(iBinder);
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof O)) {
            return false;
        }
        O o6 = (O) obj;
        return this.f9570o.equals(o6.f9570o) && AbstractC0731n.a(e(), o6.e());
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int iA = AbstractC1376b.a(parcel);
        AbstractC1376b.j(parcel, 1, this.f9568m);
        AbstractC1376b.i(parcel, 2, this.f9569n, false);
        AbstractC1376b.p(parcel, 3, this.f9570o, i6, false);
        AbstractC1376b.c(parcel, 4, this.f9571p);
        AbstractC1376b.c(parcel, 5, this.f9572q);
        AbstractC1376b.b(parcel, iA);
    }
}
