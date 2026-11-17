package m2;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.text.TextUtils;
import b2.InterfaceC0668d;
import b2.InterfaceC0675k;
import c2.AbstractC0724g;
import c2.C0721d;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: m2.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1686b extends AbstractC0724g {

    /* renamed from: I, reason: collision with root package name */
    private final Bundle f16399I;

    public C1686b(Context context, Looper looper, C0721d c0721d, T1.c cVar, InterfaceC0668d interfaceC0668d, InterfaceC0675k interfaceC0675k) {
        super(context, looper, 16, c0721d, interfaceC0668d, interfaceC0675k);
        this.f16399I = new Bundle();
    }

    @Override // c2.AbstractC0720c
    protected final Bundle A() {
        return this.f16399I;
    }

    @Override // c2.AbstractC0720c
    protected final String E() {
        return "com.google.android.gms.auth.api.internal.IAuthService";
    }

    @Override // c2.AbstractC0720c
    protected final String F() {
        return "com.google.android.gms.auth.service.START";
    }

    @Override // c2.AbstractC0720c
    public final boolean S() {
        return true;
    }

    @Override // c2.AbstractC0720c, com.google.android.gms.common.api.a.f
    public final int l() {
        return 12451000;
    }

    @Override // c2.AbstractC0720c, com.google.android.gms.common.api.a.f
    public final boolean o() {
        C0721d c0721dJ0 = j0();
        return (TextUtils.isEmpty(c0721dJ0.b()) || c0721dJ0.e(T1.b.f4471a).isEmpty()) ? false : true;
    }

    @Override // c2.AbstractC0720c
    protected final /* synthetic */ IInterface s(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.internal.IAuthService");
        return iInterfaceQueryLocalInterface instanceof C1687c ? (C1687c) iInterfaceQueryLocalInterface : new C1687c(iBinder);
    }
}
