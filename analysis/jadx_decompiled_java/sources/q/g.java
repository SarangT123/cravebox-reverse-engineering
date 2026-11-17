package q;

import android.content.Context;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.CancellationSignal;
import android.os.Handler;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class g {

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private final int f16958a;

        /* renamed from: b, reason: collision with root package name */
        private final b[] f16959b;

        public a(int i6, b[] bVarArr) {
            this.f16958a = i6;
            this.f16959b = bVarArr;
        }

        static a a(int i6, b[] bVarArr) {
            return new a(i6, bVarArr);
        }

        public b[] b() {
            return this.f16959b;
        }

        public int c() {
            return this.f16958a;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static class b {

        /* renamed from: a, reason: collision with root package name */
        private final Uri f16960a;

        /* renamed from: b, reason: collision with root package name */
        private final int f16961b;

        /* renamed from: c, reason: collision with root package name */
        private final int f16962c;

        /* renamed from: d, reason: collision with root package name */
        private final boolean f16963d;

        /* renamed from: e, reason: collision with root package name */
        private final int f16964e;

        public b(Uri uri, int i6, int i7, boolean z6, int i8) {
            this.f16960a = (Uri) r.f.f(uri);
            this.f16961b = i6;
            this.f16962c = i7;
            this.f16963d = z6;
            this.f16964e = i8;
        }

        static b a(Uri uri, int i6, int i7, boolean z6, int i8) {
            return new b(uri, i6, i7, z6, i8);
        }

        public int b() {
            return this.f16964e;
        }

        public int c() {
            return this.f16961b;
        }

        public Uri d() {
            return this.f16960a;
        }

        public int e() {
            return this.f16962c;
        }

        public boolean f() {
            return this.f16963d;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static class c {
        public abstract void a(int i6);

        public abstract void b(Typeface typeface);
    }

    public static Typeface a(Context context, CancellationSignal cancellationSignal, b[] bVarArr) {
        return androidx.core.graphics.d.b(context, cancellationSignal, bVarArr, 0);
    }

    public static a b(Context context, CancellationSignal cancellationSignal, e eVar) {
        return d.e(context, eVar, cancellationSignal);
    }

    public static Typeface c(Context context, e eVar, int i6, boolean z6, int i7, Handler handler, c cVar) {
        C1813a c1813a = new C1813a(cVar, handler);
        return z6 ? f.e(context, eVar, c1813a, i6, i7) : f.d(context, eVar, i6, null, c1813a);
    }
}
