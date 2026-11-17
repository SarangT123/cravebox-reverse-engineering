package b2;

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import y2.C2125k;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: b2.V, reason: case insensitive filesystem */
/* loaded from: classes.dex */
abstract class AbstractC0660V extends AbstractC0649J {

    /* renamed from: b, reason: collision with root package name */
    protected final C2125k f9432b;

    public AbstractC0660V(int i6, C2125k c2125k) {
        super(i6);
        this.f9432b = c2125k;
    }

    @Override // b2.AbstractC0664Z
    public final void a(Status status) {
        this.f9432b.d(new ApiException(status));
    }

    @Override // b2.AbstractC0664Z
    public final void b(Exception exc) {
        this.f9432b.d(exc);
    }

    @Override // b2.AbstractC0664Z
    public final void c(C0641B c0641b) throws DeadObjectException {
        try {
            h(c0641b);
        } catch (DeadObjectException e6) {
            a(AbstractC0664Z.e(e6));
            throw e6;
        } catch (RemoteException e7) {
            a(AbstractC0664Z.e(e7));
        } catch (RuntimeException e8) {
            this.f9432b.d(e8);
        }
    }

    protected abstract void h(C0641B c0641b);
}
