package n2;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import c2.AbstractC0724g;
import c2.C0721d;
import com.google.android.gms.common.api.c;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class f extends AbstractC0724g {

    /* renamed from: I, reason: collision with root package name */
    private final T1.g f16622I;

    public f(Context context, Looper looper, C0721d c0721d, T1.g gVar, c.a aVar, c.b bVar) {
        super(context, looper, 68, c0721d, aVar, bVar);
        T1.f fVar = new T1.f(gVar == null ? T1.g.f4477p : gVar);
        fVar.a(b.a());
        this.f16622I = new T1.g(fVar);
    }

    @Override // c2.AbstractC0720c
    protected final Bundle A() {
        return this.f16622I.a();
    }

    @Override // c2.AbstractC0720c
    protected final String E() {
        return "com.google.android.gms.auth.api.credentials.internal.ICredentialsService";
    }

    @Override // c2.AbstractC0720c
    protected final String F() {
        return "com.google.android.gms.auth.api.credentials.service.START";
    }

    @Override // c2.AbstractC0720c, com.google.android.gms.common.api.a.f
    public final int l() {
        return 12800000;
    }

    @Override // c2.AbstractC0720c
    protected final /* synthetic */ IInterface s(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.credentials.internal.ICredentialsService");
        return iInterfaceQueryLocalInterface instanceof g ? (g) iInterfaceQueryLocalInterface : new g(iBinder);
    }
}
