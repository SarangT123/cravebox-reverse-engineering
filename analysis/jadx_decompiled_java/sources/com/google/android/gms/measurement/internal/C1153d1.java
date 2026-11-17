package com.google.android.gms.measurement.internal;

import android.text.TextUtils;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.google.android.gms.measurement.internal.d1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
final class C1153d1 {

    /* renamed from: a, reason: collision with root package name */
    private final u2.u f12772a;

    C1153d1(u2.u uVar) {
        this.f12772a = uVar;
    }

    static C1153d1 c(String str) {
        return new C1153d1((TextUtils.isEmpty(str) || str.length() > 1) ? u2.u.UNINITIALIZED : E3.j(str.charAt(0)));
    }

    final u2.u a() {
        return this.f12772a;
    }

    final String b() {
        return String.valueOf(E3.m(this.f12772a));
    }
}
