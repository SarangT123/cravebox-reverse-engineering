package com.google.android.gms.internal.measurement;

import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import com.facebook.react.uimanager.events.PointerEventHelper;
import java.util.Map;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.google.android.gms.internal.measurement.u2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1082u2 extends V4 implements InterfaceC1085u5 {
    private static final C1082u2 zzn;
    private int zzb;
    private long zzg;
    private long zzk;
    private C1030n5 zzl = C1030n5.a();
    private C1030n5 zzm = C1030n5.a();
    private String zzd = PointerEventHelper.POINTER_TYPE_UNKNOWN;
    private String zze = PointerEventHelper.POINTER_TYPE_UNKNOWN;
    private String zzf = PointerEventHelper.POINTER_TYPE_UNKNOWN;
    private String zzh = PointerEventHelper.POINTER_TYPE_UNKNOWN;
    private String zzi = PointerEventHelper.POINTER_TYPE_UNKNOWN;
    private String zzj = PointerEventHelper.POINTER_TYPE_UNKNOWN;

    static {
        C1082u2 c1082u2 = new C1082u2();
        zzn = c1082u2;
        V4.s(C1082u2.class, c1082u2);
    }

    private C1082u2() {
    }

    public static C1051q2 f0() {
        return (C1051q2) zzn.o();
    }

    public static C1082u2 g0() {
        return zzn;
    }

    @Override // com.google.android.gms.internal.measurement.V4
    protected final Object D(int i6, Object obj, Object obj2) {
        int i7 = i6 - 1;
        if (i7 == 0) {
            return (byte) 1;
        }
        if (i7 == 2) {
            return V4.t(zzn, "\u0004\n\u0000\u0001\u0001\n\n\u0002\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004ဂ\u0003\u0005ဈ\u0004\u0006ဈ\u0005\u0007ဈ\u0006\bဂ\u0007\t2\n2", new Object[]{"zzb", "zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", AbstractC1058r2.f12156a, "zzm", AbstractC1066s2.f12166a});
        }
        if (i7 == 3) {
            return new C1082u2();
        }
        byte[] bArr = null;
        if (i7 == 4) {
            return new C1051q2(bArr);
        }
        if (i7 == 5) {
            return zzn;
        }
        throw null;
    }

    final /* synthetic */ void E(String str) {
        this.zzb |= 16;
        this.zzh = str;
    }

    final /* synthetic */ void G() {
        this.zzb &= -17;
        this.zzh = zzn.zzh;
    }

    final /* synthetic */ void H(String str) {
        this.zzb |= 32;
        this.zzi = str;
    }

    final /* synthetic */ void I() {
        this.zzb &= -33;
        this.zzi = zzn.zzi;
    }

    final /* synthetic */ void J(String str) {
        this.zzb |= 64;
        this.zzj = str;
    }

    final /* synthetic */ void K() {
        this.zzb &= -65;
        this.zzj = zzn.zzj;
    }

    final /* synthetic */ void L(long j6) {
        this.zzb |= IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT;
        this.zzk = j6;
    }

    final /* synthetic */ Map M() {
        if (!this.zzl.e()) {
            this.zzl = this.zzl.c();
        }
        return this.zzl;
    }

    final /* synthetic */ Map N() {
        if (!this.zzm.e()) {
            this.zzm = this.zzm.c();
        }
        return this.zzm;
    }

    public final boolean P() {
        return (this.zzb & 1) != 0;
    }

    public final String Q() {
        return this.zzd;
    }

    public final boolean R() {
        return (this.zzb & 2) != 0;
    }

    public final String S() {
        return this.zze;
    }

    public final boolean T() {
        return (this.zzb & 4) != 0;
    }

    public final String U() {
        return this.zzf;
    }

    public final boolean V() {
        return (this.zzb & 8) != 0;
    }

    public final long W() {
        return this.zzg;
    }

    public final boolean X() {
        return (this.zzb & 16) != 0;
    }

    public final String Y() {
        return this.zzh;
    }

    public final boolean Z() {
        return (this.zzb & 32) != 0;
    }

    public final String a0() {
        return this.zzi;
    }

    public final boolean b0() {
        return (this.zzb & 64) != 0;
    }

    public final String c0() {
        return this.zzj;
    }

    public final boolean d0() {
        return (this.zzb & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) != 0;
    }

    public final long e0() {
        return this.zzk;
    }

    final /* synthetic */ void h0(String str) {
        this.zzb |= 1;
        this.zzd = str;
    }

    final /* synthetic */ void i0() {
        this.zzb &= -2;
        this.zzd = zzn.zzd;
    }

    final /* synthetic */ void j0(String str) {
        this.zzb |= 2;
        this.zze = str;
    }

    final /* synthetic */ void k0() {
        this.zzb &= -3;
        this.zze = zzn.zze;
    }

    final /* synthetic */ void l0(String str) {
        this.zzb |= 4;
        this.zzf = str;
    }

    final /* synthetic */ void m0() {
        this.zzb &= -5;
        this.zzf = zzn.zzf;
    }

    final /* synthetic */ void n0(long j6) {
        this.zzb |= 8;
        this.zzg = j6;
    }
}
