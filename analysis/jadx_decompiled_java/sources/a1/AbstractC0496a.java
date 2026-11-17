package a1;

import S4.v;
import com.facebook.imagepipeline.producers.AbstractC0780c;
import com.facebook.imagepipeline.producers.InterfaceC0791n;
import com.facebook.imagepipeline.producers.c0;
import com.facebook.imagepipeline.producers.d0;
import com.facebook.imagepipeline.producers.k0;
import g1.InterfaceC1479d;
import java.util.Map;
import kotlin.jvm.internal.m;
import q0.AbstractC1825k;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: a1.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0496a extends A0.a {

    /* renamed from: h, reason: collision with root package name */
    private final k0 f6552h;

    /* renamed from: i, reason: collision with root package name */
    private final InterfaceC1479d f6553i;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: a1.a$a, reason: collision with other inner class name */
    public static final class C0135a extends AbstractC0780c {
        C0135a() {
        }

        @Override // com.facebook.imagepipeline.producers.AbstractC0780c
        protected void g() {
            AbstractC0496a.this.C();
        }

        @Override // com.facebook.imagepipeline.producers.AbstractC0780c
        protected void h(Throwable throwable) {
            m.f(throwable, "throwable");
            AbstractC0496a.this.D(throwable);
        }

        @Override // com.facebook.imagepipeline.producers.AbstractC0780c
        protected void i(Object obj, int i6) {
            AbstractC0496a abstractC0496a = AbstractC0496a.this;
            abstractC0496a.E(obj, i6, abstractC0496a.B());
        }

        @Override // com.facebook.imagepipeline.producers.AbstractC0780c
        protected void j(float f6) {
            AbstractC0496a.this.r(f6);
        }
    }

    protected AbstractC0496a(c0 producer, k0 settableProducerContext, InterfaceC1479d requestListener) {
        m.f(producer, "producer");
        m.f(settableProducerContext, "settableProducerContext");
        m.f(requestListener, "requestListener");
        this.f6552h = settableProducerContext;
        this.f6553i = requestListener;
        if (!k1.b.d()) {
            n(settableProducerContext.getExtras());
            if (k1.b.d()) {
                k1.b.a("AbstractProducerToDataSourceAdapter()->onRequestStart");
                try {
                    requestListener.b(settableProducerContext);
                    v vVar = v.f4429a;
                } finally {
                }
            } else {
                requestListener.b(settableProducerContext);
            }
            if (!k1.b.d()) {
                producer.a(z(), settableProducerContext);
                return;
            }
            k1.b.a("AbstractProducerToDataSourceAdapter()->produceResult");
            try {
                producer.a(z(), settableProducerContext);
                v vVar2 = v.f4429a;
                return;
            } finally {
            }
        }
        k1.b.a("AbstractProducerToDataSourceAdapter()");
        try {
            n(settableProducerContext.getExtras());
            if (k1.b.d()) {
                k1.b.a("AbstractProducerToDataSourceAdapter()->onRequestStart");
                try {
                    requestListener.b(settableProducerContext);
                    v vVar3 = v.f4429a;
                    k1.b.b();
                } finally {
                }
            } else {
                requestListener.b(settableProducerContext);
            }
            if (k1.b.d()) {
                k1.b.a("AbstractProducerToDataSourceAdapter()->produceResult");
                try {
                    producer.a(z(), settableProducerContext);
                    v vVar4 = v.f4429a;
                    k1.b.b();
                } finally {
                }
            } else {
                producer.a(z(), settableProducerContext);
            }
            v vVar5 = v.f4429a;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final synchronized void C() {
        AbstractC1825k.i(j());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void D(Throwable th) {
        if (super.p(th, A(this.f6552h))) {
            this.f6553i.h(this.f6552h, th);
        }
    }

    private final InterfaceC0791n z() {
        return new C0135a();
    }

    protected final Map A(d0 producerContext) {
        m.f(producerContext, "producerContext");
        return producerContext.getExtras();
    }

    public final k0 B() {
        return this.f6552h;
    }

    protected void E(Object obj, int i6, d0 producerContext) {
        m.f(producerContext, "producerContext");
        boolean zA = AbstractC0780c.a(i6);
        if (super.t(obj, zA, A(producerContext)) && zA) {
            this.f6553i.f(this.f6552h);
        }
    }

    @Override // A0.a, A0.c
    public boolean close() {
        if (!super.close()) {
            return false;
        }
        if (super.b()) {
            return true;
        }
        this.f6553i.i(this.f6552h);
        this.f6552h.j();
        return true;
    }
}
