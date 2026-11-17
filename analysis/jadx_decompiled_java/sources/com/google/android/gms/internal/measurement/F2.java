package com.google.android.gms.internal.measurement;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class F2 extends V4 implements InterfaceC1085u5 {
    private static final F2 zzf;
    private int zzb;
    private int zzd;
    private int zze;

    static {
        F2 f22 = new F2();
        zzf = f22;
        V4.s(F2.class, f22);
    }

    private F2() {
    }

    public static E2 E() {
        return (E2) zzf.o();
    }

    @Override // com.google.android.gms.internal.measurement.V4
    protected final Object D(int i6, Object obj, Object obj2) {
        int i7 = i6 - 1;
        if (i7 == 0) {
            return (byte) 1;
        }
        if (i7 == 2) {
            return V4.t(zzf, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001", new Object[]{"zzb", "zzd", C2.f11450a, "zze", G2.f11491a});
        }
        if (i7 == 3) {
            return new F2();
        }
        byte[] bArr = null;
        if (i7 == 4) {
            return new E2(bArr);
        }
        if (i7 == 5) {
            return zzf;
        }
        throw null;
    }

    public final int H() {
        int iA = D2.a(this.zzd);
        if (iA == 0) {
            return 1;
        }
        return iA;
    }

    public final int I() {
        int iA = H2.a(this.zze);
        if (iA == 0) {
            return 1;
        }
        return iA;
    }

    final /* synthetic */ void J(int i6) {
        this.zzd = i6 - 1;
        this.zzb |= 1;
    }

    final /* synthetic */ void K(int i6) {
        this.zze = i6 - 1;
        this.zzb |= 2;
    }
}
