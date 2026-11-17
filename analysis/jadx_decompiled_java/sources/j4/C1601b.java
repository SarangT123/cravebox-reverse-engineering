package j4;

import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCharacteristic;
import e4.C1452a;
import h4.j0;
import i4.AbstractC1587b;
import m4.AbstractC1703f;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: j4.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1601b extends f4.r {

    /* renamed from: q, reason: collision with root package name */
    private final BluetoothGattCharacteristic f15892q;

    /* renamed from: r, reason: collision with root package name */
    private final byte[] f15893r;

    C1601b(j0 j0Var, BluetoothGatt bluetoothGatt, y yVar, BluetoothGattCharacteristic bluetoothGattCharacteristic, byte[] bArr) {
        super(bluetoothGatt, j0Var, C1452a.f15338e, yVar);
        this.f15892q = bluetoothGattCharacteristic;
        this.f15893r = bArr;
    }

    @Override // f4.r
    protected u4.s m(j0 j0Var) {
        return j0Var.d().G(AbstractC1703f.a(this.f15892q.getUuid())).I().v(AbstractC1703f.c());
    }

    @Override // f4.r
    protected boolean n(BluetoothGatt bluetoothGatt) {
        this.f15892q.setValue(this.f15893r);
        return bluetoothGatt.writeCharacteristic(this.f15892q);
    }

    @Override // f4.r
    public String toString() {
        return "CharacteristicWriteOperation{" + super.toString() + ", characteristic=" + new AbstractC1587b.a(this.f15892q.getUuid(), this.f15893r, true) + '}';
    }
}
