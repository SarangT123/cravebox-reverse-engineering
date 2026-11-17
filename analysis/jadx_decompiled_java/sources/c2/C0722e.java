package c2;

import android.os.Parcel;
import android.os.Parcelable;
import d2.AbstractC1375a;
import d2.AbstractC1376b;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: c2.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0722e extends AbstractC1375a {
    public static final Parcelable.Creator<C0722e> CREATOR = new h0();

    /* renamed from: m, reason: collision with root package name */
    private final r f9639m;

    /* renamed from: n, reason: collision with root package name */
    private final boolean f9640n;

    /* renamed from: o, reason: collision with root package name */
    private final boolean f9641o;

    /* renamed from: p, reason: collision with root package name */
    private final int[] f9642p;

    /* renamed from: q, reason: collision with root package name */
    private final int f9643q;

    /* renamed from: r, reason: collision with root package name */
    private final int[] f9644r;

    public C0722e(r rVar, boolean z6, boolean z7, int[] iArr, int i6, int[] iArr2) {
        this.f9639m = rVar;
        this.f9640n = z6;
        this.f9641o = z7;
        this.f9642p = iArr;
        this.f9643q = i6;
        this.f9644r = iArr2;
    }

    public int d() {
        return this.f9643q;
    }

    public int[] e() {
        return this.f9642p;
    }

    public int[] f() {
        return this.f9644r;
    }

    public boolean i() {
        return this.f9640n;
    }

    public boolean l() {
        return this.f9641o;
    }

    public final r m() {
        return this.f9639m;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int iA = AbstractC1376b.a(parcel);
        AbstractC1376b.p(parcel, 1, this.f9639m, i6, false);
        AbstractC1376b.c(parcel, 2, i());
        AbstractC1376b.c(parcel, 3, l());
        AbstractC1376b.k(parcel, 4, e(), false);
        AbstractC1376b.j(parcel, 5, d());
        AbstractC1376b.k(parcel, 6, f(), false);
        AbstractC1376b.b(parcel, iA);
    }
}
