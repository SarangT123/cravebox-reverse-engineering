package com.google.android.gms.internal.measurement;

import com.facebook.react.uimanager.events.PointerEventHelper;
import java.util.List;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class A3 extends V4 implements InterfaceC1085u5 {
    private static final A3 zzj;
    private int zzb;
    private int zzd;
    private InterfaceC0925b5 zze = V4.A();
    private String zzf = PointerEventHelper.POINTER_TYPE_UNKNOWN;
    private String zzg = PointerEventHelper.POINTER_TYPE_UNKNOWN;
    private boolean zzh;
    private double zzi;

    static {
        A3 a32 = new A3();
        zzj = a32;
        V4.s(A3.class, a32);
    }

    private A3() {
    }

    @Override // com.google.android.gms.internal.measurement.V4
    protected final Object D(int i6, Object obj, Object obj2) {
        int i7 = i6 - 1;
        if (i7 == 0) {
            return (byte) 1;
        }
        if (i7 == 2) {
            return V4.t(zzj, "\u0004\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0001\u0000\u0001᠌\u0000\u0002\u001b\u0003ဈ\u0001\u0004ဈ\u0002\u0005ဇ\u0003\u0006က\u0004", new Object[]{"zzb", "zzd", C1115y3.f12220a, "zze", A3.class, "zzf", "zzg", "zzh", "zzi"});
        }
        if (i7 == 3) {
            return new A3();
        }
        byte[] bArr = null;
        if (i7 == 4) {
            return new C1107x3(bArr);
        }
        if (i7 == 5) {
            return zzj;
        }
        throw null;
    }

    public final List E() {
        return this.zze;
    }

    public final String G() {
        return this.zzf;
    }

    public final boolean H() {
        return (this.zzb & 4) != 0;
    }

    public final String I() {
        return this.zzg;
    }

    public final boolean J() {
        return (this.zzb & 8) != 0;
    }

    public final boolean K() {
        return this.zzh;
    }

    public final boolean L() {
        return (this.zzb & 16) != 0;
    }

    public final double M() {
        return this.zzi;
    }

    public final int O() {
        int iA = AbstractC1123z3.a(this.zzd);
        if (iA == 0) {
            return 1;
        }
        return iA;
    }
}
