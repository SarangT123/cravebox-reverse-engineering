package Z1;

import android.os.RemoteException;
import android.util.Log;
import c2.AbstractC0733p;
import c2.r0;
import c2.s0;
import j2.BinderC1597b;
import j2.InterfaceC1596a;
import java.io.UnsupportedEncodingException;
import java.util.Arrays;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
abstract class D extends r0 {

    /* renamed from: a, reason: collision with root package name */
    private final int f5974a;

    protected D(byte[] bArr) {
        AbstractC0733p.a(bArr.length == 25);
        this.f5974a = Arrays.hashCode(bArr);
    }

    protected static byte[] e0(String str) {
        try {
            return str.getBytes("ISO-8859-1");
        } catch (UnsupportedEncodingException e6) {
            throw new AssertionError(e6);
        }
    }

    @Override // c2.s0
    public final InterfaceC1596a d() {
        return BinderC1597b.e0(h());
    }

    @Override // c2.s0
    public final int e() {
        return this.f5974a;
    }

    public final boolean equals(Object obj) {
        InterfaceC1596a interfaceC1596aD;
        if (!(obj instanceof s0)) {
            return false;
        }
        try {
            s0 s0Var = (s0) obj;
            if (s0Var.e() == this.f5974a && (interfaceC1596aD = s0Var.d()) != null) {
                return Arrays.equals(h(), (byte[]) BinderC1597b.h(interfaceC1596aD));
            }
            return false;
        } catch (RemoteException e6) {
            Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e6);
            return false;
        }
    }

    abstract byte[] h();

    public final int hashCode() {
        return this.f5974a;
    }
}
