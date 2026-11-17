package j4;

import android.bluetooth.BluetoothManager;
import h4.C1543a;
import h4.InterfaceC1554l;
import h4.j0;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: j4.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1608i implements Y.c {

    /* renamed from: a, reason: collision with root package name */
    private final Z.a f15930a;

    /* renamed from: b, reason: collision with root package name */
    private final Z.a f15931b;

    /* renamed from: c, reason: collision with root package name */
    private final Z.a f15932c;

    /* renamed from: d, reason: collision with root package name */
    private final Z.a f15933d;

    /* renamed from: e, reason: collision with root package name */
    private final Z.a f15934e;

    /* renamed from: f, reason: collision with root package name */
    private final Z.a f15935f;

    /* renamed from: g, reason: collision with root package name */
    private final Z.a f15936g;

    public C1608i(Z.a aVar, Z.a aVar2, Z.a aVar3, Z.a aVar4, Z.a aVar5, Z.a aVar6, Z.a aVar7) {
        this.f15930a = aVar;
        this.f15931b = aVar2;
        this.f15932c = aVar3;
        this.f15933d = aVar4;
        this.f15934e = aVar5;
        this.f15935f = aVar6;
        this.f15936g = aVar7;
    }

    public static C1608i a(Z.a aVar, Z.a aVar2, Z.a aVar3, Z.a aVar4, Z.a aVar5, Z.a aVar6, Z.a aVar7) {
        return new C1608i(aVar, aVar2, aVar3, aVar4, aVar5, aVar6, aVar7);
    }

    public static C1607h c(j0 j0Var, C1543a c1543a, String str, BluetoothManager bluetoothManager, u4.r rVar, y yVar, InterfaceC1554l interfaceC1554l) {
        return new C1607h(j0Var, c1543a, str, bluetoothManager, rVar, yVar, interfaceC1554l);
    }

    @Override // Z.a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public C1607h get() {
        return c((j0) this.f15930a.get(), (C1543a) this.f15931b.get(), (String) this.f15932c.get(), (BluetoothManager) this.f15933d.get(), (u4.r) this.f15934e.get(), (y) this.f15935f.get(), (InterfaceC1554l) this.f15936g.get());
    }
}
