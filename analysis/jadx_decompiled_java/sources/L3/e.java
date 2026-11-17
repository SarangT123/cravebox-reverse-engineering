package L3;

import java.io.Serializable;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class e implements Serializable {

    /* renamed from: n, reason: collision with root package name */
    public static final e f3036n = new e("JOSE");

    /* renamed from: o, reason: collision with root package name */
    public static final e f3037o = new e("JOSE+JSON");

    /* renamed from: p, reason: collision with root package name */
    public static final e f3038p = new e("JWT");

    /* renamed from: m, reason: collision with root package name */
    private final String f3039m;

    public e(String str) {
        if (str == null) {
            throw new IllegalArgumentException("The object type must not be null");
        }
        this.f3039m = str;
    }

    public boolean equals(Object obj) {
        return (obj instanceof e) && this.f3039m.equalsIgnoreCase(((e) obj).f3039m);
    }

    public int hashCode() {
        return this.f3039m.toLowerCase().hashCode();
    }

    public String toString() {
        return this.f3039m;
    }
}
