package y2;

import com.google.android.gms.tasks.RuntimeExecutionException;
import java.util.Objects;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class s implements Runnable {

    /* renamed from: m, reason: collision with root package name */
    final /* synthetic */ AbstractC2124j f18144m;

    /* renamed from: n, reason: collision with root package name */
    final /* synthetic */ t f18145n;

    s(t tVar, AbstractC2124j abstractC2124j) {
        this.f18144m = abstractC2124j;
        Objects.requireNonNull(tVar);
        this.f18145n = tVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AbstractC2124j abstractC2124j = this.f18144m;
        if (abstractC2124j.l()) {
            this.f18145n.b().u();
            return;
        }
        try {
            this.f18145n.b().q(this.f18145n.a().a(abstractC2124j));
        } catch (RuntimeExecutionException e6) {
            if (!(e6.getCause() instanceof Exception)) {
                this.f18145n.b().s(e6);
                return;
            }
            t tVar = this.f18145n;
            tVar.b().s((Exception) e6.getCause());
        } catch (Exception e7) {
            this.f18145n.b().s(e7);
        }
    }
}
