package M;

import android.os.Build;
import android.os.ext.SdkExtensions;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public static final b f3152a = new b();

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private static final class a {

        /* renamed from: a, reason: collision with root package name */
        public static final a f3153a = new a();

        private a() {
        }

        public final int a() {
            return SdkExtensions.getExtensionVersion(31);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: M.b$b, reason: collision with other inner class name */
    private static final class C0066b {

        /* renamed from: a, reason: collision with root package name */
        public static final C0066b f3154a = new C0066b();

        private C0066b() {
        }

        public final int a() {
            return SdkExtensions.getExtensionVersion(1000000);
        }
    }

    private b() {
    }

    public final int a() {
        if (Build.VERSION.SDK_INT >= 33) {
            return C0066b.f3154a.a();
        }
        return 0;
    }

    public final int b() {
        int i6 = Build.VERSION.SDK_INT;
        if (i6 == 31 || i6 == 32) {
            return a.f3153a.a();
        }
        return 0;
    }
}
