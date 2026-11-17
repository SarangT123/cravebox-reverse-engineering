package h4;

import android.bluetooth.BluetoothGatt;
import j4.InterfaceC1611l;
import l4.InterfaceC1671d;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class i0 implements Y.c {

    /* renamed from: a, reason: collision with root package name */
    private final Z.a f15642a;

    /* renamed from: b, reason: collision with root package name */
    private final Z.a f15643b;

    /* renamed from: c, reason: collision with root package name */
    private final Z.a f15644c;

    /* renamed from: d, reason: collision with root package name */
    private final Z.a f15645d;

    /* renamed from: e, reason: collision with root package name */
    private final Z.a f15646e;

    /* renamed from: f, reason: collision with root package name */
    private final Z.a f15647f;

    /* renamed from: g, reason: collision with root package name */
    private final Z.a f15648g;

    /* renamed from: h, reason: collision with root package name */
    private final Z.a f15649h;

    /* renamed from: i, reason: collision with root package name */
    private final Z.a f15650i;

    /* renamed from: j, reason: collision with root package name */
    private final Z.a f15651j;

    /* renamed from: k, reason: collision with root package name */
    private final Z.a f15652k;

    public i0(Z.a aVar, Z.a aVar2, Z.a aVar3, Z.a aVar4, Z.a aVar5, Z.a aVar6, Z.a aVar7, Z.a aVar8, Z.a aVar9, Z.a aVar10, Z.a aVar11) {
        this.f15642a = aVar;
        this.f15643b = aVar2;
        this.f15644c = aVar3;
        this.f15645d = aVar4;
        this.f15646e = aVar5;
        this.f15647f = aVar6;
        this.f15648g = aVar7;
        this.f15649h = aVar8;
        this.f15650i = aVar9;
        this.f15651j = aVar10;
        this.f15652k = aVar11;
    }

    public static i0 a(Z.a aVar, Z.a aVar2, Z.a aVar3, Z.a aVar4, Z.a aVar5, Z.a aVar6, Z.a aVar7, Z.a aVar8, Z.a aVar9, Z.a aVar10, Z.a aVar11) {
        return new i0(aVar, aVar2, aVar3, aVar4, aVar5, aVar6, aVar7, aVar8, aVar9, aVar10, aVar11);
    }

    public static h0 c(InterfaceC1671d interfaceC1671d, j0 j0Var, BluetoothGatt bluetoothGatt, Object obj, Object obj2, Object obj3, Object obj4, InterfaceC1611l interfaceC1611l, Z.a aVar, u4.r rVar, C1524B c1524b) {
        return new h0(interfaceC1671d, j0Var, bluetoothGatt, (l0) obj, (e0) obj2, (InterfaceC1536N) obj3, (C1563u) obj4, interfaceC1611l, aVar, rVar, c1524b);
    }

    @Override // Z.a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public h0 get() {
        return c((InterfaceC1671d) this.f15642a.get(), (j0) this.f15643b.get(), (BluetoothGatt) this.f15644c.get(), this.f15645d.get(), this.f15646e.get(), this.f15647f.get(), this.f15648g.get(), (InterfaceC1611l) this.f15649h.get(), this.f15650i, (u4.r) this.f15651j.get(), (C1524B) this.f15652k.get());
    }
}
