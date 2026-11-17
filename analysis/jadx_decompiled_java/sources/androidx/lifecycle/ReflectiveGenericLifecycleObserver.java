package androidx.lifecycle;

import androidx.lifecycle.AbstractC0631g;
import androidx.lifecycle.C0626b;
import java.lang.reflect.InvocationTargetException;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
@Deprecated
/* loaded from: classes.dex */
class ReflectiveGenericLifecycleObserver implements InterfaceC0634j {

    /* renamed from: m, reason: collision with root package name */
    private final Object f9143m;

    /* renamed from: n, reason: collision with root package name */
    private final C0626b.a f9144n;

    ReflectiveGenericLifecycleObserver(Object obj) {
        this.f9143m = obj;
        this.f9144n = C0626b.f9149c.c(obj.getClass());
    }

    @Override // androidx.lifecycle.InterfaceC0634j
    public void c(l lVar, AbstractC0631g.a aVar) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        this.f9144n.a(lVar, aVar, this.f9143m);
    }
}
