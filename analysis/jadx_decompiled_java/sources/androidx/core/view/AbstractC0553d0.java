package androidx.core.view;

import android.view.View;
import android.view.ViewGroup;
import h5.InterfaceC1569a;
import java.util.Iterator;
import l5.InterfaceC1677d;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: androidx.core.view.d0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0553d0 {

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: androidx.core.view.d0$a */
    public static final class a implements InterfaceC1677d {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ ViewGroup f8138a;

        a(ViewGroup viewGroup) {
            this.f8138a = viewGroup;
        }

        @Override // l5.InterfaceC1677d
        public Iterator iterator() {
            return AbstractC0553d0.b(this.f8138a);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: androidx.core.view.d0$b */
    public static final class b implements Iterator, InterfaceC1569a {

        /* renamed from: m, reason: collision with root package name */
        private int f8139m;

        /* renamed from: n, reason: collision with root package name */
        final /* synthetic */ ViewGroup f8140n;

        b(ViewGroup viewGroup) {
            this.f8140n = viewGroup;
        }

        @Override // java.util.Iterator
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public View next() {
            ViewGroup viewGroup = this.f8140n;
            int i6 = this.f8139m;
            this.f8139m = i6 + 1;
            View childAt = viewGroup.getChildAt(i6);
            if (childAt != null) {
                return childAt;
            }
            throw new IndexOutOfBoundsException();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f8139m < this.f8140n.getChildCount();
        }

        @Override // java.util.Iterator
        public void remove() {
            ViewGroup viewGroup = this.f8140n;
            int i6 = this.f8139m - 1;
            this.f8139m = i6;
            viewGroup.removeViewAt(i6);
        }
    }

    public static final InterfaceC1677d a(ViewGroup viewGroup) {
        return new a(viewGroup);
    }

    public static final Iterator b(ViewGroup viewGroup) {
        return new b(viewGroup);
    }
}
