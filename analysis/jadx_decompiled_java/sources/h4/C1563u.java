package h4;

import android.bluetooth.BluetoothGattDescriptor;
import j4.InterfaceC1611l;
import l4.InterfaceC1671d;
import u4.AbstractC1983b;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: h4.u, reason: case insensitive filesystem */
/* loaded from: classes.dex */
class C1563u {

    /* renamed from: a, reason: collision with root package name */
    private final InterfaceC1671d f15711a;

    /* renamed from: b, reason: collision with root package name */
    private final InterfaceC1611l f15712b;

    C1563u(InterfaceC1671d interfaceC1671d, InterfaceC1611l interfaceC1611l) {
        this.f15711a = interfaceC1671d;
        this.f15712b = interfaceC1611l;
    }

    AbstractC1983b a(BluetoothGattDescriptor bluetoothGattDescriptor, byte[] bArr) {
        return this.f15711a.a(this.f15712b.c(bluetoothGattDescriptor, bArr)).R();
    }
}
