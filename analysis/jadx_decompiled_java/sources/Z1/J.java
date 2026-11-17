package Z1;

import android.content.Context;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import d2.AbstractC1375a;
import d2.AbstractC1376b;
import j2.BinderC1597b;
import j2.InterfaceC1596a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class J extends AbstractC1375a {
    public static final Parcelable.Creator<J> CREATOR = new K();

    /* renamed from: m, reason: collision with root package name */
    private final String f5993m;

    /* renamed from: n, reason: collision with root package name */
    private final boolean f5994n;

    /* renamed from: o, reason: collision with root package name */
    private final boolean f5995o;

    /* renamed from: p, reason: collision with root package name */
    private final Context f5996p;

    /* renamed from: q, reason: collision with root package name */
    private final boolean f5997q;

    /* renamed from: r, reason: collision with root package name */
    private final boolean f5998r;

    /* renamed from: s, reason: collision with root package name */
    private final boolean f5999s;

    J(String str, boolean z6, boolean z7, IBinder iBinder, boolean z8, boolean z9, boolean z10) {
        this.f5993m = str;
        this.f5994n = z6;
        this.f5995o = z7;
        this.f5996p = (Context) BinderC1597b.h(InterfaceC1596a.AbstractBinderC0234a.g(iBinder));
        this.f5997q = z8;
        this.f5998r = z9;
        this.f5999s = z10;
    }

    /* JADX WARN: Type inference failed for: r5v5, types: [android.os.IBinder, j2.a] */
    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        String str = this.f5993m;
        int iA = AbstractC1376b.a(parcel);
        AbstractC1376b.q(parcel, 1, str, false);
        AbstractC1376b.c(parcel, 2, this.f5994n);
        AbstractC1376b.c(parcel, 3, this.f5995o);
        AbstractC1376b.i(parcel, 4, BinderC1597b.e0(this.f5996p), false);
        AbstractC1376b.c(parcel, 5, this.f5997q);
        AbstractC1376b.c(parcel, 6, this.f5998r);
        AbstractC1376b.c(parcel, 8, this.f5999s);
        AbstractC1376b.b(parcel, iA);
    }
}
