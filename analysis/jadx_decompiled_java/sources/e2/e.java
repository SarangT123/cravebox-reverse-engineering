package e2;

import Z1.C0462d;
import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import b2.InterfaceC0668d;
import b2.InterfaceC0675k;
import c2.AbstractC0724g;
import c2.C0721d;
import c2.C0739w;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class e extends AbstractC0724g {

    /* renamed from: I, reason: collision with root package name */
    private final C0739w f15291I;

    public e(Context context, Looper looper, C0721d c0721d, C0739w c0739w, InterfaceC0668d interfaceC0668d, InterfaceC0675k interfaceC0675k) {
        super(context, looper, 270, c0721d, interfaceC0668d, interfaceC0675k);
        this.f15291I = c0739w;
    }

    @Override // c2.AbstractC0720c
    protected final Bundle A() {
        return this.f15291I.b();
    }

    @Override // c2.AbstractC0720c
    protected final String E() {
        return "com.google.android.gms.common.internal.service.IClientTelemetryService";
    }

    @Override // c2.AbstractC0720c
    protected final String F() {
        return "com.google.android.gms.common.telemetry.service.START";
    }

    @Override // c2.AbstractC0720c
    protected final boolean I() {
        return true;
    }

    @Override // c2.AbstractC0720c, com.google.android.gms.common.api.a.f
    public final int l() {
        return 203400000;
    }

    @Override // c2.AbstractC0720c
    protected final /* synthetic */ IInterface s(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.service.IClientTelemetryService");
        return iInterfaceQueryLocalInterface instanceof C1437a ? (C1437a) iInterfaceQueryLocalInterface : new C1437a(iBinder);
    }

    @Override // c2.AbstractC0720c
    public final C0462d[] v() {
        return o2.d.f16736b;
    }
}
