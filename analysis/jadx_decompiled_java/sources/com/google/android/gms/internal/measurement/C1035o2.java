package com.google.android.gms.internal.measurement;

import com.facebook.react.uimanager.events.PointerEventHelper;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.google.android.gms.internal.measurement.o2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1035o2 extends V4 implements InterfaceC1085u5 {
    private static final C1035o2 zzi;
    private int zzb;
    private int zzg;
    private String zzd = PointerEventHelper.POINTER_TYPE_UNKNOWN;
    private String zze = PointerEventHelper.POINTER_TYPE_UNKNOWN;
    private String zzf = PointerEventHelper.POINTER_TYPE_UNKNOWN;
    private String zzh = PointerEventHelper.POINTER_TYPE_UNKNOWN;

    static {
        C1035o2 c1035o2 = new C1035o2();
        zzi = c1035o2;
        V4.s(C1035o2.class, c1035o2);
    }

    private C1035o2() {
    }

    public static C1035o2 J() {
        return zzi;
    }

    @Override // com.google.android.gms.internal.measurement.V4
    protected final Object D(int i6, Object obj, Object obj2) {
        int i7 = i6 - 1;
        if (i7 == 0) {
            return (byte) 1;
        }
        if (i7 == 2) {
            return V4.t(zzi, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004င\u0003\u0005ဈ\u0004", new Object[]{"zzb", "zzd", "zze", "zzf", "zzg", "zzh"});
        }
        if (i7 == 3) {
            return new C1035o2();
        }
        byte[] bArr = null;
        if (i7 == 4) {
            return new C1027n2(bArr);
        }
        if (i7 == 5) {
            return zzi;
        }
        throw null;
    }

    public final String E() {
        return this.zzd;
    }

    public final String G() {
        return this.zze;
    }

    public final int H() {
        return this.zzg;
    }

    public final String I() {
        return this.zzh;
    }
}
