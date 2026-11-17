package p3;

import java.util.List;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: p3.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
final class C1805a extends w {

    /* renamed from: a, reason: collision with root package name */
    private final String f16865a;

    /* renamed from: b, reason: collision with root package name */
    private final List f16866b;

    C1805a(String str, List list) {
        if (str == null) {
            throw new NullPointerException("Null userAgent");
        }
        this.f16865a = str;
        if (list == null) {
            throw new NullPointerException("Null usedDates");
        }
        this.f16866b = list;
    }

    @Override // p3.w
    public List b() {
        return this.f16866b;
    }

    @Override // p3.w
    public String c() {
        return this.f16865a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof w) {
            w wVar = (w) obj;
            if (this.f16865a.equals(wVar.c()) && this.f16866b.equals(wVar.b())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.f16865a.hashCode() ^ 1000003) * 1000003) ^ this.f16866b.hashCode();
    }

    public String toString() {
        return "HeartBeatResult{userAgent=" + this.f16865a + ", usedDates=" + this.f16866b + "}";
    }
}
