package b2;

import android.os.RemoteException;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: b2.Z, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0664Z {

    /* renamed from: a, reason: collision with root package name */
    public final int f9437a;

    public AbstractC0664Z(int i6) {
        this.f9437a = i6;
    }

    static /* bridge */ /* synthetic */ Status e(RemoteException remoteException) {
        return new Status(19, remoteException.getClass().getSimpleName() + ": " + remoteException.getLocalizedMessage());
    }

    public abstract void a(Status status);

    public abstract void b(Exception exc);

    public abstract void c(C0641B c0641b);

    public abstract void d(C0683s c0683s, boolean z6);
}
