package D2;

import java.util.NoSuchElementException;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: D2.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
abstract class AbstractC0289a extends A {

    /* renamed from: m, reason: collision with root package name */
    private final int f299m;

    /* renamed from: n, reason: collision with root package name */
    private int f300n;

    protected AbstractC0289a(int i6, int i7) {
        C2.h.j(i7, i6);
        this.f299m = i6;
        this.f300n = i7;
    }

    protected abstract Object c(int i6);

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.f300n < this.f299m;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f300n > 0;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i6 = this.f300n;
        this.f300n = i6 + 1;
        return c(i6);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f300n;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i6 = this.f300n - 1;
        this.f300n = i6;
        return c(i6);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f300n - 1;
    }
}
