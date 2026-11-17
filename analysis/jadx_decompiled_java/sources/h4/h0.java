package h4;

import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattDescriptor;
import android.os.DeadObjectException;
import com.polidea.rxandroidble2.exceptions.BleDisconnectedException;
import com.polidea.rxandroidble2.exceptions.BleException;
import d4.EnumC1385D;
import d4.InterfaceC1395N;
import d4.InterfaceC1396O;
import j4.InterfaceC1611l;
import java.util.concurrent.TimeUnit;
import l4.InterfaceC1671d;
import m4.C1693E;
import m4.C1702e;
import u4.AbstractC1983b;
import x4.InterfaceC2049a;
import x4.InterfaceC2053e;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class h0 implements InterfaceC1395N {

    /* renamed from: a, reason: collision with root package name */
    private final InterfaceC1671d f15623a;

    /* renamed from: b, reason: collision with root package name */
    final j0 f15624b;

    /* renamed from: c, reason: collision with root package name */
    final BluetoothGatt f15625c;

    /* renamed from: d, reason: collision with root package name */
    private final InterfaceC1611l f15626d;

    /* renamed from: e, reason: collision with root package name */
    private final Z.a f15627e;

    /* renamed from: f, reason: collision with root package name */
    final u4.r f15628f;

    /* renamed from: g, reason: collision with root package name */
    private final l0 f15629g;

    /* renamed from: h, reason: collision with root package name */
    private final e0 f15630h;

    /* renamed from: i, reason: collision with root package name */
    private final InterfaceC1536N f15631i;

    /* renamed from: j, reason: collision with root package name */
    private final C1563u f15632j;

    /* renamed from: k, reason: collision with root package name */
    private final C1524B f15633k;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class a extends f4.i {

        /* renamed from: m, reason: collision with root package name */
        final /* synthetic */ InterfaceC1396O f15634m;

        /* renamed from: n, reason: collision with root package name */
        final /* synthetic */ f4.h f15635n;

        /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
        /* renamed from: h4.h0$a$a, reason: collision with other inner class name */
        class C0230a implements InterfaceC2049a {
            C0230a() {
            }

            @Override // x4.InterfaceC2049a
            public void run() {
                h0.this.f15624b.s(null);
                h0.this.f15624b.r(null);
            }
        }

        a(InterfaceC1396O interfaceC1396O, f4.h hVar) {
            this.f15634m = interfaceC1396O;
            this.f15635n = hVar;
        }

        private InterfaceC2049a m() {
            return new C0230a();
        }

        @Override // f4.i, j4.InterfaceC1610k
        public f4.h h() {
            return this.f15635n;
        }

        @Override // f4.i
        protected void i(u4.m mVar, l4.i iVar) {
            try {
                InterfaceC1396O interfaceC1396O = this.f15634m;
                h0 h0Var = h0.this;
                u4.l lVarA = interfaceC1396O.a(h0Var.f15625c, h0Var.f15624b, h0Var.f15628f);
                if (lVarA == null) {
                    iVar.a();
                    throw new IllegalArgumentException("The custom operation asObservable method must return a non-null observable");
                }
                lVarA.A(m()).a(new C1693E(mVar, iVar));
            } catch (Throwable th) {
                iVar.a();
                throw th;
            }
        }

        @Override // f4.i
        protected BleException j(DeadObjectException deadObjectException) {
            return new BleDisconnectedException(deadObjectException, h0.this.f15625c.getDevice().getAddress(), -1);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class b implements InterfaceC2053e {
        b() {
        }

        @Override // x4.InterfaceC2053e
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public byte[] apply(C1702e c1702e) {
            return c1702e.f16445b;
        }
    }

    public h0(InterfaceC1671d interfaceC1671d, j0 j0Var, BluetoothGatt bluetoothGatt, l0 l0Var, e0 e0Var, InterfaceC1536N interfaceC1536N, C1563u c1563u, InterfaceC1611l interfaceC1611l, Z.a aVar, u4.r rVar, C1524B c1524b) {
        this.f15623a = interfaceC1671d;
        this.f15624b = j0Var;
        this.f15625c = bluetoothGatt;
        this.f15629g = l0Var;
        this.f15630h = e0Var;
        this.f15631i = interfaceC1536N;
        this.f15632j = c1563u;
        this.f15626d = interfaceC1611l;
        this.f15627e = aVar;
        this.f15628f = rVar;
        this.f15633k = c1524b;
    }

    @Override // d4.InterfaceC1395N
    public int a() {
        return this.f15631i.a();
    }

    @Override // d4.InterfaceC1395N
    public u4.s b() {
        return this.f15629g.a(20L, TimeUnit.SECONDS);
    }

    @Override // d4.InterfaceC1395N
    public u4.l c(InterfaceC1396O interfaceC1396O) {
        return m(interfaceC1396O, f4.h.f15384c);
    }

    @Override // d4.InterfaceC1395N
    public u4.s d(BluetoothGattCharacteristic bluetoothGattCharacteristic) {
        return this.f15633k.a(bluetoothGattCharacteristic, 2).d(this.f15623a.a(this.f15626d.d(bluetoothGattCharacteristic))).I();
    }

    @Override // d4.InterfaceC1395N
    public u4.l e(BluetoothGattCharacteristic bluetoothGattCharacteristic, EnumC1385D enumC1385D) {
        return this.f15633k.a(bluetoothGattCharacteristic, 16).d(this.f15630h.n(bluetoothGattCharacteristic, enumC1385D, false));
    }

    @Override // d4.InterfaceC1395N
    public AbstractC1983b f(int i6, long j6, TimeUnit timeUnit) {
        if (i6 == 2 || i6 == 0 || i6 == 1) {
            return j6 <= 0 ? AbstractC1983b.h(new IllegalArgumentException("Delay must be bigger than 0")) : this.f15623a.a(this.f15626d.h(i6, j6, timeUnit)).R();
        }
        return AbstractC1983b.h(new IllegalArgumentException("Connection priority must have valid value from BluetoothGatt (received " + i6 + ")"));
    }

    @Override // d4.InterfaceC1395N
    public u4.s g(int i6) {
        return this.f15623a.a(this.f15626d.a(i6)).I();
    }

    @Override // d4.InterfaceC1395N
    public u4.s h(BluetoothGattCharacteristic bluetoothGattCharacteristic, byte[] bArr) {
        return this.f15633k.a(bluetoothGattCharacteristic, 76).d(this.f15623a.a(this.f15626d.g(bluetoothGattCharacteristic, bArr))).I();
    }

    @Override // d4.InterfaceC1395N
    public u4.l i(BluetoothGattCharacteristic bluetoothGattCharacteristic, EnumC1385D enumC1385D) {
        return this.f15633k.a(bluetoothGattCharacteristic, 32).d(this.f15630h.n(bluetoothGattCharacteristic, enumC1385D, true));
    }

    @Override // d4.InterfaceC1395N
    public u4.s j() {
        return this.f15623a.a(this.f15626d.e()).I();
    }

    @Override // d4.InterfaceC1395N
    public AbstractC1983b k(BluetoothGattDescriptor bluetoothGattDescriptor, byte[] bArr) {
        return this.f15632j.a(bluetoothGattDescriptor, bArr);
    }

    @Override // d4.InterfaceC1395N
    public u4.s l(BluetoothGattDescriptor bluetoothGattDescriptor) {
        return this.f15623a.a(this.f15626d.b(bluetoothGattDescriptor)).I().v(new b());
    }

    public u4.l m(InterfaceC1396O interfaceC1396O, f4.h hVar) {
        return this.f15623a.a(new a(interfaceC1396O, hVar));
    }
}
