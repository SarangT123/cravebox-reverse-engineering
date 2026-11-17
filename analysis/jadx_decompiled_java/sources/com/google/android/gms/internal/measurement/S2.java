package com.google.android.gms.internal.measurement;

import com.facebook.react.uimanager.events.PointerEventHelper;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class S2 extends V4 implements InterfaceC1085u5 {
    private static final S2 zzg;
    private int zzb;
    private String zzd = PointerEventHelper.POINTER_TYPE_UNKNOWN;
    private String zze = PointerEventHelper.POINTER_TYPE_UNKNOWN;
    private C1098w2 zzf;

    static {
        S2 s22 = new S2();
        zzg = s22;
        V4.s(S2.class, s22);
    }

    private S2() {
    }

    @Override // com.google.android.gms.internal.measurement.V4
    protected final Object D(int i6, Object obj, Object obj2) {
        int i7 = i6 - 1;
        if (i7 == 0) {
            return (byte) 1;
        }
        if (i7 == 2) {
            return V4.t(zzg, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဉ\u0002", new Object[]{"zzb", "zzd", "zze", "zzf"});
        }
        if (i7 == 3) {
            return new S2();
        }
        byte[] bArr = null;
        if (i7 == 4) {
            return new R2(bArr);
        }
        if (i7 == 5) {
            return zzg;
        }
        throw null;
    }
}
