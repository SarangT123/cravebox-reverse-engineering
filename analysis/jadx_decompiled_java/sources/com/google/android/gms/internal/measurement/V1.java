package com.google.android.gms.internal.measurement;

import com.facebook.react.uimanager.events.PointerEventHelper;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class V1 extends V4 implements InterfaceC1085u5 {
    private static final V1 zzf;
    private int zzb;
    private String zzd = PointerEventHelper.POINTER_TYPE_UNKNOWN;
    private String zze = PointerEventHelper.POINTER_TYPE_UNKNOWN;

    static {
        V1 v12 = new V1();
        zzf = v12;
        V4.s(V1.class, v12);
    }

    private V1() {
    }

    @Override // com.google.android.gms.internal.measurement.V4
    protected final Object D(int i6, Object obj, Object obj2) {
        int i7 = i6 - 1;
        if (i7 == 0) {
            return (byte) 1;
        }
        if (i7 == 2) {
            return V4.t(zzf, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zzb", "zzd", "zze"});
        }
        if (i7 == 3) {
            return new V1();
        }
        byte[] bArr = null;
        if (i7 == 4) {
            return new U1(bArr);
        }
        if (i7 == 5) {
            return zzf;
        }
        throw null;
    }

    public final String E() {
        return this.zzd;
    }
}
