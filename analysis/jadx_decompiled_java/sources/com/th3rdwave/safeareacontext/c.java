package com.th3rdwave.safeareacontext;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    private final float f14335a;

    /* renamed from: b, reason: collision with root package name */
    private final float f14336b;

    /* renamed from: c, reason: collision with root package name */
    private final float f14337c;

    /* renamed from: d, reason: collision with root package name */
    private final float f14338d;

    public c(float f6, float f7, float f8, float f9) {
        this.f14335a = f6;
        this.f14336b = f7;
        this.f14337c = f8;
        this.f14338d = f9;
    }

    public final float a() {
        return this.f14338d;
    }

    public final float b() {
        return this.f14337c;
    }

    public final float c() {
        return this.f14335a;
    }

    public final float d() {
        return this.f14336b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Float.compare(this.f14335a, cVar.f14335a) == 0 && Float.compare(this.f14336b, cVar.f14336b) == 0 && Float.compare(this.f14337c, cVar.f14337c) == 0 && Float.compare(this.f14338d, cVar.f14338d) == 0;
    }

    public int hashCode() {
        return (((((Float.hashCode(this.f14335a) * 31) + Float.hashCode(this.f14336b)) * 31) + Float.hashCode(this.f14337c)) * 31) + Float.hashCode(this.f14338d);
    }

    public String toString() {
        return "Rect(x=" + this.f14335a + ", y=" + this.f14336b + ", width=" + this.f14337c + ", height=" + this.f14338d + ")";
    }
}
