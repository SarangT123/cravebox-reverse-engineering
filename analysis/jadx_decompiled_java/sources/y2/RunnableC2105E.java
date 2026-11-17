package y2;

import com.google.android.gms.tasks.RuntimeExecutionException;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: y2.E, reason: case insensitive filesystem */
/* loaded from: classes.dex */
final class RunnableC2105E implements Runnable {

    /* renamed from: m, reason: collision with root package name */
    final /* synthetic */ AbstractC2124j f18110m;

    /* renamed from: n, reason: collision with root package name */
    final /* synthetic */ C2106F f18111n;

    RunnableC2105E(C2106F c2106f, AbstractC2124j abstractC2124j) {
        this.f18110m = abstractC2124j;
        Objects.requireNonNull(c2106f);
        this.f18111n = c2106f;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            AbstractC2124j abstractC2124jA = this.f18111n.d().a(this.f18110m.j());
            if (abstractC2124jA == null) {
                this.f18111n.onFailure(new NullPointerException("Continuation returned null"));
                return;
            }
            C2106F c2106f = this.f18111n;
            Executor executor = AbstractC2126l.f18132b;
            abstractC2124jA.f(executor, c2106f);
            abstractC2124jA.d(executor, c2106f);
            abstractC2124jA.a(executor, c2106f);
        } catch (RuntimeExecutionException e6) {
            if (e6.getCause() instanceof Exception) {
                this.f18111n.onFailure((Exception) e6.getCause());
            } else {
                this.f18111n.onFailure(e6);
            }
        } catch (CancellationException unused) {
            this.f18111n.b();
        } catch (Exception e7) {
            this.f18111n.onFailure(e7);
        }
    }
}
