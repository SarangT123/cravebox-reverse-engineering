package com.google.android.gms.internal.measurement;

import com.facebook.react.uimanager.events.PointerEventHelper;
import java.util.List;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.google.android.gms.internal.measurement.t3, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1075t3 extends V4 implements InterfaceC1085u5 {
    private static final C1075t3 zzf;
    private int zzb;
    private String zzd = PointerEventHelper.POINTER_TYPE_UNKNOWN;
    private InterfaceC0925b5 zze = V4.A();

    static {
        C1075t3 c1075t3 = new C1075t3();
        zzf = c1075t3;
        V4.s(C1075t3.class, c1075t3);
    }

    private C1075t3() {
    }

    @Override // com.google.android.gms.internal.measurement.V4
    protected final Object D(int i6, Object obj, Object obj2) {
        int i7 = i6 - 1;
        if (i7 == 0) {
            return (byte) 1;
        }
        if (i7 == 2) {
            return V4.t(zzf, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001ဈ\u0000\u0002\u001b", new Object[]{"zzb", "zzd", "zze", A3.class});
        }
        if (i7 == 3) {
            return new C1075t3();
        }
        byte[] bArr = null;
        if (i7 == 4) {
            return new C1067s3(bArr);
        }
        if (i7 == 5) {
            return zzf;
        }
        throw null;
    }

    public final String E() {
        return this.zzd;
    }

    public final List G() {
        return this.zze;
    }
}
