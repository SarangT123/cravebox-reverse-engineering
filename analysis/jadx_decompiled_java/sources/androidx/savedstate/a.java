package androidx.savedstate;

import P.d;
import android.os.Bundle;
import androidx.lifecycle.AbstractC0631g;
import androidx.lifecycle.InterfaceC0634j;
import androidx.lifecycle.l;
import androidx.savedstate.Recreator;
import java.util.Iterator;
import java.util.Map;
import k.C1618b;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.m;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: g, reason: collision with root package name */
    private static final b f9302g = new b(null);

    /* renamed from: b, reason: collision with root package name */
    private boolean f9304b;

    /* renamed from: c, reason: collision with root package name */
    private Bundle f9305c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f9306d;

    /* renamed from: e, reason: collision with root package name */
    private Recreator.b f9307e;

    /* renamed from: a, reason: collision with root package name */
    private final C1618b f9303a = new C1618b();

    /* renamed from: f, reason: collision with root package name */
    private boolean f9308f = true;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: androidx.savedstate.a$a, reason: collision with other inner class name */
    public interface InterfaceC0188a {
        void a(d dVar);
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private b() {
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public interface c {
        Bundle a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(a this$0, l lVar, AbstractC0631g.a event) {
        m.f(this$0, "this$0");
        m.f(lVar, "<anonymous parameter 0>");
        m.f(event, "event");
        if (event == AbstractC0631g.a.ON_START) {
            this$0.f9308f = true;
        } else if (event == AbstractC0631g.a.ON_STOP) {
            this$0.f9308f = false;
        }
    }

    public final Bundle b(String key) {
        m.f(key, "key");
        if (!this.f9306d) {
            throw new IllegalStateException("You can consumeRestoredStateForKey only after super.onCreate of corresponding component");
        }
        Bundle bundle = this.f9305c;
        if (bundle == null) {
            return null;
        }
        Bundle bundle2 = bundle != null ? bundle.getBundle(key) : null;
        Bundle bundle3 = this.f9305c;
        if (bundle3 != null) {
            bundle3.remove(key);
        }
        Bundle bundle4 = this.f9305c;
        if (bundle4 != null && !bundle4.isEmpty()) {
            return bundle2;
        }
        this.f9305c = null;
        return bundle2;
    }

    public final c c(String key) {
        m.f(key, "key");
        Iterator it = this.f9303a.iterator();
        while (it.hasNext()) {
            Map.Entry components = (Map.Entry) it.next();
            m.e(components, "components");
            String str = (String) components.getKey();
            c cVar = (c) components.getValue();
            if (m.b(str, key)) {
                return cVar;
            }
        }
        return null;
    }

    public final void e(AbstractC0631g lifecycle) {
        m.f(lifecycle, "lifecycle");
        if (this.f9304b) {
            throw new IllegalStateException("SavedStateRegistry was already attached.");
        }
        lifecycle.a(new InterfaceC0634j() { // from class: P.b
            @Override // androidx.lifecycle.InterfaceC0634j
            public final void c(l lVar, AbstractC0631g.a aVar) {
                androidx.savedstate.a.d(this.f3603m, lVar, aVar);
            }
        });
        this.f9304b = true;
    }

    public final void f(Bundle bundle) {
        if (!this.f9304b) {
            throw new IllegalStateException("You must call performAttach() before calling performRestore(Bundle).");
        }
        if (this.f9306d) {
            throw new IllegalStateException("SavedStateRegistry was already restored.");
        }
        this.f9305c = bundle != null ? bundle.getBundle("androidx.lifecycle.BundlableSavedStateRegistry.key") : null;
        this.f9306d = true;
    }

    public final void g(Bundle outBundle) {
        m.f(outBundle, "outBundle");
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.f9305c;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
        C1618b.d dVarE = this.f9303a.e();
        m.e(dVarE, "this.components.iteratorWithAdditions()");
        while (dVarE.hasNext()) {
            Map.Entry entry = (Map.Entry) dVarE.next();
            bundle.putBundle((String) entry.getKey(), ((c) entry.getValue()).a());
        }
        if (bundle.isEmpty()) {
            return;
        }
        outBundle.putBundle("androidx.lifecycle.BundlableSavedStateRegistry.key", bundle);
    }

    public final void h(String key, c provider) {
        m.f(key, "key");
        m.f(provider, "provider");
        if (((c) this.f9303a.l(key, provider)) != null) {
            throw new IllegalArgumentException("SavedStateProvider with the given key is already registered");
        }
    }

    public final void i(Class clazz) throws NoSuchMethodException, SecurityException {
        m.f(clazz, "clazz");
        if (!this.f9308f) {
            throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
        }
        Recreator.b bVar = this.f9307e;
        if (bVar == null) {
            bVar = new Recreator.b(this);
        }
        this.f9307e = bVar;
        try {
            clazz.getDeclaredConstructor(null);
            Recreator.b bVar2 = this.f9307e;
            if (bVar2 != null) {
                String name = clazz.getName();
                m.e(name, "clazz.name");
                bVar2.b(name);
            }
        } catch (NoSuchMethodException e6) {
            throw new IllegalArgumentException("Class " + clazz.getSimpleName() + " must have default constructor in order to be automatically recreated", e6);
        }
    }
}
