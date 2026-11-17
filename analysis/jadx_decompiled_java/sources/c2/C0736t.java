package c2;

import android.os.Parcel;
import android.os.Parcelable;
import d2.AbstractC1375a;
import d2.AbstractC1376b;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: c2.t, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0736t extends AbstractC1375a {
    public static final Parcelable.Creator<C0736t> CREATOR = new C0740x();

    /* renamed from: m, reason: collision with root package name */
    private final int f9723m;

    /* renamed from: n, reason: collision with root package name */
    private List f9724n;

    public C0736t(int i6, List list) {
        this.f9723m = i6;
        this.f9724n = list;
    }

    public final int d() {
        return this.f9723m;
    }

    public final List e() {
        return this.f9724n;
    }

    public final void f(C0730m c0730m) {
        if (this.f9724n == null) {
            this.f9724n = new ArrayList();
        }
        this.f9724n.add(c0730m);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int iA = AbstractC1376b.a(parcel);
        AbstractC1376b.j(parcel, 1, this.f9723m);
        AbstractC1376b.t(parcel, 2, this.f9724n, false);
        AbstractC1376b.b(parcel, iA);
    }
}
