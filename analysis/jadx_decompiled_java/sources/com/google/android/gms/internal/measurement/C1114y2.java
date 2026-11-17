package com.google.android.gms.internal.measurement;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.google.android.gms.internal.measurement.y2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1114y2 extends V4 implements InterfaceC1085u5 {
    private static final C1114y2 zzk;
    private int zzb;
    private boolean zzd;
    private boolean zze;
    private boolean zzf;
    private boolean zzg;
    private boolean zzh;
    private boolean zzi;
    private boolean zzj;

    static {
        C1114y2 c1114y2 = new C1114y2();
        zzk = c1114y2;
        V4.s(C1114y2.class, c1114y2);
    }

    private C1114y2() {
    }

    public static C1106x2 M() {
        return (C1106x2) zzk.o();
    }

    public static C1114y2 N() {
        return zzk;
    }

    @Override // com.google.android.gms.internal.measurement.V4
    protected final Object D(int i6, Object obj, Object obj2) {
        int i7 = i6 - 1;
        if (i7 == 0) {
            return (byte) 1;
        }
        if (i7 == 2) {
            return V4.t(zzk, "\u0004\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0000\u0000\u0001ဇ\u0000\u0002ဇ\u0001\u0003ဇ\u0002\u0004ဇ\u0003\u0005ဇ\u0004\u0006ဇ\u0005\u0007ဇ\u0006", new Object[]{"zzb", "zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj"});
        }
        if (i7 == 3) {
            return new C1114y2();
        }
        byte[] bArr = null;
        if (i7 == 4) {
            return new C1106x2(bArr);
        }
        if (i7 == 5) {
            return zzk;
        }
        throw null;
    }

    public final boolean E() {
        return this.zzd;
    }

    public final boolean G() {
        return this.zze;
    }

    public final boolean H() {
        return this.zzf;
    }

    public final boolean I() {
        return this.zzg;
    }

    public final boolean J() {
        return this.zzh;
    }

    public final boolean K() {
        return this.zzi;
    }

    public final boolean L() {
        return this.zzj;
    }

    final /* synthetic */ void O(boolean z6) {
        this.zzb |= 1;
        this.zzd = z6;
    }

    final /* synthetic */ void P(boolean z6) {
        this.zzb |= 2;
        this.zze = z6;
    }

    final /* synthetic */ void Q(boolean z6) {
        this.zzb |= 4;
        this.zzf = z6;
    }

    final /* synthetic */ void R(boolean z6) {
        this.zzb |= 8;
        this.zzg = z6;
    }

    final /* synthetic */ void S(boolean z6) {
        this.zzb |= 16;
        this.zzh = z6;
    }

    final /* synthetic */ void T(boolean z6) {
        this.zzb |= 32;
        this.zzi = z6;
    }

    final /* synthetic */ void U(boolean z6) {
        this.zzb |= 64;
        this.zzj = z6;
    }
}
