package androidx.lifecycle;

import androidx.lifecycle.AbstractC0631g;
import o5.w0;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class LifecycleCoroutineScopeImpl extends AbstractC0632h implements InterfaceC0634j {

    /* renamed from: m, reason: collision with root package name */
    private final AbstractC0631g f9122m;

    /* renamed from: n, reason: collision with root package name */
    private final X4.i f9123n;

    @Override // androidx.lifecycle.InterfaceC0634j
    public void c(l source, AbstractC0631g.a event) {
        kotlin.jvm.internal.m.f(source, "source");
        kotlin.jvm.internal.m.f(event, "event");
        if (i().b().compareTo(AbstractC0631g.b.DESTROYED) <= 0) {
            i().c(this);
            w0.d(g(), null, 1, null);
        }
    }

    @Override // o5.K
    public X4.i g() {
        return this.f9123n;
    }

    public AbstractC0631g i() {
        return this.f9122m;
    }
}
