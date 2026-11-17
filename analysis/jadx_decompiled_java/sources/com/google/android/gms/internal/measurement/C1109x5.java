package com.google.android.gms.internal.measurement;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.google.android.gms.internal.measurement.x5, reason: case insensitive filesystem */
/* loaded from: classes.dex */
final class C1109x5 implements E5 {

    /* renamed from: a, reason: collision with root package name */
    private final InterfaceC1077t5 f12213a;

    /* renamed from: b, reason: collision with root package name */
    private final O5 f12214b;

    /* renamed from: c, reason: collision with root package name */
    private final boolean f12215c = false;

    /* renamed from: d, reason: collision with root package name */
    private final K4 f12216d;

    private C1109x5(O5 o52, K4 k42, InterfaceC1077t5 interfaceC1077t5) {
        this.f12214b = o52;
        this.f12216d = k42;
        this.f12213a = interfaceC1077t5;
    }

    static C1109x5 j(O5 o52, K4 k42, InterfaceC1077t5 interfaceC1077t5) {
        return new C1109x5(o52, k42, interfaceC1077t5);
    }

    @Override // com.google.android.gms.internal.measurement.E5
    public final Object a() {
        InterfaceC1077t5 interfaceC1077t5 = this.f12213a;
        return interfaceC1077t5 instanceof V4 ? ((V4) interfaceC1077t5).l() : interfaceC1077t5.b().y();
    }

    @Override // com.google.android.gms.internal.measurement.E5
    public final int b(Object obj) {
        int iG = ((V4) obj).zzc.g();
        if (!this.f12215c) {
            return iG;
        }
        androidx.appcompat.app.y.a(obj);
        throw null;
    }

    @Override // com.google.android.gms.internal.measurement.E5
    public final void c(Object obj, Object obj2) {
        G5.d(this.f12214b, obj, obj2);
        if (this.f12215c) {
            G5.c(this.f12216d, obj, obj2);
        }
    }

    @Override // com.google.android.gms.internal.measurement.E5
    public final int d(Object obj) {
        int iHashCode = ((V4) obj).zzc.hashCode();
        if (!this.f12215c) {
            return iHashCode;
        }
        androidx.appcompat.app.y.a(obj);
        throw null;
    }

    @Override // com.google.android.gms.internal.measurement.E5
    public final boolean e(Object obj) {
        androidx.appcompat.app.y.a(obj);
        throw null;
    }

    @Override // com.google.android.gms.internal.measurement.E5
    public final void f(Object obj) {
        this.f12214b.b(obj);
        this.f12216d.a(obj);
    }

    @Override // com.google.android.gms.internal.measurement.E5
    public final void g(Object obj, byte[] bArr, int i6, int i7, C1053q4 c1053q4) {
        V4 v42 = (V4) obj;
        if (v42.zzc == P5.a()) {
            v42.zzc = P5.b();
        }
        androidx.appcompat.app.y.a(obj);
        throw null;
    }

    @Override // com.google.android.gms.internal.measurement.E5
    public final void h(Object obj, InterfaceC0926b6 interfaceC0926b6) {
        androidx.appcompat.app.y.a(obj);
        throw null;
    }

    @Override // com.google.android.gms.internal.measurement.E5
    public final boolean i(Object obj, Object obj2) {
        if (!((V4) obj).zzc.equals(((V4) obj2).zzc)) {
            return false;
        }
        if (!this.f12215c) {
            return true;
        }
        androidx.appcompat.app.y.a(obj);
        throw null;
    }
}
