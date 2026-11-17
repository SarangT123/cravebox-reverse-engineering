package b2;

import android.os.DeadObjectException;
import android.util.Log;
import c2.AbstractC0733p;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: b2.W, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0661W extends AbstractC0664Z {

    /* renamed from: b, reason: collision with root package name */
    protected final com.google.android.gms.common.api.internal.a f9433b;

    public C0661W(int i6, com.google.android.gms.common.api.internal.a aVar) {
        super(i6);
        this.f9433b = (com.google.android.gms.common.api.internal.a) AbstractC0733p.m(aVar, "Null methods are not runnable.");
    }

    @Override // b2.AbstractC0664Z
    public final void a(Status status) {
        try {
            this.f9433b.o(status);
        } catch (IllegalStateException e6) {
            Log.w("ApiCallRunner", "Exception reporting failure", e6);
        }
    }

    @Override // b2.AbstractC0664Z
    public final void b(Exception exc) {
        try {
            this.f9433b.o(new Status(10, exc.getClass().getSimpleName() + ": " + exc.getLocalizedMessage()));
        } catch (IllegalStateException e6) {
            Log.w("ApiCallRunner", "Exception reporting failure", e6);
        }
    }

    @Override // b2.AbstractC0664Z
    public final void c(C0641B c0641b) throws DeadObjectException {
        try {
            this.f9433b.m(c0641b.v());
        } catch (RuntimeException e6) {
            b(e6);
        }
    }

    @Override // b2.AbstractC0664Z
    public final void d(C0683s c0683s, boolean z6) {
        c0683s.c(this.f9433b, z6);
    }
}
