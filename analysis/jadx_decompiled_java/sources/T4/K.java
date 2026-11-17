package T4;

import h5.InterfaceC1569a;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
class K extends AbstractC0378c {

    /* renamed from: n, reason: collision with root package name */
    private final List f4581n;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class a implements ListIterator, InterfaceC1569a {

        /* renamed from: m, reason: collision with root package name */
        private final ListIterator f4582m;

        a(int i6) {
            this.f4582m = K.this.f4581n.listIterator(w.F(K.this, i6));
        }

        @Override // java.util.ListIterator
        public void add(Object obj) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public boolean hasNext() {
            return this.f4582m.hasPrevious();
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            return this.f4582m.hasNext();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public Object next() {
            return this.f4582m.previous();
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            return w.E(K.this, this.f4582m.previousIndex());
        }

        @Override // java.util.ListIterator
        public Object previous() {
            return this.f4582m.next();
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            return w.E(K.this, this.f4582m.nextIndex());
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.ListIterator
        public void set(Object obj) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public K(List delegate) {
        kotlin.jvm.internal.m.f(delegate, "delegate");
        this.f4581n = delegate;
    }

    @Override // T4.AbstractC0377b
    public int d() {
        return this.f4581n.size();
    }

    @Override // T4.AbstractC0378c, java.util.List
    public Object get(int i6) {
        return this.f4581n.get(w.D(this, i6));
    }

    @Override // T4.AbstractC0378c, java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator iterator() {
        return listIterator(0);
    }

    @Override // T4.AbstractC0378c, java.util.List
    public ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // T4.AbstractC0378c, java.util.List
    public ListIterator listIterator(int i6) {
        return new a(i6);
    }
}
