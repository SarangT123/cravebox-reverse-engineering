package H5;

import com.facebook.react.uimanager.ViewDefaults;
import com.facebook.react.uimanager.events.PointerEventHelper;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import m5.AbstractC1715h;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: H5.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0345d {

    /* renamed from: a, reason: collision with root package name */
    private final boolean f2125a;

    /* renamed from: b, reason: collision with root package name */
    private final boolean f2126b;

    /* renamed from: c, reason: collision with root package name */
    private final int f2127c;

    /* renamed from: d, reason: collision with root package name */
    private final int f2128d;

    /* renamed from: e, reason: collision with root package name */
    private final boolean f2129e;

    /* renamed from: f, reason: collision with root package name */
    private final boolean f2130f;

    /* renamed from: g, reason: collision with root package name */
    private final boolean f2131g;

    /* renamed from: h, reason: collision with root package name */
    private final int f2132h;

    /* renamed from: i, reason: collision with root package name */
    private final int f2133i;

    /* renamed from: j, reason: collision with root package name */
    private final boolean f2134j;

    /* renamed from: k, reason: collision with root package name */
    private final boolean f2135k;

    /* renamed from: l, reason: collision with root package name */
    private final boolean f2136l;

    /* renamed from: m, reason: collision with root package name */
    private String f2137m;

    /* renamed from: p, reason: collision with root package name */
    public static final b f2124p = new b(null);

    /* renamed from: n, reason: collision with root package name */
    public static final C0345d f2122n = new a().d().a();

    /* renamed from: o, reason: collision with root package name */
    public static final C0345d f2123o = new a().f().c(ViewDefaults.NUMBER_OF_LINES, TimeUnit.SECONDS).a();

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: H5.d$a */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        private boolean f2138a;

        /* renamed from: b, reason: collision with root package name */
        private boolean f2139b;

        /* renamed from: c, reason: collision with root package name */
        private int f2140c = -1;

        /* renamed from: d, reason: collision with root package name */
        private int f2141d = -1;

        /* renamed from: e, reason: collision with root package name */
        private int f2142e = -1;

        /* renamed from: f, reason: collision with root package name */
        private boolean f2143f;

        /* renamed from: g, reason: collision with root package name */
        private boolean f2144g;

        /* renamed from: h, reason: collision with root package name */
        private boolean f2145h;

        private final int b(long j6) {
            return j6 > ((long) ViewDefaults.NUMBER_OF_LINES) ? ViewDefaults.NUMBER_OF_LINES : (int) j6;
        }

        public final C0345d a() {
            return new C0345d(this.f2138a, this.f2139b, this.f2140c, -1, false, false, false, this.f2141d, this.f2142e, this.f2143f, this.f2144g, this.f2145h, null, null);
        }

        public final a c(int i6, TimeUnit timeUnit) {
            kotlin.jvm.internal.m.f(timeUnit, "timeUnit");
            if (i6 >= 0) {
                this.f2141d = b(timeUnit.toSeconds(i6));
                return this;
            }
            throw new IllegalArgumentException(("maxStale < 0: " + i6).toString());
        }

        public final a d() {
            this.f2138a = true;
            return this;
        }

        public final a e() {
            this.f2139b = true;
            return this;
        }

        public final a f() {
            this.f2143f = true;
            return this;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: H5.d$b */
    public static final class b {
        private b() {
        }

        private final int a(String str, String str2, int i6) {
            int length = str.length();
            while (i6 < length) {
                if (AbstractC1715h.M(str2, str.charAt(i6), false, 2, null)) {
                    return i6;
                }
                i6++;
            }
            return str.length();
        }

        /* JADX WARN: Removed duplicated region for block: B:15:0x004b  */
        /* JADX WARN: Removed duplicated region for block: B:38:0x00e1  */
        /* JADX WARN: Removed duplicated region for block: B:40:0x00e5  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final H5.C0345d b(H5.t r33) {
            /*
                Method dump skipped, instructions count: 415
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: H5.C0345d.b.b(H5.t):H5.d");
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private C0345d(boolean z6, boolean z7, int i6, int i7, boolean z8, boolean z9, boolean z10, int i8, int i9, boolean z11, boolean z12, boolean z13, String str) {
        this.f2125a = z6;
        this.f2126b = z7;
        this.f2127c = i6;
        this.f2128d = i7;
        this.f2129e = z8;
        this.f2130f = z9;
        this.f2131g = z10;
        this.f2132h = i8;
        this.f2133i = i9;
        this.f2134j = z11;
        this.f2135k = z12;
        this.f2136l = z13;
        this.f2137m = str;
    }

    public final boolean a() {
        return this.f2129e;
    }

    public final boolean b() {
        return this.f2130f;
    }

    public final int c() {
        return this.f2127c;
    }

    public final int d() {
        return this.f2132h;
    }

    public final int e() {
        return this.f2133i;
    }

    public final boolean f() {
        return this.f2131g;
    }

    public final boolean g() {
        return this.f2125a;
    }

    public final boolean h() {
        return this.f2126b;
    }

    public final boolean i() {
        return this.f2134j;
    }

    public String toString() {
        String str = this.f2137m;
        if (str != null) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        if (this.f2125a) {
            sb.append("no-cache, ");
        }
        if (this.f2126b) {
            sb.append("no-store, ");
        }
        if (this.f2127c != -1) {
            sb.append("max-age=");
            sb.append(this.f2127c);
            sb.append(", ");
        }
        if (this.f2128d != -1) {
            sb.append("s-maxage=");
            sb.append(this.f2128d);
            sb.append(", ");
        }
        if (this.f2129e) {
            sb.append("private, ");
        }
        if (this.f2130f) {
            sb.append("public, ");
        }
        if (this.f2131g) {
            sb.append("must-revalidate, ");
        }
        if (this.f2132h != -1) {
            sb.append("max-stale=");
            sb.append(this.f2132h);
            sb.append(", ");
        }
        if (this.f2133i != -1) {
            sb.append("min-fresh=");
            sb.append(this.f2133i);
            sb.append(", ");
        }
        if (this.f2134j) {
            sb.append("only-if-cached, ");
        }
        if (this.f2135k) {
            sb.append("no-transform, ");
        }
        if (this.f2136l) {
            sb.append("immutable, ");
        }
        if (sb.length() == 0) {
            return PointerEventHelper.POINTER_TYPE_UNKNOWN;
        }
        sb.delete(sb.length() - 2, sb.length());
        String string = sb.toString();
        kotlin.jvm.internal.m.e(string, "StringBuilder().apply(builderAction).toString()");
        this.f2137m = string;
        return string;
    }

    public /* synthetic */ C0345d(boolean z6, boolean z7, int i6, int i7, boolean z8, boolean z9, boolean z10, int i8, int i9, boolean z11, boolean z12, boolean z13, String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(z6, z7, i6, i7, z8, z9, z10, i8, i9, z11, z12, z13, str);
    }
}
