package com.google.android.gms.internal.measurement;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class A2 extends V4 implements InterfaceC1085u5 {
    private static final A2 zzh;
    private int zzb;
    private int zzd;
    private C0941d3 zze;
    private C0941d3 zzf;
    private boolean zzg;

    static {
        A2 a22 = new A2();
        zzh = a22;
        V4.s(A2.class, a22);
    }

    private A2() {
    }

    public static C1122z2 M() {
        return (C1122z2) zzh.o();
    }

    @Override // com.google.android.gms.internal.measurement.V4
    protected final Object D(int i6, Object obj, Object obj2) {
        int i7 = i6 - 1;
        if (i7 == 0) {
            return (byte) 1;
        }
        if (i7 == 2) {
            return V4.t(zzh, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001င\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004ဇ\u0003", new Object[]{"zzb", "zzd", "zze", "zzf", "zzg"});
        }
        if (i7 == 3) {
            return new A2();
        }
        byte[] bArr = null;
        if (i7 == 4) {
            return new C1122z2(bArr);
        }
        if (i7 == 5) {
            return zzh;
        }
        throw null;
    }

    public final boolean E() {
        return (this.zzb & 1) != 0;
    }

    public final int G() {
        return this.zzd;
    }

    public final C0941d3 H() {
        C0941d3 c0941d3 = this.zze;
        return c0941d3 == null ? C0941d3.O() : c0941d3;
    }

    public final boolean I() {
        return (this.zzb & 4) != 0;
    }

    public final C0941d3 J() {
        C0941d3 c0941d3 = this.zzf;
        return c0941d3 == null ? C0941d3.O() : c0941d3;
    }

    public final boolean K() {
        return (this.zzb & 8) != 0;
    }

    public final boolean L() {
        return this.zzg;
    }

    final /* synthetic */ void N(int i6) {
        this.zzb |= 1;
        this.zzd = i6;
    }

    final /* synthetic */ void O(C0941d3 c0941d3) {
        c0941d3.getClass();
        this.zze = c0941d3;
        this.zzb |= 2;
    }

    final /* synthetic */ void P(C0941d3 c0941d3) {
        this.zzf = c0941d3;
        this.zzb |= 4;
    }

    final /* synthetic */ void Q(boolean z6) {
        this.zzb |= 8;
        this.zzg = z6;
    }
}
