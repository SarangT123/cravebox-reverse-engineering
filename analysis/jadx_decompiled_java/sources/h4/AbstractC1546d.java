package h4;

import android.bluetooth.BluetoothGatt;
import m4.C1706i;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: h4.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1546d {
    static int a() {
        return 3;
    }

    static int b() {
        return 23;
    }

    static BluetoothGatt c(C1543a c1543a) {
        return c1543a.a();
    }

    static C1706i d() {
        return new C1706i(1, 2, 4, 8, 16, 32, 64);
    }

    static AbstractC1526D e(boolean z6, Z.a aVar, Z.a aVar2) {
        return z6 ? (AbstractC1526D) aVar.get() : (AbstractC1526D) aVar2.get();
    }

    static j4.y f(u4.r rVar, d4.S s6) {
        return new j4.y(s6.f15152b, s6.f15151a, rVar);
    }
}
