package kotlin.jvm.internal;

import h5.InterfaceC1569a;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: kotlin.jvm.internal.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
final class C1647b implements Iterator, InterfaceC1569a {

    /* renamed from: m, reason: collision with root package name */
    private final Object[] f16163m;

    /* renamed from: n, reason: collision with root package name */
    private int f16164n;

    public C1647b(Object[] array) {
        m.f(array, "array");
        this.f16163m = array;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f16164n < this.f16163m.length;
    }

    @Override // java.util.Iterator
    public Object next() {
        try {
            Object[] objArr = this.f16163m;
            int i6 = this.f16164n;
            this.f16164n = i6 + 1;
            return objArr[i6];
        } catch (ArrayIndexOutOfBoundsException e6) {
            this.f16164n--;
            throw new NoSuchElementException(e6.getMessage());
        }
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
