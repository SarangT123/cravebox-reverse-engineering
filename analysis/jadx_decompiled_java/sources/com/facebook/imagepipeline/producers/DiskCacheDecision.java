package com.facebook.imagepipeline.producers;

import com.facebook.imagepipeline.request.b;
import java.util.Map;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class DiskCacheDecision {

    /* renamed from: a, reason: collision with root package name */
    public static final DiskCacheDecision f10311a = new DiskCacheDecision();

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class DiskCacheDecisionNoDiskCacheChosenException extends Exception {
        public DiskCacheDecisionNoDiskCacheChosenException(String str) {
            super(str);
        }
    }

    private DiskCacheDecision() {
    }

    public static final X0.j a(com.facebook.imagepipeline.request.b imageRequest, X0.j jVar, X0.j jVar2, Map map) {
        String diskCacheId;
        kotlin.jvm.internal.m.f(imageRequest, "imageRequest");
        if (imageRequest.getCacheChoice() == b.EnumC0208b.SMALL) {
            return jVar;
        }
        if (imageRequest.getCacheChoice() == b.EnumC0208b.DEFAULT) {
            return jVar2;
        }
        if (imageRequest.getCacheChoice() != b.EnumC0208b.DYNAMIC || map == null || (diskCacheId = imageRequest.getDiskCacheId()) == null) {
            return null;
        }
        return (X0.j) map.get(diskCacheId);
    }
}
