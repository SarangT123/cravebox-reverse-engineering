package f4;

import android.bluetooth.BluetoothDevice;
import h4.InterfaceC1556n;
import m4.C1707j;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class m implements Y.c {

    /* renamed from: a, reason: collision with root package name */
    private final Z.a f15397a;

    /* renamed from: b, reason: collision with root package name */
    private final Z.a f15398b;

    /* renamed from: c, reason: collision with root package name */
    private final Z.a f15399c;

    /* renamed from: d, reason: collision with root package name */
    private final Z.a f15400d;

    public m(Z.a aVar, Z.a aVar2, Z.a aVar3, Z.a aVar4) {
        this.f15397a = aVar;
        this.f15398b = aVar2;
        this.f15399c = aVar3;
        this.f15400d = aVar4;
    }

    public static m a(Z.a aVar, Z.a aVar2, Z.a aVar3, Z.a aVar4) {
        return new m(aVar, aVar2, aVar3, aVar4);
    }

    public static l c(BluetoothDevice bluetoothDevice, InterfaceC1556n interfaceC1556n, J3.b bVar, C1707j c1707j) {
        return new l(bluetoothDevice, interfaceC1556n, bVar, c1707j);
    }

    @Override // Z.a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public l get() {
        return c((BluetoothDevice) this.f15397a.get(), (InterfaceC1556n) this.f15398b.get(), (J3.b) this.f15399c.get(), (C1707j) this.f15400d.get());
    }
}
