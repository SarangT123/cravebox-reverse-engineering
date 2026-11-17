package D2;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class l {

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class a extends z {

        /* renamed from: m, reason: collision with root package name */
        boolean f334m;

        /* renamed from: n, reason: collision with root package name */
        final /* synthetic */ Object f335n;

        a(Object obj) {
            this.f335n = obj;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return !this.f334m;
        }

        @Override // java.util.Iterator
        public Object next() {
            if (this.f334m) {
                throw new NoSuchElementException();
            }
            this.f334m = true;
            return this.f335n;
        }
    }

    public static boolean a(Iterator it, Iterator it2) {
        while (it.hasNext()) {
            if (!it2.hasNext() || !C2.f.a(it.next(), it2.next())) {
                return false;
            }
        }
        return !it2.hasNext();
    }

    public static z b(Object obj) {
        return new a(obj);
    }
}
