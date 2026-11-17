package g1;

import java.util.Map;
import kotlin.jvm.internal.m;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: g1.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1476a implements InterfaceC1480e {
    @Override // com.facebook.imagepipeline.producers.g0
    public void onProducerEvent(String requestId, String producerName, String eventName) {
        m.f(requestId, "requestId");
        m.f(producerName, "producerName");
        m.f(eventName, "eventName");
    }

    @Override // com.facebook.imagepipeline.producers.g0
    public void onProducerFinishWithCancellation(String requestId, String producerName, Map map) {
        m.f(requestId, "requestId");
        m.f(producerName, "producerName");
    }

    @Override // com.facebook.imagepipeline.producers.g0
    public void onProducerFinishWithFailure(String requestId, String producerName, Throwable t6, Map map) {
        m.f(requestId, "requestId");
        m.f(producerName, "producerName");
        m.f(t6, "t");
    }

    @Override // com.facebook.imagepipeline.producers.g0
    public void onProducerFinishWithSuccess(String requestId, String producerName, Map map) {
        m.f(requestId, "requestId");
        m.f(producerName, "producerName");
    }

    @Override // com.facebook.imagepipeline.producers.g0
    public void onProducerStart(String requestId, String producerName) {
        m.f(requestId, "requestId");
        m.f(producerName, "producerName");
    }

    @Override // com.facebook.imagepipeline.producers.g0
    public void onUltimateProducerReached(String requestId, String producerName, boolean z6) {
        m.f(requestId, "requestId");
        m.f(producerName, "producerName");
    }

    @Override // com.facebook.imagepipeline.producers.g0
    public boolean requiresExtraMap(String requestId) {
        m.f(requestId, "requestId");
        return false;
    }
}
