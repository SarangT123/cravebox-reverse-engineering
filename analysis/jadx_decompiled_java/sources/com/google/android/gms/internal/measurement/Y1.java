package com.google.android.gms.internal.measurement;

import java.util.List;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class Y1 extends V4 implements InterfaceC1085u5 {
    private static final Y1 zzi;
    private int zzb;
    private boolean zzg;
    private InterfaceC0925b5 zzd = V4.A();
    private InterfaceC0925b5 zze = V4.A();
    private InterfaceC0925b5 zzf = V4.A();
    private InterfaceC0925b5 zzh = V4.A();

    static {
        Y1 y12 = new Y1();
        zzi = y12;
        V4.s(Y1.class, y12);
    }

    private Y1() {
    }

    public static Y1 L() {
        return zzi;
    }

    @Override // com.google.android.gms.internal.measurement.V4
    protected final Object D(int i6, Object obj, Object obj2) {
        int i7 = i6 - 1;
        if (i7 == 0) {
            return (byte) 1;
        }
        if (i7 == 2) {
            return V4.t(zzi, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0004\u0000\u0001\u001b\u0002\u001b\u0003\u001b\u0004ဇ\u0000\u0005\u001b", new Object[]{"zzb", "zzd", M1.class, "zze", O1.class, "zzf", V1.class, "zzg", "zzh", M1.class});
        }
        if (i7 == 3) {
            return new Y1();
        }
        byte[] bArr = null;
        if (i7 == 4) {
            return new K1(bArr);
        }
        if (i7 == 5) {
            return zzi;
        }
        throw null;
    }

    public final List E() {
        return this.zzd;
    }

    public final List G() {
        return this.zze;
    }

    public final List H() {
        return this.zzf;
    }

    public final boolean I() {
        return (this.zzb & 1) != 0;
    }

    public final boolean J() {
        return this.zzg;
    }

    public final List K() {
        return this.zzh;
    }
}
