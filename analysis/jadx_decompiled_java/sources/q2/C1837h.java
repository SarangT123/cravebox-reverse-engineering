package q2;

import java.util.List;
import java.util.Objects;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: q2.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
final class C1837h extends AbstractC1838i {

    /* renamed from: p, reason: collision with root package name */
    final transient int f16996p;

    /* renamed from: q, reason: collision with root package name */
    final transient int f16997q;

    /* renamed from: r, reason: collision with root package name */
    final /* synthetic */ AbstractC1838i f16998r;

    C1837h(AbstractC1838i abstractC1838i, int i6, int i7) {
        Objects.requireNonNull(abstractC1838i);
        this.f16998r = abstractC1838i;
        this.f16996p = i6;
        this.f16997q = i7;
    }

    @Override // q2.AbstractC1833d
    final Object[] c() {
        return this.f16998r.c();
    }

    @Override // q2.AbstractC1833d
    final int d() {
        return this.f16998r.d() + this.f16996p;
    }

    @Override // q2.AbstractC1833d
    final int e() {
        return this.f16998r.d() + this.f16996p + this.f16997q;
    }

    @Override // java.util.List
    public final Object get(int i6) {
        AbstractC1848s.b(i6, this.f16997q, "index");
        return this.f16998r.get(i6 + this.f16996p);
    }

    @Override // q2.AbstractC1838i
    /* renamed from: l */
    public final AbstractC1838i subList(int i6, int i7) {
        AbstractC1848s.d(i6, i7, this.f16997q);
        int i8 = this.f16996p;
        return this.f16998r.subList(i6 + i8, i7 + i8);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f16997q;
    }

    @Override // q2.AbstractC1838i, java.util.List
    public final /* bridge */ /* synthetic */ List subList(int i6, int i7) {
        return subList(i6, i7);
    }
}
