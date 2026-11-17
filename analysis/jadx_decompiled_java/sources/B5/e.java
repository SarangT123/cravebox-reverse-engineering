package B5;

import h5.InterfaceC1569a;
import java.util.Iterator;
import kotlin.jvm.internal.m;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class e {

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class a implements Iterator, InterfaceC1569a {

        /* renamed from: m, reason: collision with root package name */
        private int f197m;

        /* renamed from: n, reason: collision with root package name */
        final /* synthetic */ d f198n;

        a(d dVar) {
            this.f198n = dVar;
            this.f197m = dVar.f();
        }

        @Override // java.util.Iterator
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public d next() {
            d dVar = this.f198n;
            int iF = dVar.f();
            int i6 = this.f197m;
            this.f197m = i6 - 1;
            return dVar.i(iF - i6);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f197m > 0;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class b implements Iterable, InterfaceC1569a {

        /* renamed from: m, reason: collision with root package name */
        final /* synthetic */ d f199m;

        public b(d dVar) {
            this.f199m = dVar;
        }

        @Override // java.lang.Iterable
        public Iterator iterator() {
            return new a(this.f199m);
        }
    }

    public static final Iterable a(d dVar) {
        m.f(dVar, "<this>");
        return new b(dVar);
    }
}
