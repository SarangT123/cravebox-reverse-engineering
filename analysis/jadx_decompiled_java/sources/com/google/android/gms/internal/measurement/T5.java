package com.google.android.gms.internal.measurement;

import sun.misc.Unsafe;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class T5 extends U5 {
    T5(Unsafe unsafe) {
        super(unsafe);
    }

    @Override // com.google.android.gms.internal.measurement.U5
    public final void a(Object obj, long j6, byte b6) {
        if (V5.f11771h) {
            V5.d(obj, j6, b6);
        } else {
            V5.e(obj, j6, b6);
        }
    }

    @Override // com.google.android.gms.internal.measurement.U5
    public final boolean b(Object obj, long j6) {
        return V5.f11771h ? V5.z(obj, j6) : V5.A(obj, j6);
    }

    /* JADX WARN: Failed to inline method: com.google.android.gms.internal.measurement.V5.B(java.lang.Object, long, boolean):void */
    /* JADX WARN: Failed to inline method: com.google.android.gms.internal.measurement.V5.C(java.lang.Object, long, boolean):void */
    /* JADX WARN: Unknown register number '(r5v0 boolean)' in method call: com.google.android.gms.internal.measurement.V5.B(java.lang.Object, long, boolean):void */
    /* JADX WARN: Unknown register number '(r5v0 boolean)' in method call: com.google.android.gms.internal.measurement.V5.C(java.lang.Object, long, boolean):void */
    @Override // com.google.android.gms.internal.measurement.U5
    public final void c(Object obj, long j6, boolean z6) {
        if (V5.f11771h) {
            V5.B(obj, j6, z6);
        } else {
            V5.C(obj, j6, z6);
        }
    }

    @Override // com.google.android.gms.internal.measurement.U5
    public final float d(Object obj, long j6) {
        return Float.intBitsToFloat(this.f11756a.getInt(obj, j6));
    }

    @Override // com.google.android.gms.internal.measurement.U5
    public final void e(Object obj, long j6, float f6) {
        this.f11756a.putInt(obj, j6, Float.floatToIntBits(f6));
    }

    @Override // com.google.android.gms.internal.measurement.U5
    public final double f(Object obj, long j6) {
        return Double.longBitsToDouble(this.f11756a.getLong(obj, j6));
    }

    @Override // com.google.android.gms.internal.measurement.U5
    public final void g(Object obj, long j6, double d6) {
        this.f11756a.putLong(obj, j6, Double.doubleToLongBits(d6));
    }
}
