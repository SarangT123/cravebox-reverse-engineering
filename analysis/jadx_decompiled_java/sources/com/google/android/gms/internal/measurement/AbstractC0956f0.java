package com.google.android.gms.internal.measurement;

import com.facebook.react.uimanager.events.PointerEventHelper;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.google.android.gms.internal.measurement.f0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0956f0 {

    /* renamed from: a, reason: collision with root package name */
    static final AbstractC0956f0 f11904a;

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f11905b = 0;

    static {
        X x6 = new X();
        x6.e(PointerEventHelper.POINTER_TYPE_UNKNOWN);
        x6.a(false);
        x6.c(1);
        x6.d(1);
        x6.b();
        X x7 = new X();
        x7.e(PointerEventHelper.POINTER_TYPE_UNKNOWN);
        x7.a(false);
        x7.c(4);
        x7.d(1);
        f11904a = x7.b();
        X x8 = new X();
        x8.e(PointerEventHelper.POINTER_TYPE_UNKNOWN);
        x8.a(false);
        x8.c(2);
        x8.d(1);
        x8.b();
    }

    public abstract String a();

    public abstract boolean b();

    public abstract V c();

    public abstract W d();

    public abstract int e();

    public abstract int f();
}
