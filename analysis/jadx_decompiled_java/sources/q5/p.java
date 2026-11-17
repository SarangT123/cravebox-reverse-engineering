package q5;

import java.util.concurrent.CancellationException;
import o5.AbstractC1768i0;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
abstract /* synthetic */ class p {
    public static final void a(u uVar, Throwable th) {
        if (th != null) {
            cancellationExceptionA = th instanceof CancellationException ? (CancellationException) th : null;
            if (cancellationExceptionA == null) {
                cancellationExceptionA = AbstractC1768i0.a("Channel was consumed, consumer had failed", th);
            }
        }
        uVar.i(cancellationExceptionA);
    }
}
