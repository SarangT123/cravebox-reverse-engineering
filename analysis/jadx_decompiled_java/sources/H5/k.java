package H5;

import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class k {

    /* renamed from: a, reason: collision with root package name */
    private final M5.h f2279a;

    public k(M5.h delegate) {
        kotlin.jvm.internal.m.f(delegate, "delegate");
        this.f2279a = delegate;
    }

    public final M5.h a() {
        return this.f2279a;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public k(int i6, long j6, TimeUnit timeUnit) {
        this(new M5.h(L5.e.f3140h, i6, j6, timeUnit));
        kotlin.jvm.internal.m.f(timeUnit, "timeUnit");
    }

    public k() {
        this(5, 5L, TimeUnit.MINUTES);
    }
}
