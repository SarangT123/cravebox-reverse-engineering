package h4;

import android.bluetooth.BluetoothGatt;
import j4.InterfaceC1611l;
import l4.InterfaceC1671d;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class m0 implements Y.c {

    /* renamed from: a, reason: collision with root package name */
    private final Z.a f15696a;

    /* renamed from: b, reason: collision with root package name */
    private final Z.a f15697b;

    /* renamed from: c, reason: collision with root package name */
    private final Z.a f15698c;

    public m0(Z.a aVar, Z.a aVar2, Z.a aVar3) {
        this.f15696a = aVar;
        this.f15697b = aVar2;
        this.f15698c = aVar3;
    }

    public static m0 a(Z.a aVar, Z.a aVar2, Z.a aVar3) {
        return new m0(aVar, aVar2, aVar3);
    }

    public static l0 c(InterfaceC1671d interfaceC1671d, BluetoothGatt bluetoothGatt, InterfaceC1611l interfaceC1611l) {
        return new l0(interfaceC1671d, bluetoothGatt, interfaceC1611l);
    }

    @Override // Z.a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public l0 get() {
        return c((InterfaceC1671d) this.f15696a.get(), (BluetoothGatt) this.f15697b.get(), (InterfaceC1611l) this.f15698c.get());
    }
}
