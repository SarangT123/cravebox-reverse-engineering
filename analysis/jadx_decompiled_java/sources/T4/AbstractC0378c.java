package T4;

import com.facebook.react.uimanager.ViewDefaults;
import h5.InterfaceC1569a;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.RandomAccess;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: T4.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0378c extends AbstractC0377b implements List, InterfaceC1569a {

    /* renamed from: m, reason: collision with root package name */
    public static final a f4585m = new a(null);

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: T4.c$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void a(int i6, int i7, int i8) {
            if (i6 < 0 || i7 > i8) {
                throw new IndexOutOfBoundsException("startIndex: " + i6 + ", endIndex: " + i7 + ", size: " + i8);
            }
            if (i6 <= i7) {
                return;
            }
            throw new IllegalArgumentException("startIndex: " + i6 + " > endIndex: " + i7);
        }

        public final void b(int i6, int i7) {
            if (i6 < 0 || i6 >= i7) {
                throw new IndexOutOfBoundsException("index: " + i6 + ", size: " + i7);
            }
        }

        public final void c(int i6, int i7) {
            if (i6 < 0 || i6 > i7) {
                throw new IndexOutOfBoundsException("index: " + i6 + ", size: " + i7);
            }
        }

        public final void d(int i6, int i7, int i8) {
            if (i6 < 0 || i7 > i8) {
                throw new IndexOutOfBoundsException("fromIndex: " + i6 + ", toIndex: " + i7 + ", size: " + i8);
            }
            if (i6 <= i7) {
                return;
            }
            throw new IllegalArgumentException("fromIndex: " + i6 + " > toIndex: " + i7);
        }

        public final int e(int i6, int i7) {
            int i8 = i6 + (i6 >> 1);
            if (i8 - i7 < 0) {
                i8 = i7;
            }
            if (i8 - 2147483639 <= 0) {
                return i8;
            }
            if (i7 > 2147483639) {
                return ViewDefaults.NUMBER_OF_LINES;
            }
            return 2147483639;
        }

        public final boolean f(Collection c6, Collection other) {
            kotlin.jvm.internal.m.f(c6, "c");
            kotlin.jvm.internal.m.f(other, "other");
            if (c6.size() != other.size()) {
                return false;
            }
            Iterator it = other.iterator();
            Iterator it2 = c6.iterator();
            while (it2.hasNext()) {
                if (!kotlin.jvm.internal.m.b(it2.next(), it.next())) {
                    return false;
                }
            }
            return true;
        }

        public final int g(Collection c6) {
            kotlin.jvm.internal.m.f(c6, "c");
            Iterator it = c6.iterator();
            int iHashCode = 1;
            while (it.hasNext()) {
                Object next = it.next();
                iHashCode = (iHashCode * 31) + (next != null ? next.hashCode() : 0);
            }
            return iHashCode;
        }

        private a() {
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: T4.c$b */
    private class b implements Iterator, InterfaceC1569a {

        /* renamed from: m, reason: collision with root package name */
        private int f4586m;

        public b() {
        }

        protected final int c() {
            return this.f4586m;
        }

        protected final void d(int i6) {
            this.f4586m = i6;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f4586m < AbstractC0378c.this.size();
        }

        @Override // java.util.Iterator
        public Object next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            AbstractC0378c abstractC0378c = AbstractC0378c.this;
            int i6 = this.f4586m;
            this.f4586m = i6 + 1;
            return abstractC0378c.get(i6);
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: T4.c$c, reason: collision with other inner class name */
    private class C0094c extends b implements ListIterator, InterfaceC1569a {
        public C0094c(int i6) {
            super();
            AbstractC0378c.f4585m.c(i6, AbstractC0378c.this.size());
            d(i6);
        }

        @Override // java.util.ListIterator
        public void add(Object obj) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            return c() > 0;
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            return c();
        }

        @Override // java.util.ListIterator
        public Object previous() {
            if (!hasPrevious()) {
                throw new NoSuchElementException();
            }
            AbstractC0378c abstractC0378c = AbstractC0378c.this;
            d(c() - 1);
            return abstractC0378c.get(c());
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            return c() - 1;
        }

        @Override // java.util.ListIterator
        public void set(Object obj) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: T4.c$d */
    private static final class d extends AbstractC0378c implements RandomAccess {

        /* renamed from: n, reason: collision with root package name */
        private final AbstractC0378c f4589n;

        /* renamed from: o, reason: collision with root package name */
        private final int f4590o;

        /* renamed from: p, reason: collision with root package name */
        private int f4591p;

        public d(AbstractC0378c list, int i6, int i7) {
            kotlin.jvm.internal.m.f(list, "list");
            this.f4589n = list;
            this.f4590o = i6;
            AbstractC0378c.f4585m.d(i6, i7, list.size());
            this.f4591p = i7 - i6;
        }

        @Override // T4.AbstractC0377b
        public int d() {
            return this.f4591p;
        }

        @Override // T4.AbstractC0378c, java.util.List
        public Object get(int i6) {
            AbstractC0378c.f4585m.b(i6, this.f4591p);
            return this.f4589n.get(this.f4590o + i6);
        }
    }

    protected AbstractC0378c() {
    }

    @Override // java.util.List
    public void add(int i6, Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public boolean addAll(int i6, Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof List) {
            return f4585m.f(this, (Collection) obj);
        }
        return false;
    }

    public abstract Object get(int i6);

    @Override // java.util.Collection, java.util.List
    public int hashCode() {
        return f4585m.g(this);
    }

    @Override // java.util.List
    public int indexOf(Object obj) {
        Iterator it = iterator();
        int i6 = 0;
        while (it.hasNext()) {
            if (kotlin.jvm.internal.m.b(it.next(), obj)) {
                return i6;
            }
            i6++;
        }
        return -1;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator iterator() {
        return new b();
    }

    @Override // java.util.List
    public int lastIndexOf(Object obj) {
        ListIterator listIterator = listIterator(size());
        while (listIterator.hasPrevious()) {
            if (kotlin.jvm.internal.m.b(listIterator.previous(), obj)) {
                return listIterator.nextIndex();
            }
        }
        return -1;
    }

    public ListIterator listIterator() {
        return new C0094c(0);
    }

    @Override // java.util.List
    public Object remove(int i6) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public Object set(int i6, Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public List subList(int i6, int i7) {
        return new d(this, i6, i7);
    }

    public ListIterator listIterator(int i6) {
        return new C0094c(i6);
    }
}
