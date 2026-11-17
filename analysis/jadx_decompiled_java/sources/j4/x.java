package j4;

import android.bluetooth.BluetoothGatt;
import com.polidea.rxandroidble2.exceptions.BleGattCallbackTimeoutException;
import d4.C1398Q;
import e4.C1452a;
import h4.j0;
import i4.C1588c;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import x4.InterfaceC2052d;
import x4.InterfaceC2053e;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class x extends f4.r {

    /* renamed from: q, reason: collision with root package name */
    final BluetoothGatt f15974q;

    /* renamed from: r, reason: collision with root package name */
    final C1588c f15975r;

    x(j0 j0Var, BluetoothGatt bluetoothGatt, C1588c c1588c, y yVar) {
        super(bluetoothGatt, j0Var, C1452a.f15336c, yVar);
        this.f15974q = bluetoothGatt;
        this.f15975r = c1588c;
    }

    public static /* synthetic */ u4.w r(final BluetoothGatt bluetoothGatt, u4.r rVar) {
        return bluetoothGatt.getServices().size() == 0 ? u4.s.o(new BleGattCallbackTimeoutException(bluetoothGatt, C1452a.f15336c)) : u4.s.F(5L, TimeUnit.SECONDS, rVar).r(new InterfaceC2053e() { // from class: j4.v
            @Override // x4.InterfaceC2053e
            public final Object apply(Object obj) {
                return u4.s.t(new Callable() { // from class: j4.w
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        return x.s(bluetoothGatt);
                    }
                });
            }
        });
    }

    public static /* synthetic */ C1398Q s(BluetoothGatt bluetoothGatt) {
        return new C1398Q(bluetoothGatt.getServices());
    }

    @Override // f4.r
    protected u4.s m(j0 j0Var) {
        return j0Var.j().I().n(new InterfaceC2052d() { // from class: j4.t
            @Override // x4.InterfaceC2052d
            public final void accept(Object obj) {
                x xVar = this.f15969m;
                xVar.f15975r.m((C1398Q) obj, xVar.f15974q.getDevice());
            }
        });
    }

    @Override // f4.r
    protected boolean n(BluetoothGatt bluetoothGatt) {
        return bluetoothGatt.discoverServices();
    }

    @Override // f4.r
    protected u4.s o(final BluetoothGatt bluetoothGatt, j0 j0Var, final u4.r rVar) {
        return u4.s.h(new Callable() { // from class: j4.u
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return x.r(bluetoothGatt, rVar);
            }
        });
    }

    @Override // f4.r
    public String toString() {
        return "ServiceDiscoveryOperation{" + super.toString() + '}';
    }
}
