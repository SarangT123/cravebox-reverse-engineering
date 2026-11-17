package W;

import android.os.Build;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class a implements W.h {

    /* renamed from: c, reason: collision with root package name */
    private static final Set f4946c = new HashSet();

    /* renamed from: a, reason: collision with root package name */
    private final String f4947a;

    /* renamed from: b, reason: collision with root package name */
    private final String f4948b;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: W.a$a, reason: collision with other inner class name */
    private static class C0103a {

        /* renamed from: a, reason: collision with root package name */
        static final Set f4949a = new HashSet(Arrays.asList(s.d().a()));
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static class b extends a {
        b(String str, String str2) {
            super(str, str2);
        }

        @Override // W.a
        public final boolean c() {
            return true;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static class c extends a {
        c(String str, String str2) {
            super(str, str2);
        }

        @Override // W.a
        public final boolean c() {
            return true;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static class d extends a {
        d(String str, String str2) {
            super(str, str2);
        }

        @Override // W.a
        public final boolean c() {
            return false;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static class e extends a {
        e(String str, String str2) {
            super(str, str2);
        }

        @Override // W.a
        public final boolean c() {
            return Build.VERSION.SDK_INT >= 26;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static class f extends a {
        f(String str, String str2) {
            super(str, str2);
        }

        @Override // W.a
        public final boolean c() {
            return Build.VERSION.SDK_INT >= 27;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static class g extends a {
        g(String str, String str2) {
            super(str, str2);
        }

        @Override // W.a
        public final boolean c() {
            return Build.VERSION.SDK_INT >= 28;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static class h extends a {
        h(String str, String str2) {
            super(str, str2);
        }

        @Override // W.a
        public final boolean c() {
            return Build.VERSION.SDK_INT >= 29;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static class i extends a {
        i(String str, String str2) {
            super(str, str2);
        }

        @Override // W.a
        public final boolean c() {
            return Build.VERSION.SDK_INT >= 33;
        }
    }

    a(String str, String str2) {
        this.f4947a = str;
        this.f4948b = str2;
        f4946c.add(this);
    }

    public static Set e() {
        return Collections.unmodifiableSet(f4946c);
    }

    @Override // W.h
    public boolean a() {
        return c() || d();
    }

    @Override // W.h
    public String b() {
        return this.f4947a;
    }

    public abstract boolean c();

    public boolean d() {
        return Y5.a.b(C0103a.f4949a, this.f4948b);
    }
}
