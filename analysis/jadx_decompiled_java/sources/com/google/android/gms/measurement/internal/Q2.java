package com.google.android.gms.measurement.internal;

import c2.AbstractC0733p;
import java.lang.Thread;
import java.util.Objects;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class Q2 implements Thread.UncaughtExceptionHandler {

    /* renamed from: a, reason: collision with root package name */
    private final String f12552a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ T2 f12553b;

    public Q2(T2 t22, String str) {
        Objects.requireNonNull(t22);
        this.f12553b = t22;
        AbstractC0733p.l(str);
        this.f12552a = str;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final synchronized void uncaughtException(Thread thread, Throwable th) {
        this.f12553b.f12243a.a().o().b(this.f12552a, th);
    }
}
