package q2;

import java.util.NoSuchElementException;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: q2.u, reason: case insensitive filesystem */
/* loaded from: classes.dex */
abstract class AbstractC1850u extends AbstractC1842m {

    /* renamed from: m, reason: collision with root package name */
    private final int f17006m;

    /* renamed from: n, reason: collision with root package name */
    private int f17007n;

    protected AbstractC1850u(int i6, int i7) {
        AbstractC1848s.c(i7, i6, "index");
        this.f17006m = i6;
        this.f17007n = i7;
    }

    protected abstract Object c(int i6);

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.f17007n < this.f17006m;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f17007n > 0;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i6 = this.f17007n;
        this.f17007n = i6 + 1;
        return c(i6);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f17007n;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i6 = this.f17007n - 1;
        this.f17007n = i6;
        return c(i6);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f17007n - 1;
    }
}
