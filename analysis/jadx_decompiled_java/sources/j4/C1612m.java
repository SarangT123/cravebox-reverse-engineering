package j4;

import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattDescriptor;
import h4.j0;
import i4.C1588c;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: j4.m, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1612m implements InterfaceC1611l {

    /* renamed from: a, reason: collision with root package name */
    private final j0 f15938a;

    /* renamed from: b, reason: collision with root package name */
    private final BluetoothGatt f15939b;

    /* renamed from: c, reason: collision with root package name */
    private final C1588c f15940c;

    /* renamed from: d, reason: collision with root package name */
    private final y f15941d;

    /* renamed from: e, reason: collision with root package name */
    private final u4.r f15942e;

    /* renamed from: f, reason: collision with root package name */
    private final u4.r f15943f;

    /* renamed from: g, reason: collision with root package name */
    private final Z.a f15944g;

    C1612m(j0 j0Var, BluetoothGatt bluetoothGatt, C1588c c1588c, y yVar, u4.r rVar, u4.r rVar2, Z.a aVar) {
        this.f15938a = j0Var;
        this.f15939b = bluetoothGatt;
        this.f15940c = c1588c;
        this.f15941d = yVar;
        this.f15942e = rVar;
        this.f15943f = rVar2;
        this.f15944g = aVar;
    }

    @Override // j4.InterfaceC1611l
    public C1609j a(int i6) {
        return new C1609j(this.f15938a, this.f15939b, this.f15941d, i6);
    }

    @Override // j4.InterfaceC1611l
    public C1605f b(BluetoothGattDescriptor bluetoothGattDescriptor) {
        return new C1605f(this.f15938a, this.f15939b, this.f15941d, bluetoothGattDescriptor);
    }

    @Override // j4.InterfaceC1611l
    public C1606g c(BluetoothGattDescriptor bluetoothGattDescriptor, byte[] bArr) {
        return new C1606g(this.f15938a, this.f15939b, this.f15941d, 2, bluetoothGattDescriptor, bArr);
    }

    @Override // j4.InterfaceC1611l
    public C1600a d(BluetoothGattCharacteristic bluetoothGattCharacteristic) {
        return new C1600a(this.f15938a, this.f15939b, this.f15941d, bluetoothGattCharacteristic);
    }

    @Override // j4.InterfaceC1611l
    public C1614o e() {
        return (C1614o) this.f15944g.get();
    }

    @Override // j4.InterfaceC1611l
    public x f(long j6, TimeUnit timeUnit) {
        return new x(this.f15938a, this.f15939b, this.f15940c, new y(j6, timeUnit, this.f15943f));
    }

    @Override // j4.InterfaceC1611l
    public C1601b g(BluetoothGattCharacteristic bluetoothGattCharacteristic, byte[] bArr) {
        return new C1601b(this.f15938a, this.f15939b, this.f15941d, bluetoothGattCharacteristic, bArr);
    }

    @Override // j4.InterfaceC1611l
    public C1604e h(int i6, long j6, TimeUnit timeUnit) {
        return new C1604e(this.f15938a, this.f15939b, this.f15941d, i6, new y(j6, timeUnit, this.f15943f));
    }
}
