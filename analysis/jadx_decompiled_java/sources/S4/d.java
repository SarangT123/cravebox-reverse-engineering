package S4;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class d implements Comparable {

    /* renamed from: q, reason: collision with root package name */
    public static final a f4402q = new a(null);

    /* renamed from: r, reason: collision with root package name */
    public static final d f4403r = e.a();

    /* renamed from: m, reason: collision with root package name */
    private final int f4404m;

    /* renamed from: n, reason: collision with root package name */
    private final int f4405n;

    /* renamed from: o, reason: collision with root package name */
    private final int f4406o;

    /* renamed from: p, reason: collision with root package name */
    private final int f4407p;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public d(int i6, int i7, int i8) {
        this.f4404m = i6;
        this.f4405n = i7;
        this.f4406o = i8;
        this.f4407p = i(i6, i7, i8);
    }

    private final int i(int i6, int i7, int i8) {
        if (i6 >= 0 && i6 < 256 && i7 >= 0 && i7 < 256 && i8 >= 0 && i8 < 256) {
            return (i6 << 16) + (i7 << 8) + i8;
        }
        throw new IllegalArgumentException(("Version components are out of range: " + i6 + '.' + i7 + '.' + i8).toString());
    }

    @Override // java.lang.Comparable
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public int compareTo(d other) {
        kotlin.jvm.internal.m.f(other, "other");
        return this.f4407p - other.f4407p;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        d dVar = obj instanceof d ? (d) obj : null;
        return dVar != null && this.f4407p == dVar.f4407p;
    }

    public int hashCode() {
        return this.f4407p;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f4404m);
        sb.append('.');
        sb.append(this.f4405n);
        sb.append('.');
        sb.append(this.f4406o);
        return sb.toString();
    }
}
