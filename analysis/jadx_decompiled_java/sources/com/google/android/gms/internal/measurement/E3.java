package com.google.android.gms.internal.measurement;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class E3 {

    /* renamed from: a, reason: collision with root package name */
    private static D3 f11474a;

    public static synchronized void a(D3 d32) {
        if (f11474a != null) {
            throw new IllegalStateException("init() already called");
        }
        f11474a = d32;
    }

    public static synchronized D3 b() {
        try {
            if (f11474a == null) {
                a(new G3());
            }
        } catch (Throwable th) {
            throw th;
        }
        return f11474a;
    }
}
