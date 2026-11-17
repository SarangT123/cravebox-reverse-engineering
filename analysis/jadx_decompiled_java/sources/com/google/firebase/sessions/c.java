package com.google.firebase.sessions;

import E3.C0291b;
import com.google.firebase.sessions.b;
import javax.inject.Provider;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class c implements G3.b {

    /* renamed from: a, reason: collision with root package name */
    private final Provider f14159a;

    public c(Provider provider) {
        this.f14159a = provider;
    }

    public static C0291b a(com.google.firebase.f fVar) {
        return (C0291b) G3.d.d(b.InterfaceC0217b.f14157a.e(fVar));
    }

    public static c b(Provider provider) {
        return new c(provider);
    }

    @Override // javax.inject.Provider
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public C0291b get() {
        return a((com.google.firebase.f) this.f14159a.get());
    }
}
