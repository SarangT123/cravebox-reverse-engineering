package com.google.android.gms.internal.measurement;

import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import com.facebook.react.uimanager.events.PointerEventHelper;
import java.util.List;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.google.android.gms.internal.measurement.e2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0949e2 extends V4 implements InterfaceC1085u5 {
    private static final C0949e2 zzu;
    private int zzb;
    private long zzd;
    private int zzf;
    private boolean zzk;
    private Y1 zzp;
    private C0985i2 zzq;
    private C1035o2 zzr;
    private C1003k2 zzs;
    private C0967g2 zzt;
    private String zze = PointerEventHelper.POINTER_TYPE_UNKNOWN;
    private InterfaceC0925b5 zzg = V4.A();
    private InterfaceC0925b5 zzh = V4.A();
    private InterfaceC0925b5 zzi = V4.A();
    private String zzj = PointerEventHelper.POINTER_TYPE_UNKNOWN;
    private InterfaceC0925b5 zzl = V4.A();
    private InterfaceC0925b5 zzm = V4.A();
    private String zzn = PointerEventHelper.POINTER_TYPE_UNKNOWN;
    private String zzo = PointerEventHelper.POINTER_TYPE_UNKNOWN;

    static {
        C0949e2 c0949e2 = new C0949e2();
        zzu = c0949e2;
        V4.s(C0949e2.class, c0949e2);
    }

    private C0949e2() {
    }

    public static C0940d2 V() {
        return (C0940d2) zzu.o();
    }

    public static C0949e2 W() {
        return zzu;
    }

    @Override // com.google.android.gms.internal.measurement.V4
    protected final Object D(int i6, Object obj, Object obj2) {
        int i7 = i6 - 1;
        if (i7 == 0) {
            return (byte) 1;
        }
        if (i7 == 2) {
            return V4.t(zzu, "\u0004\u0011\u0000\u0001\u0001\u0013\u0011\u0000\u0005\u0000\u0001ဂ\u0000\u0002ဈ\u0001\u0003င\u0002\u0004\u001b\u0005\u001b\u0006\u001b\u0007ဈ\u0003\bဇ\u0004\t\u001b\n\u001b\u000bဈ\u0005\u000eဈ\u0006\u000fဉ\u0007\u0010ဉ\b\u0011ဉ\t\u0012ဉ\n\u0013ဉ\u000b", new Object[]{"zzb", "zzd", "zze", "zzf", "zzg", C1019m2.class, "zzh", C0931c2.class, "zzi", C1089v1.class, "zzj", "zzk", "zzl", C1099w3.class, "zzm", C0913a2.class, "zzn", "zzo", "zzp", "zzq", "zzr", "zzs", "zzt"});
        }
        if (i7 == 3) {
            return new C0949e2();
        }
        byte[] bArr = null;
        if (i7 == 4) {
            return new C0940d2(bArr);
        }
        if (i7 == 5) {
            return zzu;
        }
        throw null;
    }

    public final boolean E() {
        return (this.zzb & 1) != 0;
    }

    public final long G() {
        return this.zzd;
    }

    public final boolean H() {
        return (this.zzb & 2) != 0;
    }

    public final String I() {
        return this.zze;
    }

    public final List J() {
        return this.zzg;
    }

    public final int K() {
        return this.zzh.size();
    }

    public final C0931c2 L(int i6) {
        return (C0931c2) this.zzh.get(i6);
    }

    public final List M() {
        return this.zzi;
    }

    public final List N() {
        return this.zzl;
    }

    public final int O() {
        return this.zzl.size();
    }

    public final List P() {
        return this.zzm;
    }

    public final String Q() {
        return this.zzn;
    }

    public final boolean R() {
        return (this.zzb & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) != 0;
    }

    public final Y1 S() {
        Y1 y12 = this.zzp;
        return y12 == null ? Y1.L() : y12;
    }

    public final boolean T() {
        return (this.zzb & IntBufferBatchMountItem.INSTRUCTION_UPDATE_PADDING) != 0;
    }

    public final C1035o2 U() {
        C1035o2 c1035o2 = this.zzr;
        return c1035o2 == null ? C1035o2.J() : c1035o2;
    }

    final /* synthetic */ void X(int i6, C0931c2 c0931c2) {
        c0931c2.getClass();
        InterfaceC0925b5 interfaceC0925b5 = this.zzh;
        if (!interfaceC0925b5.a()) {
            this.zzh = V4.B(interfaceC0925b5);
        }
        this.zzh.set(i6, c0931c2);
    }

    final /* synthetic */ void Y() {
        this.zzi = V4.A();
    }

    final /* synthetic */ void Z() {
        this.zzl = V4.A();
    }
}
