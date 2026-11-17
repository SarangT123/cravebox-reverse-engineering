package h4;

import com.polidea.rxandroidble2.exceptions.BleGattException;
import e4.C1452a;
import x4.InterfaceC2052d;
import x4.InterfaceC2055g;
import z4.AbstractC2160a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: h4.O, reason: case insensitive filesystem */
/* loaded from: classes.dex */
class C1537O implements InterfaceC1555m, InterfaceC1536N, InterfaceC2052d {

    /* renamed from: m, reason: collision with root package name */
    private Integer f15569m;

    /* renamed from: n, reason: collision with root package name */
    private final u4.l f15570n;

    /* renamed from: o, reason: collision with root package name */
    private final v4.g f15571o = new v4.g();

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: h4.O$a */
    class a implements InterfaceC2055g {
        a() {
        }

        @Override // x4.InterfaceC2055g
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean test(Throwable th) {
            return (th instanceof BleGattException) && ((BleGattException) th).b() == C1452a.f15345l;
        }
    }

    C1537O(j0 j0Var, int i6) {
        this.f15570n = j0Var.h().g0(new a());
        this.f15569m = Integer.valueOf(i6);
    }

    @Override // h4.InterfaceC1536N
    public int a() {
        return this.f15569m.intValue();
    }

    @Override // h4.InterfaceC1555m
    public void b() {
        this.f15571o.dispose();
    }

    @Override // h4.InterfaceC1555m
    public void c() {
        this.f15571o.a(this.f15570n.l0(this, AbstractC2160a.d()));
    }

    @Override // x4.InterfaceC2052d
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public void accept(Integer num) {
        this.f15569m = num;
    }
}
