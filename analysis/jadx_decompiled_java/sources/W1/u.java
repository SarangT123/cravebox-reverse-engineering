package W1;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import n2.AbstractC1723a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class u extends AbstractC1723a implements IInterface {
    u(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.auth.api.signin.internal.ISignInService");
    }

    public final void e0(t tVar, GoogleSignInOptions googleSignInOptions) {
        Parcel parcelA = a();
        n2.e.c(parcelA, tVar);
        n2.e.b(parcelA, googleSignInOptions);
        g(103, parcelA);
    }

    public final void h(t tVar, GoogleSignInOptions googleSignInOptions) {
        Parcel parcelA = a();
        n2.e.c(parcelA, tVar);
        n2.e.b(parcelA, googleSignInOptions);
        g(102, parcelA);
    }
}
