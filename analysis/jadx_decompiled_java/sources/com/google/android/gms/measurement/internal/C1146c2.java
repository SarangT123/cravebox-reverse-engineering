package com.google.android.gms.measurement.internal;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.google.android.gms.measurement.internal.c2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1146c2 {

    /* renamed from: g, reason: collision with root package name */
    private static final Object f12751g = new Object();

    /* renamed from: a, reason: collision with root package name */
    private final String f12752a;

    /* renamed from: b, reason: collision with root package name */
    private final N f12753b;

    /* renamed from: c, reason: collision with root package name */
    private final Object f12754c;

    /* renamed from: d, reason: collision with root package name */
    private final Object f12755d = new Object();

    /* renamed from: e, reason: collision with root package name */
    private volatile Object f12756e = null;

    /* renamed from: f, reason: collision with root package name */
    private volatile Object f12757f = null;

    /* synthetic */ C1146c2(String str, Object obj, Object obj2, N n6, byte[] bArr) {
        this.f12752a = str;
        this.f12754c = obj;
        this.f12753b = n6;
    }

    public final String a() {
        return this.f12752a;
    }

    public final Object b(Object obj) {
        synchronized (this.f12755d) {
        }
        if (obj != null) {
            return obj;
        }
        if (W1.f12637a == null) {
            return this.f12754c;
        }
        synchronized (f12751g) {
            try {
                if (C1167f.a()) {
                    return this.f12757f == null ? this.f12754c : this.f12757f;
                }
                try {
                    for (C1146c2 c1146c2 : AbstractC1154d2.f12825a) {
                        if (C1167f.a()) {
                            throw new IllegalStateException("Refreshing flag cache must be done on a worker thread.");
                        }
                        Object objA = null;
                        try {
                            N n6 = c1146c2.f12753b;
                            if (n6 != null) {
                                objA = n6.a();
                            }
                        } catch (IllegalStateException unused) {
                        }
                        synchronized (f12751g) {
                            c1146c2.f12757f = objA;
                        }
                    }
                } catch (SecurityException unused2) {
                }
                N n7 = this.f12753b;
                if (n7 != null) {
                    try {
                        return n7.a();
                    } catch (IllegalStateException | SecurityException unused3) {
                    }
                }
                return this.f12754c;
            } finally {
            }
        }
    }
}
