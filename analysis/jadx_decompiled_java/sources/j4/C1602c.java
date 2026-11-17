package j4;

import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGatt;
import android.os.DeadObjectException;
import com.polidea.rxandroidble2.exceptions.BleDisconnectedException;
import com.polidea.rxandroidble2.exceptions.BleException;
import com.polidea.rxandroidble2.exceptions.BleGattCallbackTimeoutException;
import d4.InterfaceC1395N;
import e4.C1452a;
import h4.C1543a;
import h4.InterfaceC1554l;
import h4.j0;
import i4.AbstractC1587b;
import java.util.concurrent.Callable;
import m4.C1699b;
import x4.InterfaceC2049a;
import x4.InterfaceC2055g;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: j4.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1602c extends f4.i {

    /* renamed from: m, reason: collision with root package name */
    final BluetoothDevice f15894m;

    /* renamed from: n, reason: collision with root package name */
    final C1699b f15895n;

    /* renamed from: o, reason: collision with root package name */
    final j0 f15896o;

    /* renamed from: p, reason: collision with root package name */
    final C1543a f15897p;

    /* renamed from: q, reason: collision with root package name */
    final y f15898q;

    /* renamed from: r, reason: collision with root package name */
    final boolean f15899r;

    /* renamed from: s, reason: collision with root package name */
    final InterfaceC1554l f15900s;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: j4.c$a */
    class a implements InterfaceC2049a {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ l4.i f15901a;

        a(l4.i iVar) {
            this.f15901a = iVar;
        }

        @Override // x4.InterfaceC2049a
        public void run() {
            this.f15901a.a();
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: j4.c$b */
    class b implements u4.x {
        b() {
        }

        @Override // u4.x
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public u4.s a(u4.s sVar) {
            C1602c c1602c = C1602c.this;
            if (c1602c.f15899r) {
                return sVar;
            }
            y yVar = c1602c.f15898q;
            return sVar.D(yVar.f15976a, yVar.f15977b, yVar.f15978c, c1602c.o());
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: j4.c$c, reason: collision with other inner class name */
    class CallableC0235c implements Callable {
        CallableC0235c() {
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public BluetoothGatt call() {
            throw new BleGattCallbackTimeoutException(C1602c.this.f15897p.a(), C1452a.f15335b);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: j4.c$d */
    class d implements u4.v {

        /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
        /* renamed from: j4.c$d$a */
        class a implements InterfaceC2055g {
            a() {
            }

            @Override // x4.InterfaceC2055g
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public boolean test(InterfaceC1395N.a aVar) {
                return aVar == InterfaceC1395N.a.CONNECTED;
            }
        }

        d() {
        }

        @Override // u4.v
        public void a(u4.t tVar) {
            tVar.f((O4.b) C1602c.this.m().i(C1602c.this.f15896o.e().G(new a())).y(C1602c.this.f15896o.m().I()).i().C(m4.t.b(tVar)));
            C1602c.this.f15900s.a(InterfaceC1395N.a.CONNECTING);
            C1602c c1602c = C1602c.this;
            C1602c.this.f15897p.b(c1602c.f15895n.a(c1602c.f15894m, c1602c.f15899r, c1602c.f15896o.a()));
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: j4.c$e */
    class e implements Callable {
        e() {
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public BluetoothGatt call() {
            C1602c.this.f15900s.a(InterfaceC1395N.a.CONNECTED);
            return C1602c.this.f15897p.a();
        }
    }

    C1602c(BluetoothDevice bluetoothDevice, C1699b c1699b, j0 j0Var, C1543a c1543a, y yVar, boolean z6, InterfaceC1554l interfaceC1554l) {
        this.f15894m = bluetoothDevice;
        this.f15895n = c1699b;
        this.f15896o = j0Var;
        this.f15897p = c1543a;
        this.f15898q = yVar;
        this.f15899r = z6;
        this.f15900s = interfaceC1554l;
    }

    private u4.s n() {
        return u4.s.g(new d());
    }

    private u4.x p() {
        return new b();
    }

    @Override // f4.i
    protected void i(u4.m mVar, l4.i iVar) {
        mVar.f((O4.b) n().f(p()).j(new a(iVar)).C(m4.t.a(mVar)));
        if (this.f15899r) {
            iVar.a();
        }
    }

    @Override // f4.i
    protected BleException j(DeadObjectException deadObjectException) {
        return new BleDisconnectedException(deadObjectException, this.f15894m.getAddress(), -1);
    }

    u4.s m() {
        return u4.s.t(new e());
    }

    u4.s o() {
        return u4.s.t(new CallableC0235c());
    }

    public String toString() {
        return "ConnectOperation{" + AbstractC1587b.d(this.f15894m.getAddress()) + ", autoConnect=" + this.f15899r + '}';
    }
}
