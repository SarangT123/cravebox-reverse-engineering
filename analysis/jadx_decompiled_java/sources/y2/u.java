package y2;

import com.google.android.gms.tasks.RuntimeExecutionException;
import java.util.Objects;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class u implements Runnable {

    /* renamed from: m, reason: collision with root package name */
    final /* synthetic */ AbstractC2124j f18149m;

    /* renamed from: n, reason: collision with root package name */
    final /* synthetic */ v f18150n;

    u(v vVar, AbstractC2124j abstractC2124j) {
        this.f18149m = abstractC2124j;
        Objects.requireNonNull(vVar);
        this.f18150n = vVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            AbstractC2124j abstractC2124j = (AbstractC2124j) this.f18150n.d().a(this.f18149m);
            if (abstractC2124j == null) {
                this.f18150n.onFailure(new NullPointerException("Continuation returned null"));
                return;
            }
            v vVar = this.f18150n;
            Executor executor = AbstractC2126l.f18132b;
            abstractC2124j.f(executor, vVar);
            abstractC2124j.d(executor, vVar);
            abstractC2124j.a(executor, vVar);
        } catch (RuntimeExecutionException e6) {
            if (!(e6.getCause() instanceof Exception)) {
                this.f18150n.e().s(e6);
                return;
            }
            v vVar2 = this.f18150n;
            vVar2.e().s((Exception) e6.getCause());
        } catch (Exception e7) {
            this.f18150n.e().s(e7);
        }
    }
}
