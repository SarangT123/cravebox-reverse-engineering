package m4;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.le.BluetoothLeScanner;
import android.bluetooth.le.ScanCallback;
import android.bluetooth.le.ScanFilter;
import android.bluetooth.le.ScanSettings;
import com.polidea.rxandroidble2.exceptions.BleException;
import java.util.List;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: m4.F, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1694F {

    /* renamed from: b, reason: collision with root package name */
    private static BleException f16434b = new BleException("bluetoothAdapter is null");

    /* renamed from: a, reason: collision with root package name */
    private final BluetoothAdapter f16435a;

    public C1694F(BluetoothAdapter bluetoothAdapter) {
        this.f16435a = bluetoothAdapter;
    }

    public BluetoothDevice a(String str) {
        BluetoothAdapter bluetoothAdapter = this.f16435a;
        if (bluetoothAdapter != null) {
            return bluetoothAdapter.getRemoteDevice(str);
        }
        throw f16434b;
    }

    public boolean b() {
        return this.f16435a != null;
    }

    public boolean c() {
        BluetoothAdapter bluetoothAdapter = this.f16435a;
        return bluetoothAdapter != null && bluetoothAdapter.isEnabled();
    }

    public void d(List list, ScanSettings scanSettings, ScanCallback scanCallback) {
        BluetoothAdapter bluetoothAdapter = this.f16435a;
        if (bluetoothAdapter == null) {
            throw f16434b;
        }
        bluetoothAdapter.getBluetoothLeScanner().startScan((List<ScanFilter>) list, scanSettings, scanCallback);
    }

    public boolean e(BluetoothAdapter.LeScanCallback leScanCallback) {
        BluetoothAdapter bluetoothAdapter = this.f16435a;
        if (bluetoothAdapter != null) {
            return bluetoothAdapter.startLeScan(leScanCallback);
        }
        throw f16434b;
    }

    public void f(ScanCallback scanCallback) {
        BluetoothAdapter bluetoothAdapter = this.f16435a;
        if (bluetoothAdapter == null) {
            throw f16434b;
        }
        if (!bluetoothAdapter.isEnabled()) {
            f4.p.q("BluetoothAdapter is disabled, calling BluetoothLeScanner.stopScan(ScanCallback) may cause IllegalStateException", new Object[0]);
            return;
        }
        BluetoothLeScanner bluetoothLeScanner = this.f16435a.getBluetoothLeScanner();
        if (bluetoothLeScanner == null) {
            f4.p.r("Cannot call BluetoothLeScanner.stopScan(ScanCallback) on 'null' reference; BluetoothAdapter.isEnabled() == %b", Boolean.valueOf(this.f16435a.isEnabled()));
        } else {
            bluetoothLeScanner.stopScan(scanCallback);
        }
    }

    public void g(BluetoothAdapter.LeScanCallback leScanCallback) {
        BluetoothAdapter bluetoothAdapter = this.f16435a;
        if (bluetoothAdapter == null) {
            throw f16434b;
        }
        bluetoothAdapter.stopLeScan(leScanCallback);
    }
}
