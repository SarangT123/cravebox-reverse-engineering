package com.google.firebase.sessions;

import X4.i;
import android.content.Context;
import com.google.firebase.sessions.b;
import javax.inject.Provider;
import y.InterfaceC2072h;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class d implements G3.b {

    /* renamed from: a, reason: collision with root package name */
    private final Provider f14160a;

    /* renamed from: b, reason: collision with root package name */
    private final Provider f14161b;

    public d(Provider provider, Provider provider2) {
        this.f14160a = provider;
        this.f14161b = provider2;
    }

    public static d a(Provider provider, Provider provider2) {
        return new d(provider, provider2);
    }

    public static InterfaceC2072h c(Context context, i iVar) {
        return (InterfaceC2072h) G3.d.d(b.InterfaceC0217b.f14157a.j(context, iVar));
    }

    @Override // javax.inject.Provider
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public InterfaceC2072h get() {
        return c((Context) this.f14160a.get(), (i) this.f14161b.get());
    }
}
