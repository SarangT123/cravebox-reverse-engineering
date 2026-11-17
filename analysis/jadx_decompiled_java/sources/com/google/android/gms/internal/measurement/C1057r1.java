package com.google.android.gms.internal.measurement;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.google.android.gms.internal.measurement.r1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1057r1 {

    /* renamed from: a, reason: collision with root package name */
    final C1111y f12152a;

    /* renamed from: b, reason: collision with root package name */
    final S1 f12153b;

    /* renamed from: c, reason: collision with root package name */
    final S1 f12154c;

    /* renamed from: d, reason: collision with root package name */
    final C1091v3 f12155d;

    public C1057r1() {
        C1111y c1111y = new C1111y();
        this.f12152a = c1111y;
        S1 s12 = new S1(null, c1111y);
        this.f12154c = s12;
        this.f12153b = s12.c();
        C1091v3 c1091v3 = new C1091v3();
        this.f12155d = c1091v3;
        s12.e("require", new G7(c1091v3));
        c1091v3.a("internal.platform", Z0.f11802m);
        s12.e("runtime.counter", new C0991j(Double.valueOf(0.0d)));
    }

    public final InterfaceC1048q a(S1 s12, A3... a3Arr) {
        InterfaceC1048q interfaceC1048qB = InterfaceC1048q.f12131b;
        for (A3 a32 : a3Arr) {
            interfaceC1048qB = U2.b(a32);
            AbstractC1074t2.l(this.f12154c);
            if ((interfaceC1048qB instanceof r) || (interfaceC1048qB instanceof C1040p)) {
                interfaceC1048qB = this.f12152a.b(s12, interfaceC1048qB);
            }
        }
        return interfaceC1048qB;
    }
}
