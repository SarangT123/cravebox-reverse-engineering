package androidx.activity;

import S4.v;
import T4.C0383h;
import android.os.Build;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.activity.OnBackPressedDispatcher;
import androidx.lifecycle.AbstractC0631g;
import androidx.lifecycle.InterfaceC0634j;
import g5.InterfaceC1490a;
import java.util.Iterator;
import java.util.ListIterator;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class OnBackPressedDispatcher {

    /* renamed from: a, reason: collision with root package name */
    private final Runnable f6588a;

    /* renamed from: b, reason: collision with root package name */
    private final C0383h f6589b = new C0383h();

    /* renamed from: c, reason: collision with root package name */
    private InterfaceC1490a f6590c;

    /* renamed from: d, reason: collision with root package name */
    private OnBackInvokedCallback f6591d;

    /* renamed from: e, reason: collision with root package name */
    private OnBackInvokedDispatcher f6592e;

    /* renamed from: f, reason: collision with root package name */
    private boolean f6593f;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private final class LifecycleOnBackPressedCancellable implements InterfaceC0634j, androidx.activity.a {

        /* renamed from: m, reason: collision with root package name */
        private final AbstractC0631g f6594m;

        /* renamed from: n, reason: collision with root package name */
        private final m f6595n;

        /* renamed from: o, reason: collision with root package name */
        private androidx.activity.a f6596o;

        /* renamed from: p, reason: collision with root package name */
        final /* synthetic */ OnBackPressedDispatcher f6597p;

        public LifecycleOnBackPressedCancellable(OnBackPressedDispatcher onBackPressedDispatcher, AbstractC0631g lifecycle, m onBackPressedCallback) {
            kotlin.jvm.internal.m.f(lifecycle, "lifecycle");
            kotlin.jvm.internal.m.f(onBackPressedCallback, "onBackPressedCallback");
            this.f6597p = onBackPressedDispatcher;
            this.f6594m = lifecycle;
            this.f6595n = onBackPressedCallback;
            lifecycle.a(this);
        }

        @Override // androidx.lifecycle.InterfaceC0634j
        public void c(androidx.lifecycle.l source, AbstractC0631g.a event) {
            kotlin.jvm.internal.m.f(source, "source");
            kotlin.jvm.internal.m.f(event, "event");
            if (event == AbstractC0631g.a.ON_START) {
                this.f6596o = this.f6597p.c(this.f6595n);
                return;
            }
            if (event != AbstractC0631g.a.ON_STOP) {
                if (event == AbstractC0631g.a.ON_DESTROY) {
                    cancel();
                }
            } else {
                androidx.activity.a aVar = this.f6596o;
                if (aVar != null) {
                    aVar.cancel();
                }
            }
        }

        @Override // androidx.activity.a
        public void cancel() {
            this.f6594m.c(this);
            this.f6595n.removeCancellable(this);
            androidx.activity.a aVar = this.f6596o;
            if (aVar != null) {
                aVar.cancel();
            }
            this.f6596o = null;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class a extends kotlin.jvm.internal.n implements InterfaceC1490a {
        a() {
            super(0);
        }

        public final void b() {
            OnBackPressedDispatcher.this.g();
        }

        @Override // g5.InterfaceC1490a
        public /* bridge */ /* synthetic */ Object invoke() {
            b();
            return v.f4429a;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class b extends kotlin.jvm.internal.n implements InterfaceC1490a {
        b() {
            super(0);
        }

        public final void b() {
            OnBackPressedDispatcher.this.e();
        }

        @Override // g5.InterfaceC1490a
        public /* bridge */ /* synthetic */ Object invoke() {
            b();
            return v.f4429a;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class c {

        /* renamed from: a, reason: collision with root package name */
        public static final c f6600a = new c();

        private c() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void c(InterfaceC1490a onBackInvoked) {
            kotlin.jvm.internal.m.f(onBackInvoked, "$onBackInvoked");
            onBackInvoked.invoke();
        }

        public final OnBackInvokedCallback b(final InterfaceC1490a onBackInvoked) {
            kotlin.jvm.internal.m.f(onBackInvoked, "onBackInvoked");
            return new OnBackInvokedCallback() { // from class: androidx.activity.n
                @Override // android.window.OnBackInvokedCallback
                public final void onBackInvoked() {
                    OnBackPressedDispatcher.c.c(onBackInvoked);
                }
            };
        }

        public final void d(Object dispatcher, int i6, Object callback) {
            kotlin.jvm.internal.m.f(dispatcher, "dispatcher");
            kotlin.jvm.internal.m.f(callback, "callback");
            ((OnBackInvokedDispatcher) dispatcher).registerOnBackInvokedCallback(i6, (OnBackInvokedCallback) callback);
        }

        public final void e(Object dispatcher, Object callback) {
            kotlin.jvm.internal.m.f(dispatcher, "dispatcher");
            kotlin.jvm.internal.m.f(callback, "callback");
            ((OnBackInvokedDispatcher) dispatcher).unregisterOnBackInvokedCallback((OnBackInvokedCallback) callback);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private final class d implements androidx.activity.a {

        /* renamed from: m, reason: collision with root package name */
        private final m f6601m;

        /* renamed from: n, reason: collision with root package name */
        final /* synthetic */ OnBackPressedDispatcher f6602n;

        public d(OnBackPressedDispatcher onBackPressedDispatcher, m onBackPressedCallback) {
            kotlin.jvm.internal.m.f(onBackPressedCallback, "onBackPressedCallback");
            this.f6602n = onBackPressedDispatcher;
            this.f6601m = onBackPressedCallback;
        }

        @Override // androidx.activity.a
        public void cancel() {
            this.f6602n.f6589b.remove(this.f6601m);
            this.f6601m.removeCancellable(this);
            if (Build.VERSION.SDK_INT >= 33) {
                this.f6601m.setEnabledChangedCallback$activity_release(null);
                this.f6602n.g();
            }
        }
    }

    public OnBackPressedDispatcher(Runnable runnable) {
        this.f6588a = runnable;
        if (Build.VERSION.SDK_INT >= 33) {
            this.f6590c = new a();
            this.f6591d = c.f6600a.b(new b());
        }
    }

    public final void b(androidx.lifecycle.l owner, m onBackPressedCallback) {
        kotlin.jvm.internal.m.f(owner, "owner");
        kotlin.jvm.internal.m.f(onBackPressedCallback, "onBackPressedCallback");
        AbstractC0631g lifecycle = owner.getLifecycle();
        if (lifecycle.b() == AbstractC0631g.b.DESTROYED) {
            return;
        }
        onBackPressedCallback.addCancellable(new LifecycleOnBackPressedCancellable(this, lifecycle, onBackPressedCallback));
        if (Build.VERSION.SDK_INT >= 33) {
            g();
            onBackPressedCallback.setEnabledChangedCallback$activity_release(this.f6590c);
        }
    }

    public final androidx.activity.a c(m onBackPressedCallback) {
        kotlin.jvm.internal.m.f(onBackPressedCallback, "onBackPressedCallback");
        this.f6589b.add(onBackPressedCallback);
        d dVar = new d(this, onBackPressedCallback);
        onBackPressedCallback.addCancellable(dVar);
        if (Build.VERSION.SDK_INT >= 33) {
            g();
            onBackPressedCallback.setEnabledChangedCallback$activity_release(this.f6590c);
        }
        return dVar;
    }

    public final boolean d() {
        C0383h c0383h = this.f6589b;
        if (c0383h != null && c0383h.isEmpty()) {
            return false;
        }
        Iterator<E> it = c0383h.iterator();
        while (it.hasNext()) {
            if (((m) it.next()).isEnabled()) {
                return true;
            }
        }
        return false;
    }

    public final void e() {
        Object objPrevious;
        C0383h c0383h = this.f6589b;
        ListIterator<E> listIterator = c0383h.listIterator(c0383h.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                objPrevious = null;
                break;
            } else {
                objPrevious = listIterator.previous();
                if (((m) objPrevious).isEnabled()) {
                    break;
                }
            }
        }
        m mVar = (m) objPrevious;
        if (mVar != null) {
            mVar.handleOnBackPressed();
            return;
        }
        Runnable runnable = this.f6588a;
        if (runnable != null) {
            runnable.run();
        }
    }

    public final void f(OnBackInvokedDispatcher invoker) {
        kotlin.jvm.internal.m.f(invoker, "invoker");
        this.f6592e = invoker;
        g();
    }

    public final void g() {
        boolean zD = d();
        OnBackInvokedDispatcher onBackInvokedDispatcher = this.f6592e;
        OnBackInvokedCallback onBackInvokedCallback = this.f6591d;
        if (onBackInvokedDispatcher == null || onBackInvokedCallback == null) {
            return;
        }
        if (zD && !this.f6593f) {
            c.f6600a.d(onBackInvokedDispatcher, 0, onBackInvokedCallback);
            this.f6593f = true;
        } else {
            if (zD || !this.f6593f) {
                return;
            }
            c.f6600a.e(onBackInvokedDispatcher, onBackInvokedCallback);
            this.f6593f = false;
        }
    }
}
