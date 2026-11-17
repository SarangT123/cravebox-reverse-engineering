package h4;

import android.bluetooth.BluetoothGattCharacteristic;
import com.polidea.rxandroidble2.internal.BleIllegalOperationException;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class n0 extends AbstractC1526D {
    public n0(C1527E c1527e) {
        super(c1527e);
    }

    @Override // h4.AbstractC1526D
    public BleIllegalOperationException a(BluetoothGattCharacteristic bluetoothGattCharacteristic, int i6) {
        return new BleIllegalOperationException(this.f15551a.a(bluetoothGattCharacteristic, i6), bluetoothGattCharacteristic.getUuid(), bluetoothGattCharacteristic.getProperties(), i6);
    }
}
