package h4;

import android.bluetooth.BluetoothGatt;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class f0 implements Y.c {

    /* renamed from: a, reason: collision with root package name */
    private final Z.a f15615a;

    /* renamed from: b, reason: collision with root package name */
    private final Z.a f15616b;

    /* renamed from: c, reason: collision with root package name */
    private final Z.a f15617c;

    /* renamed from: d, reason: collision with root package name */
    private final Z.a f15618d;

    /* renamed from: e, reason: collision with root package name */
    private final Z.a f15619e;

    /* renamed from: f, reason: collision with root package name */
    private final Z.a f15620f;

    public f0(Z.a aVar, Z.a aVar2, Z.a aVar3, Z.a aVar4, Z.a aVar5, Z.a aVar6) {
        this.f15615a = aVar;
        this.f15616b = aVar2;
        this.f15617c = aVar3;
        this.f15618d = aVar4;
        this.f15619e = aVar5;
        this.f15620f = aVar6;
    }

    public static f0 a(Z.a aVar, Z.a aVar2, Z.a aVar3, Z.a aVar4, Z.a aVar5, Z.a aVar6) {
        return new f0(aVar, aVar2, aVar3, aVar4, aVar5, aVar6);
    }

    public static e0 c(byte[] bArr, byte[] bArr2, byte[] bArr3, BluetoothGatt bluetoothGatt, j0 j0Var, Object obj) {
        return new e0(bArr, bArr2, bArr3, bluetoothGatt, j0Var, (C1563u) obj);
    }

    @Override // Z.a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public e0 get() {
        return c((byte[]) this.f15615a.get(), (byte[]) this.f15616b.get(), (byte[]) this.f15617c.get(), (BluetoothGatt) this.f15618d.get(), (j0) this.f15619e.get(), this.f15620f.get());
    }
}
