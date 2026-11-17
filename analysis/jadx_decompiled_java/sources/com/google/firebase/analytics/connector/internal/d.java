package com.google.firebase.analytics.connector.internal;

import G2.a;
import java.util.HashSet;
import java.util.Set;
import t2.C1929a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    final Set f13528a;

    /* renamed from: b, reason: collision with root package name */
    private final a.b f13529b;

    /* renamed from: c, reason: collision with root package name */
    private final C1929a f13530c;

    /* renamed from: d, reason: collision with root package name */
    private final c f13531d;

    public d(C1929a c1929a, a.b bVar) {
        this.f13529b = bVar;
        this.f13530c = c1929a;
        c cVar = new c(this);
        this.f13531d = cVar;
        c1929a.f(cVar);
        this.f13528a = new HashSet();
    }

    final /* synthetic */ a.b a() {
        return this.f13529b;
    }
}
