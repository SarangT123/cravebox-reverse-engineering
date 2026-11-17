package com.google.android.gms.measurement.internal;

import android.content.SharedPreferences;
import c2.AbstractC0733p;
import java.util.Objects;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class B2 {

    /* renamed from: a, reason: collision with root package name */
    private final String f12265a;

    /* renamed from: b, reason: collision with root package name */
    private final long f12266b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f12267c;

    /* renamed from: d, reason: collision with root package name */
    private long f12268d;

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ E2 f12269e;

    public B2(E2 e22, String str, long j6) {
        Objects.requireNonNull(e22);
        this.f12269e = e22;
        AbstractC0733p.f(str);
        this.f12265a = str;
        this.f12266b = j6;
    }

    public final long a() {
        if (!this.f12267c) {
            this.f12267c = true;
            E2 e22 = this.f12269e;
            this.f12268d = e22.p().getLong(this.f12265a, this.f12266b);
        }
        return this.f12268d;
    }

    public final void b(long j6) {
        SharedPreferences.Editor editorEdit = this.f12269e.p().edit();
        editorEdit.putLong(this.f12265a, j6);
        editorEdit.apply();
        this.f12268d = j6;
    }
}
