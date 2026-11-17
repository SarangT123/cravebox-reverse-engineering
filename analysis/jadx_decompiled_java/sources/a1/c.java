package a1;

import com.facebook.imagepipeline.producers.c0;
import com.facebook.imagepipeline.producers.k0;
import g1.InterfaceC1479d;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.m;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class c extends AbstractC0496a {

    /* renamed from: j, reason: collision with root package name */
    public static final a f6555j = new a(null);

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final A0.c a(c0 producer, k0 settableProducerContext, InterfaceC1479d listener) {
            m.f(producer, "producer");
            m.f(settableProducerContext, "settableProducerContext");
            m.f(listener, "listener");
            return new c(producer, settableProducerContext, listener, null);
        }

        private a() {
        }
    }

    public /* synthetic */ c(c0 c0Var, k0 k0Var, InterfaceC1479d interfaceC1479d, DefaultConstructorMarker defaultConstructorMarker) {
        this(c0Var, k0Var, interfaceC1479d);
    }

    private c(c0 c0Var, k0 k0Var, InterfaceC1479d interfaceC1479d) {
        super(c0Var, k0Var, interfaceC1479d);
    }
}
