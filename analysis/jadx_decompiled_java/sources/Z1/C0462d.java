package Z1;

import android.os.Parcel;
import android.os.Parcelable;
import c2.AbstractC0731n;
import com.facebook.react.devsupport.StackTraceHelper;
import d2.AbstractC1375a;
import d2.AbstractC1376b;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: Z1.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0462d extends AbstractC1375a {
    public static final Parcelable.Creator<C0462d> CREATOR = new v();

    /* renamed from: m, reason: collision with root package name */
    private final String f6032m;

    /* renamed from: n, reason: collision with root package name */
    private final int f6033n;

    /* renamed from: o, reason: collision with root package name */
    private final long f6034o;

    /* renamed from: p, reason: collision with root package name */
    private final boolean f6035p;

    public C0462d(String str, int i6, long j6, boolean z6) {
        this.f6032m = str;
        this.f6033n = i6;
        this.f6034o = j6;
        this.f6035p = z6;
    }

    public boolean d() {
        return this.f6035p;
    }

    public String e() {
        return this.f6032m;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C0462d) {
            C0462d c0462d = (C0462d) obj;
            if (AbstractC0731n.a(e(), c0462d.e()) && f() == c0462d.f() && d() == c0462d.d()) {
                return true;
            }
        }
        return false;
    }

    public long f() {
        long j6 = this.f6034o;
        return j6 == -1 ? this.f6033n : j6;
    }

    public final int hashCode() {
        return AbstractC0731n.b(e(), Long.valueOf(f()), Boolean.valueOf(d()));
    }

    public final String toString() {
        AbstractC0731n.a aVarC = AbstractC0731n.c(this);
        aVarC.a(StackTraceHelper.NAME_KEY, e());
        aVarC.a("version", Long.valueOf(f()));
        aVarC.a("is_fully_rolled_out", Boolean.valueOf(d()));
        return aVarC.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int iA = AbstractC1376b.a(parcel);
        AbstractC1376b.q(parcel, 1, e(), false);
        AbstractC1376b.j(parcel, 2, this.f6033n);
        AbstractC1376b.n(parcel, 3, f());
        AbstractC1376b.c(parcel, 4, d());
        AbstractC1376b.b(parcel, iA);
    }

    public C0462d(String str, long j6) {
        this(str, -1, j6, false);
    }
}
