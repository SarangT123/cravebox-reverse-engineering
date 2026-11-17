package com.google.android.gms.internal.measurement;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.google.android.gms.internal.measurement.n3, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1028n3 extends V4 implements InterfaceC1085u5 {
    private static final C1028n3 zzg;
    private int zzb;
    private int zzd;
    private int zze;
    private int zzf;

    static {
        C1028n3 c1028n3 = new C1028n3();
        zzg = c1028n3;
        V4.s(C1028n3.class, c1028n3);
    }

    private C1028n3() {
    }

    public static C0968g3 G() {
        return (C0968g3) zzg.o();
    }

    public static C1028n3 H() {
        return zzg;
    }

    @Override // com.google.android.gms.internal.measurement.V4
    protected final Object D(int i6, Object obj, Object obj2) {
        int i7 = i6 - 1;
        if (i7 == 0) {
            return (byte) 1;
        }
        if (i7 == 2) {
            return V4.t(zzg, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001\u0003᠌\u0002", new Object[]{"zzb", "zzd", C1012l3.f12012a, "zze", C0977h3.f11933a, "zzf", C0995j3.f11972a});
        }
        if (i7 == 3) {
            return new C1028n3();
        }
        byte[] bArr = null;
        if (i7 == 4) {
            return new C0968g3(bArr);
        }
        if (i7 == 5) {
            return zzg;
        }
        throw null;
    }

    public final EnumC0986i3 E() {
        EnumC0986i3 enumC0986i3E = EnumC0986i3.e(this.zze);
        return enumC0986i3E == null ? EnumC0986i3.CLIENT_UPLOAD_ELIGIBILITY_UNKNOWN : enumC0986i3E;
    }

    final /* synthetic */ void I(EnumC0986i3 enumC0986i3) {
        this.zze = enumC0986i3.a();
        this.zzb |= 2;
    }

    public final int K() {
        int iA = AbstractC1020m3.a(this.zzd);
        if (iA == 0) {
            return 1;
        }
        return iA;
    }

    public final int L() {
        int iA = AbstractC1004k3.a(this.zzf);
        if (iA == 0) {
            return 1;
        }
        return iA;
    }

    final /* synthetic */ void M(int i6) {
        this.zzd = i6 - 1;
        this.zzb |= 1;
    }

    final /* synthetic */ void N(int i6) {
        this.zzf = i6 - 1;
        this.zzb |= 4;
    }
}
