package com.google.android.gms.measurement.internal;

import android.content.SharedPreferences;
import c2.AbstractC0733p;
import java.util.Objects;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class D2 {

    /* renamed from: a, reason: collision with root package name */
    private final String f12332a;

    /* renamed from: b, reason: collision with root package name */
    private boolean f12333b;

    /* renamed from: c, reason: collision with root package name */
    private String f12334c;

    /* renamed from: d, reason: collision with root package name */
    final /* synthetic */ E2 f12335d;

    public D2(E2 e22, String str, String str2) {
        Objects.requireNonNull(e22);
        this.f12335d = e22;
        AbstractC0733p.f(str);
        this.f12332a = str;
    }

    public final String a() {
        if (!this.f12333b) {
            this.f12333b = true;
            E2 e22 = this.f12335d;
            this.f12334c = e22.p().getString(this.f12332a, null);
        }
        return this.f12334c;
    }

    public final void b(String str) {
        SharedPreferences.Editor editorEdit = this.f12335d.p().edit();
        editorEdit.putString(this.f12332a, str);
        editorEdit.apply();
        this.f12334c = str;
    }
}
