package com.google.android.gms.internal.measurement;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class I4 {

    /* renamed from: a, reason: collision with root package name */
    private final Object f11519a;

    /* renamed from: b, reason: collision with root package name */
    private final int f11520b;

    I4(Object obj, int i6) {
        this.f11519a = obj;
        this.f11520b = i6;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof I4)) {
            return false;
        }
        I4 i42 = (I4) obj;
        return this.f11519a == i42.f11519a && this.f11520b == i42.f11520b;
    }

    public final int hashCode() {
        return (System.identityHashCode(this.f11519a) * 65535) + this.f11520b;
    }
}
