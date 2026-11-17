package com.th3rdwave.safeareacontext;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class n {

    /* renamed from: a, reason: collision with root package name */
    private final a f14361a;

    /* renamed from: b, reason: collision with root package name */
    private final o f14362b;

    /* renamed from: c, reason: collision with root package name */
    private final m f14363c;

    public n(a insets, o mode, m edges) {
        kotlin.jvm.internal.m.f(insets, "insets");
        kotlin.jvm.internal.m.f(mode, "mode");
        kotlin.jvm.internal.m.f(edges, "edges");
        this.f14361a = insets;
        this.f14362b = mode;
        this.f14363c = edges;
    }

    public final m a() {
        return this.f14363c;
    }

    public final a b() {
        return this.f14361a;
    }

    public final o c() {
        return this.f14362b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return kotlin.jvm.internal.m.b(this.f14361a, nVar.f14361a) && this.f14362b == nVar.f14362b && kotlin.jvm.internal.m.b(this.f14363c, nVar.f14363c);
    }

    public int hashCode() {
        return (((this.f14361a.hashCode() * 31) + this.f14362b.hashCode()) * 31) + this.f14363c.hashCode();
    }

    public String toString() {
        return "SafeAreaViewLocalData(insets=" + this.f14361a + ", mode=" + this.f14362b + ", edges=" + this.f14363c + ")";
    }
}
