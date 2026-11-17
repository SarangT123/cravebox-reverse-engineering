package k4;

import android.bluetooth.le.ScanRecord;
import android.os.Build;
import android.os.ParcelUuid;
import java.util.List;
import m4.C1696H;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class z implements n4.e {

    /* renamed from: a, reason: collision with root package name */
    private final ScanRecord f16137a;

    /* renamed from: b, reason: collision with root package name */
    private final C1696H f16138b;

    public z(ScanRecord scanRecord, C1696H c1696h) {
        this.f16137a = scanRecord;
        this.f16138b = c1696h;
    }

    @Override // n4.e
    public String a() {
        return this.f16137a.getDeviceName();
    }

    @Override // n4.e
    public byte[] b() {
        return this.f16137a.getBytes();
    }

    @Override // n4.e
    public byte[] c(int i6) {
        return this.f16137a.getManufacturerSpecificData(i6);
    }

    @Override // n4.e
    public List d() {
        return Build.VERSION.SDK_INT >= 29 ? this.f16137a.getServiceSolicitationUuids() : this.f16138b.b(this.f16137a.getBytes()).d();
    }

    @Override // n4.e
    public List e() {
        return this.f16137a.getServiceUuids();
    }

    @Override // n4.e
    public byte[] f(ParcelUuid parcelUuid) {
        return this.f16137a.getServiceData(parcelUuid);
    }
}
