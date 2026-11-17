package c2;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import d2.AbstractC1375a;
import d2.AbstractC1376b;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class M extends AbstractC1375a {
    public static final Parcelable.Creator<M> CREATOR = new N();

    /* renamed from: m, reason: collision with root package name */
    final int f9564m;

    /* renamed from: n, reason: collision with root package name */
    private final Account f9565n;

    /* renamed from: o, reason: collision with root package name */
    private final int f9566o;

    /* renamed from: p, reason: collision with root package name */
    private final GoogleSignInAccount f9567p;

    M(int i6, Account account, int i7, GoogleSignInAccount googleSignInAccount) {
        this.f9564m = i6;
        this.f9565n = account;
        this.f9566o = i7;
        this.f9567p = googleSignInAccount;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int i7 = this.f9564m;
        int iA = AbstractC1376b.a(parcel);
        AbstractC1376b.j(parcel, 1, i7);
        AbstractC1376b.p(parcel, 2, this.f9565n, i6, false);
        AbstractC1376b.j(parcel, 3, this.f9566o);
        AbstractC1376b.p(parcel, 4, this.f9567p, i6, false);
        AbstractC1376b.b(parcel, iA);
    }

    public M(Account account, int i6, GoogleSignInAccount googleSignInAccount) {
        this(2, account, i6, googleSignInAccount);
    }
}
