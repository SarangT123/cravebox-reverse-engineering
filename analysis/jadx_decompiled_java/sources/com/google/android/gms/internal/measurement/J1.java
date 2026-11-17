package com.google.android.gms.internal.measurement;

import com.facebook.react.uimanager.events.PointerEventHelper;
import java.util.List;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class J1 extends V4 implements InterfaceC1085u5 {
    private static final J1 zzh;
    private int zzb;
    private int zzd;
    private boolean zzf;
    private String zze = PointerEventHelper.POINTER_TYPE_UNKNOWN;
    private InterfaceC0925b5 zzg = V4.A();

    static {
        J1 j12 = new J1();
        zzh = j12;
        V4.s(J1.class, j12);
    }

    private J1() {
    }

    public static J1 M() {
        return zzh;
    }

    @Override // com.google.android.gms.internal.measurement.V4
    protected final Object D(int i6, Object obj, Object obj2) {
        int i7 = i6 - 1;
        if (i7 == 0) {
            return (byte) 1;
        }
        if (i7 == 2) {
            return V4.t(zzh, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0000\u0001᠌\u0000\u0002ဈ\u0001\u0003ဇ\u0002\u0004\u001a", new Object[]{"zzb", "zzd", H1.f11512a, "zze", "zzf", "zzg"});
        }
        if (i7 == 3) {
            return new J1();
        }
        byte[] bArr = null;
        if (i7 == 4) {
            return new G1(bArr);
        }
        if (i7 == 5) {
            return zzh;
        }
        throw null;
    }

    public final boolean E() {
        return (this.zzb & 1) != 0;
    }

    public final boolean G() {
        return (this.zzb & 2) != 0;
    }

    public final String H() {
        return this.zze;
    }

    public final boolean I() {
        return (this.zzb & 4) != 0;
    }

    public final boolean J() {
        return this.zzf;
    }

    public final List K() {
        return this.zzg;
    }

    public final int L() {
        return this.zzg.size();
    }

    public final int O() {
        int iA = I1.a(this.zzd);
        if (iA == 0) {
            return 1;
        }
        return iA;
    }
}
