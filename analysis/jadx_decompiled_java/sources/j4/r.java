package j4;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import com.facebook.react.uimanager.events.PointerEventHelper;
import i4.AbstractC1587b;
import k4.C1636f;
import k4.C1637g;
import m4.C1694F;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class r extends q {

    /* renamed from: n, reason: collision with root package name */
    final C1637g f15958n;

    /* renamed from: o, reason: collision with root package name */
    final C1636f f15959o;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class a implements BluetoothAdapter.LeScanCallback {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ u4.m f15960a;

        a(u4.m mVar) {
            this.f15960a = mVar;
        }

        @Override // android.bluetooth.BluetoothAdapter.LeScanCallback
        public void onLeScan(BluetoothDevice bluetoothDevice, int i6, byte[] bArr) {
            if (!r.this.f15959o.a() && f4.p.l(3) && f4.p.i()) {
                f4.p.b("%s, name=%s, rssi=%d, data=%s", AbstractC1587b.d(bluetoothDevice.getAddress()), bluetoothDevice.getName(), Integer.valueOf(i6), AbstractC1587b.a(bArr));
            }
            k4.q qVarB = r.this.f15958n.b(bluetoothDevice, i6, bArr);
            if (r.this.f15959o.b(qVarB)) {
                this.f15960a.d(qVarB);
            }
        }
    }

    public r(C1694F c1694f, C1637g c1637g, C1636f c1636f) {
        super(c1694f);
        this.f15958n = c1637g;
        this.f15959o = c1636f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // j4.q
    /* renamed from: p, reason: merged with bridge method [inline-methods] */
    public BluetoothAdapter.LeScanCallback m(u4.m mVar) {
        return new a(mVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // j4.q
    /* renamed from: q, reason: merged with bridge method [inline-methods] */
    public boolean n(C1694F c1694f, BluetoothAdapter.LeScanCallback leScanCallback) {
        if (this.f15959o.a()) {
            f4.p.b("No library side filtering —> debug logs of scanned devices disabled", new Object[0]);
        }
        return c1694f.e(leScanCallback);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // j4.q
    /* renamed from: r, reason: merged with bridge method [inline-methods] */
    public void o(C1694F c1694f, BluetoothAdapter.LeScanCallback leScanCallback) {
        c1694f.g(leScanCallback);
    }

    public String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append("ScanOperationApi18{");
        if (this.f15959o.a()) {
            str = PointerEventHelper.POINTER_TYPE_UNKNOWN;
        } else {
            str = "ANY_MUST_MATCH -> " + this.f15959o;
        }
        sb.append(str);
        sb.append('}');
        return sb.toString();
    }
}
