package j4;

import android.bluetooth.BluetoothGatt;
import h4.j0;
import i4.C1588c;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: j4.n, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1613n implements Y.c {

    /* renamed from: a, reason: collision with root package name */
    private final Z.a f15945a;

    /* renamed from: b, reason: collision with root package name */
    private final Z.a f15946b;

    /* renamed from: c, reason: collision with root package name */
    private final Z.a f15947c;

    /* renamed from: d, reason: collision with root package name */
    private final Z.a f15948d;

    /* renamed from: e, reason: collision with root package name */
    private final Z.a f15949e;

    /* renamed from: f, reason: collision with root package name */
    private final Z.a f15950f;

    /* renamed from: g, reason: collision with root package name */
    private final Z.a f15951g;

    public C1613n(Z.a aVar, Z.a aVar2, Z.a aVar3, Z.a aVar4, Z.a aVar5, Z.a aVar6, Z.a aVar7) {
        this.f15945a = aVar;
        this.f15946b = aVar2;
        this.f15947c = aVar3;
        this.f15948d = aVar4;
        this.f15949e = aVar5;
        this.f15950f = aVar6;
        this.f15951g = aVar7;
    }

    public static C1613n a(Z.a aVar, Z.a aVar2, Z.a aVar3, Z.a aVar4, Z.a aVar5, Z.a aVar6, Z.a aVar7) {
        return new C1613n(aVar, aVar2, aVar3, aVar4, aVar5, aVar6, aVar7);
    }

    public static C1612m c(j0 j0Var, BluetoothGatt bluetoothGatt, C1588c c1588c, y yVar, u4.r rVar, u4.r rVar2, Z.a aVar) {
        return new C1612m(j0Var, bluetoothGatt, c1588c, yVar, rVar, rVar2, aVar);
    }

    @Override // Z.a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public C1612m get() {
        return c((j0) this.f15945a.get(), (BluetoothGatt) this.f15946b.get(), (C1588c) this.f15947c.get(), (y) this.f15948d.get(), (u4.r) this.f15949e.get(), (u4.r) this.f15950f.get(), this.f15951g);
    }
}
