package com.google.android.gms.internal.measurement;

import java.util.List;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.google.android.gms.internal.measurement.w3, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1099w3 extends V4 implements InterfaceC1085u5 {
    private static final C1099w3 zzf;
    private int zzb;
    private InterfaceC0925b5 zzd = V4.A();
    private C1059r3 zze;

    static {
        C1099w3 c1099w3 = new C1099w3();
        zzf = c1099w3;
        V4.s(C1099w3.class, c1099w3);
    }

    private C1099w3() {
    }

    @Override // com.google.android.gms.internal.measurement.V4
    protected final Object D(int i6, Object obj, Object obj2) {
        int i7 = i6 - 1;
        if (i7 == 0) {
            return (byte) 1;
        }
        if (i7 == 2) {
            return V4.t(zzf, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u001b\u0002ဉ\u0000", new Object[]{"zzb", "zzd", A3.class, "zze"});
        }
        if (i7 == 3) {
            return new C1099w3();
        }
        byte[] bArr = null;
        if (i7 == 4) {
            return new C1083u3(bArr);
        }
        if (i7 == 5) {
            return zzf;
        }
        throw null;
    }

    public final List E() {
        return this.zzd;
    }

    public final C1059r3 G() {
        C1059r3 c1059r3 = this.zze;
        return c1059r3 == null ? C1059r3.H() : c1059r3;
    }
}
