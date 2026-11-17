package com.google.android.gms.internal.measurement;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class O1 extends V4 implements InterfaceC1085u5 {
    private static final O1 zzf;
    private int zzb;
    private int zzd;
    private int zze;

    static {
        O1 o12 = new O1();
        zzf = o12;
        V4.s(O1.class, o12);
    }

    private O1() {
    }

    @Override // com.google.android.gms.internal.measurement.V4
    protected final Object D(int i6, Object obj, Object obj2) {
        int i7 = i6 - 1;
        if (i7 == 0) {
            return (byte) 1;
        }
        if (i7 == 2) {
            Y4 y42 = R1.f11731a;
            return V4.t(zzf, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001", new Object[]{"zzb", "zzd", y42, "zze", y42});
        }
        if (i7 == 3) {
            return new O1();
        }
        byte[] bArr = null;
        if (i7 == 4) {
            return new N1(bArr);
        }
        if (i7 == 5) {
            return zzf;
        }
        throw null;
    }

    public final int G() {
        int iA = T1.a(this.zzd);
        if (iA == 0) {
            return 1;
        }
        return iA;
    }

    public final int H() {
        int iA = T1.a(this.zze);
        if (iA == 0) {
            return 1;
        }
        return iA;
    }
}
