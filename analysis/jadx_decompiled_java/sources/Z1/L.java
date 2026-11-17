package Z1;

import android.os.Parcel;
import android.os.Parcelable;
import d2.AbstractC1375a;
import d2.AbstractC1376b;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class L extends AbstractC1375a {
    public static final Parcelable.Creator<L> CREATOR = new M();

    /* renamed from: m, reason: collision with root package name */
    private final boolean f6000m;

    /* renamed from: n, reason: collision with root package name */
    private final String f6001n;

    /* renamed from: o, reason: collision with root package name */
    private final int f6002o;

    /* renamed from: p, reason: collision with root package name */
    private final int f6003p;

    /* renamed from: q, reason: collision with root package name */
    private final long f6004q;

    L(boolean z6, String str, int i6, int i7, long j6) {
        this.f6000m = z6;
        this.f6001n = str;
        this.f6002o = U.a(i6) - 1;
        this.f6003p = w.a(i7) - 1;
        this.f6004q = j6;
    }

    public final boolean a() {
        return this.f6000m;
    }

    public final String d() {
        return this.f6001n;
    }

    public final long e() {
        return this.f6004q;
    }

    public final int f() {
        return U.a(this.f6002o);
    }

    public final int i() {
        return w.a(this.f6003p);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int iA = AbstractC1376b.a(parcel);
        AbstractC1376b.c(parcel, 1, this.f6000m);
        AbstractC1376b.q(parcel, 2, this.f6001n, false);
        AbstractC1376b.j(parcel, 3, this.f6002o);
        AbstractC1376b.j(parcel, 4, this.f6003p);
        AbstractC1376b.n(parcel, 5, this.f6004q);
        AbstractC1376b.b(parcel, iA);
    }
}
