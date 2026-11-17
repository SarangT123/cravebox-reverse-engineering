package k4;

import android.bluetooth.le.ScanResult;
import n4.EnumC1730b;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class o implements k {
    @Override // k4.k
    public EnumC1730b a(ScanResult scanResult) {
        return scanResult.isConnectable() ? EnumC1730b.CONNECTABLE : EnumC1730b.NOT_CONNECTABLE;
    }
}
