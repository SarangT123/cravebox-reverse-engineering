package com.google.android.gms.internal.measurement;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.google.android.gms.internal.measurement.b3, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0923b3 extends V4 implements InterfaceC1085u5 {
    private static final C0923b3 zzf;
    private int zzb;
    private int zzd = 1;
    private InterfaceC0925b5 zze = V4.A();

    static {
        C0923b3 c0923b3 = new C0923b3();
        zzf = c0923b3;
        V4.s(C0923b3.class, c0923b3);
    }

    private C0923b3() {
    }

    public static Z2 E() {
        return (Z2) zzf.o();
    }

    @Override // com.google.android.gms.internal.measurement.V4
    protected final Object D(int i6, Object obj, Object obj2) {
        int i7 = i6 - 1;
        if (i7 == 0) {
            return (byte) 1;
        }
        if (i7 == 2) {
            return V4.t(zzf, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001᠌\u0000\u0002\u001b", new Object[]{"zzb", "zzd", C0914a3.f11835a, "zze", O2.class});
        }
        if (i7 == 3) {
            return new C0923b3();
        }
        byte[] bArr = null;
        if (i7 == 4) {
            return new Z2(bArr);
        }
        if (i7 == 5) {
            return zzf;
        }
        throw null;
    }

    final /* synthetic */ void G(O2 o22) {
        o22.getClass();
        InterfaceC0925b5 interfaceC0925b5 = this.zze;
        if (!interfaceC0925b5.a()) {
            this.zze = V4.B(interfaceC0925b5);
        }
        this.zze.add(o22);
    }
}
