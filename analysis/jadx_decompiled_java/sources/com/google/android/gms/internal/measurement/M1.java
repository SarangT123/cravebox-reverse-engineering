package com.google.android.gms.internal.measurement;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class M1 extends V4 implements InterfaceC1085u5 {
    private static final M1 zzg;
    private int zzb;
    private int zzd;
    private int zze;
    private int zzf;

    static {
        M1 m12 = new M1();
        zzg = m12;
        V4.s(M1.class, m12);
    }

    private M1() {
    }

    @Override // com.google.android.gms.internal.measurement.V4
    protected final Object D(int i6, Object obj, Object obj2) {
        int i7 = i6 - 1;
        if (i7 == 0) {
            return (byte) 1;
        }
        if (i7 == 2) {
            return V4.t(zzg, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001\u0003᠌\u0002", new Object[]{"zzb", "zzd", R1.f11731a, "zze", P1.f11662a, "zzf", W1.f11774a});
        }
        if (i7 == 3) {
            return new M1();
        }
        byte[] bArr = null;
        if (i7 == 4) {
            return new L1(bArr);
        }
        if (i7 == 5) {
            return zzg;
        }
        throw null;
    }

    public final int G() {
        int iA = T1.a(this.zzd);
        if (iA == 0) {
            return 1;
        }
        return iA;
    }

    public final int H() {
        int iA = Q1.a(this.zze);
        if (iA == 0) {
            return 1;
        }
        return iA;
    }

    public final int I() {
        int iA = X1.a(this.zzf);
        if (iA == 0) {
            return 1;
        }
        return iA;
    }
}
