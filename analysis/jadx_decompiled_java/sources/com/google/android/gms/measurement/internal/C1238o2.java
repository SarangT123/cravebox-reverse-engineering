package com.google.android.gms.measurement.internal;

import java.util.Objects;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.google.android.gms.measurement.internal.o2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1238o2 {

    /* renamed from: a, reason: collision with root package name */
    private final int f13104a;

    /* renamed from: b, reason: collision with root package name */
    private final boolean f13105b;

    /* renamed from: c, reason: collision with root package name */
    private final boolean f13106c;

    /* renamed from: d, reason: collision with root package name */
    final /* synthetic */ C1252q2 f13107d;

    C1238o2(C1252q2 c1252q2, int i6, boolean z6, boolean z7) {
        Objects.requireNonNull(c1252q2);
        this.f13107d = c1252q2;
        this.f13104a = i6;
        this.f13105b = z6;
        this.f13106c = z7;
    }

    public final void a(String str) {
        this.f13107d.y(this.f13104a, this.f13105b, this.f13106c, str, null, null, null);
    }

    public final void b(String str, Object obj) {
        this.f13107d.y(this.f13104a, this.f13105b, this.f13106c, str, obj, null, null);
    }

    public final void c(String str, Object obj, Object obj2) {
        this.f13107d.y(this.f13104a, this.f13105b, this.f13106c, str, obj, obj2, null);
    }

    public final void d(String str, Object obj, Object obj2, Object obj3) {
        this.f13107d.y(this.f13104a, this.f13105b, this.f13106c, str, obj, obj2, obj3);
    }
}
