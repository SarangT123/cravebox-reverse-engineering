package com.google.android.gms.internal.measurement;

import com.facebook.react.uimanager.events.PointerEventHelper;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.google.android.gms.internal.measurement.m2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1019m2 extends V4 implements InterfaceC1085u5 {
    private static final C1019m2 zzf;
    private int zzb;
    private String zzd = PointerEventHelper.POINTER_TYPE_UNKNOWN;
    private String zze = PointerEventHelper.POINTER_TYPE_UNKNOWN;

    static {
        C1019m2 c1019m2 = new C1019m2();
        zzf = c1019m2;
        V4.s(C1019m2.class, c1019m2);
    }

    private C1019m2() {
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
            return new C1019m2();
        }
        byte[] bArr = null;
        if (i7 == 4) {
            return new C1011l2(bArr);
        }
        if (i7 == 5) {
            return zzf;
        }
        throw null;
    }

    public final String E() {
        return this.zzd;
    }

    public final String G() {
        return this.zze;
    }
}
