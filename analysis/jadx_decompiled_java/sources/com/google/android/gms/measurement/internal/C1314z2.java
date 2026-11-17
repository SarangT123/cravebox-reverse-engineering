package com.google.android.gms.measurement.internal;

import android.content.SharedPreferences;
import c2.AbstractC0733p;
import java.util.Objects;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.google.android.gms.measurement.internal.z2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1314z2 {

    /* renamed from: a, reason: collision with root package name */
    private final String f13435a;

    /* renamed from: b, reason: collision with root package name */
    private final boolean f13436b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f13437c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f13438d;

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ E2 f13439e;

    public C1314z2(E2 e22, String str, boolean z6) {
        Objects.requireNonNull(e22);
        this.f13439e = e22;
        AbstractC0733p.f(str);
        this.f13435a = str;
        this.f13436b = z6;
    }

    public final boolean a() {
        if (!this.f13437c) {
            this.f13437c = true;
            E2 e22 = this.f13439e;
            this.f13438d = e22.p().getBoolean(this.f13435a, this.f13436b);
        }
        return this.f13438d;
    }

    public final void b(boolean z6) {
        SharedPreferences.Editor editorEdit = this.f13439e.p().edit();
        editorEdit.putBoolean(this.f13435a, z6);
        editorEdit.apply();
        this.f13438d = z6;
    }
}
