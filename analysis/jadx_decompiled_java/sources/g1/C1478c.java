package g1;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import r0.AbstractC1855a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: g1.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1478c implements InterfaceC1480e {

    /* renamed from: a, reason: collision with root package name */
    private final List f15416a;

    public C1478c(Set set) {
        this.f15416a = new ArrayList(set.size());
        Iterator it = set.iterator();
        while (it.hasNext()) {
            InterfaceC1480e interfaceC1480e = (InterfaceC1480e) it.next();
            if (interfaceC1480e != null) {
                this.f15416a.add(interfaceC1480e);
            }
        }
    }

    private void a(String str, Throwable th) {
        AbstractC1855a.n("ForwardingRequestListener", str, th);
    }

    @Override // com.facebook.imagepipeline.producers.g0
    public void onProducerEvent(String str, String str2, String str3) {
        int size = this.f15416a.size();
        for (int i6 = 0; i6 < size; i6++) {
            try {
                ((InterfaceC1480e) this.f15416a.get(i6)).onProducerEvent(str, str2, str3);
            } catch (Exception e6) {
                a("InternalListener exception in onIntermediateChunkStart", e6);
            }
        }
    }

    @Override // com.facebook.imagepipeline.producers.g0
    public void onProducerFinishWithCancellation(String str, String str2, Map map) {
        int size = this.f15416a.size();
        for (int i6 = 0; i6 < size; i6++) {
            try {
                ((InterfaceC1480e) this.f15416a.get(i6)).onProducerFinishWithCancellation(str, str2, map);
            } catch (Exception e6) {
                a("InternalListener exception in onProducerFinishWithCancellation", e6);
            }
        }
    }

    @Override // com.facebook.imagepipeline.producers.g0
    public void onProducerFinishWithFailure(String str, String str2, Throwable th, Map map) {
        int size = this.f15416a.size();
        for (int i6 = 0; i6 < size; i6++) {
            try {
                ((InterfaceC1480e) this.f15416a.get(i6)).onProducerFinishWithFailure(str, str2, th, map);
            } catch (Exception e6) {
                a("InternalListener exception in onProducerFinishWithFailure", e6);
            }
        }
    }

    @Override // com.facebook.imagepipeline.producers.g0
    public void onProducerFinishWithSuccess(String str, String str2, Map map) {
        int size = this.f15416a.size();
        for (int i6 = 0; i6 < size; i6++) {
            try {
                ((InterfaceC1480e) this.f15416a.get(i6)).onProducerFinishWithSuccess(str, str2, map);
            } catch (Exception e6) {
                a("InternalListener exception in onProducerFinishWithSuccess", e6);
            }
        }
    }

    @Override // com.facebook.imagepipeline.producers.g0
    public void onProducerStart(String str, String str2) {
        int size = this.f15416a.size();
        for (int i6 = 0; i6 < size; i6++) {
            try {
                ((InterfaceC1480e) this.f15416a.get(i6)).onProducerStart(str, str2);
            } catch (Exception e6) {
                a("InternalListener exception in onProducerStart", e6);
            }
        }
    }

    @Override // g1.InterfaceC1480e
    public void onRequestCancellation(String str) {
        int size = this.f15416a.size();
        for (int i6 = 0; i6 < size; i6++) {
            try {
                ((InterfaceC1480e) this.f15416a.get(i6)).onRequestCancellation(str);
            } catch (Exception e6) {
                a("InternalListener exception in onRequestCancellation", e6);
            }
        }
    }

    @Override // g1.InterfaceC1480e
    public void onRequestFailure(com.facebook.imagepipeline.request.b bVar, String str, Throwable th, boolean z6) {
        int size = this.f15416a.size();
        for (int i6 = 0; i6 < size; i6++) {
            try {
                ((InterfaceC1480e) this.f15416a.get(i6)).onRequestFailure(bVar, str, th, z6);
            } catch (Exception e6) {
                a("InternalListener exception in onRequestFailure", e6);
            }
        }
    }

    @Override // g1.InterfaceC1480e
    public void onRequestStart(com.facebook.imagepipeline.request.b bVar, Object obj, String str, boolean z6) {
        int size = this.f15416a.size();
        for (int i6 = 0; i6 < size; i6++) {
            try {
                ((InterfaceC1480e) this.f15416a.get(i6)).onRequestStart(bVar, obj, str, z6);
            } catch (Exception e6) {
                a("InternalListener exception in onRequestStart", e6);
            }
        }
    }

    @Override // g1.InterfaceC1480e
    public void onRequestSuccess(com.facebook.imagepipeline.request.b bVar, String str, boolean z6) {
        int size = this.f15416a.size();
        for (int i6 = 0; i6 < size; i6++) {
            try {
                ((InterfaceC1480e) this.f15416a.get(i6)).onRequestSuccess(bVar, str, z6);
            } catch (Exception e6) {
                a("InternalListener exception in onRequestSuccess", e6);
            }
        }
    }

    @Override // com.facebook.imagepipeline.producers.g0
    public void onUltimateProducerReached(String str, String str2, boolean z6) {
        int size = this.f15416a.size();
        for (int i6 = 0; i6 < size; i6++) {
            try {
                ((InterfaceC1480e) this.f15416a.get(i6)).onUltimateProducerReached(str, str2, z6);
            } catch (Exception e6) {
                a("InternalListener exception in onProducerFinishWithSuccess", e6);
            }
        }
    }

    @Override // com.facebook.imagepipeline.producers.g0
    public boolean requiresExtraMap(String str) {
        int size = this.f15416a.size();
        for (int i6 = 0; i6 < size; i6++) {
            if (((InterfaceC1480e) this.f15416a.get(i6)).requiresExtraMap(str)) {
                return true;
            }
        }
        return false;
    }

    public C1478c(InterfaceC1480e... interfaceC1480eArr) {
        this.f15416a = new ArrayList(interfaceC1480eArr.length);
        for (InterfaceC1480e interfaceC1480e : interfaceC1480eArr) {
            if (interfaceC1480e != null) {
                this.f15416a.add(interfaceC1480e);
            }
        }
    }
}
