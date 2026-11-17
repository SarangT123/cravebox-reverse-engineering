package androidx.lifecycle;

import android.os.Bundle;
import androidx.lifecycle.AbstractC0631g;
import androidx.lifecycle.LegacySavedStateHandleController;
import androidx.savedstate.a;
import java.util.Iterator;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class LegacySavedStateHandleController {

    /* renamed from: a, reason: collision with root package name */
    public static final LegacySavedStateHandleController f9119a = new LegacySavedStateHandleController();

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class a implements a.InterfaceC0188a {
        @Override // androidx.savedstate.a.InterfaceC0188a
        public void a(P.d owner) throws NoSuchMethodException, SecurityException {
            kotlin.jvm.internal.m.f(owner, "owner");
            if (!(owner instanceof H)) {
                throw new IllegalStateException("Internal error: OnRecreation should be registered only on components that implement ViewModelStoreOwner");
            }
            G viewModelStore = ((H) owner).getViewModelStore();
            androidx.savedstate.a savedStateRegistry = owner.getSavedStateRegistry();
            Iterator it = viewModelStore.c().iterator();
            while (it.hasNext()) {
                D dB = viewModelStore.b((String) it.next());
                kotlin.jvm.internal.m.c(dB);
                LegacySavedStateHandleController.a(dB, savedStateRegistry, owner.getLifecycle());
            }
            if (viewModelStore.c().isEmpty()) {
                return;
            }
            savedStateRegistry.i(a.class);
        }
    }

    private LegacySavedStateHandleController() {
    }

    public static final void a(D viewModel, androidx.savedstate.a registry, AbstractC0631g lifecycle) {
        kotlin.jvm.internal.m.f(viewModel, "viewModel");
        kotlin.jvm.internal.m.f(registry, "registry");
        kotlin.jvm.internal.m.f(lifecycle, "lifecycle");
        SavedStateHandleController savedStateHandleController = (SavedStateHandleController) viewModel.c("androidx.lifecycle.savedstate.vm.tag");
        if (savedStateHandleController == null || savedStateHandleController.j()) {
            return;
        }
        savedStateHandleController.g(registry, lifecycle);
        f9119a.c(registry, lifecycle);
    }

    public static final SavedStateHandleController b(androidx.savedstate.a registry, AbstractC0631g lifecycle, String str, Bundle bundle) {
        kotlin.jvm.internal.m.f(registry, "registry");
        kotlin.jvm.internal.m.f(lifecycle, "lifecycle");
        kotlin.jvm.internal.m.c(str);
        SavedStateHandleController savedStateHandleController = new SavedStateHandleController(str, x.f9198f.a(registry.b(str), bundle));
        savedStateHandleController.g(registry, lifecycle);
        f9119a.c(registry, lifecycle);
        return savedStateHandleController;
    }

    private final void c(final androidx.savedstate.a aVar, final AbstractC0631g abstractC0631g) throws NoSuchMethodException, SecurityException {
        AbstractC0631g.b bVarB = abstractC0631g.b();
        if (bVarB == AbstractC0631g.b.INITIALIZED || bVarB.i(AbstractC0631g.b.STARTED)) {
            aVar.i(a.class);
        } else {
            abstractC0631g.a(new InterfaceC0634j() { // from class: androidx.lifecycle.LegacySavedStateHandleController$tryToAddRecreator$1
                @Override // androidx.lifecycle.InterfaceC0634j
                public void c(l source, AbstractC0631g.a event) throws NoSuchMethodException, SecurityException {
                    kotlin.jvm.internal.m.f(source, "source");
                    kotlin.jvm.internal.m.f(event, "event");
                    if (event == AbstractC0631g.a.ON_START) {
                        abstractC0631g.c(this);
                        aVar.i(LegacySavedStateHandleController.a.class);
                    }
                }
            });
        }
    }
}
