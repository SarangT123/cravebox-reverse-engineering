package q2;

import java.util.Objects;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: q2.k, reason: case insensitive filesystem */
/* loaded from: classes.dex */
final class C1840k extends AbstractC1838i {

    /* renamed from: r, reason: collision with root package name */
    static final AbstractC1838i f17001r = new C1840k(new Object[0], 0);

    /* renamed from: p, reason: collision with root package name */
    final transient Object[] f17002p;

    /* renamed from: q, reason: collision with root package name */
    private final transient int f17003q;

    C1840k(Object[] objArr, int i6) {
        this.f17002p = objArr;
        this.f17003q = i6;
    }

    @Override // q2.AbstractC1833d
    final Object[] c() {
        return this.f17002p;
    }

    @Override // q2.AbstractC1833d
    final int d() {
        return 0;
    }

    @Override // q2.AbstractC1833d
    final int e() {
        return this.f17003q;
    }

    @Override // q2.AbstractC1838i, q2.AbstractC1833d
    final int f(Object[] objArr, int i6) {
        Object[] objArr2 = this.f17002p;
        int i7 = this.f17003q;
        System.arraycopy(objArr2, 0, objArr, 0, i7);
        return i7;
    }

    @Override // java.util.List
    public final Object get(int i6) {
        AbstractC1848s.b(i6, this.f17003q, "index");
        Object obj = this.f17002p[i6];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f17003q;
    }
}
