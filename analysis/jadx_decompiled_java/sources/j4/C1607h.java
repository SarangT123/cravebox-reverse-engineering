package j4;

import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothManager;
import android.os.DeadObjectException;
import com.polidea.rxandroidble2.exceptions.BleDisconnectedException;
import com.polidea.rxandroidble2.exceptions.BleException;
import d4.InterfaceC1395N;
import h4.C1543a;
import h4.InterfaceC1554l;
import h4.j0;
import i4.AbstractC1587b;
import u4.InterfaceC1987f;
import v4.InterfaceC2005c;
import x4.InterfaceC2053e;
import x4.InterfaceC2055g;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: j4.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1607h extends f4.i {

    /* renamed from: m, reason: collision with root package name */
    private final j0 f15914m;

    /* renamed from: n, reason: collision with root package name */
    private final C1543a f15915n;

    /* renamed from: o, reason: collision with root package name */
    private final String f15916o;

    /* renamed from: p, reason: collision with root package name */
    private final BluetoothManager f15917p;

    /* renamed from: q, reason: collision with root package name */
    private final u4.r f15918q;

    /* renamed from: r, reason: collision with root package name */
    private final y f15919r;

    /* renamed from: s, reason: collision with root package name */
    private final InterfaceC1554l f15920s;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: j4.h$b */
    private static class b extends u4.s {

        /* renamed from: m, reason: collision with root package name */
        final BluetoothGatt f15924m;

        /* renamed from: n, reason: collision with root package name */
        private final j0 f15925n;

        /* renamed from: o, reason: collision with root package name */
        private final u4.r f15926o;

        /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
        /* renamed from: j4.h$b$a */
        class a implements InterfaceC2053e {
            a() {
            }

            @Override // x4.InterfaceC2053e
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public BluetoothGatt apply(InterfaceC1395N.a aVar) {
                return b.this.f15924m;
            }
        }

        /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
        /* renamed from: j4.h$b$b, reason: collision with other inner class name */
        class C0236b implements InterfaceC2055g {
            C0236b() {
            }

            @Override // x4.InterfaceC2055g
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public boolean test(InterfaceC1395N.a aVar) {
                return aVar == InterfaceC1395N.a.DISCONNECTED;
            }
        }

        /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
        /* renamed from: j4.h$b$c */
        class c implements Runnable {
            c() {
            }

            @Override // java.lang.Runnable
            public void run() {
                b.this.f15924m.disconnect();
            }
        }

        b(BluetoothGatt bluetoothGatt, j0 j0Var, u4.r rVar) {
            this.f15924m = bluetoothGatt;
            this.f15925n = j0Var;
            this.f15926o = rVar;
        }

        @Override // u4.s
        protected void B(u4.u uVar) {
            this.f15925n.e().G(new C0236b()).I().v(new a()).d(uVar);
            this.f15926o.a().b(new c());
        }
    }

    C1607h(j0 j0Var, C1543a c1543a, String str, BluetoothManager bluetoothManager, u4.r rVar, y yVar, InterfaceC1554l interfaceC1554l) {
        this.f15914m = j0Var;
        this.f15915n = c1543a;
        this.f15916o = str;
        this.f15917p = bluetoothManager;
        this.f15918q = rVar;
        this.f15919r = yVar;
        this.f15920s = interfaceC1554l;
    }

    private u4.s n(BluetoothGatt bluetoothGatt) {
        b bVar = new b(bluetoothGatt, this.f15914m, this.f15918q);
        y yVar = this.f15919r;
        return bVar.D(yVar.f15976a, yVar.f15977b, yVar.f15978c, u4.s.u(bluetoothGatt));
    }

    private u4.s o(BluetoothGatt bluetoothGatt) {
        return p(bluetoothGatt) ? u4.s.u(bluetoothGatt) : n(bluetoothGatt);
    }

    private boolean p(BluetoothGatt bluetoothGatt) {
        return this.f15917p.getConnectionState(bluetoothGatt.getDevice(), 7) == 0;
    }

    @Override // f4.i
    protected void i(u4.m mVar, l4.i iVar) {
        this.f15920s.a(InterfaceC1395N.a.DISCONNECTING);
        BluetoothGatt bluetoothGattA = this.f15915n.a();
        if (bluetoothGattA != null) {
            o(bluetoothGattA).z(this.f15918q).d(new a(mVar, iVar));
        } else {
            f4.p.r("Disconnect operation has been executed but GATT instance was null - considering disconnected.", new Object[0]);
            m(mVar, iVar);
        }
    }

    @Override // f4.i
    protected BleException j(DeadObjectException deadObjectException) {
        return new BleDisconnectedException(deadObjectException, this.f15916o, -1);
    }

    void m(InterfaceC1987f interfaceC1987f, l4.i iVar) {
        this.f15920s.a(InterfaceC1395N.a.DISCONNECTED);
        iVar.a();
        interfaceC1987f.b();
    }

    public String toString() {
        return "DisconnectOperation{" + AbstractC1587b.d(this.f15916o) + '}';
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: j4.h$a */
    class a implements u4.u {

        /* renamed from: m, reason: collision with root package name */
        final /* synthetic */ u4.m f15921m;

        /* renamed from: n, reason: collision with root package name */
        final /* synthetic */ l4.i f15922n;

        a(u4.m mVar, l4.i iVar) {
            this.f15921m = mVar;
            this.f15922n = iVar;
        }

        @Override // u4.u
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(BluetoothGatt bluetoothGatt) {
            bluetoothGatt.close();
            C1607h.this.m(this.f15921m, this.f15922n);
        }

        @Override // u4.u
        public void onError(Throwable th) {
            f4.p.s(th, "Disconnect operation has been executed but finished with an error - considering disconnected.", new Object[0]);
            C1607h.this.m(this.f15921m, this.f15922n);
        }

        @Override // u4.u
        public void c(InterfaceC2005c interfaceC2005c) {
        }
    }
}
