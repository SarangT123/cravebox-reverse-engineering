package f4;

import android.bluetooth.BluetoothGatt;
import android.os.DeadObjectException;
import com.polidea.rxandroidble2.exceptions.BleDisconnectedException;
import com.polidea.rxandroidble2.exceptions.BleException;
import com.polidea.rxandroidble2.exceptions.BleGattCallbackTimeoutException;
import com.polidea.rxandroidble2.exceptions.BleGattCannotStartException;
import e4.C1452a;
import h4.j0;
import i4.AbstractC1587b;
import j4.y;
import java.util.concurrent.TimeUnit;
import m4.C1693E;
import u4.s;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class r extends i {

    /* renamed from: m, reason: collision with root package name */
    private final BluetoothGatt f15409m;

    /* renamed from: n, reason: collision with root package name */
    private final j0 f15410n;

    /* renamed from: o, reason: collision with root package name */
    private final C1452a f15411o;

    /* renamed from: p, reason: collision with root package name */
    private final y f15412p;

    public r(BluetoothGatt bluetoothGatt, j0 j0Var, C1452a c1452a, y yVar) {
        this.f15409m = bluetoothGatt;
        this.f15410n = j0Var;
        this.f15411o = c1452a;
        this.f15412p = yVar;
    }

    @Override // f4.i
    protected final void i(u4.m mVar, l4.i iVar) {
        C1693E c1693e = new C1693E(mVar, iVar);
        s sVarM = m(this.f15410n);
        y yVar = this.f15412p;
        long j6 = yVar.f15976a;
        TimeUnit timeUnit = yVar.f15977b;
        u4.r rVar = yVar.f15978c;
        sVarM.D(j6, timeUnit, rVar, o(this.f15409m, this.f15410n, rVar)).G().a(c1693e);
        if (n(this.f15409m)) {
            return;
        }
        c1693e.cancel();
        c1693e.onError(new BleGattCannotStartException(this.f15409m, this.f15411o));
    }

    @Override // f4.i
    protected BleException j(DeadObjectException deadObjectException) {
        return new BleDisconnectedException(deadObjectException, this.f15409m.getDevice().getAddress(), -1);
    }

    protected abstract s m(j0 j0Var);

    protected abstract boolean n(BluetoothGatt bluetoothGatt);

    protected s o(BluetoothGatt bluetoothGatt, j0 j0Var, u4.r rVar) {
        return s.o(new BleGattCallbackTimeoutException(this.f15409m, this.f15411o));
    }

    public String toString() {
        return AbstractC1587b.c(this.f15409m);
    }
}
