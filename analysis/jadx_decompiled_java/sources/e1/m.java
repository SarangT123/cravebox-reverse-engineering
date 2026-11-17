package e1;

import java.util.Map;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class m implements l {

    /* renamed from: m, reason: collision with root package name */
    private final int f15277m;

    /* renamed from: n, reason: collision with root package name */
    private final int f15278n;

    /* renamed from: o, reason: collision with root package name */
    private final int f15279o;

    /* renamed from: p, reason: collision with root package name */
    private final o f15280p;

    /* renamed from: q, reason: collision with root package name */
    private final Map f15281q;

    public m(int i6, int i7, int i8, o oVar, Map map) {
        this.f15277m = i6;
        this.f15278n = i7;
        this.f15279o = i8;
        this.f15280p = oVar;
        this.f15281q = map;
    }

    @Override // e1.l
    public int b() {
        return this.f15278n;
    }

    @Override // e1.l
    public int e() {
        return this.f15277m;
    }

    @Override // e1.InterfaceC1436k, P0.a
    public Map getExtras() {
        return this.f15281q;
    }
}
