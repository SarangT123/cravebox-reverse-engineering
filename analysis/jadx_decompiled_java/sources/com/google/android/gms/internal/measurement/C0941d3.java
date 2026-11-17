package com.google.android.gms.internal.measurement;

import java.util.List;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.google.android.gms.internal.measurement.d3, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0941d3 extends V4 implements InterfaceC1085u5 {
    private static final C0941d3 zzg;
    private InterfaceC0916a5 zzb = V4.w();
    private InterfaceC0916a5 zzd = V4.w();
    private InterfaceC0925b5 zze = V4.A();
    private InterfaceC0925b5 zzf = V4.A();

    static {
        C0941d3 c0941d3 = new C0941d3();
        zzg = c0941d3;
        V4.s(C0941d3.class, c0941d3);
    }

    private C0941d3() {
    }

    public static C0932c3 N() {
        return (C0932c3) zzg.o();
    }

    public static C0941d3 O() {
        return zzg;
    }

    @Override // com.google.android.gms.internal.measurement.V4
    protected final Object D(int i6, Object obj, Object obj2) {
        int i7 = i6 - 1;
        if (i7 == 0) {
            return (byte) 1;
        }
        if (i7 == 2) {
            return V4.t(zzg, "\u0004\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0004\u0000\u0001\u0015\u0002\u0015\u0003\u001b\u0004\u001b", new Object[]{"zzb", "zzd", "zze", K2.class, "zzf", C0959f3.class});
        }
        if (i7 == 3) {
            return new C0941d3();
        }
        byte[] bArr = null;
        if (i7 == 4) {
            return new C0932c3(bArr);
        }
        if (i7 == 5) {
            return zzg;
        }
        throw null;
    }

    public final List E() {
        return this.zzb;
    }

    public final int G() {
        return this.zzb.size();
    }

    public final List H() {
        return this.zzd;
    }

    public final int I() {
        return this.zzd.size();
    }

    public final List J() {
        return this.zze;
    }

    public final int K() {
        return this.zze.size();
    }

    public final List L() {
        return this.zzf;
    }

    public final int M() {
        return this.zzf.size();
    }

    final /* synthetic */ void P(Iterable iterable) {
        InterfaceC0916a5 interfaceC0916a5 = this.zzb;
        if (!interfaceC0916a5.a()) {
            this.zzb = V4.z(interfaceC0916a5);
        }
        AbstractC1029n4.g(iterable, this.zzb);
    }

    final /* synthetic */ void Q() {
        this.zzb = V4.w();
    }

    final /* synthetic */ void R(Iterable iterable) {
        InterfaceC0916a5 interfaceC0916a5 = this.zzd;
        if (!interfaceC0916a5.a()) {
            this.zzd = V4.z(interfaceC0916a5);
        }
        AbstractC1029n4.g(iterable, this.zzd);
    }

    final /* synthetic */ void S() {
        this.zzd = V4.w();
    }

    final /* synthetic */ void T(Iterable iterable) {
        InterfaceC0925b5 interfaceC0925b5 = this.zze;
        if (!interfaceC0925b5.a()) {
            this.zze = V4.B(interfaceC0925b5);
        }
        AbstractC1029n4.g(iterable, this.zze);
    }

    final /* synthetic */ void U() {
        this.zze = V4.A();
    }

    final /* synthetic */ void V(Iterable iterable) {
        InterfaceC0925b5 interfaceC0925b5 = this.zzf;
        if (!interfaceC0925b5.a()) {
            this.zzf = V4.B(interfaceC0925b5);
        }
        AbstractC1029n4.g(iterable, this.zzf);
    }

    final /* synthetic */ void W() {
        this.zzf = V4.A();
    }
}
