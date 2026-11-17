package C;

import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    private final AtomicBoolean f206a;

    public b(boolean z6) {
        this.f206a = new AtomicBoolean(z6);
    }

    public final boolean a() {
        return this.f206a.get();
    }

    public final void b(boolean z6) {
        this.f206a.set(z6);
    }
}
