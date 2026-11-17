package k4;

import android.bluetooth.BluetoothDevice;
import android.bluetooth.le.ScanResult;
import m4.C1696H;
import n4.EnumC1730b;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: k4.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1637g {

    /* renamed from: a, reason: collision with root package name */
    private final C1696H f16105a;

    /* renamed from: b, reason: collision with root package name */
    private final k f16106b;

    public C1637g(C1696H c1696h, k kVar) {
        this.f16105a = c1696h;
        this.f16106b = kVar;
    }

    private static n4.c d(int i6) {
        if (i6 == 1) {
            return n4.c.CALLBACK_TYPE_ALL_MATCHES;
        }
        if (i6 == 2) {
            return n4.c.CALLBACK_TYPE_FIRST_MATCH;
        }
        if (i6 == 4) {
            return n4.c.CALLBACK_TYPE_MATCH_LOST;
        }
        f4.p.r("Unknown callback type %d -> check android.bluetooth.le.ScanSettings", Integer.valueOf(i6));
        return n4.c.CALLBACK_TYPE_UNKNOWN;
    }

    public q a(int i6, ScanResult scanResult) {
        return new q(scanResult.getDevice(), scanResult.getRssi(), scanResult.getTimestampNanos(), new z(scanResult.getScanRecord(), this.f16105a), d(i6), this.f16106b.a(scanResult));
    }

    public q b(BluetoothDevice bluetoothDevice, int i6, byte[] bArr) {
        return new q(bluetoothDevice, i6, System.nanoTime(), this.f16105a.b(bArr), n4.c.CALLBACK_TYPE_UNSPECIFIED, EnumC1730b.LEGACY_UNKNOWN);
    }

    public q c(ScanResult scanResult) {
        return new q(scanResult.getDevice(), scanResult.getRssi(), scanResult.getTimestampNanos(), new z(scanResult.getScanRecord(), this.f16105a), n4.c.CALLBACK_TYPE_BATCH, this.f16106b.a(scanResult));
    }
}
