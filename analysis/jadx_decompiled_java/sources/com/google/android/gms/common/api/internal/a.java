package com.google.android.gms.common.api.internal;

import a2.e;
import android.app.PendingIntent;
import android.os.DeadObjectException;
import android.os.RemoteException;
import c2.AbstractC0733p;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.c;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class a extends BasePendingResult {

    /* renamed from: n, reason: collision with root package name */
    private final a.c f11382n;

    /* renamed from: o, reason: collision with root package name */
    private final com.google.android.gms.common.api.a f11383o;

    protected a(com.google.android.gms.common.api.a aVar, c cVar) {
        super((c) AbstractC0733p.m(cVar, "GoogleApiClient must not be null"));
        AbstractC0733p.m(aVar, "Api must not be null");
        this.f11382n = aVar.b();
        this.f11383o = aVar;
    }

    private void n(RemoteException remoteException) {
        o(new Status(8, remoteException.getLocalizedMessage(), (PendingIntent) null));
    }

    protected abstract void k(a.b bVar);

    public final void m(a.b bVar) throws DeadObjectException {
        try {
            k(bVar);
        } catch (DeadObjectException e6) {
            n(e6);
            throw e6;
        } catch (RemoteException e7) {
            n(e7);
        }
    }

    public final void o(Status status) {
        AbstractC0733p.b(!status.l(), "Failed result must not be success");
        e eVarC = c(status);
        f(eVarC);
        l(eVarC);
    }

    protected void l(e eVar) {
    }
}
