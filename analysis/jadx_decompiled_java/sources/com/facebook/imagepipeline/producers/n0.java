package com.facebook.imagepipeline.producers;

import android.os.Looper;
import f1.C1465a;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class n0 implements c0 {

    /* renamed from: c, reason: collision with root package name */
    public static final a f10515c = new a(null);

    /* renamed from: a, reason: collision with root package name */
    private final c0 f10516a;

    /* renamed from: b, reason: collision with root package name */
    private final o0 f10517b;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String c(d0 d0Var) {
            if (!C1465a.b()) {
                return null;
            }
            return "ThreadHandoffProducer_produceResults_" + d0Var.getId();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean d(d0 d0Var) {
            return d0Var.t().F().k() && Looper.getMainLooper().getThread() != Thread.currentThread();
        }

        private a() {
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class b extends AbstractC0783f {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ l0 f10518a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ n0 f10519b;

        b(l0 l0Var, n0 n0Var) {
            this.f10518a = l0Var;
            this.f10519b = n0Var;
        }

        @Override // com.facebook.imagepipeline.producers.e0
        public void a() {
            this.f10518a.a();
            this.f10519b.d().a(this.f10518a);
        }
    }

    public n0(c0 inputProducer, o0 threadHandoffProducerQueue) {
        kotlin.jvm.internal.m.f(inputProducer, "inputProducer");
        kotlin.jvm.internal.m.f(threadHandoffProducerQueue, "threadHandoffProducerQueue");
        this.f10516a = inputProducer;
        this.f10517b = threadHandoffProducerQueue;
    }

    @Override // com.facebook.imagepipeline.producers.c0
    public void a(InterfaceC0791n consumer, d0 context) {
        kotlin.jvm.internal.m.f(consumer, "consumer");
        kotlin.jvm.internal.m.f(context, "context");
        if (!k1.b.d()) {
            f0 f0VarV = context.V();
            a aVar = f10515c;
            if (aVar.d(context)) {
                f0VarV.e(context, "BackgroundThreadHandoffProducer");
                f0VarV.j(context, "BackgroundThreadHandoffProducer", null);
                this.f10516a.a(consumer, context);
                return;
            } else {
                c cVar = new c(consumer, f0VarV, context, this);
                context.k(new b(cVar, this));
                this.f10517b.b(C1465a.a(cVar, aVar.c(context)));
                return;
            }
        }
        k1.b.a("ThreadHandoffProducer#produceResults");
        try {
            f0 f0VarV2 = context.V();
            a aVar2 = f10515c;
            if (aVar2.d(context)) {
                f0VarV2.e(context, "BackgroundThreadHandoffProducer");
                f0VarV2.j(context, "BackgroundThreadHandoffProducer", null);
                this.f10516a.a(consumer, context);
            } else {
                c cVar2 = new c(consumer, f0VarV2, context, this);
                context.k(new b(cVar2, this));
                this.f10517b.b(C1465a.a(cVar2, aVar2.c(context)));
                S4.v vVar = S4.v.f4429a;
            }
        } finally {
            k1.b.b();
        }
    }

    public final c0 c() {
        return this.f10516a;
    }

    public final o0 d() {
        return this.f10517b;
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class c extends l0 {

        /* renamed from: r, reason: collision with root package name */
        final /* synthetic */ InterfaceC0791n f10520r;

        /* renamed from: s, reason: collision with root package name */
        final /* synthetic */ f0 f10521s;

        /* renamed from: t, reason: collision with root package name */
        final /* synthetic */ d0 f10522t;

        /* renamed from: u, reason: collision with root package name */
        final /* synthetic */ n0 f10523u;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(InterfaceC0791n interfaceC0791n, f0 f0Var, d0 d0Var, n0 n0Var) {
            super(interfaceC0791n, f0Var, d0Var, "BackgroundThreadHandoffProducer");
            this.f10520r = interfaceC0791n;
            this.f10521s = f0Var;
            this.f10522t = d0Var;
            this.f10523u = n0Var;
        }

        @Override // o0.f
        protected Object c() {
            return null;
        }

        @Override // com.facebook.imagepipeline.producers.l0, o0.f
        protected void f(Object obj) {
            this.f10521s.j(this.f10522t, "BackgroundThreadHandoffProducer", null);
            this.f10523u.c().a(this.f10520r, this.f10522t);
        }

        @Override // o0.f
        protected void b(Object obj) {
        }
    }
}
