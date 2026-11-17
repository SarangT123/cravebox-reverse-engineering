package com.google.android.gms.internal.measurement;

import com.facebook.react.uimanager.events.PointerEventHelper;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.google.android.gms.internal.measurement.z1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1121z1 extends V4 implements InterfaceC1085u5 {
    private static final C1121z1 zzh;
    private int zzb;
    private J1 zzd;
    private D1 zze;
    private boolean zzf;
    private String zzg = PointerEventHelper.POINTER_TYPE_UNKNOWN;

    static {
        C1121z1 c1121z1 = new C1121z1();
        zzh = c1121z1;
        V4.s(C1121z1.class, c1121z1);
    }

    private C1121z1() {
    }

    public static C1121z1 N() {
        return zzh;
    }

    @Override // com.google.android.gms.internal.measurement.V4
    protected final Object D(int i6, Object obj, Object obj2) {
        int i7 = i6 - 1;
        if (i7 == 0) {
            return (byte) 1;
        }
        if (i7 == 2) {
            return V4.t(zzh, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဇ\u0002\u0004ဈ\u0003", new Object[]{"zzb", "zzd", "zze", "zzf", "zzg"});
        }
        if (i7 == 3) {
            return new C1121z1();
        }
        byte[] bArr = null;
        if (i7 == 4) {
            return new C1113y1(bArr);
        }
        if (i7 == 5) {
            return zzh;
        }
        throw null;
    }

    public final boolean E() {
        return (this.zzb & 1) != 0;
    }

    public final J1 G() {
        J1 j12 = this.zzd;
        return j12 == null ? J1.M() : j12;
    }

    public final boolean H() {
        return (this.zzb & 2) != 0;
    }

    public final D1 I() {
        D1 d12 = this.zze;
        return d12 == null ? D1.O() : d12;
    }

    public final boolean J() {
        return (this.zzb & 4) != 0;
    }

    public final boolean K() {
        return this.zzf;
    }

    public final boolean L() {
        return (this.zzb & 8) != 0;
    }

    public final String M() {
        return this.zzg;
    }

    final /* synthetic */ void O(String str) {
        this.zzb |= 8;
        this.zzg = str;
    }
}
