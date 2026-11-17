package androidx.lifecycle;

import android.os.Bundle;
import androidx.savedstate.a;
import g5.InterfaceC1490a;
import java.util.Map;
import kotlin.Lazy;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class z implements a.c {

    /* renamed from: a, reason: collision with root package name */
    private final androidx.savedstate.a f9209a;

    /* renamed from: b, reason: collision with root package name */
    private boolean f9210b;

    /* renamed from: c, reason: collision with root package name */
    private Bundle f9211c;

    /* renamed from: d, reason: collision with root package name */
    private final Lazy f9212d;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class a extends kotlin.jvm.internal.n implements InterfaceC1490a {

        /* renamed from: n, reason: collision with root package name */
        final /* synthetic */ H f9213n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(H h6) {
            super(0);
            this.f9213n = h6;
        }

        @Override // g5.InterfaceC1490a
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final A invoke() {
            return y.e(this.f9213n);
        }
    }

    public z(androidx.savedstate.a savedStateRegistry, H viewModelStoreOwner) {
        kotlin.jvm.internal.m.f(savedStateRegistry, "savedStateRegistry");
        kotlin.jvm.internal.m.f(viewModelStoreOwner, "viewModelStoreOwner");
        this.f9209a = savedStateRegistry;
        this.f9212d = S4.f.b(new a(viewModelStoreOwner));
    }

    private final A c() {
        return (A) this.f9212d.getValue();
    }

    @Override // androidx.savedstate.a.c
    public Bundle a() {
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.f9211c;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
        for (Map.Entry entry : c().f().entrySet()) {
            String str = (String) entry.getKey();
            Bundle bundleA = ((x) entry.getValue()).c().a();
            if (!kotlin.jvm.internal.m.b(bundleA, Bundle.EMPTY)) {
                bundle.putBundle(str, bundleA);
            }
        }
        this.f9210b = false;
        return bundle;
    }

    public final Bundle b(String key) {
        kotlin.jvm.internal.m.f(key, "key");
        d();
        Bundle bundle = this.f9211c;
        Bundle bundle2 = bundle != null ? bundle.getBundle(key) : null;
        Bundle bundle3 = this.f9211c;
        if (bundle3 != null) {
            bundle3.remove(key);
        }
        Bundle bundle4 = this.f9211c;
        if (bundle4 != null && bundle4.isEmpty()) {
            this.f9211c = null;
        }
        return bundle2;
    }

    public final void d() {
        if (this.f9210b) {
            return;
        }
        Bundle bundleB = this.f9209a.b("androidx.lifecycle.internal.SavedStateHandlesProvider");
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.f9211c;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
        if (bundleB != null) {
            bundle.putAll(bundleB);
        }
        this.f9211c = bundle;
        this.f9210b = true;
        c();
    }
}
