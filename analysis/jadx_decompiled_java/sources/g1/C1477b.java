package g1;

import T4.AbstractC0390o;
import com.facebook.imagepipeline.producers.d0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.m;
import r0.AbstractC1855a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: g1.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1477b implements InterfaceC1479d {

    /* renamed from: b, reason: collision with root package name */
    public static final a f15414b = new a(null);

    /* renamed from: a, reason: collision with root package name */
    private final List f15415a;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: g1.b$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public C1477b(Set set) {
        if (set == null) {
            this.f15415a = new ArrayList();
            return;
        }
        ArrayList arrayList = new ArrayList(set.size());
        this.f15415a = arrayList;
        AbstractC0390o.K(set, arrayList);
    }

    @Override // com.facebook.imagepipeline.producers.f0
    public void a(d0 producerContext, String producerName, String producerEventName) {
        m.f(producerContext, "producerContext");
        m.f(producerName, "producerName");
        m.f(producerEventName, "producerEventName");
        Iterator it = this.f15415a.iterator();
        while (it.hasNext()) {
            try {
                ((InterfaceC1479d) it.next()).a(producerContext, producerName, producerEventName);
            } catch (Exception e6) {
                AbstractC1855a.n("ForwardingRequestListener2", "InternalListener exception in onIntermediateChunkStart", e6);
            }
        }
    }

    @Override // g1.InterfaceC1479d
    public void b(d0 producerContext) {
        m.f(producerContext, "producerContext");
        Iterator it = this.f15415a.iterator();
        while (it.hasNext()) {
            try {
                ((InterfaceC1479d) it.next()).b(producerContext);
            } catch (Exception e6) {
                AbstractC1855a.n("ForwardingRequestListener2", "InternalListener exception in onRequestStart", e6);
            }
        }
    }

    @Override // com.facebook.imagepipeline.producers.f0
    public void c(d0 producerContext, String producerName, boolean z6) {
        m.f(producerContext, "producerContext");
        m.f(producerName, "producerName");
        Iterator it = this.f15415a.iterator();
        while (it.hasNext()) {
            try {
                ((InterfaceC1479d) it.next()).c(producerContext, producerName, z6);
            } catch (Exception e6) {
                AbstractC1855a.n("ForwardingRequestListener2", "InternalListener exception in onProducerFinishWithSuccess", e6);
            }
        }
    }

    @Override // com.facebook.imagepipeline.producers.f0
    public void d(d0 d0Var, String str, Map map) {
        Iterator it = this.f15415a.iterator();
        while (it.hasNext()) {
            try {
                ((InterfaceC1479d) it.next()).d(d0Var, str, map);
            } catch (Exception e6) {
                AbstractC1855a.n("ForwardingRequestListener2", "InternalListener exception in onProducerFinishWithCancellation", e6);
            }
        }
    }

    @Override // com.facebook.imagepipeline.producers.f0
    public void e(d0 producerContext, String producerName) {
        m.f(producerContext, "producerContext");
        m.f(producerName, "producerName");
        Iterator it = this.f15415a.iterator();
        while (it.hasNext()) {
            try {
                ((InterfaceC1479d) it.next()).e(producerContext, producerName);
            } catch (Exception e6) {
                AbstractC1855a.n("ForwardingRequestListener2", "InternalListener exception in onProducerStart", e6);
            }
        }
    }

    @Override // g1.InterfaceC1479d
    public void f(d0 producerContext) {
        m.f(producerContext, "producerContext");
        Iterator it = this.f15415a.iterator();
        while (it.hasNext()) {
            try {
                ((InterfaceC1479d) it.next()).f(producerContext);
            } catch (Exception e6) {
                AbstractC1855a.n("ForwardingRequestListener2", "InternalListener exception in onRequestSuccess", e6);
            }
        }
    }

    @Override // com.facebook.imagepipeline.producers.f0
    public boolean g(d0 producerContext, String producerName) {
        m.f(producerContext, "producerContext");
        m.f(producerName, "producerName");
        List list = this.f15415a;
        if (list != null && list.isEmpty()) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (((InterfaceC1479d) it.next()).g(producerContext, producerName)) {
                return true;
            }
        }
        return false;
    }

    @Override // g1.InterfaceC1479d
    public void h(d0 producerContext, Throwable throwable) {
        m.f(producerContext, "producerContext");
        m.f(throwable, "throwable");
        Iterator it = this.f15415a.iterator();
        while (it.hasNext()) {
            try {
                ((InterfaceC1479d) it.next()).h(producerContext, throwable);
            } catch (Exception e6) {
                AbstractC1855a.n("ForwardingRequestListener2", "InternalListener exception in onRequestFailure", e6);
            }
        }
    }

    @Override // g1.InterfaceC1479d
    public void i(d0 producerContext) {
        m.f(producerContext, "producerContext");
        Iterator it = this.f15415a.iterator();
        while (it.hasNext()) {
            try {
                ((InterfaceC1479d) it.next()).i(producerContext);
            } catch (Exception e6) {
                AbstractC1855a.n("ForwardingRequestListener2", "InternalListener exception in onRequestCancellation", e6);
            }
        }
    }

    @Override // com.facebook.imagepipeline.producers.f0
    public void j(d0 d0Var, String str, Map map) {
        Iterator it = this.f15415a.iterator();
        while (it.hasNext()) {
            try {
                ((InterfaceC1479d) it.next()).j(d0Var, str, map);
            } catch (Exception e6) {
                AbstractC1855a.n("ForwardingRequestListener2", "InternalListener exception in onProducerFinishWithSuccess", e6);
            }
        }
    }

    @Override // com.facebook.imagepipeline.producers.f0
    public void k(d0 d0Var, String str, Throwable th, Map map) {
        Iterator it = this.f15415a.iterator();
        while (it.hasNext()) {
            try {
                ((InterfaceC1479d) it.next()).k(d0Var, str, th, map);
            } catch (Exception e6) {
                AbstractC1855a.n("ForwardingRequestListener2", "InternalListener exception in onProducerFinishWithFailure", e6);
            }
        }
    }
}
