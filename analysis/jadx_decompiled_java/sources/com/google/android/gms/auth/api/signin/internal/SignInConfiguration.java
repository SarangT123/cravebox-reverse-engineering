package com.google.android.gms.auth.api.signin.internal;

import W1.b;
import W1.w;
import android.os.Parcel;
import android.os.Parcelable;
import c2.AbstractC0733p;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.internal.ReflectedParcelable;
import d2.AbstractC1375a;
import d2.AbstractC1376b;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class SignInConfiguration extends AbstractC1375a implements ReflectedParcelable {
    public static final Parcelable.Creator<SignInConfiguration> CREATOR = new w();

    /* renamed from: m, reason: collision with root package name */
    private final String f11296m;

    /* renamed from: n, reason: collision with root package name */
    private final GoogleSignInOptions f11297n;

    public SignInConfiguration(String str, GoogleSignInOptions googleSignInOptions) {
        this.f11296m = AbstractC0733p.f(str);
        this.f11297n = googleSignInOptions;
    }

    public final GoogleSignInOptions d() {
        return this.f11297n;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof SignInConfiguration)) {
            return false;
        }
        SignInConfiguration signInConfiguration = (SignInConfiguration) obj;
        if (this.f11296m.equals(signInConfiguration.f11296m)) {
            GoogleSignInOptions googleSignInOptions = this.f11297n;
            GoogleSignInOptions googleSignInOptions2 = signInConfiguration.f11297n;
            if (googleSignInOptions == null) {
                if (googleSignInOptions2 == null) {
                    return true;
                }
            } else if (googleSignInOptions.equals(googleSignInOptions2)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return new b().a(this.f11296m).a(this.f11297n).b();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        String str = this.f11296m;
        int iA = AbstractC1376b.a(parcel);
        AbstractC1376b.q(parcel, 2, str, false);
        AbstractC1376b.p(parcel, 5, this.f11297n, i6, false);
        AbstractC1376b.b(parcel, iA);
    }
}
