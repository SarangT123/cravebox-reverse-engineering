package w2;

import android.os.Parcel;
import o2.AbstractBinderC1745b;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: w2.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractBinderC2023e extends AbstractBinderC1745b implements InterfaceC2024f {
    public AbstractBinderC2023e() {
        super("com.google.android.gms.signin.internal.ISignInCallbacks");
    }

    @Override // o2.AbstractBinderC1745b
    protected final boolean e0(int i6, Parcel parcel, Parcel parcel2, int i7) {
        switch (i6) {
            case 3:
                o2.c.b(parcel);
                break;
            case 4:
                o2.c.b(parcel);
                break;
            case 5:
            default:
                return false;
            case 6:
                o2.c.b(parcel);
                break;
            case 7:
                o2.c.b(parcel);
                break;
            case 8:
                C2030l c2030l = (C2030l) o2.c.a(parcel, C2030l.CREATOR);
                o2.c.b(parcel);
                o(c2030l);
                break;
            case 9:
                o2.c.b(parcel);
                break;
        }
        parcel2.writeNoException();
        return true;
    }
}
