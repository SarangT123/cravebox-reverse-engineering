package androidx.loader.app;

import L.b;
import android.os.Bundle;
import android.os.Looper;
import android.util.Log;
import androidx.lifecycle.D;
import androidx.lifecycle.E;
import androidx.lifecycle.G;
import androidx.lifecycle.l;
import androidx.lifecycle.p;
import androidx.lifecycle.q;
import androidx.loader.app.a;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.reflect.Modifier;
import m.h;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
class b extends androidx.loader.app.a {

    /* renamed from: c, reason: collision with root package name */
    static boolean f9214c = false;

    /* renamed from: a, reason: collision with root package name */
    private final l f9215a;

    /* renamed from: b, reason: collision with root package name */
    private final c f9216b;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static class a extends p implements b.a {

        /* renamed from: l, reason: collision with root package name */
        private final int f9217l;

        /* renamed from: m, reason: collision with root package name */
        private final Bundle f9218m;

        /* renamed from: n, reason: collision with root package name */
        private final L.b f9219n;

        /* renamed from: o, reason: collision with root package name */
        private l f9220o;

        /* renamed from: p, reason: collision with root package name */
        private C0185b f9221p;

        /* renamed from: q, reason: collision with root package name */
        private L.b f9222q;

        a(int i6, Bundle bundle, L.b bVar, L.b bVar2) {
            this.f9217l = i6;
            this.f9218m = bundle;
            this.f9219n = bVar;
            this.f9222q = bVar2;
            bVar.r(i6, this);
        }

        @Override // L.b.a
        public void a(L.b bVar, Object obj) {
            if (b.f9214c) {
                Log.v("LoaderManager", "onLoadComplete: " + this);
            }
            if (Looper.myLooper() == Looper.getMainLooper()) {
                n(obj);
                return;
            }
            if (b.f9214c) {
                Log.w("LoaderManager", "onLoadComplete was incorrectly called on a background thread");
            }
            l(obj);
        }

        @Override // androidx.lifecycle.LiveData
        protected void j() {
            if (b.f9214c) {
                Log.v("LoaderManager", "  Starting: " + this);
            }
            this.f9219n.u();
        }

        @Override // androidx.lifecycle.LiveData
        protected void k() {
            if (b.f9214c) {
                Log.v("LoaderManager", "  Stopping: " + this);
            }
            this.f9219n.v();
        }

        @Override // androidx.lifecycle.LiveData
        public void m(q qVar) {
            super.m(qVar);
            this.f9220o = null;
            this.f9221p = null;
        }

        @Override // androidx.lifecycle.p, androidx.lifecycle.LiveData
        public void n(Object obj) {
            super.n(obj);
            L.b bVar = this.f9222q;
            if (bVar != null) {
                bVar.s();
                this.f9222q = null;
            }
        }

        L.b o(boolean z6) {
            if (b.f9214c) {
                Log.v("LoaderManager", "  Destroying: " + this);
            }
            this.f9219n.b();
            this.f9219n.a();
            C0185b c0185b = this.f9221p;
            if (c0185b != null) {
                m(c0185b);
                if (z6) {
                    c0185b.d();
                }
            }
            this.f9219n.w(this);
            if ((c0185b == null || c0185b.c()) && !z6) {
                return this.f9219n;
            }
            this.f9219n.s();
            return this.f9222q;
        }

        public void p(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
            printWriter.print(str);
            printWriter.print("mId=");
            printWriter.print(this.f9217l);
            printWriter.print(" mArgs=");
            printWriter.println(this.f9218m);
            printWriter.print(str);
            printWriter.print("mLoader=");
            printWriter.println(this.f9219n);
            this.f9219n.g(str + "  ", fileDescriptor, printWriter, strArr);
            if (this.f9221p != null) {
                printWriter.print(str);
                printWriter.print("mCallbacks=");
                printWriter.println(this.f9221p);
                this.f9221p.b(str + "  ", printWriter);
            }
            printWriter.print(str);
            printWriter.print("mData=");
            printWriter.println(q().d(f()));
            printWriter.print(str);
            printWriter.print("mStarted=");
            printWriter.println(g());
        }

        L.b q() {
            return this.f9219n;
        }

        void r() {
            l lVar = this.f9220o;
            C0185b c0185b = this.f9221p;
            if (lVar == null || c0185b == null) {
                return;
            }
            super.m(c0185b);
            h(lVar, c0185b);
        }

        L.b s(l lVar, a.InterfaceC0184a interfaceC0184a) {
            C0185b c0185b = new C0185b(this.f9219n, interfaceC0184a);
            h(lVar, c0185b);
            q qVar = this.f9221p;
            if (qVar != null) {
                m(qVar);
            }
            this.f9220o = lVar;
            this.f9221p = c0185b;
            return this.f9219n;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder(64);
            sb.append("LoaderInfo{");
            sb.append(Integer.toHexString(System.identityHashCode(this)));
            sb.append(" #");
            sb.append(this.f9217l);
            sb.append(" : ");
            Class<?> cls = this.f9219n.getClass();
            sb.append(cls.getSimpleName());
            sb.append("{");
            sb.append(Integer.toHexString(System.identityHashCode(cls)));
            sb.append("}}");
            return sb.toString();
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: androidx.loader.app.b$b, reason: collision with other inner class name */
    static class C0185b implements q {

        /* renamed from: a, reason: collision with root package name */
        private final L.b f9223a;

        /* renamed from: b, reason: collision with root package name */
        private final a.InterfaceC0184a f9224b;

        /* renamed from: c, reason: collision with root package name */
        private boolean f9225c = false;

        C0185b(L.b bVar, a.InterfaceC0184a interfaceC0184a) {
            this.f9223a = bVar;
            this.f9224b = interfaceC0184a;
        }

        @Override // androidx.lifecycle.q
        public void a(Object obj) {
            if (b.f9214c) {
                Log.v("LoaderManager", "  onLoadFinished in " + this.f9223a + ": " + this.f9223a.d(obj));
            }
            this.f9225c = true;
            this.f9224b.c(this.f9223a, obj);
        }

        public void b(String str, PrintWriter printWriter) {
            printWriter.print(str);
            printWriter.print("mDeliveredData=");
            printWriter.println(this.f9225c);
        }

        boolean c() {
            return this.f9225c;
        }

        void d() {
            if (this.f9225c) {
                if (b.f9214c) {
                    Log.v("LoaderManager", "  Resetting: " + this.f9223a);
                }
                this.f9224b.b(this.f9223a);
            }
        }

        public String toString() {
            return this.f9224b.toString();
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static class c extends D {

        /* renamed from: f, reason: collision with root package name */
        private static final E.b f9226f = new a();

        /* renamed from: d, reason: collision with root package name */
        private h f9227d = new h();

        /* renamed from: e, reason: collision with root package name */
        private boolean f9228e = false;

        /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
        static class a implements E.b {
            a() {
            }

            @Override // androidx.lifecycle.E.b
            public D a(Class cls) {
                return new c();
            }
        }

        c() {
        }

        static c h(G g6) {
            return (c) new E(g6, f9226f).a(c.class);
        }

        @Override // androidx.lifecycle.D
        protected void d() {
            super.d();
            int iO = this.f9227d.o();
            for (int i6 = 0; i6 < iO; i6++) {
                ((a) this.f9227d.p(i6)).o(true);
            }
            this.f9227d.b();
        }

        public void f(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
            if (this.f9227d.o() > 0) {
                printWriter.print(str);
                printWriter.println("Loaders:");
                String str2 = str + "    ";
                for (int i6 = 0; i6 < this.f9227d.o(); i6++) {
                    a aVar = (a) this.f9227d.p(i6);
                    printWriter.print(str);
                    printWriter.print("  #");
                    printWriter.print(this.f9227d.l(i6));
                    printWriter.print(": ");
                    printWriter.println(aVar.toString());
                    aVar.p(str2, fileDescriptor, printWriter, strArr);
                }
            }
        }

        void g() {
            this.f9228e = false;
        }

        a i(int i6) {
            return (a) this.f9227d.g(i6);
        }

        boolean j() {
            return this.f9228e;
        }

        void k() {
            int iO = this.f9227d.o();
            for (int i6 = 0; i6 < iO; i6++) {
                ((a) this.f9227d.p(i6)).r();
            }
        }

        void l(int i6, a aVar) {
            this.f9227d.m(i6, aVar);
        }

        void m() {
            this.f9228e = true;
        }
    }

    b(l lVar, G g6) {
        this.f9215a = lVar;
        this.f9216b = c.h(g6);
    }

    private L.b e(int i6, Bundle bundle, a.InterfaceC0184a interfaceC0184a, L.b bVar) {
        try {
            this.f9216b.m();
            L.b bVarA = interfaceC0184a.a(i6, bundle);
            if (bVarA == null) {
                throw new IllegalArgumentException("Object returned from onCreateLoader must not be null");
            }
            if (bVarA.getClass().isMemberClass() && !Modifier.isStatic(bVarA.getClass().getModifiers())) {
                throw new IllegalArgumentException("Object returned from onCreateLoader must not be a non-static inner member class: " + bVarA);
            }
            a aVar = new a(i6, bundle, bVarA, bVar);
            if (f9214c) {
                Log.v("LoaderManager", "  Created new loader " + aVar);
            }
            this.f9216b.l(i6, aVar);
            this.f9216b.g();
            return aVar.s(this.f9215a, interfaceC0184a);
        } catch (Throwable th) {
            this.f9216b.g();
            throw th;
        }
    }

    @Override // androidx.loader.app.a
    public void a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        this.f9216b.f(str, fileDescriptor, printWriter, strArr);
    }

    @Override // androidx.loader.app.a
    public L.b c(int i6, Bundle bundle, a.InterfaceC0184a interfaceC0184a) {
        if (this.f9216b.j()) {
            throw new IllegalStateException("Called while creating a loader");
        }
        if (Looper.getMainLooper() != Looper.myLooper()) {
            throw new IllegalStateException("initLoader must be called on the main thread");
        }
        a aVarI = this.f9216b.i(i6);
        if (f9214c) {
            Log.v("LoaderManager", "initLoader in " + this + ": args=" + bundle);
        }
        if (aVarI == null) {
            return e(i6, bundle, interfaceC0184a, null);
        }
        if (f9214c) {
            Log.v("LoaderManager", "  Re-using existing loader " + aVarI);
        }
        return aVarI.s(this.f9215a, interfaceC0184a);
    }

    @Override // androidx.loader.app.a
    public void d() {
        this.f9216b.k();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT);
        sb.append("LoaderManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        Class<?> cls = this.f9215a.getClass();
        sb.append(cls.getSimpleName());
        sb.append("{");
        sb.append(Integer.toHexString(System.identityHashCode(cls)));
        sb.append("}}");
        return sb.toString();
    }
}
