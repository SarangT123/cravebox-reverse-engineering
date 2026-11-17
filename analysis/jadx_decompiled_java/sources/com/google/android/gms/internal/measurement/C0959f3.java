package com.google.android.gms.internal.measurement;

import java.util.List;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.google.android.gms.internal.measurement.f3, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0959f3 extends V4 implements InterfaceC1085u5 {
    private static final C0959f3 zzf;
    private int zzb;
    private int zzd;
    private InterfaceC0916a5 zze = V4.w();

    static {
        C0959f3 c0959f3 = new C0959f3();
        zzf = c0959f3;
        V4.s(C0959f3.class, c0959f3);
    }

    private C0959f3() {
    }

    public static C0950e3 K() {
        return (C0950e3) zzf.o();
    }

    @Override // com.google.android.gms.internal.measurement.V4
    protected final Object D(int i6, Object obj, Object obj2) {
        int i7 = i6 - 1;
        if (i7 == 0) {
            return (byte) 1;
        }
        if (i7 == 2) {
            return V4.t(zzf, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001င\u0000\u0002\u0014", new Object[]{"zzb", "zzd", "zze"});
        }
        if (i7 == 3) {
            return new C0959f3();
        }
        byte[] bArr = null;
        if (i7 == 4) {
            return new C0950e3(bArr);
        }
        if (i7 == 5) {
            return zzf;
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

    public final long J(int i6) {
        return this.zze.p(i6);
    }

    final /* synthetic */ void L(int i6) {
        this.zzb |= 1;
        this.zzd = i6;
    }

    final /* synthetic */ void M(Iterable iterable) {
        InterfaceC0916a5 interfaceC0916a5 = this.zze;
        if (!interfaceC0916a5.a()) {
            this.zze = V4.z(interfaceC0916a5);
        }
        AbstractC1029n4.g(iterable, this.zze);
    }
}
