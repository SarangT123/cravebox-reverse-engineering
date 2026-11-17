package j4;

import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattDescriptor;
import e4.C1452a;
import h4.j0;
import i4.AbstractC1587b;
import m4.AbstractC1703f;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: j4.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1606g extends f4.r {

    /* renamed from: q, reason: collision with root package name */
    private final BluetoothGattDescriptor f15911q;

    /* renamed from: r, reason: collision with root package name */
    private final byte[] f15912r;

    /* renamed from: s, reason: collision with root package name */
    private final int f15913s;

    C1606g(j0 j0Var, BluetoothGatt bluetoothGatt, y yVar, int i6, BluetoothGattDescriptor bluetoothGattDescriptor, byte[] bArr) {
        super(bluetoothGatt, j0Var, C1452a.f15342i, yVar);
        this.f15913s = i6;
        this.f15911q = bluetoothGattDescriptor;
        this.f15912r = bArr;
    }

    @Override // f4.r
    protected u4.s m(j0 j0Var) {
        return j0Var.g().G(AbstractC1703f.b(this.f15911q)).I().v(AbstractC1703f.c());
    }

    @Override // f4.r
    protected boolean n(BluetoothGatt bluetoothGatt) {
        this.f15911q.setValue(this.f15912r);
        BluetoothGattCharacteristic characteristic = this.f15911q.getCharacteristic();
        int writeType = characteristic.getWriteType();
        characteristic.setWriteType(this.f15913s);
        boolean zWriteDescriptor = bluetoothGatt.writeDescriptor(this.f15911q);
        characteristic.setWriteType(writeType);
        return zWriteDescriptor;
    }

    @Override // f4.r
    public String toString() {
        return "DescriptorWriteOperation{" + super.toString() + ", descriptor=" + new AbstractC1587b.a(this.f15911q.getUuid(), this.f15912r, true) + '}';
    }
}
