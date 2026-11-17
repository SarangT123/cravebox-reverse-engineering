package c2;

import android.os.Parcel;
import android.os.Parcelable;
import d2.AbstractC1375a;
import d2.AbstractC1376b;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: c2.m, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0730m extends AbstractC1375a {
    public static final Parcelable.Creator<C0730m> CREATOR = new C0713H();

    /* renamed from: m, reason: collision with root package name */
    private final int f9690m;

    /* renamed from: n, reason: collision with root package name */
    private final int f9691n;

    /* renamed from: o, reason: collision with root package name */
    private final int f9692o;

    /* renamed from: p, reason: collision with root package name */
    private final long f9693p;

    /* renamed from: q, reason: collision with root package name */
    private final long f9694q;

    /* renamed from: r, reason: collision with root package name */
    private final String f9695r;

    /* renamed from: s, reason: collision with root package name */
    private final String f9696s;

    /* renamed from: t, reason: collision with root package name */
    private final int f9697t;

    /* renamed from: u, reason: collision with root package name */
    private final int f9698u;

    public C0730m(int i6, int i7, int i8, long j6, long j7, String str, String str2, int i9, int i10) {
        this.f9690m = i6;
        this.f9691n = i7;
        this.f9692o = i8;
        this.f9693p = j6;
        this.f9694q = j7;
        this.f9695r = str;
        this.f9696s = str2;
        this.f9697t = i9;
        this.f9698u = i10;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int i7 = this.f9690m;
        int iA = AbstractC1376b.a(parcel);
        AbstractC1376b.j(parcel, 1, i7);
        AbstractC1376b.j(parcel, 2, this.f9691n);
        AbstractC1376b.j(parcel, 3, this.f9692o);
        AbstractC1376b.n(parcel, 4, this.f9693p);
        AbstractC1376b.n(parcel, 5, this.f9694q);
        AbstractC1376b.q(parcel, 6, this.f9695r, false);
        AbstractC1376b.q(parcel, 7, this.f9696s, false);
        AbstractC1376b.j(parcel, 8, this.f9697t);
        AbstractC1376b.j(parcel, 9, this.f9698u);
        AbstractC1376b.b(parcel, iA);
    }
}
