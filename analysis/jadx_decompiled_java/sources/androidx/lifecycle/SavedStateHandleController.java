package androidx.lifecycle;

import androidx.lifecycle.AbstractC0631g;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class SavedStateHandleController implements InterfaceC0634j {

    /* renamed from: m, reason: collision with root package name */
    private final String f9146m;

    /* renamed from: n, reason: collision with root package name */
    private final x f9147n;

    /* renamed from: o, reason: collision with root package name */
    private boolean f9148o;

    public SavedStateHandleController(String key, x handle) {
        kotlin.jvm.internal.m.f(key, "key");
        kotlin.jvm.internal.m.f(handle, "handle");
        this.f9146m = key;
        this.f9147n = handle;
    }

    @Override // androidx.lifecycle.InterfaceC0634j
    public void c(l source, AbstractC0631g.a event) {
        kotlin.jvm.internal.m.f(source, "source");
        kotlin.jvm.internal.m.f(event, "event");
        if (event == AbstractC0631g.a.ON_DESTROY) {
            this.f9148o = false;
            source.getLifecycle().c(this);
        }
    }

    public final void g(androidx.savedstate.a registry, AbstractC0631g lifecycle) {
        kotlin.jvm.internal.m.f(registry, "registry");
        kotlin.jvm.internal.m.f(lifecycle, "lifecycle");
        if (this.f9148o) {
            throw new IllegalStateException("Already attached to lifecycleOwner");
        }
        this.f9148o = true;
        lifecycle.a(this);
        registry.h(this.f9146m, this.f9147n.c());
    }

    public final x i() {
        return this.f9147n;
    }

    public final boolean j() {
        return this.f9148o;
    }
}
