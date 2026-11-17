package com.google.android.gms.internal.measurement;

import com.facebook.react.uimanager.events.PointerEventHelper;
import java.util.List;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class M2 extends V4 implements InterfaceC1085u5 {
    private static final M2 zzj;
    private int zzb;
    private InterfaceC0925b5 zzd = V4.A();
    private String zze = PointerEventHelper.POINTER_TYPE_UNKNOWN;
    private long zzf;
    private long zzg;
    private int zzh;
    private long zzi;

    static {
        M2 m22 = new M2();
        zzj = m22;
        V4.s(M2.class, m22);
    }

    private M2() {
    }

    public static L2 P() {
        return (L2) zzj.o();
    }

    private final void a0() {
        InterfaceC0925b5 interfaceC0925b5 = this.zzd;
        if (interfaceC0925b5.a()) {
            return;
        }
        this.zzd = V4.B(interfaceC0925b5);
    }

    @Override // com.google.android.gms.internal.measurement.V4
    protected final Object D(int i6, Object obj, Object obj2) {
        int i7 = i6 - 1;
        if (i7 == 0) {
            return (byte) 1;
        }
        if (i7 == 2) {
            return V4.t(zzj, "\u0004\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0001\u0000\u0001\u001b\u0002ဈ\u0000\u0003ဂ\u0001\u0004ဂ\u0002\u0005င\u0003\u0006ဂ\u0004", new Object[]{"zzb", "zzd", Q2.class, "zze", "zzf", "zzg", "zzh", "zzi"});
        }
        if (i7 == 3) {
            return new M2();
        }
        byte[] bArr = null;
        if (i7 == 4) {
            return new L2(bArr);
        }
        if (i7 == 5) {
            return zzj;
        }
        throw null;
    }

    public final List E() {
        return this.zzd;
    }

    public final int G() {
        return this.zzd.size();
    }

    public final Q2 H(int i6) {
        return (Q2) this.zzd.get(i6);
    }

    public final String I() {
        return this.zze;
    }

    public final boolean J() {
        return (this.zzb & 2) != 0;
    }

    public final long K() {
        return this.zzf;
    }

    public final boolean L() {
        return (this.zzb & 4) != 0;
    }

    public final long M() {
        return this.zzg;
    }

    public final boolean N() {
        return (this.zzb & 8) != 0;
    }

    public final int O() {
        return this.zzh;
    }

    final /* synthetic */ void Q(int i6, Q2 q22) {
        q22.getClass();
        a0();
        this.zzd.set(i6, q22);
    }

    final /* synthetic */ void R(Q2 q22) {
        q22.getClass();
        a0();
        this.zzd.add(q22);
    }

    final /* synthetic */ void S(Iterable iterable) {
        a0();
        AbstractC1029n4.g(iterable, this.zzd);
    }

    final /* synthetic */ void T() {
        this.zzd = V4.A();
    }

    final /* synthetic */ void U(int i6) {
        a0();
        this.zzd.remove(i6);
    }

    final /* synthetic */ void V(String str) {
        str.getClass();
        this.zzb |= 1;
        this.zze = str;
    }

    final /* synthetic */ void W(long j6) {
        this.zzb |= 2;
        this.zzf = j6;
    }

    final /* synthetic */ void X(long j6) {
        this.zzb |= 4;
        this.zzg = j6;
    }

    final /* synthetic */ void Y(long j6) {
        this.zzb |= 16;
        this.zzi = j6;
    }
}
