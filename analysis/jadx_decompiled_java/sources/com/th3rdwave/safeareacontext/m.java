package com.th3rdwave.safeareacontext;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class m {

    /* renamed from: a, reason: collision with root package name */
    private final l f14357a;

    /* renamed from: b, reason: collision with root package name */
    private final l f14358b;

    /* renamed from: c, reason: collision with root package name */
    private final l f14359c;

    /* renamed from: d, reason: collision with root package name */
    private final l f14360d;

    public m(l top, l right, l bottom, l left) {
        kotlin.jvm.internal.m.f(top, "top");
        kotlin.jvm.internal.m.f(right, "right");
        kotlin.jvm.internal.m.f(bottom, "bottom");
        kotlin.jvm.internal.m.f(left, "left");
        this.f14357a = top;
        this.f14358b = right;
        this.f14359c = bottom;
        this.f14360d = left;
    }

    public final l a() {
        return this.f14359c;
    }

    public final l b() {
        return this.f14360d;
    }

    public final l c() {
        return this.f14358b;
    }

    public final l d() {
        return this.f14357a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return this.f14357a == mVar.f14357a && this.f14358b == mVar.f14358b && this.f14359c == mVar.f14359c && this.f14360d == mVar.f14360d;
    }

    public int hashCode() {
        return (((((this.f14357a.hashCode() * 31) + this.f14358b.hashCode()) * 31) + this.f14359c.hashCode()) * 31) + this.f14360d.hashCode();
    }

    public String toString() {
        return "SafeAreaViewEdges(top=" + this.f14357a + ", right=" + this.f14358b + ", bottom=" + this.f14359c + ", left=" + this.f14360d + ")";
    }
}
