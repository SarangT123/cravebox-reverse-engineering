package u0;

import android.graphics.Bitmap;
import com.facebook.common.references.SharedReference;
import java.io.Closeable;
import java.io.IOException;
import q0.AbstractC1816b;
import q0.AbstractC1825k;
import r0.AbstractC1855a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: u0.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1951a implements Cloneable, Closeable {

    /* renamed from: r, reason: collision with root package name */
    private static int f17430r;

    /* renamed from: m, reason: collision with root package name */
    protected boolean f17433m = false;

    /* renamed from: n, reason: collision with root package name */
    protected final SharedReference f17434n;

    /* renamed from: o, reason: collision with root package name */
    protected final c f17435o;

    /* renamed from: p, reason: collision with root package name */
    protected final Throwable f17436p;

    /* renamed from: q, reason: collision with root package name */
    private static Class f17429q = AbstractC1951a.class;

    /* renamed from: s, reason: collision with root package name */
    private static final g f17431s = new C0260a();

    /* renamed from: t, reason: collision with root package name */
    private static final c f17432t = new b();

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: u0.a$a, reason: collision with other inner class name */
    class C0260a implements g {
        C0260a() {
        }

        @Override // u0.g
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void release(Closeable closeable) {
            try {
                AbstractC1816b.a(closeable, true);
            } catch (IOException unused) {
            }
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: u0.a$b */
    class b implements c {
        b() {
        }

        @Override // u0.AbstractC1951a.c
        public void a(SharedReference sharedReference, Throwable th) {
            Object objF = sharedReference.f();
            AbstractC1855a.G(AbstractC1951a.f17429q, "Finalized without closing: %x %x (type = %s)", Integer.valueOf(System.identityHashCode(this)), Integer.valueOf(System.identityHashCode(sharedReference)), objF == null ? null : objF.getClass().getName());
        }

        @Override // u0.AbstractC1951a.c
        public boolean b() {
            return false;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: u0.a$c */
    public interface c {
        void a(SharedReference sharedReference, Throwable th);

        boolean b();
    }

    protected AbstractC1951a(SharedReference sharedReference, c cVar, Throwable th) {
        this.f17434n = (SharedReference) AbstractC1825k.g(sharedReference);
        sharedReference.b();
        this.f17435o = cVar;
        this.f17436p = th;
    }

    public static AbstractC1951a R(AbstractC1951a abstractC1951a) {
        if (abstractC1951a != null) {
            return abstractC1951a.M();
        }
        return null;
    }

    public static void T(AbstractC1951a abstractC1951a) {
        if (abstractC1951a != null) {
            abstractC1951a.close();
        }
    }

    public static boolean Z(AbstractC1951a abstractC1951a) {
        return abstractC1951a != null && abstractC1951a.Y();
    }

    public static AbstractC1951a e0(Closeable closeable) {
        return h0(closeable, f17431s);
    }

    public static AbstractC1951a g0(Closeable closeable, c cVar) {
        if (closeable == null) {
            return null;
        }
        return j0(closeable, f17431s, cVar, cVar.b() ? new Throwable() : null);
    }

    public static AbstractC1951a h0(Object obj, g gVar) {
        return i0(obj, gVar, f17432t);
    }

    public static AbstractC1951a i0(Object obj, g gVar, c cVar) {
        if (obj == null) {
            return null;
        }
        return j0(obj, gVar, cVar, cVar.b() ? new Throwable() : null);
    }

    public static AbstractC1951a j0(Object obj, g gVar, c cVar, Throwable th) {
        if (obj == null) {
            return null;
        }
        if ((obj instanceof Bitmap) || (obj instanceof InterfaceC1954d)) {
            int i6 = f17430r;
            if (i6 == 1) {
                return new C1953c(obj, gVar, cVar, th);
            }
            if (i6 == 2) {
                return new C1956f(obj, gVar, cVar, th);
            }
            if (i6 == 3) {
                return new C1955e(obj);
            }
        }
        return new C1952b(obj, gVar, cVar, th);
    }

    public synchronized AbstractC1951a M() {
        if (!Y()) {
            return null;
        }
        return clone();
    }

    public synchronized Object V() {
        AbstractC1825k.i(!this.f17433m);
        return AbstractC1825k.g(this.f17434n.f());
    }

    public int W() {
        if (Y()) {
            return System.identityHashCode(this.f17434n.f());
        }
        return 0;
    }

    public synchronized boolean Y() {
        return !this.f17433m;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        synchronized (this) {
            try {
                if (this.f17433m) {
                    return;
                }
                this.f17433m = true;
                this.f17434n.d();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: k */
    public abstract AbstractC1951a clone();

    protected AbstractC1951a(Object obj, g gVar, c cVar, Throwable th, boolean z6) {
        this.f17434n = new SharedReference(obj, gVar, z6);
        this.f17435o = cVar;
        this.f17436p = th;
    }
}
