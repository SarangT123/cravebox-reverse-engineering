package D2;

import java.util.Objects;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
class t extends i {

    /* renamed from: q, reason: collision with root package name */
    static final i f339q = new t(new Object[0], 0);

    /* renamed from: o, reason: collision with root package name */
    final transient Object[] f340o;

    /* renamed from: p, reason: collision with root package name */
    private final transient int f341p;

    t(Object[] objArr, int i6) {
        this.f340o = objArr;
        this.f341p = i6;
    }

    @Override // D2.i, D2.h
    int c(Object[] objArr, int i6) {
        System.arraycopy(this.f340o, 0, objArr, i6, this.f341p);
        return i6 + this.f341p;
    }

    @Override // D2.h
    Object[] d() {
        return this.f340o;
    }

    @Override // D2.h
    int e() {
        return this.f341p;
    }

    @Override // D2.h
    int f() {
        return 0;
    }

    @Override // java.util.List
    public Object get(int i6) {
        C2.h.f(i6, this.f341p);
        Object obj = this.f340o[i6];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f341p;
    }
}
