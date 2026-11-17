package com.google.android.gms.internal.measurement;

import com.facebook.react.uimanager.events.PointerEventHelper;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class F1 extends V4 implements InterfaceC1085u5 {
    private static final F1 zzj;
    private int zzb;
    private int zzd;
    private String zze = PointerEventHelper.POINTER_TYPE_UNKNOWN;
    private C1121z1 zzf;
    private boolean zzg;
    private boolean zzh;
    private boolean zzi;

    static {
        F1 f12 = new F1();
        zzj = f12;
        V4.s(F1.class, f12);
    }

    private F1() {
    }

    public static E1 N() {
        return (E1) zzj.o();
    }

    @Override // com.google.android.gms.internal.measurement.V4
    protected final Object D(int i6, Object obj, Object obj2) {
        int i7 = i6 - 1;
        if (i7 == 0) {
            return (byte) 1;
        }
        if (i7 == 2) {
            return V4.t(zzj, "\u0004\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001င\u0000\u0002ဈ\u0001\u0003ဉ\u0002\u0004ဇ\u0003\u0005ဇ\u0004\u0006ဇ\u0005", new Object[]{"zzb", "zzd", "zze", "zzf", "zzg", "zzh", "zzi"});
        }
        if (i7 == 3) {
            return new F1();
        }
        byte[] bArr = null;
        if (i7 == 4) {
            return new E1(bArr);
        }
        if (i7 == 5) {
            return zzj;
        }
        throw null;
    }

    public final boolean E() {
        return (this.zzb & 1) != 0;
    }

    public final int G() {
        return this.zzd;
    }

    public final String H() {
        return this.zze;
    }

    public final C1121z1 I() {
        C1121z1 c1121z1 = this.zzf;
        return c1121z1 == null ? C1121z1.N() : c1121z1;
    }

    public final boolean J() {
        return this.zzg;
    }

    public final boolean K() {
        return this.zzh;
    }

    public final boolean L() {
        return (this.zzb & 32) != 0;
    }

    public final boolean M() {
        return this.zzi;
    }

    final /* synthetic */ void O(String str) {
        this.zzb |= 2;
        this.zze = str;
    }
}
