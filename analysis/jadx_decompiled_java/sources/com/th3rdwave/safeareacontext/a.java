package com.th3rdwave.safeareacontext;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    private final float f14328a;

    /* renamed from: b, reason: collision with root package name */
    private final float f14329b;

    /* renamed from: c, reason: collision with root package name */
    private final float f14330c;

    /* renamed from: d, reason: collision with root package name */
    private final float f14331d;

    public a(float f6, float f7, float f8, float f9) {
        this.f14328a = f6;
        this.f14329b = f7;
        this.f14330c = f8;
        this.f14331d = f9;
    }

    public final float a() {
        return this.f14330c;
    }

    public final float b() {
        return this.f14331d;
    }

    public final float c() {
        return this.f14329b;
    }

    public final float d() {
        return this.f14328a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Float.compare(this.f14328a, aVar.f14328a) == 0 && Float.compare(this.f14329b, aVar.f14329b) == 0 && Float.compare(this.f14330c, aVar.f14330c) == 0 && Float.compare(this.f14331d, aVar.f14331d) == 0;
    }

    public int hashCode() {
        return (((((Float.hashCode(this.f14328a) * 31) + Float.hashCode(this.f14329b)) * 31) + Float.hashCode(this.f14330c)) * 31) + Float.hashCode(this.f14331d);
    }

    public String toString() {
        return "EdgeInsets(top=" + this.f14328a + ", right=" + this.f14329b + ", bottom=" + this.f14330c + ", left=" + this.f14331d + ")";
    }
}
