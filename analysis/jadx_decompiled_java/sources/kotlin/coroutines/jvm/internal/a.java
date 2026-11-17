package kotlin.coroutines.jvm.internal;

import S4.k;
import S4.l;
import java.io.Serializable;
import kotlin.jvm.internal.m;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class a implements X4.e, e, Serializable {
    private final X4.e completion;

    public a(X4.e eVar) {
        this.completion = eVar;
    }

    public X4.e create(X4.e completion) {
        m.f(completion, "completion");
        throw new UnsupportedOperationException("create(Continuation) has not been overridden");
    }

    @Override // kotlin.coroutines.jvm.internal.e
    public e getCallerFrame() {
        X4.e eVar = this.completion;
        if (eVar instanceof e) {
            return (e) eVar;
        }
        return null;
    }

    public final X4.e getCompletion() {
        return this.completion;
    }

    public StackTraceElement getStackTraceElement() {
        return g.d(this);
    }

    protected abstract Object invokeSuspend(Object obj);

    @Override // X4.e
    public final void resumeWith(Object obj) {
        Object objInvokeSuspend;
        X4.e eVar = this;
        while (true) {
            h.b(eVar);
            a aVar = (a) eVar;
            X4.e eVar2 = aVar.completion;
            m.c(eVar2);
            try {
                objInvokeSuspend = aVar.invokeSuspend(obj);
            } catch (Throwable th) {
                k.a aVar2 = S4.k.f4417m;
                obj = S4.k.a(l.a(th));
            }
            if (objInvokeSuspend == Y4.b.e()) {
                return;
            }
            obj = S4.k.a(objInvokeSuspend);
            aVar.releaseIntercepted();
            if (!(eVar2 instanceof a)) {
                eVar2.resumeWith(obj);
                return;
            }
            eVar = eVar2;
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Continuation at ");
        Object stackTraceElement = getStackTraceElement();
        if (stackTraceElement == null) {
            stackTraceElement = getClass().getName();
        }
        sb.append(stackTraceElement);
        return sb.toString();
    }

    public X4.e create(Object obj, X4.e completion) {
        m.f(completion, "completion");
        throw new UnsupportedOperationException("create(Any?;Continuation) has not been overridden");
    }

    protected void releaseIntercepted() {
    }
}
