package com.google.android.gms.internal.measurement;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Callable;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.google.android.gms.internal.measurement.v3, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1091v3 {

    /* renamed from: a, reason: collision with root package name */
    final Map f12191a = new HashMap();

    public final void a(String str, Callable callable) {
        this.f12191a.put(str, callable);
    }
}
