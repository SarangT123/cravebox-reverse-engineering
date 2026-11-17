package androidx.lifecycle;

import android.app.Application;
import android.os.Bundle;
import androidx.lifecycle.E;
import java.io.IOException;
import java.lang.reflect.Constructor;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class B extends E.d implements E.b {

    /* renamed from: b, reason: collision with root package name */
    private Application f9090b;

    /* renamed from: c, reason: collision with root package name */
    private final E.b f9091c;

    /* renamed from: d, reason: collision with root package name */
    private Bundle f9092d;

    /* renamed from: e, reason: collision with root package name */
    private AbstractC0631g f9093e;

    /* renamed from: f, reason: collision with root package name */
    private androidx.savedstate.a f9094f;

    public B(Application application, P.d owner, Bundle bundle) {
        kotlin.jvm.internal.m.f(owner, "owner");
        this.f9094f = owner.getSavedStateRegistry();
        this.f9093e = owner.getLifecycle();
        this.f9092d = bundle;
        this.f9090b = application;
        this.f9091c = application != null ? E.a.f9107f.a(application) : new E.a();
    }

    @Override // androidx.lifecycle.E.b
    public D a(Class modelClass) {
        kotlin.jvm.internal.m.f(modelClass, "modelClass");
        String canonicalName = modelClass.getCanonicalName();
        if (canonicalName != null) {
            return d(canonicalName, modelClass);
        }
        throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
    }

    @Override // androidx.lifecycle.E.b
    public D b(Class modelClass, K.a extras) {
        kotlin.jvm.internal.m.f(modelClass, "modelClass");
        kotlin.jvm.internal.m.f(extras, "extras");
        String str = (String) extras.a(E.c.f9116d);
        if (str == null) {
            throw new IllegalStateException("VIEW_MODEL_KEY must always be provided by ViewModelProvider");
        }
        if (extras.a(y.f9205a) == null || extras.a(y.f9206b) == null) {
            if (this.f9093e != null) {
                return d(str, modelClass);
            }
            throw new IllegalStateException("SAVED_STATE_REGISTRY_OWNER_KEY andVIEW_MODEL_STORE_OWNER_KEY must be provided in the creation extras tosuccessfully create a ViewModel.");
        }
        Application application = (Application) extras.a(E.a.f9109h);
        boolean zIsAssignableFrom = AbstractC0625a.class.isAssignableFrom(modelClass);
        Constructor constructorC = (!zIsAssignableFrom || application == null) ? C.c(modelClass, C.f9096b) : C.c(modelClass, C.f9095a);
        return constructorC == null ? this.f9091c.b(modelClass, extras) : (!zIsAssignableFrom || application == null) ? C.d(modelClass, constructorC, y.a(extras)) : C.d(modelClass, constructorC, application, y.a(extras));
    }

    @Override // androidx.lifecycle.E.d
    public void c(D viewModel) {
        kotlin.jvm.internal.m.f(viewModel, "viewModel");
        if (this.f9093e != null) {
            androidx.savedstate.a aVar = this.f9094f;
            kotlin.jvm.internal.m.c(aVar);
            AbstractC0631g abstractC0631g = this.f9093e;
            kotlin.jvm.internal.m.c(abstractC0631g);
            LegacySavedStateHandleController.a(viewModel, aVar, abstractC0631g);
        }
    }

    public final D d(String key, Class modelClass) throws IOException {
        D d6;
        Application application;
        kotlin.jvm.internal.m.f(key, "key");
        kotlin.jvm.internal.m.f(modelClass, "modelClass");
        AbstractC0631g abstractC0631g = this.f9093e;
        if (abstractC0631g == null) {
            throw new UnsupportedOperationException("SavedStateViewModelFactory constructed with empty constructor supports only calls to create(modelClass: Class<T>, extras: CreationExtras).");
        }
        boolean zIsAssignableFrom = AbstractC0625a.class.isAssignableFrom(modelClass);
        Constructor constructorC = (!zIsAssignableFrom || this.f9090b == null) ? C.c(modelClass, C.f9096b) : C.c(modelClass, C.f9095a);
        if (constructorC == null) {
            return this.f9090b != null ? this.f9091c.a(modelClass) : E.c.f9114b.a().a(modelClass);
        }
        androidx.savedstate.a aVar = this.f9094f;
        kotlin.jvm.internal.m.c(aVar);
        SavedStateHandleController savedStateHandleControllerB = LegacySavedStateHandleController.b(aVar, abstractC0631g, key, this.f9092d);
        if (!zIsAssignableFrom || (application = this.f9090b) == null) {
            d6 = C.d(modelClass, constructorC, savedStateHandleControllerB.i());
        } else {
            kotlin.jvm.internal.m.c(application);
            d6 = C.d(modelClass, constructorC, application, savedStateHandleControllerB.i());
        }
        d6.e("androidx.lifecycle.savedstate.vm.tag", savedStateHandleControllerB);
        return d6;
    }
}
