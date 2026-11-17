package kotlinx.coroutines.flow.internal;

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class AbortFlowException extends CancellationException {

    /* renamed from: m, reason: collision with root package name */
    public final transient Object f16182m;

    public AbortFlowException(Object obj) {
        super("Flow was aborted, no more elements needed");
        this.f16182m = obj;
    }

    @Override // java.lang.Throwable
    public Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }
}
