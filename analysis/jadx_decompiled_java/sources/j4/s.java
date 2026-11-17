package j4;

import android.bluetooth.le.ScanCallback;
import android.bluetooth.le.ScanRecord;
import android.bluetooth.le.ScanResult;
import com.facebook.react.uimanager.ViewDefaults;
import com.facebook.react.uimanager.events.PointerEventHelper;
import com.polidea.rxandroidble2.exceptions.BleScanException;
import i4.AbstractC1587b;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import k4.C1632b;
import k4.C1636f;
import k4.C1637g;
import m4.C1694F;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class s extends q {

    /* renamed from: n, reason: collision with root package name */
    final C1637g f15962n;

    /* renamed from: o, reason: collision with root package name */
    private final C1632b f15963o;

    /* renamed from: p, reason: collision with root package name */
    private final n4.g f15964p;

    /* renamed from: q, reason: collision with root package name */
    final C1636f f15965q;

    /* renamed from: r, reason: collision with root package name */
    private final n4.d[] f15966r;

    /* renamed from: s, reason: collision with root package name */
    private u4.m f15967s;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class a extends ScanCallback {
        a() {
        }

        @Override // android.bluetooth.le.ScanCallback
        public void onBatchScanResults(List list) {
            u4.m mVar;
            Iterator it = list.iterator();
            while (it.hasNext()) {
                k4.q qVarC = s.this.f15962n.c((ScanResult) it.next());
                if (s.this.f15965q.b(qVarC) && (mVar = s.this.f15967s) != null) {
                    mVar.d(qVarC);
                }
            }
        }

        @Override // android.bluetooth.le.ScanCallback
        public void onScanFailed(int i6) {
            u4.m mVar = s.this.f15967s;
            if (mVar != null) {
                mVar.c(new BleScanException(s.r(i6)));
            }
        }

        @Override // android.bluetooth.le.ScanCallback
        public void onScanResult(int i6, ScanResult scanResult) {
            u4.m mVar;
            if (!s.this.f15965q.a() && f4.p.l(3) && f4.p.i()) {
                ScanRecord scanRecord = scanResult.getScanRecord();
                f4.p.b("%s, name=%s, rssi=%d, data=%s", AbstractC1587b.d(scanResult.getDevice().getAddress()), scanResult.getDevice().getName(), Integer.valueOf(scanResult.getRssi()), AbstractC1587b.a(scanRecord != null ? scanRecord.getBytes() : null));
            }
            k4.q qVarA = s.this.f15962n.a(i6, scanResult);
            if (!s.this.f15965q.b(qVarA) || (mVar = s.this.f15967s) == null) {
                return;
            }
            mVar.d(qVarA);
        }
    }

    public s(C1694F c1694f, C1637g c1637g, C1632b c1632b, n4.g gVar, C1636f c1636f, n4.d[] dVarArr) {
        super(c1694f);
        this.f15962n = c1637g;
        this.f15964p = gVar;
        this.f15965q = c1636f;
        this.f15966r = dVarArr;
        this.f15963o = c1632b;
        this.f15967s = null;
    }

    static int r(int i6) {
        if (i6 == 1) {
            return 5;
        }
        if (i6 == 2) {
            return 6;
        }
        if (i6 == 3) {
            return 7;
        }
        if (i6 == 4) {
            return 8;
        }
        if (i6 == 5) {
            return 9;
        }
        f4.p.r("Encountered unknown scanning error code: %d -> check android.bluetooth.le.ScanCallback", new Object[0]);
        return ViewDefaults.NUMBER_OF_LINES;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // j4.q
    /* renamed from: q, reason: merged with bridge method [inline-methods] */
    public ScanCallback m(u4.m mVar) {
        this.f15967s = mVar;
        return new a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // j4.q
    /* renamed from: s, reason: merged with bridge method [inline-methods] */
    public boolean n(C1694F c1694f, ScanCallback scanCallback) {
        if (this.f15965q.a()) {
            f4.p.b("No library side filtering —> debug logs of scanned devices disabled", new Object[0]);
        }
        c1694f.d(this.f15963o.c(this.f15966r), this.f15963o.d(this.f15964p), scanCallback);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // j4.q
    /* renamed from: t, reason: merged with bridge method [inline-methods] */
    public void o(C1694F c1694f, ScanCallback scanCallback) {
        c1694f.f(scanCallback);
        u4.m mVar = this.f15967s;
        if (mVar != null) {
            mVar.b();
            this.f15967s = null;
        }
    }

    public String toString() {
        String str;
        n4.d[] dVarArr = this.f15966r;
        boolean z6 = dVarArr == null || dVarArr.length == 0;
        boolean zA = this.f15965q.a();
        StringBuilder sb = new StringBuilder();
        sb.append("ScanOperationApi21{");
        String str2 = PointerEventHelper.POINTER_TYPE_UNKNOWN;
        if (z6) {
            str = PointerEventHelper.POINTER_TYPE_UNKNOWN;
        } else {
            str = "ANY_MUST_MATCH -> nativeFilters=" + Arrays.toString(this.f15966r);
        }
        sb.append(str);
        sb.append((z6 || zA) ? PointerEventHelper.POINTER_TYPE_UNKNOWN : " and then ");
        if (!zA) {
            str2 = "ANY_MUST_MATCH -> " + this.f15965q;
        }
        sb.append(str2);
        sb.append('}');
        return sb.toString();
    }
}
