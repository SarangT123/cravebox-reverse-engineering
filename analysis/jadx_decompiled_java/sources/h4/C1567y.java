package h4;

import com.polidea.rxandroidble2.exceptions.BleDisconnectedException;
import com.polidea.rxandroidble2.exceptions.BleException;
import com.polidea.rxandroidble2.exceptions.BleGattException;
import d4.C1386E;
import m4.C1694F;
import v4.InterfaceC2005c;
import x4.InterfaceC2049a;
import x4.InterfaceC2052d;
import x4.InterfaceC2053e;
import x4.InterfaceC2055g;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: h4.y, reason: case insensitive filesystem */
/* loaded from: classes.dex */
class C1567y implements InterfaceC1568z {

    /* renamed from: a, reason: collision with root package name */
    private final J3.b f15719a;

    /* renamed from: b, reason: collision with root package name */
    private final u4.l f15720b;

    /* renamed from: c, reason: collision with root package name */
    private final u4.l f15721c;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: h4.y$a */
    class a implements InterfaceC2052d {
        a() {
        }

        @Override // x4.InterfaceC2052d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th) {
            f4.p.e(th, "Failed to monitor adapter state.", new Object[0]);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: h4.y$b */
    class b implements InterfaceC2052d {
        b() {
        }

        @Override // x4.InterfaceC2052d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(BleException bleException) {
            f4.p.q("An exception received, indicating that the adapter has became unusable.", new Object[0]);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: h4.y$c */
    class c implements InterfaceC2053e {

        /* renamed from: m, reason: collision with root package name */
        final /* synthetic */ String f15724m;

        c(String str) {
            this.f15724m = str;
        }

        @Override // x4.InterfaceC2053e
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public BleException apply(Boolean bool) {
            return BleDisconnectedException.a(this.f15724m);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: h4.y$d */
    class d implements InterfaceC2049a {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ InterfaceC2005c f15726a;

        d(InterfaceC2005c interfaceC2005c) {
            this.f15726a = interfaceC2005c;
        }

        @Override // x4.InterfaceC2049a
        public void run() {
            this.f15726a.dispose();
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: h4.y$e */
    class e implements InterfaceC2053e {
        e() {
        }

        @Override // x4.InterfaceC2053e
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public u4.o apply(BleException bleException) {
            return u4.l.E(bleException);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: h4.y$f */
    class f implements InterfaceC2055g {
        f() {
        }

        @Override // x4.InterfaceC2055g
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean test(Boolean bool) {
            return !bool.booleanValue();
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: h4.y$g */
    class g implements InterfaceC2053e {
        g() {
        }

        @Override // x4.InterfaceC2053e
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean apply(C1386E.b bVar) {
            return Boolean.valueOf(bVar.a());
        }
    }

    C1567y(String str, C1694F c1694f, u4.l lVar) {
        J3.b bVarJ0 = J3.b.J0();
        this.f15719a = bVarJ0;
        u4.l lVarG0 = bVarJ0.H().h().A(new d(c(c1694f, lVar).U(new c(str)).y(new b()).l0(bVarJ0, new a()))).d0().G0(0);
        this.f15720b = lVarG0;
        this.f15721c = lVarG0.J(new e());
    }

    private static u4.l c(C1694F c1694f, u4.l lVar) {
        return lVar.U(new g()).j0(Boolean.valueOf(c1694f.c())).G(new f());
    }

    @Override // h4.InterfaceC1568z
    public u4.l a() {
        return this.f15720b;
    }

    public u4.l b() {
        return this.f15721c;
    }

    public void d(BleDisconnectedException bleDisconnectedException) {
        this.f15719a.accept(bleDisconnectedException);
    }

    public void e(BleGattException bleGattException) {
        this.f15719a.accept(bleGattException);
    }
}
