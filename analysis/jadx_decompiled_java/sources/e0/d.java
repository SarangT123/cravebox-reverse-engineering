package e0;

import android.bluetooth.BluetoothGattCharacteristic;
import com.bleplx.adapter.exceptions.CannotMonitorCharacteristicException;
import com.polidea.rxandroidble2.exceptions.BleAlreadyConnectedException;
import com.polidea.rxandroidble2.exceptions.BleCannotSetCharacteristicNotificationException;
import com.polidea.rxandroidble2.exceptions.BleCharacteristicNotFoundException;
import com.polidea.rxandroidble2.exceptions.BleConflictingNotificationAlreadySetException;
import com.polidea.rxandroidble2.exceptions.BleDisconnectedException;
import com.polidea.rxandroidble2.exceptions.BleGattCallbackTimeoutException;
import com.polidea.rxandroidble2.exceptions.BleGattCannotStartException;
import com.polidea.rxandroidble2.exceptions.BleGattCharacteristicException;
import com.polidea.rxandroidble2.exceptions.BleGattDescriptorException;
import com.polidea.rxandroidble2.exceptions.BleGattException;
import com.polidea.rxandroidble2.exceptions.BleScanException;
import com.polidea.rxandroidble2.exceptions.BleServiceNotFoundException;
import e4.C1452a;
import f0.l;
import java.util.UUID;
import java.util.concurrent.TimeoutException;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class d {
    private C1425a a(int i6, String str, C1452a c1452a, String str2, String str3, String str4, String str5) {
        if (C1452a.f15335b == c1452a) {
            C1425a c1425a = new C1425a(b.DeviceDisconnected, str, Integer.valueOf(i6));
            c1425a.f15206p = str2;
            return c1425a;
        }
        if (C1452a.f15336c == c1452a) {
            C1425a c1425a2 = new C1425a(b.ServicesDiscoveryFailed, str, Integer.valueOf(i6));
            c1425a2.f15206p = str2;
            return c1425a2;
        }
        if (C1452a.f15337d == c1452a || C1452a.f15340g == c1452a) {
            C1425a c1425a3 = new C1425a(b.CharacteristicReadFailed, str, Integer.valueOf(i6));
            c1425a3.f15206p = str2;
            c1425a3.f15207q = str3;
            c1425a3.f15208r = str4;
            return c1425a3;
        }
        if (C1452a.f15338e == c1452a || C1452a.f15339f == c1452a || C1452a.f15343j == c1452a) {
            C1425a c1425a4 = new C1425a(b.CharacteristicWriteFailed, str, Integer.valueOf(i6));
            c1425a4.f15206p = str2;
            c1425a4.f15207q = str3;
            c1425a4.f15208r = str4;
            return c1425a4;
        }
        if (C1452a.f15341h == c1452a) {
            C1425a c1425a5 = new C1425a(b.DescriptorReadFailed, str, Integer.valueOf(i6));
            c1425a5.f15206p = str2;
            c1425a5.f15207q = str3;
            c1425a5.f15208r = str4;
            c1425a5.f15209s = str5;
            return c1425a5;
        }
        if (C1452a.f15342i == c1452a) {
            C1425a c1425a6 = new C1425a(b.DescriptorWriteFailed, str, Integer.valueOf(i6));
            c1425a6.f15206p = str2;
            c1425a6.f15207q = str3;
            c1425a6.f15208r = str4;
            c1425a6.f15209s = str5;
            return c1425a6;
        }
        if (C1452a.f15344k == c1452a) {
            C1425a c1425a7 = new C1425a(b.DeviceRSSIReadFailed, str, Integer.valueOf(i6));
            c1425a7.f15206p = str2;
            return c1425a7;
        }
        if (C1452a.f15345l != c1452a) {
            return new C1425a(b.UnknownError, str, Integer.valueOf(i6));
        }
        C1425a c1425a8 = new C1425a(b.DeviceMTUChangeFailed, str, Integer.valueOf(i6));
        c1425a8.f15206p = str2;
        return c1425a8;
    }

    private C1425a b(BleScanException bleScanException) {
        int iB = bleScanException.b();
        return iB != 1 ? iB != 2 ? iB != 3 ? iB != 4 ? new C1425a(b.ScanStartFailed, bleScanException.getMessage(), null) : new C1425a(b.LocationServicesDisabled, bleScanException.getMessage(), null) : new C1425a(b.BluetoothUnauthorized, bleScanException.getMessage(), null) : new C1425a(b.BluetoothUnsupported, bleScanException.getMessage(), null) : new C1425a(b.BluetoothPoweredOff, bleScanException.getMessage(), null);
    }

    public C1425a c(Throwable th) {
        if (th instanceof CannotMonitorCharacteristicException) {
            com.bleplx.adapter.a aVarA = ((CannotMonitorCharacteristicException) th).a();
            return c.b(th.getMessage(), null, l.c(aVarA.g()), l.c(aVarA.h()));
        }
        if (th instanceof TimeoutException) {
            return new C1425a(b.OperationTimedOut, th.getMessage(), null);
        }
        if (th instanceof BleAlreadyConnectedException) {
            return new C1425a(b.DeviceAlreadyConnected, th.getMessage(), null);
        }
        if (th instanceof BleCannotSetCharacteristicNotificationException) {
            BluetoothGattCharacteristic bluetoothGattCharacteristicB = ((BleCannotSetCharacteristicNotificationException) th).b();
            return c.b(th.getMessage(), null, l.c(bluetoothGattCharacteristicB.getService().getUuid()), l.c(bluetoothGattCharacteristicB.getUuid()));
        }
        if (th instanceof BleCharacteristicNotFoundException) {
            UUID uuidA = ((BleCharacteristicNotFoundException) th).a();
            C1425a c1425a = new C1425a(b.CharacteristicNotFound, th.getMessage(), null);
            c1425a.f15208r = l.c(uuidA);
            return c1425a;
        }
        if (th instanceof BleConflictingNotificationAlreadySetException) {
            return c.b(th.getMessage(), null, null, l.c(((BleConflictingNotificationAlreadySetException) th).a()));
        }
        if (th instanceof BleDisconnectedException) {
            BleDisconnectedException bleDisconnectedException = (BleDisconnectedException) th;
            C1425a c1425a2 = new C1425a(b.DeviceDisconnected, th.getMessage(), Integer.valueOf(bleDisconnectedException.f14198n));
            c1425a2.f15206p = bleDisconnectedException.f14197m;
            return c1425a2;
        }
        if (th instanceof BleScanException) {
            return b((BleScanException) th);
        }
        if (th instanceof BleServiceNotFoundException) {
            C1425a c1425a3 = new C1425a(b.ServiceNotFound, th.getMessage(), null);
            c1425a3.f15207q = l.c(((BleServiceNotFoundException) th).a());
            return c1425a3;
        }
        if (th instanceof BleGattCallbackTimeoutException) {
            return new C1425a(b.OperationTimedOut, th.getMessage(), Integer.valueOf(((BleGattCallbackTimeoutException) th).e()));
        }
        if (th instanceof BleGattCannotStartException) {
            return new C1425a(b.OperationStartFailed, th.getMessage(), Integer.valueOf(((BleGattCannotStartException) th).e()));
        }
        if (th instanceof BleGattCharacteristicException) {
            BleGattCharacteristicException bleGattCharacteristicException = (BleGattCharacteristicException) th;
            return a(bleGattCharacteristicException.e(), th.getMessage(), bleGattCharacteristicException.b(), bleGattCharacteristicException.c(), l.c(bleGattCharacteristicException.f14199p.getService().getUuid()), l.c(bleGattCharacteristicException.f14199p.getUuid()), null);
        }
        if (th instanceof BleGattDescriptorException) {
            BleGattDescriptorException bleGattDescriptorException = (BleGattDescriptorException) th;
            return a(bleGattDescriptorException.e(), th.getMessage(), bleGattDescriptorException.b(), bleGattDescriptorException.c(), l.c(bleGattDescriptorException.f14200p.getCharacteristic().getService().getUuid()), l.c(bleGattDescriptorException.f14200p.getCharacteristic().getUuid()), l.c(bleGattDescriptorException.f14200p.getUuid()));
        }
        if (!(th instanceof BleGattException)) {
            return new C1425a(b.UnknownError, th.toString(), null);
        }
        BleGattException bleGattException = (BleGattException) th;
        return a(bleGattException.e(), th.getMessage(), bleGattException.b(), bleGattException.c(), null, null, null);
    }
}
