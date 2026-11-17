package com.google.android.gms.internal.measurement;

import java.util.List;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.google.android.gms.internal.measurement.v1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1089v1 extends V4 implements InterfaceC1085u5 {
    private static final C1089v1 zzi;
    private int zzb;
    private int zzd;
    private InterfaceC0925b5 zze = V4.A();
    private InterfaceC0925b5 zzf = V4.A();
    private boolean zzg;
    private boolean zzh;

    static {
        C1089v1 c1089v1 = new C1089v1();
        zzi = c1089v1;
        V4.s(C1089v1.class, c1089v1);
    }

    private C1089v1() {
    }

    @Override // com.google.android.gms.internal.measurement.V4
    protected final Object D(int i6, Object obj, Object obj2) {
        int i7 = i6 - 1;
        if (i7 == 0) {
            return (byte) 1;
        }
        if (i7 == 2) {
            return V4.t(zzi, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0002\u0000\u0001င\u0000\u0002\u001b\u0003\u001b\u0004ဇ\u0001\u0005ဇ\u0002", new Object[]{"zzb", "zzd", "zze", F1.class, "zzf", C1105x1.class, "zzg", "zzh"});
        }
        if (i7 == 3) {
            return new C1089v1();
        }
        byte[] bArr = null;
        if (i7 == 4) {
            return new C1081u1(bArr);
        }
        if (i7 == 5) {
            return zzi;
        }
        throw null;
    }

    public final boolean E() {
        return (this.zzb & 1) != 0;
    }

    public final int G() {
        return this.zzd;
    }

    public final List H() {
        return this.zze;
    }

    public final int I() {
        return this.zze.size();
    }

    public final F1 J(int i6) {
        return (F1) this.zze.get(i6);
    }

    public final List K() {
        return this.zzf;
    }

    public final int L() {
        return this.zzf.size();
    }

    public final C1105x1 M(int i6) {
        return (C1105x1) this.zzf.get(i6);
    }

    final /* synthetic */ void N(int i6, F1 f12) {
        f12.getClass();
        InterfaceC0925b5 interfaceC0925b5 = this.zze;
        if (!interfaceC0925b5.a()) {
            this.zze = V4.B(interfaceC0925b5);
        }
        this.zze.set(i6, f12);
    }

    final /* synthetic */ void O(int i6, C1105x1 c1105x1) {
        c1105x1.getClass();
        InterfaceC0925b5 interfaceC0925b5 = this.zzf;
        if (!interfaceC0925b5.a()) {
            this.zzf = V4.B(interfaceC0925b5);
        }
        this.zzf.set(i6, c1105x1);
    }
}
