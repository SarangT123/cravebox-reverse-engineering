package com.google.android.gms.internal.measurement;

import com.facebook.react.uimanager.events.PointerEventHelper;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.google.android.gms.internal.measurement.p3, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1044p3 extends V4 implements InterfaceC1085u5 {
    private static final C1044p3 zzj;
    private int zzb;
    private long zzd;
    private String zze = PointerEventHelper.POINTER_TYPE_UNKNOWN;
    private String zzf = PointerEventHelper.POINTER_TYPE_UNKNOWN;
    private long zzg;
    private float zzh;
    private double zzi;

    static {
        C1044p3 c1044p3 = new C1044p3();
        zzj = c1044p3;
        V4.s(C1044p3.class, c1044p3);
    }

    private C1044p3() {
    }

    public static C1036o3 Q() {
        return (C1036o3) zzj.o();
    }

    @Override // com.google.android.gms.internal.measurement.V4
    protected final Object D(int i6, Object obj, Object obj2) {
        int i7 = i6 - 1;
        if (i7 == 0) {
            return (byte) 1;
        }
        if (i7 == 2) {
            return V4.t(zzj, "\u0004\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001ဂ\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004ဂ\u0003\u0005ခ\u0004\u0006က\u0005", new Object[]{"zzb", "zzd", "zze", "zzf", "zzg", "zzh", "zzi"});
        }
        if (i7 == 3) {
            return new C1044p3();
        }
        byte[] bArr = null;
        if (i7 == 4) {
            return new C1036o3(bArr);
        }
        if (i7 == 5) {
            return zzj;
        }
        throw null;
    }

    public final boolean E() {
        return (this.zzb & 1) != 0;
    }

    public final long G() {
        return this.zzd;
    }

    public final String H() {
        return this.zze;
    }

    public final boolean I() {
        return (this.zzb & 4) != 0;
    }

    public final String J() {
        return this.zzf;
    }

    public final boolean K() {
        return (this.zzb & 8) != 0;
    }

    public final long L() {
        return this.zzg;
    }

    public final boolean M() {
        return (this.zzb & 16) != 0;
    }

    public final float N() {
        return this.zzh;
    }

    public final boolean O() {
        return (this.zzb & 32) != 0;
    }

    public final double P() {
        return this.zzi;
    }

    final /* synthetic */ void R(long j6) {
        this.zzb |= 1;
        this.zzd = j6;
    }

    final /* synthetic */ void S(String str) {
        str.getClass();
        this.zzb |= 2;
        this.zze = str;
    }

    final /* synthetic */ void T(String str) {
        str.getClass();
        this.zzb |= 4;
        this.zzf = str;
    }

    final /* synthetic */ void U() {
        this.zzb &= -5;
        this.zzf = zzj.zzf;
    }

    final /* synthetic */ void V(long j6) {
        this.zzb |= 8;
        this.zzg = j6;
    }

    final /* synthetic */ void W() {
        this.zzb &= -9;
        this.zzg = 0L;
    }

    final /* synthetic */ void X(double d6) {
        this.zzb |= 32;
        this.zzi = d6;
    }

    final /* synthetic */ void Y() {
        this.zzb &= -33;
        this.zzi = 0.0d;
    }
}
