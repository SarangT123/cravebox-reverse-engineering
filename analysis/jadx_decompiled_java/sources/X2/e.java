package X2;

import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import y2.AbstractC2124j;
import y2.AbstractC2127m;
import y2.InterfaceC2117c;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class e implements Executor {

    /* renamed from: m, reason: collision with root package name */
    private final ExecutorService f5447m;

    /* renamed from: n, reason: collision with root package name */
    private final Object f5448n = new Object();

    /* renamed from: o, reason: collision with root package name */
    private AbstractC2124j f5449o = AbstractC2127m.e(null);

    e(ExecutorService executorService) {
        this.f5447m = executorService;
    }

    public static /* synthetic */ AbstractC2124j a(Runnable runnable, AbstractC2124j abstractC2124j) {
        runnable.run();
        return AbstractC2127m.e(null);
    }

    public static /* synthetic */ AbstractC2124j b(Callable callable, AbstractC2124j abstractC2124j) {
        return (AbstractC2124j) callable.call();
    }

    public ExecutorService c() {
        return this.f5447m;
    }

    public AbstractC2124j d(final Runnable runnable) {
        AbstractC2124j abstractC2124jH;
        synchronized (this.f5448n) {
            abstractC2124jH = this.f5449o.h(this.f5447m, new InterfaceC2117c() { // from class: X2.d
                @Override // y2.InterfaceC2117c
                public final Object a(AbstractC2124j abstractC2124j) {
                    return e.a(runnable, abstractC2124j);
                }
            });
            this.f5449o = abstractC2124jH;
        }
        return abstractC2124jH;
    }

    public AbstractC2124j e(final Callable callable) {
        AbstractC2124j abstractC2124jH;
        synchronized (this.f5448n) {
            abstractC2124jH = this.f5449o.h(this.f5447m, new InterfaceC2117c() { // from class: X2.c
                @Override // y2.InterfaceC2117c
                public final Object a(AbstractC2124j abstractC2124j) {
                    return e.b(callable, abstractC2124j);
                }
            });
            this.f5449o = abstractC2124jH;
        }
        return abstractC2124jH;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        this.f5447m.execute(runnable);
    }
}
