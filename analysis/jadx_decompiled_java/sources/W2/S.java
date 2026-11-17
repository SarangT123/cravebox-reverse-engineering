package W2;

import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class S {

    /* renamed from: a, reason: collision with root package name */
    private final AtomicInteger f5136a = new AtomicInteger();

    /* renamed from: b, reason: collision with root package name */
    private final AtomicInteger f5137b = new AtomicInteger();

    public void a() {
        this.f5137b.getAndIncrement();
    }

    public void b() {
        this.f5136a.getAndIncrement();
    }

    public void c() {
        this.f5137b.set(0);
    }
}
