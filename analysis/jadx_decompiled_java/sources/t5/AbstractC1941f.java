package t5;

import java.util.Iterator;
import kotlinx.coroutines.internal.DiagnosticCoroutineContextException;
import kotlinx.coroutines.internal.ExceptionSuccessfullyProcessed;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: t5.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1941f {
    public static final void a(X4.i iVar, Throwable th) {
        Iterator it = AbstractC1940e.a().iterator();
        while (it.hasNext()) {
            try {
                ((o5.I) it.next()).y(iVar, th);
            } catch (ExceptionSuccessfullyProcessed unused) {
                return;
            } catch (Throwable th2) {
                AbstractC1940e.b(o5.J.b(th, th2));
            }
        }
        try {
            S4.a.a(th, new DiagnosticCoroutineContextException(iVar));
        } catch (Throwable unused2) {
        }
        AbstractC1940e.b(th);
    }
}
