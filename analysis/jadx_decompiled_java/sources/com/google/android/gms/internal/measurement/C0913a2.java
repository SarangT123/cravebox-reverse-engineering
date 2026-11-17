package com.google.android.gms.internal.measurement;

import com.facebook.react.uimanager.events.PointerEventHelper;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.google.android.gms.internal.measurement.a2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0913a2 extends V4 implements InterfaceC1085u5 {
    private static final C0913a2 zzg;
    private int zzb;
    private String zzd = PointerEventHelper.POINTER_TYPE_UNKNOWN;
    private InterfaceC0925b5 zze = V4.A();
    private boolean zzf;

    static {
        C0913a2 c0913a2 = new C0913a2();
        zzg = c0913a2;
        V4.s(C0913a2.class, c0913a2);
    }

    private C0913a2() {
    }

    @Override // com.google.android.gms.internal.measurement.V4
    protected final Object D(int i6, Object obj, Object obj2) {
        int i7 = i6 - 1;
        if (i7 == 0) {
            return (byte) 1;
        }
        if (i7 == 2) {
            return V4.t(zzg, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001ဈ\u0000\u0002\u001b\u0003ဇ\u0001", new Object[]{"zzb", "zzd", "zze", C1003k2.class, "zzf"});
        }
        if (i7 == 3) {
            return new C0913a2();
        }
        byte[] bArr = null;
        if (i7 == 4) {
            return new Z1(bArr);
        }
        if (i7 == 5) {
            return zzg;
        }
        throw null;
    }

    public final String E() {
        return this.zzd;
    }
}
