package f4;

import android.bluetooth.BluetoothDevice;
import com.polidea.rxandroidble2.exceptions.BleAlreadyConnectedException;
import d4.InterfaceC1395N;
import d4.InterfaceC1397P;
import d4.z;
import h4.InterfaceC1556n;
import i4.AbstractC1587b;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import m4.C1707j;
import x4.InterfaceC2049a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
class l implements InterfaceC1397P {

    /* renamed from: a, reason: collision with root package name */
    final BluetoothDevice f15392a;

    /* renamed from: b, reason: collision with root package name */
    final InterfaceC1556n f15393b;

    /* renamed from: c, reason: collision with root package name */
    private final J3.b f15394c;

    /* renamed from: d, reason: collision with root package name */
    private final C1707j f15395d;

    /* renamed from: e, reason: collision with root package name */
    final AtomicBoolean f15396e = new AtomicBoolean(false);

    l(BluetoothDevice bluetoothDevice, InterfaceC1556n interfaceC1556n, J3.b bVar, C1707j c1707j) {
        this.f15392a = bluetoothDevice;
        this.f15393b = interfaceC1556n;
        this.f15394c = bVar;
        this.f15395d = c1707j;
    }

    public static /* synthetic */ u4.o e(final l lVar, z zVar) {
        return lVar.f15396e.compareAndSet(false, true) ? lVar.f15393b.a(zVar).v(new InterfaceC2049a() { // from class: f4.k
            @Override // x4.InterfaceC2049a
            public final void run() {
                this.f15391a.f15396e.set(false);
            }
        }) : u4.l.E(new BleAlreadyConnectedException(lVar.f15392a.getAddress()));
    }

    private String g(boolean z6) {
        return (!z6 || this.f15395d.a()) ? this.f15392a.getName() : "[NO BLUETOOTH_CONNECT PERMISSION]";
    }

    @Override // d4.InterfaceC1397P
    public u4.l a(boolean z6) {
        return f(new z.a().b(z6).c(true).a());
    }

    @Override // d4.InterfaceC1397P
    public InterfaceC1395N.a b() {
        return (InterfaceC1395N.a) this.f15394c.L0();
    }

    @Override // d4.InterfaceC1397P
    public String c() {
        return this.f15392a.getAddress();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof l) {
            return this.f15392a.equals(((l) obj).f15392a);
        }
        return false;
    }

    public u4.l f(final z zVar) {
        return u4.l.p(new Callable() { // from class: f4.j
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return l.e(this.f15389m, zVar);
            }
        });
    }

    @Override // d4.InterfaceC1397P
    public String getName() {
        return g(false);
    }

    public int hashCode() {
        return this.f15392a.hashCode();
    }

    public String toString() {
        return "RxBleDeviceImpl{" + AbstractC1587b.d(this.f15392a.getAddress()) + ", name=" + g(true) + '}';
    }
}
