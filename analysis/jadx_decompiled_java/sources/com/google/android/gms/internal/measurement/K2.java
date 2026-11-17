package com.google.android.gms.internal.measurement;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class K2 extends V4 implements InterfaceC1085u5 {
    private static final K2 zzf;
    private int zzb;
    private int zzd;
    private long zze;

    static {
        K2 k22 = new K2();
        zzf = k22;
        V4.s(K2.class, k22);
    }

    private K2() {
    }

    public static J2 J() {
        return (J2) zzf.o();
    }

    @Override // com.google.android.gms.internal.measurement.V4
    protected final Object D(int i6, Object obj, Object obj2) {
        int i7 = i6 - 1;
        if (i7 == 0) {
            return (byte) 1;
        }
        if (i7 == 2) {
            return V4.t(zzf, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001င\u0000\u0002ဂ\u0001", new Object[]{"zzb", "zzd", "zze"});
        }
        if (i7 == 3) {
            return new K2();
        }
        byte[] bArr = null;
        if (i7 == 4) {
            return new J2(bArr);
        }
        if (i7 == 5) {
            return zzf;
        }
        throw null;
    }

    public final boolean E() {
        return (this.zzb & 1) != 0;
    }

    public final int G() {
        return this.zzd;
    }

    public final boolean H() {
        return (this.zzb & 2) != 0;
    }

    public final long I() {
        return this.zze;
    }

    final /* synthetic */ void K(int i6) {
        this.zzb |= 1;
        this.zzd = i6;
    }

    final /* synthetic */ void L(long j6) {
        this.zzb |= 2;
        this.zze = j6;
    }
}
