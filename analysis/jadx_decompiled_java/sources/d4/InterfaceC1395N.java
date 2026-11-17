package d4;

import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattDescriptor;
import java.util.concurrent.TimeUnit;
import u4.AbstractC1983b;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: d4.N, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public interface InterfaceC1395N {

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: d4.N$a */
    public enum a {
        CONNECTING("CONNECTING"),
        CONNECTED("CONNECTED"),
        DISCONNECTED("DISCONNECTED"),
        DISCONNECTING("DISCONNECTING");


        /* renamed from: m, reason: collision with root package name */
        private final String f15149m;

        a(String str) {
            this.f15149m = str;
        }

        @Override // java.lang.Enum
        public String toString() {
            return "RxBleConnectionState{" + this.f15149m + '}';
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: d4.N$b */
    public interface b extends u4.p {
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: d4.N$c */
    public interface c extends u4.p {

        /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
        /* renamed from: d4.N$c$a */
        public static class a {
        }
    }

    int a();

    u4.s b();

    u4.l c(InterfaceC1396O interfaceC1396O);

    u4.s d(BluetoothGattCharacteristic bluetoothGattCharacteristic);

    u4.l e(BluetoothGattCharacteristic bluetoothGattCharacteristic, EnumC1385D enumC1385D);

    AbstractC1983b f(int i6, long j6, TimeUnit timeUnit);

    u4.s g(int i6);

    u4.s h(BluetoothGattCharacteristic bluetoothGattCharacteristic, byte[] bArr);

    u4.l i(BluetoothGattCharacteristic bluetoothGattCharacteristic, EnumC1385D enumC1385D);

    u4.s j();

    AbstractC1983b k(BluetoothGattDescriptor bluetoothGattDescriptor, byte[] bArr);

    u4.s l(BluetoothGattDescriptor bluetoothGattDescriptor);
}
