package U4;

import T4.AbstractC0379d;
import h5.InterfaceC1569a;
import java.util.Collection;
import java.util.Iterator;
import kotlin.jvm.internal.m;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class g extends AbstractC0379d implements Collection, InterfaceC1569a {

    /* renamed from: m, reason: collision with root package name */
    private final d f4828m;

    public g(d backing) {
        m.f(backing, "backing");
        this.f4828m = backing;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean addAll(Collection elements) {
        m.f(elements, "elements");
        throw new UnsupportedOperationException();
    }

    @Override // T4.AbstractC0379d
    public int c() {
        return this.f4828m.size();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public void clear() {
        this.f4828m.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean contains(Object obj) {
        return this.f4828m.containsValue(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean isEmpty() {
        return this.f4828m.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        return this.f4828m.N();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean remove(Object obj) {
        return this.f4828m.L(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean removeAll(Collection elements) {
        m.f(elements, "elements");
        this.f4828m.k();
        return super.removeAll(elements);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean retainAll(Collection elements) {
        m.f(elements, "elements");
        this.f4828m.k();
        return super.retainAll(elements);
    }
}
