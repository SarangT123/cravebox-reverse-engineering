package D2;

import java.util.NoSuchElementException;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class b extends z {

    /* renamed from: m, reason: collision with root package name */
    private EnumC0009b f301m = EnumC0009b.NOT_READY;

    /* renamed from: n, reason: collision with root package name */
    private Object f302n;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f303a;

        static {
            int[] iArr = new int[EnumC0009b.values().length];
            f303a = iArr;
            try {
                iArr[EnumC0009b.DONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f303a[EnumC0009b.READY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: D2.b$b, reason: collision with other inner class name */
    private enum EnumC0009b {
        READY,
        NOT_READY,
        DONE,
        FAILED
    }

    protected b() {
    }

    private boolean e() {
        this.f301m = EnumC0009b.FAILED;
        this.f302n = c();
        if (this.f301m == EnumC0009b.DONE) {
            return false;
        }
        this.f301m = EnumC0009b.READY;
        return true;
    }

    protected abstract Object c();

    protected final Object d() {
        this.f301m = EnumC0009b.DONE;
        return null;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        C2.h.m(this.f301m != EnumC0009b.FAILED);
        int i6 = a.f303a[this.f301m.ordinal()];
        if (i6 == 1) {
            return false;
        }
        if (i6 != 2) {
            return e();
        }
        return true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f301m = EnumC0009b.NOT_READY;
        Object objA = p.a(this.f302n);
        this.f302n = null;
        return objA;
    }
}
