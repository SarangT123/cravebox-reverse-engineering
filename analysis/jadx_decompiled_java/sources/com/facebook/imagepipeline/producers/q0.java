package com.facebook.imagepipeline.producers;

import android.util.Pair;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executor;
import q0.AbstractC1825k;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class q0 implements c0 {

    /* renamed from: a, reason: collision with root package name */
    private final c0 f10557a;

    /* renamed from: b, reason: collision with root package name */
    private final int f10558b;

    /* renamed from: e, reason: collision with root package name */
    private final Executor f10561e;

    /* renamed from: d, reason: collision with root package name */
    private final ConcurrentLinkedQueue f10560d = new ConcurrentLinkedQueue();

    /* renamed from: c, reason: collision with root package name */
    private int f10559c = 0;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private class a extends AbstractC0796t {

        /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
        /* renamed from: com.facebook.imagepipeline.producers.q0$a$a, reason: collision with other inner class name */
        class RunnableC0207a implements Runnable {

            /* renamed from: m, reason: collision with root package name */
            final /* synthetic */ Pair f10563m;

            RunnableC0207a(Pair pair) {
                this.f10563m = pair;
            }

            @Override // java.lang.Runnable
            public void run() {
                q0 q0Var = q0.this;
                Pair pair = this.f10563m;
                q0Var.g((InterfaceC0791n) pair.first, (d0) pair.second);
            }
        }

        private void q() {
            Pair pair;
            synchronized (q0.this) {
                try {
                    pair = (Pair) q0.this.f10560d.poll();
                    if (pair == null) {
                        q0 q0Var = q0.this;
                        q0Var.f10559c--;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (pair != null) {
                q0.this.f10561e.execute(new RunnableC0207a(pair));
            }
        }

        @Override // com.facebook.imagepipeline.producers.AbstractC0796t, com.facebook.imagepipeline.producers.AbstractC0780c
        protected void g() {
            p().c();
            q();
        }

        @Override // com.facebook.imagepipeline.producers.AbstractC0796t, com.facebook.imagepipeline.producers.AbstractC0780c
        protected void h(Throwable th) {
            p().b(th);
            q();
        }

        @Override // com.facebook.imagepipeline.producers.AbstractC0780c
        protected void i(Object obj, int i6) {
            p().e(obj, i6);
            if (AbstractC0780c.a(i6)) {
                q();
            }
        }

        private a(InterfaceC0791n interfaceC0791n) {
            super(interfaceC0791n);
        }
    }

    public q0(int i6, Executor executor, c0 c0Var) {
        this.f10558b = i6;
        this.f10561e = (Executor) AbstractC1825k.g(executor);
        this.f10557a = (c0) AbstractC1825k.g(c0Var);
    }

    @Override // com.facebook.imagepipeline.producers.c0
    public void a(InterfaceC0791n interfaceC0791n, d0 d0Var) {
        boolean z6;
        d0Var.V().e(d0Var, "ThrottlingProducer");
        synchronized (this) {
            try {
                int i6 = this.f10559c;
                z6 = true;
                if (i6 >= this.f10558b) {
                    this.f10560d.add(Pair.create(interfaceC0791n, d0Var));
                } else {
                    this.f10559c = i6 + 1;
                    z6 = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z6) {
            return;
        }
        g(interfaceC0791n, d0Var);
    }

    void g(InterfaceC0791n interfaceC0791n, d0 d0Var) {
        d0Var.V().j(d0Var, "ThrottlingProducer", null);
        this.f10557a.a(new a(interfaceC0791n), d0Var);
    }
}
