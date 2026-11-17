package androidx.lifecycle;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import androidx.lifecycle.AbstractC0631g;
import androidx.lifecycle.u;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class t implements l {

    /* renamed from: u, reason: collision with root package name */
    public static final b f9183u = new b(null);

    /* renamed from: v, reason: collision with root package name */
    private static final t f9184v = new t();

    /* renamed from: m, reason: collision with root package name */
    private int f9185m;

    /* renamed from: n, reason: collision with root package name */
    private int f9186n;

    /* renamed from: q, reason: collision with root package name */
    private Handler f9189q;

    /* renamed from: o, reason: collision with root package name */
    private boolean f9187o = true;

    /* renamed from: p, reason: collision with root package name */
    private boolean f9188p = true;

    /* renamed from: r, reason: collision with root package name */
    private final m f9190r = new m(this);

    /* renamed from: s, reason: collision with root package name */
    private final Runnable f9191s = new Runnable() { // from class: androidx.lifecycle.s
        @Override // java.lang.Runnable
        public final void run() {
            t.i(this.f9182m);
        }
    };

    /* renamed from: t, reason: collision with root package name */
    private final u.a f9192t = new d();

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        public static final a f9193a = new a();

        private a() {
        }

        public static final void a(Activity activity, Application.ActivityLifecycleCallbacks callback) {
            kotlin.jvm.internal.m.f(activity, "activity");
            kotlin.jvm.internal.m.f(callback, "callback");
            activity.registerActivityLifecycleCallbacks(callback);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final l a() {
            return t.f9184v;
        }

        public final void b(Context context) {
            kotlin.jvm.internal.m.f(context, "context");
            t.f9184v.h(context);
        }

        private b() {
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class c extends AbstractC0628d {

        /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
        public static final class a extends AbstractC0628d {
            final /* synthetic */ t this$0;

            a(t tVar) {
                this.this$0 = tVar;
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityPostResumed(Activity activity) {
                kotlin.jvm.internal.m.f(activity, "activity");
                this.this$0.e();
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityPostStarted(Activity activity) {
                kotlin.jvm.internal.m.f(activity, "activity");
                this.this$0.f();
            }
        }

        c() {
        }

        @Override // androidx.lifecycle.AbstractC0628d, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
            kotlin.jvm.internal.m.f(activity, "activity");
            if (Build.VERSION.SDK_INT < 29) {
                u.f9195n.b(activity).f(t.this.f9192t);
            }
        }

        @Override // androidx.lifecycle.AbstractC0628d, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            kotlin.jvm.internal.m.f(activity, "activity");
            t.this.d();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPreCreated(Activity activity, Bundle bundle) {
            kotlin.jvm.internal.m.f(activity, "activity");
            a.a(activity, new a(t.this));
        }

        @Override // androidx.lifecycle.AbstractC0628d, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
            kotlin.jvm.internal.m.f(activity, "activity");
            t.this.g();
        }
    }

    private t() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i(t this$0) {
        kotlin.jvm.internal.m.f(this$0, "this$0");
        this$0.j();
        this$0.k();
    }

    public final void d() {
        int i6 = this.f9186n - 1;
        this.f9186n = i6;
        if (i6 == 0) {
            Handler handler = this.f9189q;
            kotlin.jvm.internal.m.c(handler);
            handler.postDelayed(this.f9191s, 700L);
        }
    }

    public final void e() {
        int i6 = this.f9186n + 1;
        this.f9186n = i6;
        if (i6 == 1) {
            if (this.f9187o) {
                this.f9190r.h(AbstractC0631g.a.ON_RESUME);
                this.f9187o = false;
            } else {
                Handler handler = this.f9189q;
                kotlin.jvm.internal.m.c(handler);
                handler.removeCallbacks(this.f9191s);
            }
        }
    }

    public final void f() {
        int i6 = this.f9185m + 1;
        this.f9185m = i6;
        if (i6 == 1 && this.f9188p) {
            this.f9190r.h(AbstractC0631g.a.ON_START);
            this.f9188p = false;
        }
    }

    public final void g() {
        this.f9185m--;
        k();
    }

    @Override // androidx.lifecycle.l
    public AbstractC0631g getLifecycle() {
        return this.f9190r;
    }

    public final void h(Context context) {
        kotlin.jvm.internal.m.f(context, "context");
        this.f9189q = new Handler();
        this.f9190r.h(AbstractC0631g.a.ON_CREATE);
        Context applicationContext = context.getApplicationContext();
        kotlin.jvm.internal.m.d(applicationContext, "null cannot be cast to non-null type android.app.Application");
        ((Application) applicationContext).registerActivityLifecycleCallbacks(new c());
    }

    public final void j() {
        if (this.f9186n == 0) {
            this.f9187o = true;
            this.f9190r.h(AbstractC0631g.a.ON_PAUSE);
        }
    }

    public final void k() {
        if (this.f9185m == 0 && this.f9187o) {
            this.f9190r.h(AbstractC0631g.a.ON_STOP);
            this.f9188p = true;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class d implements u.a {
        d() {
        }

        @Override // androidx.lifecycle.u.a
        public void a() {
            t.this.f();
        }

        @Override // androidx.lifecycle.u.a
        public void onResume() {
            t.this.e();
        }

        @Override // androidx.lifecycle.u.a
        public void onCreate() {
        }
    }
}
