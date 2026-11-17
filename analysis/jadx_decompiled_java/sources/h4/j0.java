package h4;

import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCallback;
import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattDescriptor;
import com.polidea.rxandroidble2.exceptions.BleDisconnectedException;
import com.polidea.rxandroidble2.exceptions.BleGattCharacteristicException;
import com.polidea.rxandroidble2.exceptions.BleGattDescriptorException;
import com.polidea.rxandroidble2.exceptions.BleGattException;
import d4.C1398Q;
import d4.InterfaceC1383B;
import d4.InterfaceC1395N;
import e4.C1452a;
import i4.AbstractC1587b;
import java.util.concurrent.TimeUnit;
import m4.C1702e;
import m4.C1704g;
import x4.InterfaceC2053e;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class j0 {

    /* renamed from: a, reason: collision with root package name */
    private final u4.r f15655a;

    /* renamed from: b, reason: collision with root package name */
    final C1543a f15656b;

    /* renamed from: c, reason: collision with root package name */
    final C1567y f15657c;

    /* renamed from: d, reason: collision with root package name */
    final C1539Q f15658d;

    /* renamed from: e, reason: collision with root package name */
    final J3.c f15659e = J3.c.J0();

    /* renamed from: f, reason: collision with root package name */
    final c f15660f = new c();

    /* renamed from: g, reason: collision with root package name */
    final c f15661g = new c();

    /* renamed from: h, reason: collision with root package name */
    final c f15662h = new c();

    /* renamed from: i, reason: collision with root package name */
    final J3.d f15663i = J3.c.J0().H0();

    /* renamed from: j, reason: collision with root package name */
    final c f15664j = new c();

    /* renamed from: k, reason: collision with root package name */
    final c f15665k = new c();

    /* renamed from: l, reason: collision with root package name */
    final c f15666l = new c();

    /* renamed from: m, reason: collision with root package name */
    final c f15667m = new c();

    /* renamed from: n, reason: collision with root package name */
    final c f15668n = new c();

    /* renamed from: o, reason: collision with root package name */
    private final InterfaceC2053e f15669o = new a();

    /* renamed from: p, reason: collision with root package name */
    private final BluetoothGattCallback f15670p = new b();

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class a implements InterfaceC2053e {
        a() {
        }

        @Override // x4.InterfaceC2053e
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public u4.l apply(BleGattException bleGattException) {
            return u4.l.E(bleGattException);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class b extends BluetoothGattCallback {
        b() {
        }

        private boolean a(int i6) {
            return i6 == 0 || i6 == 3;
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public void onCharacteristicChanged(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic) {
            AbstractC1587b.l("onCharacteristicChanged", bluetoothGatt, bluetoothGattCharacteristic, true);
            j0.this.f15658d.a(bluetoothGatt, bluetoothGattCharacteristic);
            super.onCharacteristicChanged(bluetoothGatt, bluetoothGattCharacteristic);
            if (j0.this.f15663i.G0()) {
                j0.this.f15663i.accept(new C1704g(bluetoothGattCharacteristic.getUuid(), Integer.valueOf(bluetoothGattCharacteristic.getInstanceId()), bluetoothGattCharacteristic.getValue()));
            }
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public void onCharacteristicRead(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, int i6) {
            AbstractC1587b.j("onCharacteristicRead", bluetoothGatt, i6, bluetoothGattCharacteristic, true);
            j0.this.f15658d.g(bluetoothGatt, bluetoothGattCharacteristic, i6);
            super.onCharacteristicRead(bluetoothGatt, bluetoothGattCharacteristic, i6);
            if (!j0.this.f15661g.a() || j0.o(j0.this.f15661g, bluetoothGatt, bluetoothGattCharacteristic, i6, C1452a.f15337d)) {
                return;
            }
            j0.this.f15661g.f15673a.accept(new C1702e(bluetoothGattCharacteristic.getUuid(), bluetoothGattCharacteristic.getValue()));
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public void onCharacteristicWrite(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, int i6) {
            AbstractC1587b.j("onCharacteristicWrite", bluetoothGatt, i6, bluetoothGattCharacteristic, false);
            j0.this.f15658d.k(bluetoothGatt, bluetoothGattCharacteristic, i6);
            super.onCharacteristicWrite(bluetoothGatt, bluetoothGattCharacteristic, i6);
            if (!j0.this.f15662h.a() || j0.o(j0.this.f15662h, bluetoothGatt, bluetoothGattCharacteristic, i6, C1452a.f15338e)) {
                return;
            }
            j0.this.f15662h.f15673a.accept(new C1702e(bluetoothGattCharacteristic.getUuid(), bluetoothGattCharacteristic.getValue()));
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public void onConnectionStateChange(BluetoothGatt bluetoothGatt, int i6, int i7) {
            AbstractC1587b.i("onConnectionStateChange", bluetoothGatt, i6, i7);
            j0.this.f15658d.b(bluetoothGatt, i6, i7);
            super.onConnectionStateChange(bluetoothGatt, i6, i7);
            j0.this.f15656b.b(bluetoothGatt);
            if (a(i7)) {
                j0.this.f15657c.d(new BleDisconnectedException(bluetoothGatt.getDevice().getAddress(), i6));
            } else if (i6 != 0) {
                j0.this.f15657c.e(new BleGattException(bluetoothGatt, i6, C1452a.f15335b));
            }
            j0.this.f15659e.accept(j0.l(i7));
        }

        public void onConnectionUpdated(BluetoothGatt bluetoothGatt, int i6, int i7, int i8, int i9) {
            AbstractC1587b.m("onConnectionUpdated", bluetoothGatt, i9, i6, i7, i8);
            j0.this.f15658d.f(bluetoothGatt, i6, i7, i8, i9);
            if (!j0.this.f15668n.a() || j0.n(j0.this.f15668n, bluetoothGatt, i9, C1452a.f15346m)) {
                return;
            }
            j0.this.f15668n.f15673a.accept(new C1553k(i6, i7, i8));
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public void onDescriptorRead(BluetoothGatt bluetoothGatt, BluetoothGattDescriptor bluetoothGattDescriptor, int i6) {
            AbstractC1587b.k("onDescriptorRead", bluetoothGatt, i6, bluetoothGattDescriptor, true);
            j0.this.f15658d.c(bluetoothGatt, bluetoothGattDescriptor, i6);
            super.onDescriptorRead(bluetoothGatt, bluetoothGattDescriptor, i6);
            if (!j0.this.f15664j.a() || j0.p(j0.this.f15664j, bluetoothGatt, bluetoothGattDescriptor, i6, C1452a.f15341h)) {
                return;
            }
            j0.this.f15664j.f15673a.accept(new C1702e(bluetoothGattDescriptor, bluetoothGattDescriptor.getValue()));
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public void onDescriptorWrite(BluetoothGatt bluetoothGatt, BluetoothGattDescriptor bluetoothGattDescriptor, int i6) {
            AbstractC1587b.k("onDescriptorWrite", bluetoothGatt, i6, bluetoothGattDescriptor, false);
            j0.this.f15658d.d(bluetoothGatt, bluetoothGattDescriptor, i6);
            super.onDescriptorWrite(bluetoothGatt, bluetoothGattDescriptor, i6);
            if (!j0.this.f15665k.a() || j0.p(j0.this.f15665k, bluetoothGatt, bluetoothGattDescriptor, i6, C1452a.f15342i)) {
                return;
            }
            j0.this.f15665k.f15673a.accept(new C1702e(bluetoothGattDescriptor, bluetoothGattDescriptor.getValue()));
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public void onMtuChanged(BluetoothGatt bluetoothGatt, int i6, int i7) {
            AbstractC1587b.i("onMtuChanged", bluetoothGatt, i7, i6);
            j0.this.f15658d.e(bluetoothGatt, i6, i7);
            super.onMtuChanged(bluetoothGatt, i6, i7);
            if (!j0.this.f15667m.a() || j0.n(j0.this.f15667m, bluetoothGatt, i7, C1452a.f15345l)) {
                return;
            }
            j0.this.f15667m.f15673a.accept(Integer.valueOf(i6));
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public void onReadRemoteRssi(BluetoothGatt bluetoothGatt, int i6, int i7) {
            AbstractC1587b.i("onReadRemoteRssi", bluetoothGatt, i7, i6);
            j0.this.f15658d.h(bluetoothGatt, i6, i7);
            super.onReadRemoteRssi(bluetoothGatt, i6, i7);
            if (!j0.this.f15666l.a() || j0.n(j0.this.f15666l, bluetoothGatt, i7, C1452a.f15344k)) {
                return;
            }
            j0.this.f15666l.f15673a.accept(Integer.valueOf(i6));
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public void onReliableWriteCompleted(BluetoothGatt bluetoothGatt, int i6) {
            AbstractC1587b.h("onReliableWriteCompleted", bluetoothGatt, i6);
            j0.this.f15658d.i(bluetoothGatt, i6);
            super.onReliableWriteCompleted(bluetoothGatt, i6);
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public void onServicesDiscovered(BluetoothGatt bluetoothGatt, int i6) {
            AbstractC1587b.h("onServicesDiscovered", bluetoothGatt, i6);
            j0.this.f15658d.j(bluetoothGatt, i6);
            super.onServicesDiscovered(bluetoothGatt, i6);
            if (!j0.this.f15660f.a() || j0.n(j0.this.f15660f, bluetoothGatt, i6, C1452a.f15336c)) {
                return;
            }
            j0.this.f15660f.f15673a.accept(new C1398Q(bluetoothGatt.getServices()));
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private static class c {

        /* renamed from: a, reason: collision with root package name */
        final J3.c f15673a = J3.c.J0();

        /* renamed from: b, reason: collision with root package name */
        final J3.c f15674b = J3.c.J0();

        c() {
        }

        boolean a() {
            return this.f15673a.G0() || this.f15674b.G0();
        }
    }

    public j0(u4.r rVar, C1543a c1543a, C1567y c1567y, C1539Q c1539q) {
        this.f15655a = rVar;
        this.f15656b = c1543a;
        this.f15657c = c1567y;
        this.f15658d = c1539q;
    }

    private static boolean k(int i6) {
        return i6 != 0;
    }

    static InterfaceC1395N.a l(int i6) {
        return i6 != 1 ? i6 != 2 ? i6 != 3 ? InterfaceC1395N.a.DISCONNECTED : InterfaceC1395N.a.DISCONNECTING : InterfaceC1395N.a.CONNECTED : InterfaceC1395N.a.CONNECTING;
    }

    static boolean n(c cVar, BluetoothGatt bluetoothGatt, int i6, C1452a c1452a) {
        return k(i6) && q(cVar, new BleGattException(bluetoothGatt, i6, c1452a));
    }

    static boolean o(c cVar, BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, int i6, C1452a c1452a) {
        return k(i6) && q(cVar, new BleGattCharacteristicException(bluetoothGatt, bluetoothGattCharacteristic, i6, c1452a));
    }

    static boolean p(c cVar, BluetoothGatt bluetoothGatt, BluetoothGattDescriptor bluetoothGattDescriptor, int i6, C1452a c1452a) {
        return k(i6) && q(cVar, new BleGattDescriptorException(bluetoothGatt, bluetoothGattDescriptor, i6, c1452a));
    }

    private static boolean q(c cVar, BleGattException bleGattException) {
        cVar.f15674b.accept(bleGattException);
        return true;
    }

    private u4.l t(c cVar) {
        return u4.l.W(this.f15657c.b(), cVar.f15673a, cVar.f15674b.J(this.f15669o));
    }

    public BluetoothGattCallback a() {
        return this.f15670p;
    }

    public u4.l b() {
        return u4.l.V(this.f15657c.b(), this.f15663i).q(0L, TimeUnit.SECONDS, this.f15655a);
    }

    public u4.l c() {
        return t(this.f15661g).q(0L, TimeUnit.SECONDS, this.f15655a);
    }

    public u4.l d() {
        return t(this.f15662h).q(0L, TimeUnit.SECONDS, this.f15655a);
    }

    public u4.l e() {
        return this.f15659e.q(0L, TimeUnit.SECONDS, this.f15655a);
    }

    public u4.l f() {
        return t(this.f15664j).q(0L, TimeUnit.SECONDS, this.f15655a);
    }

    public u4.l g() {
        return t(this.f15665k).q(0L, TimeUnit.SECONDS, this.f15655a);
    }

    public u4.l h() {
        return t(this.f15667m).q(0L, TimeUnit.SECONDS, this.f15655a);
    }

    public u4.l i() {
        return t(this.f15666l).q(0L, TimeUnit.SECONDS, this.f15655a);
    }

    public u4.l j() {
        return t(this.f15660f).q(0L, TimeUnit.SECONDS, this.f15655a);
    }

    public u4.l m() {
        return this.f15657c.b();
    }

    public void r(InterfaceC1383B interfaceC1383B) {
        this.f15658d.m(interfaceC1383B);
    }

    public void s(BluetoothGattCallback bluetoothGattCallback) {
        this.f15658d.l(bluetoothGattCallback);
    }
}
