package w2;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import d2.AbstractC1375a;
import d2.AbstractC1376b;
import java.util.List;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: w2.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2026h extends AbstractC1375a implements a2.e {
    public static final Parcelable.Creator<C2026h> CREATOR = new C2027i();

    /* renamed from: m, reason: collision with root package name */
    private final List f17656m;

    /* renamed from: n, reason: collision with root package name */
    private final String f17657n;

    public C2026h(List list, String str) {
        this.f17656m = list;
        this.f17657n = str;
    }

    @Override // a2.e
    public final Status c() {
        return this.f17657n != null ? Status.f11338r : Status.f11342v;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        List list = this.f17656m;
        int iA = AbstractC1376b.a(parcel);
        AbstractC1376b.r(parcel, 1, list, false);
        AbstractC1376b.q(parcel, 2, this.f17657n, false);
        AbstractC1376b.b(parcel, iA);
    }
}
