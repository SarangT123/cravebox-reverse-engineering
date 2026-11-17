package com.facebook.imagepipeline.producers;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.facebook.imagepipeline.producers.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0784g extends C0786i {

    /* renamed from: d, reason: collision with root package name */
    public static final a f10459d = new a(null);

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: com.facebook.imagepipeline.producers.g$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0784g(X0.x memoryCache, X0.k cacheKeyFactory, c0 inputProducer) {
        super(memoryCache, cacheKeyFactory, inputProducer);
        kotlin.jvm.internal.m.f(memoryCache, "memoryCache");
        kotlin.jvm.internal.m.f(cacheKeyFactory, "cacheKeyFactory");
        kotlin.jvm.internal.m.f(inputProducer, "inputProducer");
    }

    @Override // com.facebook.imagepipeline.producers.C0786i
    protected String d() {
        return "pipe_ui";
    }

    @Override // com.facebook.imagepipeline.producers.C0786i
    protected String e() {
        return "BitmapMemoryCacheGetProducer";
    }

    @Override // com.facebook.imagepipeline.producers.C0786i
    protected InterfaceC0791n g(InterfaceC0791n consumer, k0.d cacheKey, boolean z6) {
        kotlin.jvm.internal.m.f(consumer, "consumer");
        kotlin.jvm.internal.m.f(cacheKey, "cacheKey");
        return consumer;
    }
}
