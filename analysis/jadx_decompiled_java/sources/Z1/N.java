package Z1;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.util.Log;
import c2.r0;
import d2.AbstractC1375a;
import d2.AbstractC1376b;
import j2.BinderC1597b;
import j2.InterfaceC1596a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class N extends AbstractC1375a {
    public static final Parcelable.Creator<N> CREATOR = new O();

    /* renamed from: m, reason: collision with root package name */
    private final String f6005m;

    /* renamed from: n, reason: collision with root package name */
    private final D f6006n;

    /* renamed from: o, reason: collision with root package name */
    private final boolean f6007o;

    /* renamed from: p, reason: collision with root package name */
    private final boolean f6008p;

    N(String str, D d6, boolean z6, boolean z7) {
        this.f6005m = str;
        this.f6006n = d6;
        this.f6007o = z6;
        this.f6008p = z7;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        String str = this.f6005m;
        int iA = AbstractC1376b.a(parcel);
        AbstractC1376b.q(parcel, 1, str, false);
        D d6 = this.f6006n;
        if (d6 == null) {
            Log.w("GoogleCertificatesQuery", "certificate binder is null");
            d6 = null;
        }
        AbstractC1376b.i(parcel, 2, d6, false);
        AbstractC1376b.c(parcel, 3, this.f6007o);
        AbstractC1376b.c(parcel, 4, this.f6008p);
        AbstractC1376b.b(parcel, iA);
    }

    N(String str, IBinder iBinder, boolean z6, boolean z7) {
        this.f6005m = str;
        E e6 = null;
        if (iBinder != null) {
            try {
                InterfaceC1596a interfaceC1596aD = r0.g(iBinder).d();
                byte[] bArr = interfaceC1596aD == null ? null : (byte[]) BinderC1597b.h(interfaceC1596aD);
                if (bArr != null) {
                    e6 = new E(bArr);
                } else {
                    Log.e("GoogleCertificatesQuery", "Could not unwrap certificate");
                }
            } catch (RemoteException e7) {
                Log.e("GoogleCertificatesQuery", "Could not unwrap certificate", e7);
            }
        }
        this.f6006n = e6;
        this.f6007o = z6;
        this.f6008p = z7;
    }
}
