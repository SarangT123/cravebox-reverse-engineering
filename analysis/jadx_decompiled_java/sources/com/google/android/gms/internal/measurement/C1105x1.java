package com.google.android.gms.internal.measurement;

import com.facebook.react.uimanager.events.PointerEventHelper;
import java.util.List;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.google.android.gms.internal.measurement.x1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1105x1 extends V4 implements InterfaceC1085u5 {
    private static final C1105x1 zzl;
    private int zzb;
    private int zzd;
    private String zze = PointerEventHelper.POINTER_TYPE_UNKNOWN;
    private InterfaceC0925b5 zzf = V4.A();
    private boolean zzg;
    private D1 zzh;
    private boolean zzi;
    private boolean zzj;
    private boolean zzk;

    static {
        C1105x1 c1105x1 = new C1105x1();
        zzl = c1105x1;
        V4.s(C1105x1.class, c1105x1);
    }

    private C1105x1() {
    }

    public static C1097w1 R() {
        return (C1097w1) zzl.o();
    }

    @Override // com.google.android.gms.internal.measurement.V4
    protected final Object D(int i6, Object obj, Object obj2) {
        int i7 = i6 - 1;
        if (i7 == 0) {
            return (byte) 1;
        }
        if (i7 == 2) {
            return V4.t(zzl, "\u0004\b\u0000\u0001\u0001\b\b\u0000\u0001\u0000\u0001င\u0000\u0002ဈ\u0001\u0003\u001b\u0004ဇ\u0002\u0005ဉ\u0003\u0006ဇ\u0004\u0007ဇ\u0005\bဇ\u0006", new Object[]{"zzb", "zzd", "zze", "zzf", C1121z1.class, "zzg", "zzh", "zzi", "zzj", "zzk"});
        }
        if (i7 == 3) {
            return new C1105x1();
        }
        byte[] bArr = null;
        if (i7 == 4) {
            return new C1097w1(bArr);
        }
        if (i7 == 5) {
            return zzl;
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

    public final List I() {
        return this.zzf;
    }

    public final int J() {
        return this.zzf.size();
    }

    public final C1121z1 K(int i6) {
        return (C1121z1) this.zzf.get(i6);
    }

    public final boolean L() {
        return (this.zzb & 8) != 0;
    }

    public final D1 M() {
        D1 d12 = this.zzh;
        return d12 == null ? D1.O() : d12;
    }

    public final boolean N() {
        return this.zzi;
    }

    public final boolean O() {
        return this.zzj;
    }

    public final boolean P() {
        return (this.zzb & 64) != 0;
    }

    public final boolean Q() {
        return this.zzk;
    }

    final /* synthetic */ void S(String str) {
        this.zzb |= 2;
        this.zze = str;
    }

    final /* synthetic */ void T(int i6, C1121z1 c1121z1) {
        c1121z1.getClass();
        InterfaceC0925b5 interfaceC0925b5 = this.zzf;
        if (!interfaceC0925b5.a()) {
            this.zzf = V4.B(interfaceC0925b5);
        }
        this.zzf.set(i6, c1121z1);
    }
}
