package y;

import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: y.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2066b {

    /* renamed from: a, reason: collision with root package name */
    private final AtomicInteger f17820a;

    public C2066b(int i6) {
        this.f17820a = new AtomicInteger(i6);
    }

    public final int a() {
        return this.f17820a.decrementAndGet();
    }

    public final int b() {
        return this.f17820a.get();
    }

    public final int c() {
        return this.f17820a.getAndIncrement();
    }

    public final int d() {
        return this.f17820a.incrementAndGet();
    }
}
