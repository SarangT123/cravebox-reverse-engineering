package androidx.datastore.preferences.protobuf;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Locale;
import java.util.NoSuchElementException;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: androidx.datastore.preferences.protobuf.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0591f implements Iterable, Serializable {

    /* renamed from: n, reason: collision with root package name */
    public static final AbstractC0591f f8403n = new i(AbstractC0604t.f8603d);

    /* renamed from: o, reason: collision with root package name */
    private static final InterfaceC0168f f8404o;

    /* renamed from: p, reason: collision with root package name */
    private static final Comparator f8405p;

    /* renamed from: m, reason: collision with root package name */
    private int f8406m = 0;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: androidx.datastore.preferences.protobuf.f$a */
    class a extends c {

        /* renamed from: m, reason: collision with root package name */
        private int f8407m = 0;

        /* renamed from: n, reason: collision with root package name */
        private final int f8408n;

        a() {
            this.f8408n = AbstractC0591f.this.size();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0591f.g
        public byte b() {
            int i6 = this.f8407m;
            if (i6 >= this.f8408n) {
                throw new NoSuchElementException();
            }
            this.f8407m = i6 + 1;
            return AbstractC0591f.this.o(i6);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f8407m < this.f8408n;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: androidx.datastore.preferences.protobuf.f$b */
    class b implements Comparator {
        b() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(AbstractC0591f abstractC0591f, AbstractC0591f abstractC0591f2) {
            g gVarQ = abstractC0591f.q();
            g gVarQ2 = abstractC0591f2.q();
            while (gVarQ.hasNext() && gVarQ2.hasNext()) {
                int iCompareTo = Integer.valueOf(AbstractC0591f.x(gVarQ.b())).compareTo(Integer.valueOf(AbstractC0591f.x(gVarQ2.b())));
                if (iCompareTo != 0) {
                    return iCompareTo;
                }
            }
            return Integer.valueOf(abstractC0591f.size()).compareTo(Integer.valueOf(abstractC0591f2.size()));
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: androidx.datastore.preferences.protobuf.f$c */
    static abstract class c implements g {
        c() {
        }

        @Override // java.util.Iterator
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Byte next() {
            return Byte.valueOf(b());
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException();
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: androidx.datastore.preferences.protobuf.f$d */
    private static final class d implements InterfaceC0168f {
        private d() {
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0591f.InterfaceC0168f
        public byte[] a(byte[] bArr, int i6, int i7) {
            return Arrays.copyOfRange(bArr, i6, i7 + i6);
        }

        /* synthetic */ d(a aVar) {
            this();
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: androidx.datastore.preferences.protobuf.f$e */
    private static final class e extends i {

        /* renamed from: r, reason: collision with root package name */
        private final int f8410r;

        /* renamed from: s, reason: collision with root package name */
        private final int f8411s;

        e(byte[] bArr, int i6, int i7) {
            super(bArr);
            AbstractC0591f.f(i6, i6 + i7, bArr.length);
            this.f8410r = i6;
            this.f8411s = i7;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0591f.i
        protected int D() {
            return this.f8410r;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0591f.i, androidx.datastore.preferences.protobuf.AbstractC0591f
        public byte d(int i6) {
            AbstractC0591f.e(i6, size());
            return this.f8412q[this.f8410r + i6];
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0591f.i, androidx.datastore.preferences.protobuf.AbstractC0591f
        protected void n(byte[] bArr, int i6, int i7, int i8) {
            System.arraycopy(this.f8412q, D() + i6, bArr, i7, i8);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0591f.i, androidx.datastore.preferences.protobuf.AbstractC0591f
        byte o(int i6) {
            return this.f8412q[this.f8410r + i6];
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0591f.i, androidx.datastore.preferences.protobuf.AbstractC0591f
        public int size() {
            return this.f8411s;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: androidx.datastore.preferences.protobuf.f$f, reason: collision with other inner class name */
    private interface InterfaceC0168f {
        byte[] a(byte[] bArr, int i6, int i7);
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: androidx.datastore.preferences.protobuf.f$g */
    public interface g extends Iterator {
        byte b();
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: androidx.datastore.preferences.protobuf.f$h */
    static abstract class h extends AbstractC0591f {
        /* synthetic */ h(a aVar) {
            this();
        }

        @Override // java.lang.Iterable
        public /* bridge */ /* synthetic */ Iterator iterator() {
            return super.q();
        }

        private h() {
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: androidx.datastore.preferences.protobuf.f$i */
    private static class i extends h {

        /* renamed from: q, reason: collision with root package name */
        protected final byte[] f8412q;

        i(byte[] bArr) {
            super(null);
            bArr.getClass();
            this.f8412q = bArr;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0591f
        final void B(AbstractC0590e abstractC0590e) {
            abstractC0590e.a(this.f8412q, D(), size());
        }

        final boolean C(AbstractC0591f abstractC0591f, int i6, int i7) {
            if (i7 > abstractC0591f.size()) {
                throw new IllegalArgumentException("Length too large: " + i7 + size());
            }
            int i8 = i6 + i7;
            if (i8 > abstractC0591f.size()) {
                throw new IllegalArgumentException("Ran off end of other: " + i6 + ", " + i7 + ", " + abstractC0591f.size());
            }
            if (!(abstractC0591f instanceof i)) {
                return abstractC0591f.v(i6, i8).equals(v(0, i7));
            }
            i iVar = (i) abstractC0591f;
            byte[] bArr = this.f8412q;
            byte[] bArr2 = iVar.f8412q;
            int iD = D() + i7;
            int iD2 = D();
            int iD3 = iVar.D() + i6;
            while (iD2 < iD) {
                if (bArr[iD2] != bArr2[iD3]) {
                    return false;
                }
                iD2++;
                iD3++;
            }
            return true;
        }

        protected int D() {
            return 0;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0591f
        public byte d(int i6) {
            return this.f8412q[i6];
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0591f
        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof AbstractC0591f) || size() != ((AbstractC0591f) obj).size()) {
                return false;
            }
            if (size() == 0) {
                return true;
            }
            if (!(obj instanceof i)) {
                return obj.equals(this);
            }
            i iVar = (i) obj;
            int iT = t();
            int iT2 = iVar.t();
            if (iT == 0 || iT2 == 0 || iT == iT2) {
                return C(iVar, 0, size());
            }
            return false;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0591f
        protected void n(byte[] bArr, int i6, int i7, int i8) {
            System.arraycopy(this.f8412q, i6, bArr, i7, i8);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0591f
        byte o(int i6) {
            return this.f8412q[i6];
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0591f
        protected final int r(int i6, int i7, int i8) {
            return AbstractC0604t.g(i6, this.f8412q, D() + i7, i8);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0591f
        public int size() {
            return this.f8412q.length;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0591f
        public final AbstractC0591f v(int i6, int i7) {
            int iF = AbstractC0591f.f(i6, i7, size());
            return iF == 0 ? AbstractC0591f.f8403n : new e(this.f8412q, D() + i6, iF);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: androidx.datastore.preferences.protobuf.f$j */
    private static final class j implements InterfaceC0168f {
        private j() {
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0591f.InterfaceC0168f
        public byte[] a(byte[] bArr, int i6, int i7) {
            byte[] bArr2 = new byte[i7];
            System.arraycopy(bArr, i6, bArr2, 0, i7);
            return bArr2;
        }

        /* synthetic */ j(a aVar) {
            this();
        }
    }

    static {
        a aVar = null;
        f8404o = AbstractC0589d.c() ? new j(aVar) : new d(aVar);
        f8405p = new b();
    }

    AbstractC0591f() {
    }

    static AbstractC0591f A(byte[] bArr, int i6, int i7) {
        return new e(bArr, i6, i7);
    }

    static void e(int i6, int i7) {
        if (((i7 - (i6 + 1)) | i6) < 0) {
            if (i6 < 0) {
                throw new ArrayIndexOutOfBoundsException("Index < 0: " + i6);
            }
            throw new ArrayIndexOutOfBoundsException("Index > length: " + i6 + ", " + i7);
        }
    }

    static int f(int i6, int i7, int i8) {
        int i9 = i7 - i6;
        if ((i6 | i7 | i9 | (i8 - i7)) >= 0) {
            return i9;
        }
        if (i6 < 0) {
            throw new IndexOutOfBoundsException("Beginning index: " + i6 + " < 0");
        }
        if (i7 < i6) {
            throw new IndexOutOfBoundsException("Beginning index larger than ending index: " + i6 + ", " + i7);
        }
        throw new IndexOutOfBoundsException("End index: " + i7 + " >= " + i8);
    }

    public static AbstractC0591f i(byte[] bArr) {
        return l(bArr, 0, bArr.length);
    }

    public static AbstractC0591f l(byte[] bArr, int i6, int i7) {
        f(i6, i6 + i7, bArr.length);
        return new i(f8404o.a(bArr, i6, i7));
    }

    public static AbstractC0591f m(String str) {
        return new i(str.getBytes(AbstractC0604t.f8601b));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int x(byte b6) {
        return b6 & 255;
    }

    private String y() {
        if (size() <= 50) {
            return b0.a(this);
        }
        return b0.a(v(0, 47)) + "...";
    }

    static AbstractC0591f z(byte[] bArr) {
        return new i(bArr);
    }

    abstract void B(AbstractC0590e abstractC0590e);

    public abstract byte d(int i6);

    public abstract boolean equals(Object obj);

    public final int hashCode() {
        int iR = this.f8406m;
        if (iR == 0) {
            int size = size();
            iR = r(size, 0, size);
            if (iR == 0) {
                iR = 1;
            }
            this.f8406m = iR;
        }
        return iR;
    }

    protected abstract void n(byte[] bArr, int i6, int i7, int i8);

    abstract byte o(int i6);

    public g q() {
        return new a();
    }

    protected abstract int r(int i6, int i7, int i8);

    public abstract int size();

    protected final int t() {
        return this.f8406m;
    }

    public final String toString() {
        return String.format(Locale.ROOT, "<ByteString@%s size=%d contents=\"%s\">", Integer.toHexString(System.identityHashCode(this)), Integer.valueOf(size()), y());
    }

    public abstract AbstractC0591f v(int i6, int i7);

    public final byte[] w() {
        int size = size();
        if (size == 0) {
            return AbstractC0604t.f8603d;
        }
        byte[] bArr = new byte[size];
        n(bArr, 0, 0, size);
        return bArr;
    }
}
