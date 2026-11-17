package h4;

import android.bluetooth.BluetoothGattCharacteristic;
import com.polidea.rxandroidble2.internal.BleIllegalOperationException;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: h4.H, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1530H extends AbstractC1526D {
    public C1530H(C1527E c1527e) {
        super(c1527e);
    }

    @Override // h4.AbstractC1526D
    public BleIllegalOperationException a(BluetoothGattCharacteristic bluetoothGattCharacteristic, int i6) {
        f4.p.r(this.f15551a.a(bluetoothGattCharacteristic, i6), new Object[0]);
        return null;
    }
}
