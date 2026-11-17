package com.google.android.gms.internal.measurement;

import com.facebook.react.uimanager.events.PointerEventHelper;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.google.android.gms.internal.measurement.c2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0931c2 extends V4 implements InterfaceC1085u5 {
    private static final C0931c2 zzh;
    private int zzb;
    private String zzd = PointerEventHelper.POINTER_TYPE_UNKNOWN;
    private boolean zze;
    private boolean zzf;
    private int zzg;

    static {
        C0931c2 c0931c2 = new C0931c2();
        zzh = c0931c2;
        V4.s(C0931c2.class, c0931c2);
    }

    private C0931c2() {
    }

    @Override // com.google.android.gms.internal.measurement.V4
    protected final Object D(int i6, Object obj, Object obj2) {
        int i7 = i6 - 1;
        if (i7 == 0) {
            return (byte) 1;
        }
        if (i7 == 2) {
            return V4.t(zzh, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဇ\u0001\u0003ဇ\u0002\u0004င\u0003", new Object[]{"zzb", "zzd", "zze", "zzf", "zzg"});
        }
        if (i7 == 3) {
            return new C0931c2();
        }
        byte[] bArr = null;
        if (i7 == 4) {
            return new C0922b2(bArr);
        }
        if (i7 == 5) {
            return zzh;
        }
        throw null;
    }

    public final String E() {
        return this.zzd;
    }

    public final boolean G() {
        return (this.zzb & 2) != 0;
    }

    public final boolean H() {
        return this.zze;
    }

    public final boolean I() {
        return (this.zzb & 4) != 0;
    }

    public final boolean J() {
        return this.zzf;
    }

    public final boolean K() {
        return (this.zzb & 8) != 0;
    }

    public final int L() {
        return this.zzg;
    }

    final /* synthetic */ void M(String str) {
        str.getClass();
        this.zzb |= 1;
        this.zzd = str;
    }
}
