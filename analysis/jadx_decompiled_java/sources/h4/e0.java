package h4;

import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattDescriptor;
import com.polidea.rxandroidble2.exceptions.BleCannotSetCharacteristicNotificationException;
import com.polidea.rxandroidble2.exceptions.BleConflictingNotificationAlreadySetException;
import d4.EnumC1385D;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.Callable;
import m4.AbstractC1692D;
import m4.C1698a;
import m4.C1704g;
import m4.C1705h;
import u4.AbstractC1983b;
import u4.InterfaceC1985d;
import u4.InterfaceC1986e;
import x4.InterfaceC2049a;
import x4.InterfaceC2053e;
import x4.InterfaceC2055g;
import z4.AbstractC2160a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
class e0 {

    /* renamed from: h, reason: collision with root package name */
    static final UUID f15605h = UUID.fromString("00002902-0000-1000-8000-00805f9b34fb");

    /* renamed from: a, reason: collision with root package name */
    final byte[] f15606a;

    /* renamed from: b, reason: collision with root package name */
    final byte[] f15607b;

    /* renamed from: c, reason: collision with root package name */
    final byte[] f15608c;

    /* renamed from: d, reason: collision with root package name */
    final BluetoothGatt f15609d;

    /* renamed from: e, reason: collision with root package name */
    final j0 f15610e;

    /* renamed from: f, reason: collision with root package name */
    final C1563u f15611f;

    /* renamed from: g, reason: collision with root package name */
    final Map f15612g = new HashMap();

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f15613a;

        static {
            int[] iArr = new int[EnumC1385D.values().length];
            f15613a = iArr;
            try {
                iArr[EnumC1385D.COMPAT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f15613a[EnumC1385D.QUICK_SETUP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f15613a[EnumC1385D.DEFAULT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    e0(byte[] bArr, byte[] bArr2, byte[] bArr3, BluetoothGatt bluetoothGatt, j0 j0Var, C1563u c1563u) {
        this.f15606a = bArr;
        this.f15607b = bArr2;
        this.f15608c = bArr3;
        this.f15609d = bluetoothGatt;
        this.f15610e = j0Var;
        this.f15611f = c1563u;
    }

    public static /* synthetic */ u4.o c(final e0 e0Var, final BluetoothGattCharacteristic bluetoothGattCharacteristic, boolean z6, final EnumC1385D enumC1385D) {
        synchronized (e0Var.f15612g) {
            try {
                final C1705h c1705h = new C1705h(bluetoothGattCharacteristic.getUuid(), Integer.valueOf(bluetoothGattCharacteristic.getInstanceId()));
                C1698a c1698a = (C1698a) e0Var.f15612g.get(c1705h);
                if (c1698a != null) {
                    if (c1698a.f16440b == z6) {
                        return c1698a.f16439a;
                    }
                    return u4.l.E(new BleConflictingNotificationAlreadySetException(bluetoothGattCharacteristic.getUuid(), !z6));
                }
                byte[] bArr = z6 ? e0Var.f15607b : e0Var.f15606a;
                final R4.b bVarI0 = R4.b.I0();
                u4.l lVarK0 = l(e0Var.f15609d, bluetoothGattCharacteristic, true).d(AbstractC1692D.b(k(e0Var.f15610e, c1705h))).k(m(e0Var.f15611f, bluetoothGattCharacteristic, bArr, enumC1385D)).U(new InterfaceC2053e() { // from class: h4.V
                    @Override // x4.InterfaceC2053e
                    public final Object apply(Object obj) {
                        R4.b bVar = bVarI0;
                        return u4.l.g(Arrays.asList(bVar.j(byte[].class), ((u4.l) obj).u0(bVar)));
                    }
                }).v(new InterfaceC2049a() { // from class: h4.W
                    @Override // x4.InterfaceC2049a
                    public final void run() {
                        e0.h(this.f15583a, bVarI0, c1705h, bluetoothGattCharacteristic, enumC1385D);
                    }
                }).Y(e0Var.f15610e.m()).e0(1).K0();
                e0Var.f15612g.put(c1705h, new C1698a(lVarK0, z6));
                return lVarK0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static /* synthetic */ void f(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, boolean z6) {
        if (!bluetoothGatt.setCharacteristicNotification(bluetoothGattCharacteristic, z6)) {
            throw new BleCannotSetCharacteristicNotificationException(bluetoothGattCharacteristic, 1, null);
        }
    }

    public static /* synthetic */ void h(e0 e0Var, R4.b bVar, C1705h c1705h, BluetoothGattCharacteristic bluetoothGattCharacteristic, EnumC1385D enumC1385D) {
        e0Var.getClass();
        bVar.b();
        synchronized (e0Var.f15612g) {
            e0Var.f15612g.remove(c1705h);
        }
        l(e0Var.f15609d, bluetoothGattCharacteristic, false).e(o(e0Var.f15611f, bluetoothGattCharacteristic, e0Var.f15608c, enumC1385D)).m(AbstractC2160a.f18207c, AbstractC2160a.d());
    }

    public static /* synthetic */ u4.o i(EnumC1385D enumC1385D, BluetoothGattCharacteristic bluetoothGattCharacteristic, C1563u c1563u, byte[] bArr, u4.l lVar) {
        int i6 = a.f15613a[enumC1385D.ordinal()];
        if (i6 == 1) {
            return lVar;
        }
        if (i6 != 2) {
            return p(bluetoothGattCharacteristic, c1563u, bArr).d(lVar);
        }
        final AbstractC1983b abstractC1983bR = p(bluetoothGattCharacteristic, c1563u, bArr).p().a0().G0(2).R();
        return lVar.X(abstractC1983bR).U(new InterfaceC2053e() { // from class: h4.c0
            @Override // x4.InterfaceC2053e
            public final Object apply(Object obj) {
                return ((u4.l) obj).X(abstractC1983bR.j());
            }
        });
    }

    public static /* synthetic */ InterfaceC1985d j(EnumC1385D enumC1385D, BluetoothGattCharacteristic bluetoothGattCharacteristic, C1563u c1563u, byte[] bArr, AbstractC1983b abstractC1983b) {
        return enumC1385D == EnumC1385D.COMPAT ? abstractC1983b : abstractC1983b.c(p(bluetoothGattCharacteristic, c1563u, bArr));
    }

    static u4.l k(j0 j0Var, final C1705h c1705h) {
        return j0Var.b().G(new InterfaceC2055g() { // from class: h4.X
            @Override // x4.InterfaceC2055g
            public final boolean test(Object obj) {
                return ((C1704g) obj).equals(c1705h);
            }
        }).U(new InterfaceC2053e() { // from class: h4.Y
            @Override // x4.InterfaceC2053e
            public final Object apply(Object obj) {
                return ((C1704g) obj).f16448a;
            }
        });
    }

    static AbstractC1983b l(final BluetoothGatt bluetoothGatt, final BluetoothGattCharacteristic bluetoothGattCharacteristic, final boolean z6) {
        return AbstractC1983b.i(new InterfaceC2049a() { // from class: h4.a0
            @Override // x4.InterfaceC2049a
            public final void run() {
                e0.f(bluetoothGatt, bluetoothGattCharacteristic, z6);
            }
        });
    }

    static u4.p m(final C1563u c1563u, final BluetoothGattCharacteristic bluetoothGattCharacteristic, final byte[] bArr, final EnumC1385D enumC1385D) {
        return new u4.p() { // from class: h4.Z
            @Override // u4.p
            public final u4.o a(u4.l lVar) {
                return e0.i(enumC1385D, bluetoothGattCharacteristic, c1563u, bArr, lVar);
            }
        };
    }

    static InterfaceC1986e o(final C1563u c1563u, final BluetoothGattCharacteristic bluetoothGattCharacteristic, final byte[] bArr, final EnumC1385D enumC1385D) {
        return new InterfaceC1986e() { // from class: h4.b0
            @Override // u4.InterfaceC1986e
            public final InterfaceC1985d a(AbstractC1983b abstractC1983b) {
                return e0.j(enumC1385D, bluetoothGattCharacteristic, c1563u, bArr, abstractC1983b);
            }
        };
    }

    static AbstractC1983b p(final BluetoothGattCharacteristic bluetoothGattCharacteristic, C1563u c1563u, byte[] bArr) {
        BluetoothGattDescriptor descriptor = bluetoothGattCharacteristic.getDescriptor(f15605h);
        return descriptor == null ? AbstractC1983b.h(new BleCannotSetCharacteristicNotificationException(bluetoothGattCharacteristic, 2, null)) : c1563u.a(descriptor, bArr).l(new InterfaceC2053e() { // from class: h4.d0
            @Override // x4.InterfaceC2053e
            public final Object apply(Object obj) {
                return AbstractC1983b.h(new BleCannotSetCharacteristicNotificationException(bluetoothGattCharacteristic, 3, (Throwable) obj));
            }
        });
    }

    u4.l n(final BluetoothGattCharacteristic bluetoothGattCharacteristic, final EnumC1385D enumC1385D, final boolean z6) {
        return u4.l.p(new Callable() { // from class: h4.U
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return e0.c(this.f15578m, bluetoothGattCharacteristic, z6, enumC1385D);
            }
        });
    }
}
