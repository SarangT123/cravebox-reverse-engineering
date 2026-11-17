package c2;

import android.os.Parcel;
import android.os.Parcelable;
import d2.AbstractC1375a;
import d2.AbstractC1376b;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class r extends AbstractC1375a {
    public static final Parcelable.Creator<r> CREATOR = new X();

    /* renamed from: m, reason: collision with root package name */
    private final int f9716m;

    /* renamed from: n, reason: collision with root package name */
    private final boolean f9717n;

    /* renamed from: o, reason: collision with root package name */
    private final boolean f9718o;

    /* renamed from: p, reason: collision with root package name */
    private final int f9719p;

    /* renamed from: q, reason: collision with root package name */
    private final int f9720q;

    public r(int i6, boolean z6, boolean z7, int i7, int i8) {
        this.f9716m = i6;
        this.f9717n = z6;
        this.f9718o = z7;
        this.f9719p = i7;
        this.f9720q = i8;
    }

    public int d() {
        return this.f9719p;
    }

    public int e() {
        return this.f9720q;
    }

    public boolean f() {
        return this.f9717n;
    }

    public boolean i() {
        return this.f9718o;
    }

    public int l() {
        return this.f9716m;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int iA = AbstractC1376b.a(parcel);
        AbstractC1376b.j(parcel, 1, l());
        AbstractC1376b.c(parcel, 2, f());
        AbstractC1376b.c(parcel, 3, i());
        AbstractC1376b.j(parcel, 4, d());
        AbstractC1376b.j(parcel, 5, e());
        AbstractC1376b.b(parcel, iA);
    }
}
