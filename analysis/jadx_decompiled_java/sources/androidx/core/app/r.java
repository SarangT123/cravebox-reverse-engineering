package androidx.core.app;

import android.content.res.Configuration;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class r {

    /* renamed from: a, reason: collision with root package name */
    private final boolean f7932a;

    /* renamed from: b, reason: collision with root package name */
    private Configuration f7933b;

    public r(boolean z6) {
        this.f7932a = z6;
    }

    public final boolean a() {
        return this.f7932a;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public r(boolean z6, Configuration newConfig) {
        this(z6);
        kotlin.jvm.internal.m.f(newConfig, "newConfig");
        this.f7933b = newConfig;
    }
}
