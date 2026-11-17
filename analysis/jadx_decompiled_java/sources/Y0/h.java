package Y0;

import java.util.Arrays;
import kotlin.jvm.internal.D;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.m;
import y0.AbstractC2080a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class h {

    /* renamed from: c, reason: collision with root package name */
    public static final a f5525c = new a(null);

    /* renamed from: d, reason: collision with root package name */
    private static final h f5526d = new h(-1, false);

    /* renamed from: e, reason: collision with root package name */
    private static final h f5527e = new h(-2, false);

    /* renamed from: f, reason: collision with root package name */
    private static final h f5528f = new h(-1, true);

    /* renamed from: a, reason: collision with root package name */
    private final int f5529a;

    /* renamed from: b, reason: collision with root package name */
    private final boolean f5530b;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final h a() {
            return h.f5526d;
        }

        public final h b() {
            return h.f5527e;
        }

        private a() {
        }
    }

    private h(int i6, boolean z6) {
        this.f5529a = i6;
        this.f5530b = z6;
    }

    public static final h c() {
        return f5525c.a();
    }

    public static final h e() {
        return f5525c.b();
    }

    public final boolean d() {
        return this.f5530b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return this.f5529a == hVar.f5529a && this.f5530b == hVar.f5530b;
    }

    public final int f() {
        if (h()) {
            throw new IllegalStateException("Rotation is set to use EXIF");
        }
        return this.f5529a;
    }

    public final boolean g() {
        return this.f5529a != -2;
    }

    public final boolean h() {
        return this.f5529a == -1;
    }

    public int hashCode() {
        return AbstractC2080a.b(Integer.valueOf(this.f5529a), Boolean.valueOf(this.f5530b));
    }

    public String toString() {
        D d6 = D.f16155a;
        String str = String.format(null, "%d defer:%b", Arrays.copyOf(new Object[]{Integer.valueOf(this.f5529a), Boolean.valueOf(this.f5530b)}, 2));
        m.e(str, "format(...)");
        return str;
    }
}
