package com.google.android.gms.internal.measurement;

import com.facebook.react.uimanager.events.PointerEventHelper;
import java.util.List;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class Q2 extends V4 implements InterfaceC1085u5 {
    private static final Q2 zzj;
    private int zzb;
    private long zzf;
    private float zzg;
    private double zzh;
    private String zzd = PointerEventHelper.POINTER_TYPE_UNKNOWN;
    private String zze = PointerEventHelper.POINTER_TYPE_UNKNOWN;
    private InterfaceC0925b5 zzi = V4.A();

    static {
        Q2 q22 = new Q2();
        zzj = q22;
        V4.s(Q2.class, q22);
    }

    private Q2() {
    }

    public static P2 R() {
        return (P2) zzj.o();
    }

    private final void d0() {
        InterfaceC0925b5 interfaceC0925b5 = this.zzi;
        if (interfaceC0925b5.a()) {
            return;
        }
        this.zzi = V4.B(interfaceC0925b5);
    }

    @Override // com.google.android.gms.internal.measurement.V4
    protected final Object D(int i6, Object obj, Object obj2) {
        int i7 = i6 - 1;
        if (i7 == 0) {
            return (byte) 1;
        }
        if (i7 == 2) {
            return V4.t(zzj, "\u0004\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0001\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဂ\u0002\u0004ခ\u0003\u0005က\u0004\u0006\u001b", new Object[]{"zzb", "zzd", "zze", "zzf", "zzg", "zzh", "zzi", Q2.class});
        }
        if (i7 == 3) {
            return new Q2();
        }
        byte[] bArr = null;
        if (i7 == 4) {
            return new P2(bArr);
        }
        if (i7 == 5) {
            return zzj;
        }
        throw null;
    }

    public final boolean E() {
        return (this.zzb & 1) != 0;
    }

    public final String G() {
        return this.zzd;
    }

    public final boolean H() {
        return (this.zzb & 2) != 0;
    }

    public final String I() {
        return this.zze;
    }

    public final boolean J() {
        return (this.zzb & 4) != 0;
    }

    public final long K() {
        return this.zzf;
    }

    public final boolean L() {
        return (this.zzb & 8) != 0;
    }

    public final float M() {
        return this.zzg;
    }

    public final boolean N() {
        return (this.zzb & 16) != 0;
    }

    public final double O() {
        return this.zzh;
    }

    public final List P() {
        return this.zzi;
    }

    public final int Q() {
        return this.zzi.size();
    }

    final /* synthetic */ void S(String str) {
        str.getClass();
        this.zzb |= 1;
        this.zzd = str;
    }

    final /* synthetic */ void T(String str) {
        str.getClass();
        this.zzb |= 2;
        this.zze = str;
    }

    final /* synthetic */ void U() {
        this.zzb &= -3;
        this.zze = zzj.zze;
    }

    final /* synthetic */ void V(long j6) {
        this.zzb |= 4;
        this.zzf = j6;
    }

    final /* synthetic */ void W() {
        this.zzb &= -5;
        this.zzf = 0L;
    }

    final /* synthetic */ void X(double d6) {
        this.zzb |= 16;
        this.zzh = d6;
    }

    final /* synthetic */ void Y() {
        this.zzb &= -17;
        this.zzh = 0.0d;
    }

    final /* synthetic */ void Z(Q2 q22) {
        q22.getClass();
        d0();
        this.zzi.add(q22);
    }

    final /* synthetic */ void a0(Iterable iterable) {
        d0();
        AbstractC1029n4.g(iterable, this.zzi);
    }

    final /* synthetic */ void b0() {
        this.zzi = V4.A();
    }
}
