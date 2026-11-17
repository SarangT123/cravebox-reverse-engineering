package com.google.android.gms.internal.measurement;

import com.facebook.react.uimanager.events.PointerEventHelper;
import java.util.List;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class W2 extends V4 implements InterfaceC1085u5 {
    private static final W2 zzh;
    private int zzb;
    private InterfaceC0925b5 zzd = V4.A();
    private String zze = PointerEventHelper.POINTER_TYPE_UNKNOWN;
    private String zzf = PointerEventHelper.POINTER_TYPE_UNKNOWN;
    private int zzg;

    static {
        W2 w22 = new W2();
        zzh = w22;
        V4.s(W2.class, w22);
    }

    private W2() {
    }

    public static T2 M() {
        return (T2) zzh.o();
    }

    public static T2 N(W2 w22) {
        T4 t4O = zzh.o();
        t4O.q(w22);
        return (T2) t4O;
    }

    private final void V() {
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
            return V4.t(zzh, "\u0004\u0004\u0000\u0001\u0001\t\u0004\u0000\u0001\u0000\u0001\u001b\u0007ဈ\u0000\bဈ\u0001\t᠌\u0002", new Object[]{"zzb", "zzd", Y2.class, "zze", "zzf", "zzg", V2.f11761a});
        }
        if (i7 == 3) {
            return new W2();
        }
        byte[] bArr = null;
        if (i7 == 4) {
            return new T2(bArr);
        }
        if (i7 == 5) {
            return zzh;
        }
        throw null;
    }

    public final List E() {
        return this.zzd;
    }

    public final int G() {
        return this.zzd.size();
    }

    public final Y2 H(int i6) {
        return (Y2) this.zzd.get(i6);
    }

    public final boolean I() {
        return (this.zzb & 1) != 0;
    }

    public final String J() {
        return this.zze;
    }

    public final boolean K() {
        return (this.zzb & 2) != 0;
    }

    public final String L() {
        return this.zzf;
    }

    final /* synthetic */ void O(int i6, Y2 y22) {
        y22.getClass();
        V();
        this.zzd.set(i6, y22);
    }

    final /* synthetic */ void P(Y2 y22) {
        y22.getClass();
        V();
        this.zzd.add(y22);
    }

    final /* synthetic */ void Q(Iterable iterable) {
        V();
        AbstractC1029n4.g(iterable, this.zzd);
    }

    final /* synthetic */ void R() {
        this.zzd = V4.A();
    }

    final /* synthetic */ void S(String str) {
        str.getClass();
        this.zzb |= 1;
        this.zze = str;
    }

    final /* synthetic */ void T(String str) {
        str.getClass();
        this.zzb |= 2;
        this.zzf = str;
    }
}
