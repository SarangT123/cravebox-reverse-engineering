package androidx.lifecycle;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: androidx.lifecycle.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0633i {

    /* renamed from: a, reason: collision with root package name */
    public static final C0633i f9165a = new C0633i();

    /* renamed from: b, reason: collision with root package name */
    private static final AtomicBoolean f9166b = new AtomicBoolean(false);

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: androidx.lifecycle.i$a */
    public static final class a extends AbstractC0628d {
        @Override // androidx.lifecycle.AbstractC0628d, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
            kotlin.jvm.internal.m.f(activity, "activity");
            u.f9195n.c(activity);
        }
    }

    private C0633i() {
    }

    public static final void a(Context context) {
        kotlin.jvm.internal.m.f(context, "context");
        if (f9166b.getAndSet(true)) {
            return;
        }
        Context applicationContext = context.getApplicationContext();
        kotlin.jvm.internal.m.d(applicationContext, "null cannot be cast to non-null type android.app.Application");
        ((Application) applicationContext).registerActivityLifecycleCallbacks(new a());
    }
}
