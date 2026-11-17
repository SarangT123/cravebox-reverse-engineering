package com.google.android.gms.internal.measurement;

import java.io.IOException;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class T4 extends AbstractC1021m4 {

    /* renamed from: m, reason: collision with root package name */
    private final V4 f11750m;

    /* renamed from: n, reason: collision with root package name */
    protected V4 f11751n;

    protected T4(V4 v42) {
        this.f11750m = v42;
        if (v42.j()) {
            throw new IllegalArgumentException("Default instance must be immutable.");
        }
        this.f11751n = v42.l();
    }

    private static void k(Object obj, Object obj2) {
        B5.a().b(obj.getClass()).c(obj, obj2);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1021m4
    public final /* bridge */ /* synthetic */ AbstractC1021m4 g(byte[] bArr, int i6, int i7) throws zzmr {
        J4 j42 = J4.f11528c;
        int i8 = B5.f11443d;
        r(bArr, 0, i7, J4.f11528c);
        return this;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1021m4
    public final /* bridge */ /* synthetic */ AbstractC1021m4 h(byte[] bArr, int i6, int i7, J4 j42) throws zzmr {
        r(bArr, 0, i7, j42);
        return this;
    }

    protected final void l() {
        if (this.f11751n.j()) {
            return;
        }
        m();
    }

    protected void m() {
        V4 v4L = this.f11750m.l();
        k(v4L, this.f11751n);
        this.f11751n = v4L;
    }

    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    public final T4 clone() {
        T4 t42 = (T4) this.f11750m.D(5, null, null);
        t42.f11751n = y();
        return t42;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1069s5
    /* renamed from: o, reason: merged with bridge method [inline-methods] */
    public V4 y() {
        if (!this.f11751n.j()) {
            return this.f11751n;
        }
        this.f11751n.n();
        return this.f11751n;
    }

    public final V4 p() {
        V4 v4Y = y();
        if (v4Y.i()) {
            return v4Y;
        }
        throw new zzoh(v4Y);
    }

    public final T4 q(V4 v42) {
        if (!this.f11750m.equals(v42)) {
            if (!this.f11751n.j()) {
                m();
            }
            k(this.f11751n, v42);
        }
        return this;
    }

    public final T4 r(byte[] bArr, int i6, int i7, J4 j42) throws zzmr {
        if (!this.f11751n.j()) {
            m();
        }
        try {
            B5.a().b(this.f11751n.getClass()).g(this.f11751n, bArr, 0, i7, new C1053q4(j42));
            return this;
        } catch (zzmr e6) {
            throw e6;
        } catch (IOException e7) {
            throw new RuntimeException("Reading from byte array should not throw IOException.", e7);
        } catch (IndexOutOfBoundsException unused) {
            throw new zzmr("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
    }
}
