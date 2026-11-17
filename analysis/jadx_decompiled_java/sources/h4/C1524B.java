package h4;

import android.bluetooth.BluetoothGattCharacteristic;
import com.polidea.rxandroidble2.internal.BleIllegalOperationException;
import u4.AbstractC1983b;
import x4.InterfaceC2049a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: h4.B, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1524B {

    /* renamed from: a, reason: collision with root package name */
    final AbstractC1526D f15546a;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: h4.B$a */
    class a implements InterfaceC2049a {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ BluetoothGattCharacteristic f15547a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f15548b;

        a(BluetoothGattCharacteristic bluetoothGattCharacteristic, int i6) {
            this.f15547a = bluetoothGattCharacteristic;
            this.f15548b = i6;
        }

        @Override // x4.InterfaceC2049a
        public void run() {
            BleIllegalOperationException bleIllegalOperationExceptionA;
            int properties = this.f15547a.getProperties();
            int i6 = this.f15548b;
            if ((properties & i6) == 0 && (bleIllegalOperationExceptionA = C1524B.this.f15546a.a(this.f15547a, i6)) != null) {
                throw bleIllegalOperationExceptionA;
            }
        }
    }

    public C1524B(AbstractC1526D abstractC1526D) {
        this.f15546a = abstractC1526D;
    }

    public AbstractC1983b a(BluetoothGattCharacteristic bluetoothGattCharacteristic, int i6) {
        return AbstractC1983b.i(new a(bluetoothGattCharacteristic, i6));
    }
}
