package androidx.core.os;

import S4.k;
import android.os.OutcomeReceiver;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class f extends AtomicBoolean implements OutcomeReceiver {

    /* renamed from: m, reason: collision with root package name */
    private final X4.e f8047m;

    public f(X4.e eVar) {
        super(false);
        this.f8047m = eVar;
    }

    public void onError(Throwable th) {
        if (compareAndSet(false, true)) {
            X4.e eVar = this.f8047m;
            k.a aVar = S4.k.f4417m;
            eVar.resumeWith(S4.k.a(S4.l.a(th)));
        }
    }

    public void onResult(Object obj) {
        if (compareAndSet(false, true)) {
            this.f8047m.resumeWith(S4.k.a(obj));
        }
    }

    @Override // java.util.concurrent.atomic.AtomicBoolean
    public String toString() {
        return "ContinuationOutcomeReceiver(outcomeReceived = " + get() + ')';
    }
}
