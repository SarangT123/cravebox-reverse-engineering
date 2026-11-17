package com.google.android.gms.auth.api.signin;

import android.os.Parcel;
import android.os.Parcelable;
import c2.AbstractC0733p;
import com.google.android.gms.common.internal.ReflectedParcelable;
import d2.AbstractC1375a;
import d2.AbstractC1376b;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class SignInAccount extends AbstractC1375a implements ReflectedParcelable {
    public static final Parcelable.Creator<SignInAccount> CREATOR = new g();

    /* renamed from: m, reason: collision with root package name */
    final String f11291m;

    /* renamed from: n, reason: collision with root package name */
    private final GoogleSignInAccount f11292n;

    /* renamed from: o, reason: collision with root package name */
    final String f11293o;

    SignInAccount(String str, GoogleSignInAccount googleSignInAccount, String str2) {
        this.f11292n = googleSignInAccount;
        this.f11291m = AbstractC0733p.g(str, "8.3 and 8.4 SDKs require non-null email");
        this.f11293o = AbstractC0733p.g(str2, "8.3 and 8.4 SDKs require non-null userId");
    }

    public final GoogleSignInAccount d() {
        return this.f11292n;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        String str = this.f11291m;
        int iA = AbstractC1376b.a(parcel);
        AbstractC1376b.q(parcel, 4, str, false);
        AbstractC1376b.p(parcel, 7, this.f11292n, i6, false);
        AbstractC1376b.q(parcel, 8, this.f11293o, false);
        AbstractC1376b.b(parcel, iA);
    }
}
