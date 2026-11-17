package k4;

import android.bluetooth.BluetoothDevice;
import n4.EnumC1730b;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class q implements f4.q {

    /* renamed from: a, reason: collision with root package name */
    private final BluetoothDevice f16113a;

    /* renamed from: b, reason: collision with root package name */
    private final int f16114b;

    /* renamed from: c, reason: collision with root package name */
    private final long f16115c;

    /* renamed from: d, reason: collision with root package name */
    private final n4.e f16116d;

    /* renamed from: e, reason: collision with root package name */
    private final n4.c f16117e;

    /* renamed from: f, reason: collision with root package name */
    private final EnumC1730b f16118f;

    public q(BluetoothDevice bluetoothDevice, int i6, long j6, n4.e eVar, n4.c cVar, EnumC1730b enumC1730b) {
        this.f16113a = bluetoothDevice;
        this.f16114b = i6;
        this.f16115c = j6;
        this.f16116d = eVar;
        this.f16117e = cVar;
        this.f16118f = enumC1730b;
    }

    @Override // f4.q
    public String a() {
        BluetoothDevice bluetoothDeviceD = d();
        if (bluetoothDeviceD == null) {
            return null;
        }
        return bluetoothDeviceD.getName();
    }

    @Override // f4.q
    public String b() {
        return this.f16113a.getAddress();
    }

    @Override // f4.q
    public n4.e c() {
        return this.f16116d;
    }

    public BluetoothDevice d() {
        return this.f16113a;
    }

    public int e() {
        return this.f16114b;
    }

    public n4.c f() {
        return this.f16117e;
    }

    public long g() {
        return this.f16115c;
    }

    public EnumC1730b h() {
        return this.f16118f;
    }
}
