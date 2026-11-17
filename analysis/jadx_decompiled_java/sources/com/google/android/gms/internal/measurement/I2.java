package com.google.android.gms.internal.measurement;

import java.util.List;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class I2 extends V4 implements InterfaceC1085u5 {
    private static final I2 zzd;
    private InterfaceC0925b5 zzb = V4.A();

    static {
        I2 i22 = new I2();
        zzd = i22;
        V4.s(I2.class, i22);
    }

    private I2() {
    }

    public static B2 G() {
        return (B2) zzd.o();
    }

    public static I2 H() {
        return zzd;
    }

    @Override // com.google.android.gms.internal.measurement.V4
    protected final Object D(int i6, Object obj, Object obj2) {
        int i7 = i6 - 1;
        if (i7 == 0) {
            return (byte) 1;
        }
        if (i7 == 2) {
            return V4.t(zzd, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzb", F2.class});
        }
        if (i7 == 3) {
            return new I2();
        }
        byte[] bArr = null;
        if (i7 == 4) {
            return new B2(bArr);
        }
        if (i7 == 5) {
            return zzd;
        }
        throw null;
    }

    public final List E() {
        return this.zzb;
    }

    final /* synthetic */ void I(Iterable iterable) {
        InterfaceC0925b5 interfaceC0925b5 = this.zzb;
        if (!interfaceC0925b5.a()) {
            this.zzb = V4.B(interfaceC0925b5);
        }
        AbstractC1029n4.g(iterable, this.zzb);
    }
}
