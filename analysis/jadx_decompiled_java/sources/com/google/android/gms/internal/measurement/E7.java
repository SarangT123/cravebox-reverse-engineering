package com.google.android.gms.internal.measurement;

import java.util.List;
import java.util.concurrent.Callable;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class E7 extends AbstractC1000k {

    /* renamed from: o, reason: collision with root package name */
    private final Callable f11480o;

    public E7(String str, Callable callable) {
        super("internal.appMetadata");
        this.f11480o = callable;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1000k
    public final InterfaceC1048q a(S1 s12, List list) {
        try {
            return U2.a(this.f11480o.call());
        } catch (Exception unused) {
            return InterfaceC1048q.f12131b;
        }
    }
}
