package com.facebook.imagepipeline.producers;

import android.util.Pair;
import java.io.Closeable;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArraySet;
import q0.AbstractC1825k;
import q0.AbstractC1827m;
import y0.EnumC2083d;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class T implements c0 {

    /* renamed from: a, reason: collision with root package name */
    final Map f10380a;

    /* renamed from: b, reason: collision with root package name */
    private final c0 f10381b;

    /* renamed from: c, reason: collision with root package name */
    private final boolean f10382c;

    /* renamed from: d, reason: collision with root package name */
    private final String f10383d;

    /* renamed from: e, reason: collision with root package name */
    private final String f10384e;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class a {

        /* renamed from: a, reason: collision with root package name */
        private final Object f10385a;

        /* renamed from: b, reason: collision with root package name */
        private final CopyOnWriteArraySet f10386b = AbstractC1827m.a();

        /* renamed from: c, reason: collision with root package name */
        private Closeable f10387c;

        /* renamed from: d, reason: collision with root package name */
        private float f10388d;

        /* renamed from: e, reason: collision with root package name */
        private int f10389e;

        /* renamed from: f, reason: collision with root package name */
        private C0782e f10390f;

        /* renamed from: g, reason: collision with root package name */
        private b f10391g;

        /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
        /* renamed from: com.facebook.imagepipeline.producers.T$a$a, reason: collision with other inner class name */
        class C0203a extends AbstractC0783f {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ Pair f10393a;

            C0203a(Pair pair) {
                this.f10393a = pair;
            }

            @Override // com.facebook.imagepipeline.producers.e0
            public void a() {
                boolean zRemove;
                List list;
                C0782e c0782e;
                List listT;
                List listR;
                synchronized (a.this) {
                    try {
                        zRemove = a.this.f10386b.remove(this.f10393a);
                        list = null;
                        if (!zRemove) {
                            c0782e = null;
                            listT = null;
                        } else if (a.this.f10386b.isEmpty()) {
                            c0782e = a.this.f10390f;
                            listT = null;
                        } else {
                            List listS = a.this.s();
                            listT = a.this.t();
                            listR = a.this.r();
                            c0782e = null;
                            list = listS;
                        }
                        listR = listT;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                C0782e.d(list);
                C0782e.g(listT);
                C0782e.c(listR);
                if (c0782e != null) {
                    if (!T.this.f10382c || c0782e.D()) {
                        c0782e.j();
                    } else {
                        C0782e.g(c0782e.p(Y0.f.f5515n));
                    }
                }
                if (zRemove) {
                    ((InterfaceC0791n) this.f10393a.first).c();
                }
            }

            @Override // com.facebook.imagepipeline.producers.AbstractC0783f, com.facebook.imagepipeline.producers.e0
            public void b() {
                C0782e.c(a.this.r());
            }

            @Override // com.facebook.imagepipeline.producers.AbstractC0783f, com.facebook.imagepipeline.producers.e0
            public void c() {
                C0782e.g(a.this.t());
            }

            @Override // com.facebook.imagepipeline.producers.AbstractC0783f, com.facebook.imagepipeline.producers.e0
            public void d() {
                C0782e.d(a.this.s());
            }
        }

        /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
        private class b extends AbstractC0780c {
            @Override // com.facebook.imagepipeline.producers.AbstractC0780c
            protected void g() {
                try {
                    if (k1.b.d()) {
                        k1.b.a("MultiplexProducer#onCancellation");
                    }
                    a.this.m(this);
                    if (k1.b.d()) {
                        k1.b.b();
                    }
                } catch (Throwable th) {
                    if (k1.b.d()) {
                        k1.b.b();
                    }
                    throw th;
                }
            }

            @Override // com.facebook.imagepipeline.producers.AbstractC0780c
            protected void h(Throwable th) {
                try {
                    if (k1.b.d()) {
                        k1.b.a("MultiplexProducer#onFailure");
                    }
                    a.this.n(this, th);
                    if (k1.b.d()) {
                        k1.b.b();
                    }
                } catch (Throwable th2) {
                    if (k1.b.d()) {
                        k1.b.b();
                    }
                    throw th2;
                }
            }

            @Override // com.facebook.imagepipeline.producers.AbstractC0780c
            protected void j(float f6) {
                try {
                    if (k1.b.d()) {
                        k1.b.a("MultiplexProducer#onProgressUpdate");
                    }
                    a.this.p(this, f6);
                    if (k1.b.d()) {
                        k1.b.b();
                    }
                } catch (Throwable th) {
                    if (k1.b.d()) {
                        k1.b.b();
                    }
                    throw th;
                }
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.facebook.imagepipeline.producers.AbstractC0780c
            /* renamed from: p, reason: merged with bridge method [inline-methods] */
            public void i(Closeable closeable, int i6) {
                try {
                    if (k1.b.d()) {
                        k1.b.a("MultiplexProducer#onNewResult");
                    }
                    a.this.o(this, closeable, i6);
                    if (k1.b.d()) {
                        k1.b.b();
                    }
                } catch (Throwable th) {
                    if (k1.b.d()) {
                        k1.b.b();
                    }
                    throw th;
                }
            }

            private b() {
            }
        }

        public a(Object obj) {
            this.f10385a = obj;
        }

        private void g(Pair pair, d0 d0Var) {
            d0Var.k(new C0203a(pair));
        }

        private void i(Closeable closeable) throws IOException {
            if (closeable != null) {
                try {
                    closeable.close();
                } catch (IOException e6) {
                    throw new RuntimeException(e6);
                }
            }
        }

        private synchronized boolean j() {
            Iterator it = this.f10386b.iterator();
            while (it.hasNext()) {
                if (((d0) ((Pair) it.next()).second).W()) {
                    return true;
                }
            }
            return false;
        }

        private synchronized boolean k() {
            Iterator it = this.f10386b.iterator();
            while (it.hasNext()) {
                if (!((d0) ((Pair) it.next()).second).D()) {
                    return false;
                }
            }
            return true;
        }

        private synchronized Y0.f l() {
            Y0.f fVarI;
            fVarI = Y0.f.f5515n;
            Iterator it = this.f10386b.iterator();
            while (it.hasNext()) {
                fVarI = Y0.f.i(fVarI, ((d0) ((Pair) it.next()).second).h());
            }
            return fVarI;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void q(EnumC2083d enumC2083d) {
            synchronized (this) {
                try {
                    AbstractC1825k.b(Boolean.valueOf(this.f10390f == null));
                    AbstractC1825k.b(Boolean.valueOf(this.f10391g == null));
                    if (this.f10386b.isEmpty()) {
                        T.this.k(this.f10385a, this);
                        return;
                    }
                    d0 d0Var = (d0) ((Pair) this.f10386b.iterator().next()).second;
                    C0782e c0782e = new C0782e(d0Var.i(), d0Var.getId(), d0Var.V(), d0Var.f(), d0Var.Y(), k(), j(), l(), d0Var.t());
                    this.f10390f = c0782e;
                    c0782e.y(d0Var.getExtras());
                    if (enumC2083d.i()) {
                        this.f10390f.R("started_as_prefetch", Boolean.valueOf(enumC2083d.e()));
                    }
                    b bVar = new b();
                    this.f10391g = bVar;
                    T.this.f10381b.a(bVar, this.f10390f);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public synchronized List r() {
            C0782e c0782e = this.f10390f;
            if (c0782e == null) {
                return null;
            }
            return c0782e.n(j());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public synchronized List s() {
            C0782e c0782e = this.f10390f;
            if (c0782e == null) {
                return null;
            }
            return c0782e.o(k());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public synchronized List t() {
            C0782e c0782e = this.f10390f;
            if (c0782e == null) {
                return null;
            }
            return c0782e.p(l());
        }

        public boolean h(InterfaceC0791n interfaceC0791n, d0 d0Var) {
            Pair pairCreate = Pair.create(interfaceC0791n, d0Var);
            synchronized (this) {
                try {
                    if (T.this.i(this.f10385a) != this) {
                        return false;
                    }
                    this.f10386b.add(pairCreate);
                    List listS = s();
                    List listT = t();
                    List listR = r();
                    Closeable closeableG = this.f10387c;
                    float f6 = this.f10388d;
                    int i6 = this.f10389e;
                    C0782e.d(listS);
                    C0782e.g(listT);
                    C0782e.c(listR);
                    synchronized (pairCreate) {
                        try {
                            synchronized (this) {
                                if (closeableG != this.f10387c) {
                                    closeableG = null;
                                } else if (closeableG != null) {
                                    closeableG = T.this.g(closeableG);
                                }
                            }
                            if (closeableG != null) {
                                if (f6 > 0.0f) {
                                    interfaceC0791n.d(f6);
                                }
                                interfaceC0791n.e(closeableG, i6);
                                i(closeableG);
                            }
                        } catch (Throwable th) {
                            throw th;
                        } finally {
                        }
                    }
                    g(pairCreate, d0Var);
                    return true;
                } finally {
                }
            }
        }

        public void m(b bVar) {
            synchronized (this) {
                try {
                    if (this.f10391g != bVar) {
                        return;
                    }
                    this.f10391g = null;
                    this.f10390f = null;
                    i(this.f10387c);
                    this.f10387c = null;
                    q(EnumC2083d.UNSET);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public void n(b bVar, Throwable th) {
            synchronized (this) {
                try {
                    if (this.f10391g != bVar) {
                        return;
                    }
                    Iterator it = this.f10386b.iterator();
                    this.f10386b.clear();
                    T.this.k(this.f10385a, this);
                    i(this.f10387c);
                    this.f10387c = null;
                    while (it.hasNext()) {
                        Pair pair = (Pair) it.next();
                        synchronized (pair) {
                            try {
                                ((d0) pair.second).V().k((d0) pair.second, T.this.f10383d, th, null);
                                C0782e c0782e = this.f10390f;
                                if (c0782e != null) {
                                    ((d0) pair.second).y(c0782e.getExtras());
                                }
                                ((InterfaceC0791n) pair.first).b(th);
                            } finally {
                            }
                        }
                    }
                } finally {
                }
            }
        }

        public void o(b bVar, Closeable closeable, int i6) {
            synchronized (this) {
                try {
                    if (this.f10391g != bVar) {
                        return;
                    }
                    i(this.f10387c);
                    this.f10387c = null;
                    Iterator it = this.f10386b.iterator();
                    int size = this.f10386b.size();
                    if (AbstractC0780c.f(i6)) {
                        this.f10387c = T.this.g(closeable);
                        this.f10389e = i6;
                    } else {
                        this.f10386b.clear();
                        T.this.k(this.f10385a, this);
                    }
                    while (it.hasNext()) {
                        Pair pair = (Pair) it.next();
                        synchronized (pair) {
                            try {
                                if (AbstractC0780c.a(i6)) {
                                    ((d0) pair.second).V().j((d0) pair.second, T.this.f10383d, null);
                                    C0782e c0782e = this.f10390f;
                                    if (c0782e != null) {
                                        ((d0) pair.second).y(c0782e.getExtras());
                                    }
                                    ((d0) pair.second).R(T.this.f10384e, Integer.valueOf(size));
                                }
                                ((InterfaceC0791n) pair.first).e(closeable, i6);
                            } finally {
                            }
                        }
                    }
                } finally {
                }
            }
        }

        public void p(b bVar, float f6) {
            synchronized (this) {
                try {
                    if (this.f10391g != bVar) {
                        return;
                    }
                    this.f10388d = f6;
                    Iterator it = this.f10386b.iterator();
                    while (it.hasNext()) {
                        Pair pair = (Pair) it.next();
                        synchronized (pair) {
                            ((InterfaceC0791n) pair.first).d(f6);
                        }
                    }
                } finally {
                }
            }
        }
    }

    protected T(c0 c0Var, String str, String str2) {
        this(c0Var, str, str2, false);
    }

    private synchronized a h(Object obj) {
        a aVar;
        aVar = new a(obj);
        this.f10380a.put(obj, aVar);
        return aVar;
    }

    @Override // com.facebook.imagepipeline.producers.c0
    public void a(InterfaceC0791n interfaceC0791n, d0 d0Var) {
        a aVarI;
        boolean z6;
        try {
            if (k1.b.d()) {
                k1.b.a("MultiplexProducer#produceResults");
            }
            d0Var.V().e(d0Var, this.f10383d);
            Object objJ = j(d0Var);
            do {
                synchronized (this) {
                    try {
                        aVarI = i(objJ);
                        if (aVarI == null) {
                            aVarI = h(objJ);
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                    } finally {
                    }
                }
            } while (!aVarI.h(interfaceC0791n, d0Var));
            if (z6) {
                aVarI.q(EnumC2083d.j(d0Var.D()));
            }
            if (k1.b.d()) {
                k1.b.b();
            }
        } catch (Throwable th) {
            if (k1.b.d()) {
                k1.b.b();
            }
            throw th;
        }
    }

    protected abstract Closeable g(Closeable closeable);

    protected synchronized a i(Object obj) {
        return (a) this.f10380a.get(obj);
    }

    protected abstract Object j(d0 d0Var);

    protected synchronized void k(Object obj, a aVar) {
        if (this.f10380a.get(obj) == aVar) {
            this.f10380a.remove(obj);
        }
    }

    protected T(c0 c0Var, String str, String str2, boolean z6) {
        this.f10381b = c0Var;
        this.f10380a = new HashMap();
        this.f10382c = z6;
        this.f10383d = str;
        this.f10384e = str2;
    }
}
