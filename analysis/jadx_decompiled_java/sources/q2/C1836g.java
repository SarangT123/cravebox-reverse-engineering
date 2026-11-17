package q2;

import java.util.List;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: q2.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
final class C1836g extends AbstractC1838i {

    /* renamed from: p, reason: collision with root package name */
    private final transient AbstractC1838i f16995p;

    C1836g(AbstractC1838i abstractC1838i) {
        this.f16995p = abstractC1838i;
    }

    private final int v(int i6) {
        return (this.f16995p.size() - 1) - i6;
    }

    @Override // q2.AbstractC1838i, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return this.f16995p.contains(obj);
    }

    @Override // java.util.List
    public final Object get(int i6) {
        AbstractC1838i abstractC1838i = this.f16995p;
        AbstractC1848s.b(i6, abstractC1838i.size(), "index");
        return abstractC1838i.get(v(i6));
    }

    @Override // q2.AbstractC1838i
    public final AbstractC1838i i() {
        return this.f16995p;
    }

    @Override // q2.AbstractC1838i, java.util.List
    public final int indexOf(Object obj) {
        int iLastIndexOf = this.f16995p.lastIndexOf(obj);
        if (iLastIndexOf >= 0) {
            return v(iLastIndexOf);
        }
        return -1;
    }

    @Override // q2.AbstractC1838i
    /* renamed from: l */
    public final AbstractC1838i subList(int i6, int i7) {
        AbstractC1838i abstractC1838i = this.f16995p;
        AbstractC1848s.d(i6, i7, abstractC1838i.size());
        return abstractC1838i.subList(abstractC1838i.size() - i7, abstractC1838i.size() - i6).i();
    }

    @Override // q2.AbstractC1838i, java.util.List
    public final int lastIndexOf(Object obj) {
        int iIndexOf = this.f16995p.indexOf(obj);
        if (iIndexOf >= 0) {
            return v(iIndexOf);
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f16995p.size();
    }

    @Override // q2.AbstractC1838i, java.util.List
    public final /* bridge */ /* synthetic */ List subList(int i6, int i7) {
        return subList(i6, i7);
    }
}
