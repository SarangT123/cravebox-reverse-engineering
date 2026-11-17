package W1;

import android.os.Parcel;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class s extends n2.c implements t {
    public s() {
        super("com.google.android.gms.auth.api.signin.internal.ISignInCallbacks");
    }

    @Override // n2.c
    protected final boolean a(int i6, Parcel parcel, Parcel parcel2, int i7) {
        switch (i6) {
            case 101:
                GoogleSignInAccount googleSignInAccount = (GoogleSignInAccount) n2.e.a(parcel, GoogleSignInAccount.CREATOR);
                Status status = (Status) n2.e.a(parcel, Status.CREATOR);
                n2.e.d(parcel);
                v(googleSignInAccount, status);
                break;
            case 102:
                Status status2 = (Status) n2.e.a(parcel, Status.CREATOR);
                n2.e.d(parcel);
                N(status2);
                break;
            case 103:
                Status status3 = (Status) n2.e.a(parcel, Status.CREATOR);
                n2.e.d(parcel);
                T(status3);
                break;
            default:
                return false;
        }
        parcel2.writeNoException();
        return true;
    }
}
