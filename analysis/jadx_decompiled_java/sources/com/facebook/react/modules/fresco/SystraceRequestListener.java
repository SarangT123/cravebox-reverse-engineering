package com.facebook.react.modules.fresco;

import C1.a;
import android.util.Pair;
import com.facebook.imagepipeline.request.b;
import g1.AbstractC1476a;
import java.lang.reflect.InvocationTargetException;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.m;
import m5.AbstractC1715h;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class SystraceRequestListener extends AbstractC1476a {
    private int currentId;
    private final Map<String, Pair<Integer, String>> producerId = new LinkedHashMap();
    private final Map<String, Pair<Integer, String>> requestsId = new LinkedHashMap();

    @Override // g1.AbstractC1476a, com.facebook.imagepipeline.producers.g0
    public void onProducerEvent(String requestId, String producerName, String eventName) {
        m.f(requestId, "requestId");
        m.f(producerName, "producerName");
        m.f(eventName, "eventName");
        if (a.j(0L)) {
            a.n(0L, "FRESCO_PRODUCER_EVENT_" + AbstractC1715h.C(requestId, ':', '_', false, 4, null) + "_" + AbstractC1715h.C(producerName, ':', '_', false, 4, null) + "_" + AbstractC1715h.C(eventName, ':', '_', false, 4, null), a.EnumC0006a.f226n);
        }
    }

    @Override // g1.AbstractC1476a, com.facebook.imagepipeline.producers.g0
    public void onProducerFinishWithCancellation(String requestId, String producerName, Map<String, String> map) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Pair<Integer, String> pair;
        m.f(requestId, "requestId");
        m.f(producerName, "producerName");
        if (a.j(0L) && (pair = this.producerId.get(requestId)) != null) {
            Object second = pair.second;
            m.e(second, "second");
            Object first = pair.first;
            m.e(first, "first");
            a.g(0L, (String) second, ((Number) first).intValue());
            this.producerId.remove(requestId);
        }
    }

    @Override // g1.AbstractC1476a, com.facebook.imagepipeline.producers.g0
    public void onProducerFinishWithFailure(String requestId, String producerName, Throwable t6, Map<String, String> map) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Pair<Integer, String> pair;
        m.f(requestId, "requestId");
        m.f(producerName, "producerName");
        m.f(t6, "t");
        if (a.j(0L) && (pair = this.producerId.get(requestId)) != null) {
            Object second = pair.second;
            m.e(second, "second");
            Object first = pair.first;
            m.e(first, "first");
            a.g(0L, (String) second, ((Number) first).intValue());
            this.producerId.remove(requestId);
        }
    }

    @Override // g1.AbstractC1476a, com.facebook.imagepipeline.producers.g0
    public void onProducerFinishWithSuccess(String requestId, String producerName, Map<String, String> map) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Pair<Integer, String> pair;
        m.f(requestId, "requestId");
        m.f(producerName, "producerName");
        if (a.j(0L) && (pair = this.producerId.get(requestId)) != null) {
            Object second = pair.second;
            m.e(second, "second");
            Object first = pair.first;
            m.e(first, "first");
            a.g(0L, (String) second, ((Number) first).intValue());
            this.producerId.remove(requestId);
        }
    }

    @Override // g1.AbstractC1476a, com.facebook.imagepipeline.producers.g0
    public void onProducerStart(String requestId, String producerName) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        m.f(requestId, "requestId");
        m.f(producerName, "producerName");
        if (a.j(0L)) {
            Pair<Integer, String> pairCreate = Pair.create(Integer.valueOf(this.currentId), "FRESCO_PRODUCER_" + AbstractC1715h.C(producerName, ':', '_', false, 4, null));
            Object second = pairCreate.second;
            m.e(second, "second");
            a.a(0L, (String) second, this.currentId);
            this.producerId.put(requestId, pairCreate);
            this.currentId++;
        }
    }

    @Override // g1.InterfaceC1480e
    public void onRequestCancellation(String requestId) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Pair<Integer, String> pair;
        m.f(requestId, "requestId");
        if (a.j(0L) && (pair = this.requestsId.get(requestId)) != null) {
            Object second = pair.second;
            m.e(second, "second");
            Object first = pair.first;
            m.e(first, "first");
            a.g(0L, (String) second, ((Number) first).intValue());
            this.requestsId.remove(requestId);
        }
    }

    @Override // g1.InterfaceC1480e
    public void onRequestFailure(b request, String requestId, Throwable throwable, boolean z6) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Pair<Integer, String> pair;
        m.f(request, "request");
        m.f(requestId, "requestId");
        m.f(throwable, "throwable");
        if (a.j(0L) && (pair = this.requestsId.get(requestId)) != null) {
            Object second = pair.second;
            m.e(second, "second");
            Object first = pair.first;
            m.e(first, "first");
            a.g(0L, (String) second, ((Number) first).intValue());
            this.requestsId.remove(requestId);
        }
    }

    @Override // g1.InterfaceC1480e
    public void onRequestStart(b request, Object callerContext, String requestId, boolean z6) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        m.f(request, "request");
        m.f(callerContext, "callerContext");
        m.f(requestId, "requestId");
        if (a.j(0L)) {
            StringBuilder sb = new StringBuilder();
            sb.append("FRESCO_REQUEST_");
            String string = request.getSourceUri().toString();
            m.e(string, "toString(...)");
            sb.append(AbstractC1715h.C(string, ':', '_', false, 4, null));
            Pair<Integer, String> pairCreate = Pair.create(Integer.valueOf(this.currentId), sb.toString());
            Object second = pairCreate.second;
            m.e(second, "second");
            a.a(0L, (String) second, this.currentId);
            this.requestsId.put(requestId, pairCreate);
            this.currentId++;
        }
    }

    @Override // g1.InterfaceC1480e
    public void onRequestSuccess(b request, String requestId, boolean z6) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Pair<Integer, String> pair;
        m.f(request, "request");
        m.f(requestId, "requestId");
        if (a.j(0L) && (pair = this.requestsId.get(requestId)) != null) {
            Object second = pair.second;
            m.e(second, "second");
            Object first = pair.first;
            m.e(first, "first");
            a.g(0L, (String) second, ((Number) first).intValue());
            this.requestsId.remove(requestId);
        }
    }

    @Override // g1.AbstractC1476a, com.facebook.imagepipeline.producers.g0
    public boolean requiresExtraMap(String requestId) {
        m.f(requestId, "requestId");
        return false;
    }
}
