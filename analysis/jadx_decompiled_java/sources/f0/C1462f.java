package f0;

import java.util.UUID;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: f0.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1462f {

    /* renamed from: a, reason: collision with root package name */
    private final String f15354a;

    /* renamed from: b, reason: collision with root package name */
    private final UUID f15355b;

    /* renamed from: c, reason: collision with root package name */
    private final int f15356c;

    public C1462f(String str, UUID uuid, int i6) {
        this.f15354a = str;
        this.f15355b = uuid;
        this.f15356c = i6;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C1462f c1462f = (C1462f) obj;
        if (this.f15356c == c1462f.f15356c && this.f15354a.equals(c1462f.f15354a)) {
            return this.f15355b.equals(c1462f.f15355b);
        }
        return false;
    }

    public int hashCode() {
        return (((this.f15354a.hashCode() * 31) + this.f15355b.hashCode()) * 31) + this.f15356c;
    }
}
