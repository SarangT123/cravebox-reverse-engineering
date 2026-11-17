package M5;

import H5.F;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.m;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    private final Set f3333a = new LinkedHashSet();

    public final synchronized void a(F route) {
        m.f(route, "route");
        this.f3333a.remove(route);
    }

    public final synchronized void b(F failedRoute) {
        m.f(failedRoute, "failedRoute");
        this.f3333a.add(failedRoute);
    }

    public final synchronized boolean c(F route) {
        m.f(route, "route");
        return this.f3333a.contains(route);
    }
}
