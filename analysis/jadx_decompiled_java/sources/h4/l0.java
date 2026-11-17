package h4;

import android.bluetooth.BluetoothGatt;
import d4.C1398Q;
import j4.InterfaceC1611l;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import l4.InterfaceC1671d;
import v4.InterfaceC2005c;
import x4.InterfaceC2049a;
import x4.InterfaceC2052d;
import x4.InterfaceC2053e;
import x4.InterfaceC2055g;
import z4.AbstractC2160a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
class l0 {

    /* renamed from: a, reason: collision with root package name */
    final InterfaceC1671d f15682a;

    /* renamed from: b, reason: collision with root package name */
    final BluetoothGatt f15683b;

    /* renamed from: c, reason: collision with root package name */
    final InterfaceC1611l f15684c;

    /* renamed from: d, reason: collision with root package name */
    private u4.s f15685d;

    /* renamed from: e, reason: collision with root package name */
    final R4.d f15686e = R4.a.I0().G0();

    /* renamed from: f, reason: collision with root package name */
    boolean f15687f = false;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class a implements InterfaceC2052d {

        /* renamed from: m, reason: collision with root package name */
        final /* synthetic */ long f15688m;

        /* renamed from: n, reason: collision with root package name */
        final /* synthetic */ TimeUnit f15689n;

        a(long j6, TimeUnit timeUnit) {
            this.f15688m = j6;
            this.f15689n = timeUnit;
        }

        @Override // x4.InterfaceC2052d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(InterfaceC2005c interfaceC2005c) {
            l0.this.f15686e.d(new j4.y(this.f15688m, this.f15689n, Q4.a.a()));
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class b implements InterfaceC2049a {
        b() {
        }

        @Override // x4.InterfaceC2049a
        public void run() {
            l0.this.f15687f = true;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class c implements InterfaceC2049a {
        c() {
        }

        @Override // x4.InterfaceC2049a
        public void run() {
            l0.this.d();
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class d implements InterfaceC2053e {
        d() {
        }

        @Override // x4.InterfaceC2053e
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public C1398Q apply(List list) {
            return new C1398Q(list);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class e implements InterfaceC2055g {
        e() {
        }

        @Override // x4.InterfaceC2055g
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean test(List list) {
            return list.size() > 0;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class f implements Callable {
        f() {
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public List call() {
            return l0.this.f15683b.getServices();
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class g implements InterfaceC2053e {
        g() {
        }

        @Override // x4.InterfaceC2053e
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public u4.s apply(j4.y yVar) {
            return l0.this.f15682a.a(l0.this.f15684c.f(yVar.f15976a, yVar.f15977b)).I();
        }
    }

    l0(InterfaceC1671d interfaceC1671d, BluetoothGatt bluetoothGatt, InterfaceC1611l interfaceC1611l) {
        this.f15682a = interfaceC1671d;
        this.f15683b = bluetoothGatt;
        this.f15684c = interfaceC1611l;
        d();
    }

    private u4.i b() {
        return u4.s.t(new f()).q(new e());
    }

    private u4.s c() {
        return this.f15686e.I();
    }

    private InterfaceC2053e e() {
        return new g();
    }

    private static InterfaceC2053e f() {
        return new d();
    }

    u4.s a(long j6, TimeUnit timeUnit) {
        return this.f15687f ? this.f15685d : this.f15685d.m(new a(j6, timeUnit));
    }

    void d() {
        this.f15687f = false;
        this.f15685d = b().e(f()).g(c().r(e())).n(AbstractC2160a.a(new b())).l(AbstractC2160a.a(new c())).e();
    }
}
