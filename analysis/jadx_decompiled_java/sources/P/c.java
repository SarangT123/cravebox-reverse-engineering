package P;

import android.os.Bundle;
import androidx.lifecycle.AbstractC0631g;
import androidx.savedstate.Recreator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.m;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class c {

    /* renamed from: d, reason: collision with root package name */
    public static final a f3604d = new a(null);

    /* renamed from: a, reason: collision with root package name */
    private final d f3605a;

    /* renamed from: b, reason: collision with root package name */
    private final androidx.savedstate.a f3606b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f3607c;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final c a(d owner) {
            m.f(owner, "owner");
            return new c(owner, null);
        }

        private a() {
        }
    }

    public /* synthetic */ c(d dVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(dVar);
    }

    public static final c a(d dVar) {
        return f3604d.a(dVar);
    }

    public final androidx.savedstate.a b() {
        return this.f3606b;
    }

    public final void c() {
        AbstractC0631g lifecycle = this.f3605a.getLifecycle();
        if (lifecycle.b() != AbstractC0631g.b.INITIALIZED) {
            throw new IllegalStateException("Restarter must be created only during owner's initialization stage");
        }
        lifecycle.a(new Recreator(this.f3605a));
        this.f3606b.e(lifecycle);
        this.f3607c = true;
    }

    public final void d(Bundle bundle) {
        if (!this.f3607c) {
            c();
        }
        AbstractC0631g lifecycle = this.f3605a.getLifecycle();
        if (!lifecycle.b().i(AbstractC0631g.b.STARTED)) {
            this.f3606b.f(bundle);
            return;
        }
        throw new IllegalStateException(("performRestore cannot be called when owner is " + lifecycle.b()).toString());
    }

    public final void e(Bundle outBundle) {
        m.f(outBundle, "outBundle");
        this.f3606b.g(outBundle);
    }

    private c(d dVar) {
        this.f3605a = dVar;
        this.f3606b = new androidx.savedstate.a();
    }
}
