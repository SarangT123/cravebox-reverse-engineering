package l5;

import h5.InterfaceC1569a;
import java.util.Iterator;
import kotlin.jvm.internal.m;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: l5.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1675b implements InterfaceC1677d, InterfaceC1676c {

    /* renamed from: a, reason: collision with root package name */
    private final InterfaceC1677d f16334a;

    /* renamed from: b, reason: collision with root package name */
    private final int f16335b;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: l5.b$a */
    public static final class a implements Iterator, InterfaceC1569a {

        /* renamed from: m, reason: collision with root package name */
        private final Iterator f16336m;

        /* renamed from: n, reason: collision with root package name */
        private int f16337n;

        a(C1675b c1675b) {
            this.f16336m = c1675b.f16334a.iterator();
            this.f16337n = c1675b.f16335b;
        }

        private final void c() {
            while (this.f16337n > 0 && this.f16336m.hasNext()) {
                this.f16336m.next();
                this.f16337n--;
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            c();
            return this.f16336m.hasNext();
        }

        @Override // java.util.Iterator
        public Object next() {
            c();
            return this.f16336m.next();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public C1675b(InterfaceC1677d sequence, int i6) {
        m.f(sequence, "sequence");
        this.f16334a = sequence;
        this.f16335b = i6;
        if (i6 >= 0) {
            return;
        }
        throw new IllegalArgumentException(("count must be non-negative, but was " + i6 + '.').toString());
    }

    @Override // l5.InterfaceC1676c
    public InterfaceC1677d a(int i6) {
        int i7 = this.f16335b + i6;
        return i7 < 0 ? new C1675b(this, i6) : new C1675b(this.f16334a, i7);
    }

    @Override // l5.InterfaceC1677d
    public Iterator iterator() {
        return new a(this);
    }
}
