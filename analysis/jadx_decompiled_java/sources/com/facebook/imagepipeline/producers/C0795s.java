package com.facebook.imagepipeline.producers;

import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.facebook.imagepipeline.producers.s, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0795s implements c0 {

    /* renamed from: a, reason: collision with root package name */
    private final c0 f10568a;

    /* renamed from: b, reason: collision with root package name */
    private final ScheduledExecutorService f10569b;

    public C0795s(c0 inputProducer, ScheduledExecutorService scheduledExecutorService) {
        kotlin.jvm.internal.m.f(inputProducer, "inputProducer");
        this.f10568a = inputProducer;
        this.f10569b = scheduledExecutorService;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(C0795s this$0, InterfaceC0791n consumer, d0 context) {
        kotlin.jvm.internal.m.f(this$0, "this$0");
        kotlin.jvm.internal.m.f(consumer, "$consumer");
        kotlin.jvm.internal.m.f(context, "$context");
        this$0.f10568a.a(consumer, context);
    }

    @Override // com.facebook.imagepipeline.producers.c0
    public void a(final InterfaceC0791n consumer, final d0 context) {
        kotlin.jvm.internal.m.f(consumer, "consumer");
        kotlin.jvm.internal.m.f(context, "context");
        com.facebook.imagepipeline.request.b bVarI = context.i();
        ScheduledExecutorService scheduledExecutorService = this.f10569b;
        if (scheduledExecutorService != null) {
            scheduledExecutorService.schedule(new Runnable() { // from class: com.facebook.imagepipeline.producers.r
                @Override // java.lang.Runnable
                public final void run() {
                    C0795s.d(this.f10565m, consumer, context);
                }
            }, bVarI.getDelayMs(), TimeUnit.MILLISECONDS);
        } else {
            this.f10568a.a(consumer, context);
        }
    }
}
