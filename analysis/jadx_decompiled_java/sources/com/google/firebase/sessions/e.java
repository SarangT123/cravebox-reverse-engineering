package com.google.firebase.sessions;

import E3.H;
import X4.i;
import android.content.Context;
import com.google.firebase.sessions.b;
import javax.inject.Provider;
import y.InterfaceC2072h;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class e implements G3.b {

    /* renamed from: a, reason: collision with root package name */
    private final Provider f14162a;

    /* renamed from: b, reason: collision with root package name */
    private final Provider f14163b;

    /* renamed from: c, reason: collision with root package name */
    private final Provider f14164c;

    public e(Provider provider, Provider provider2, Provider provider3) {
        this.f14162a = provider;
        this.f14163b = provider2;
        this.f14164c = provider3;
    }

    public static e a(Provider provider, Provider provider2, Provider provider3) {
        return new e(provider, provider2, provider3);
    }

    public static InterfaceC2072h c(Context context, i iVar, H h6) {
        return (InterfaceC2072h) G3.d.d(b.InterfaceC0217b.f14157a.m(context, iVar, h6));
    }

    @Override // javax.inject.Provider
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public InterfaceC2072h get() {
        return c((Context) this.f14162a.get(), (i) this.f14163b.get(), (H) this.f14164c.get());
    }
}
