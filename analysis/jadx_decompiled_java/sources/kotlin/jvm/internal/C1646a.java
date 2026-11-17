package kotlin.jvm.internal;

import java.io.Serializable;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: kotlin.jvm.internal.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1646a implements i, Serializable {

    /* renamed from: m, reason: collision with root package name */
    protected final Object f16156m;

    /* renamed from: n, reason: collision with root package name */
    private final Class f16157n;

    /* renamed from: o, reason: collision with root package name */
    private final String f16158o;

    /* renamed from: p, reason: collision with root package name */
    private final String f16159p;

    /* renamed from: q, reason: collision with root package name */
    private final boolean f16160q;

    /* renamed from: r, reason: collision with root package name */
    private final int f16161r;

    /* renamed from: s, reason: collision with root package name */
    private final int f16162s;

    public C1646a(int i6, Object obj, Class cls, String str, String str2, int i7) {
        this.f16156m = obj;
        this.f16157n = cls;
        this.f16158o = str;
        this.f16159p = str2;
        this.f16160q = (i7 & 1) == 1;
        this.f16161r = i6;
        this.f16162s = i7 >> 1;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1646a)) {
            return false;
        }
        C1646a c1646a = (C1646a) obj;
        return this.f16160q == c1646a.f16160q && this.f16161r == c1646a.f16161r && this.f16162s == c1646a.f16162s && m.b(this.f16156m, c1646a.f16156m) && m.b(this.f16157n, c1646a.f16157n) && this.f16158o.equals(c1646a.f16158o) && this.f16159p.equals(c1646a.f16159p);
    }

    @Override // kotlin.jvm.internal.i
    public int getArity() {
        return this.f16161r;
    }

    public int hashCode() {
        Object obj = this.f16156m;
        int iHashCode = (obj != null ? obj.hashCode() : 0) * 31;
        Class cls = this.f16157n;
        return ((((((((((iHashCode + (cls != null ? cls.hashCode() : 0)) * 31) + this.f16158o.hashCode()) * 31) + this.f16159p.hashCode()) * 31) + (this.f16160q ? 1231 : 1237)) * 31) + this.f16161r) * 31) + this.f16162s;
    }

    public String toString() {
        return B.g(this);
    }
}
