package q5;

import java.util.concurrent.CancellationException;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.JobCancellationException;
import o5.AbstractC1751a;
import o5.y0;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class h extends AbstractC1751a implements g {

    /* renamed from: p, reason: collision with root package name */
    private final g f17058p;

    public h(X4.i iVar, g gVar, boolean z6, boolean z7) {
        super(iVar, z6, z7);
        this.f17058p = gVar;
    }

    @Override // o5.y0
    public void C(Throwable th) {
        CancellationException cancellationExceptionG0 = y0.G0(this, th, null, 1, null);
        this.f17058p.i(cancellationExceptionG0);
        A(cancellationExceptionG0);
    }

    protected final g R0() {
        return this.f17058p;
    }

    @Override // q5.v
    public Object a(Object obj, X4.e eVar) {
        return this.f17058p.a(obj, eVar);
    }

    @Override // q5.u
    public Object b(X4.e eVar) {
        return this.f17058p.b(eVar);
    }

    @Override // q5.u
    public Object c() {
        return this.f17058p.c();
    }

    @Override // q5.v
    public boolean d(Throwable th) {
        return this.f17058p.d(th);
    }

    @Override // o5.y0, o5.t0
    public final void i(CancellationException cancellationException) {
        if (isCancelled()) {
            return;
        }
        if (cancellationException == null) {
            cancellationException = new JobCancellationException(H(), null, this);
        }
        C(cancellationException);
    }

    @Override // q5.u
    public i iterator() {
        return this.f17058p.iterator();
    }

    @Override // q5.v
    public void n(Function1 function1) {
        this.f17058p.n(function1);
    }

    @Override // q5.v
    public Object p(Object obj) {
        return this.f17058p.p(obj);
    }
}
