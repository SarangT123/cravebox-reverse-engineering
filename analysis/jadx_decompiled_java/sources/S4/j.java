package S4;

import java.io.Serializable;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class j implements Serializable {

    /* renamed from: m, reason: collision with root package name */
    private final Object f4415m;

    /* renamed from: n, reason: collision with root package name */
    private final Object f4416n;

    public j(Object obj, Object obj2) {
        this.f4415m = obj;
        this.f4416n = obj2;
    }

    public final Object a() {
        return this.f4415m;
    }

    public final Object b() {
        return this.f4416n;
    }

    public final Object c() {
        return this.f4415m;
    }

    public final Object d() {
        return this.f4416n;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return kotlin.jvm.internal.m.b(this.f4415m, jVar.f4415m) && kotlin.jvm.internal.m.b(this.f4416n, jVar.f4416n);
    }

    public int hashCode() {
        Object obj = this.f4415m;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        Object obj2 = this.f4416n;
        return iHashCode + (obj2 != null ? obj2.hashCode() : 0);
    }

    public String toString() {
        return '(' + this.f4415m + ", " + this.f4416n + ')';
    }
}
