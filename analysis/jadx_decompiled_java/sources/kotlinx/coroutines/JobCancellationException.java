package kotlinx.coroutines;

import java.util.concurrent.CancellationException;
import kotlin.jvm.internal.m;
import o5.t0;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class JobCancellationException extends CancellationException {

    /* renamed from: m, reason: collision with root package name */
    public final transient t0 f16181m;

    public JobCancellationException(String str, Throwable th, t0 t0Var) {
        super(str);
        this.f16181m = t0Var;
        if (th != null) {
            initCause(th);
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof JobCancellationException)) {
            return false;
        }
        JobCancellationException jobCancellationException = (JobCancellationException) obj;
        return m.b(jobCancellationException.getMessage(), getMessage()) && m.b(jobCancellationException.f16181m, this.f16181m) && m.b(jobCancellationException.getCause(), getCause());
    }

    @Override // java.lang.Throwable
    public Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    public int hashCode() {
        String message = getMessage();
        m.c(message);
        int iHashCode = ((message.hashCode() * 31) + this.f16181m.hashCode()) * 31;
        Throwable cause = getCause();
        return iHashCode + (cause != null ? cause.hashCode() : 0);
    }

    @Override // java.lang.Throwable
    public String toString() {
        return super.toString() + "; job=" + this.f16181m;
    }
}
