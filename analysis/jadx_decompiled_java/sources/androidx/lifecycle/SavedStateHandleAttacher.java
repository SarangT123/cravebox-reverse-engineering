package androidx.lifecycle;

import androidx.lifecycle.AbstractC0631g;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class SavedStateHandleAttacher implements InterfaceC0634j {

    /* renamed from: m, reason: collision with root package name */
    private final z f9145m;

    public SavedStateHandleAttacher(z provider) {
        kotlin.jvm.internal.m.f(provider, "provider");
        this.f9145m = provider;
    }

    @Override // androidx.lifecycle.InterfaceC0634j
    public void c(l source, AbstractC0631g.a event) {
        kotlin.jvm.internal.m.f(source, "source");
        kotlin.jvm.internal.m.f(event, "event");
        if (event == AbstractC0631g.a.ON_CREATE) {
            source.getLifecycle().c(this);
            this.f9145m.d();
        } else {
            throw new IllegalStateException(("Next event must be ON_CREATE, it was " + event).toString());
        }
    }
}
