package androidx.lifecycle;

import K.a;
import android.app.Application;
import java.lang.reflect.InvocationTargetException;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class E {

    /* renamed from: a, reason: collision with root package name */
    private final G f9104a;

    /* renamed from: b, reason: collision with root package name */
    private final b f9105b;

    /* renamed from: c, reason: collision with root package name */
    private final K.a f9106c;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public interface b {

        /* renamed from: a, reason: collision with root package name */
        public static final a f9112a = a.f9113a;

        /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
        public static final class a {

            /* renamed from: a, reason: collision with root package name */
            static final /* synthetic */ a f9113a = new a();

            private a() {
            }
        }

        default D a(Class modelClass) {
            kotlin.jvm.internal.m.f(modelClass, "modelClass");
            throw new UnsupportedOperationException("Factory.create(String) is unsupported.  This Factory requires `CreationExtras` to be passed into `create` method.");
        }

        default D b(Class modelClass, K.a extras) {
            kotlin.jvm.internal.m.f(modelClass, "modelClass");
            kotlin.jvm.internal.m.f(extras, "extras");
            return a(modelClass);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static class c implements b {

        /* renamed from: c, reason: collision with root package name */
        private static c f9115c;

        /* renamed from: b, reason: collision with root package name */
        public static final a f9114b = new a(null);

        /* renamed from: d, reason: collision with root package name */
        public static final a.b f9116d = a.C0180a.f9117a;

        /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
        public static final class a {

            /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
            /* renamed from: androidx.lifecycle.E$c$a$a, reason: collision with other inner class name */
            private static final class C0180a implements a.b {

                /* renamed from: a, reason: collision with root package name */
                public static final C0180a f9117a = new C0180a();

                private C0180a() {
                }
            }

            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final c a() {
                if (c.f9115c == null) {
                    c.f9115c = new c();
                }
                c cVar = c.f9115c;
                kotlin.jvm.internal.m.c(cVar);
                return cVar;
            }

            private a() {
            }
        }

        @Override // androidx.lifecycle.E.b
        public D a(Class modelClass) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
            kotlin.jvm.internal.m.f(modelClass, "modelClass");
            try {
                Object objNewInstance = modelClass.getDeclaredConstructor(null).newInstance(null);
                kotlin.jvm.internal.m.e(objNewInstance, "{\n                modelC…wInstance()\n            }");
                return (D) objNewInstance;
            } catch (IllegalAccessException e6) {
                throw new RuntimeException("Cannot create an instance of " + modelClass, e6);
            } catch (InstantiationException e7) {
                throw new RuntimeException("Cannot create an instance of " + modelClass, e7);
            } catch (NoSuchMethodException e8) {
                throw new RuntimeException("Cannot create an instance of " + modelClass, e8);
            }
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static class d {
        public abstract void c(D d6);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public E(G store, b factory) {
        this(store, factory, null, 4, null);
        kotlin.jvm.internal.m.f(store, "store");
        kotlin.jvm.internal.m.f(factory, "factory");
    }

    public D a(Class modelClass) {
        kotlin.jvm.internal.m.f(modelClass, "modelClass");
        String canonicalName = modelClass.getCanonicalName();
        if (canonicalName == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        return b("androidx.lifecycle.ViewModelProvider.DefaultKey:" + canonicalName, modelClass);
    }

    public D b(String key, Class modelClass) {
        D dA;
        kotlin.jvm.internal.m.f(key, "key");
        kotlin.jvm.internal.m.f(modelClass, "modelClass");
        D dB = this.f9104a.b(key);
        if (!modelClass.isInstance(dB)) {
            K.d dVar = new K.d(this.f9106c);
            dVar.c(c.f9116d, key);
            try {
                dA = this.f9105b.b(modelClass, dVar);
            } catch (AbstractMethodError unused) {
                dA = this.f9105b.a(modelClass);
            }
            this.f9104a.d(key, dA);
            return dA;
        }
        Object obj = this.f9105b;
        d dVar2 = obj instanceof d ? (d) obj : null;
        if (dVar2 != null) {
            kotlin.jvm.internal.m.c(dB);
            dVar2.c(dB);
        }
        kotlin.jvm.internal.m.d(dB, "null cannot be cast to non-null type T of androidx.lifecycle.ViewModelProvider.get");
        return dB;
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static class a extends c {

        /* renamed from: g, reason: collision with root package name */
        private static a f9108g;

        /* renamed from: e, reason: collision with root package name */
        private final Application f9110e;

        /* renamed from: f, reason: collision with root package name */
        public static final C0178a f9107f = new C0178a(null);

        /* renamed from: h, reason: collision with root package name */
        public static final a.b f9109h = C0178a.C0179a.f9111a;

        /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
        /* renamed from: androidx.lifecycle.E$a$a, reason: collision with other inner class name */
        public static final class C0178a {

            /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
            /* renamed from: androidx.lifecycle.E$a$a$a, reason: collision with other inner class name */
            private static final class C0179a implements a.b {

                /* renamed from: a, reason: collision with root package name */
                public static final C0179a f9111a = new C0179a();

                private C0179a() {
                }
            }

            public /* synthetic */ C0178a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final a a(Application application) {
                kotlin.jvm.internal.m.f(application, "application");
                if (a.f9108g == null) {
                    a.f9108g = new a(application);
                }
                a aVar = a.f9108g;
                kotlin.jvm.internal.m.c(aVar);
                return aVar;
            }

            private C0178a() {
            }
        }

        private a(Application application, int i6) {
            this.f9110e = application;
        }

        private final D g(Class cls, Application application) {
            if (!AbstractC0625a.class.isAssignableFrom(cls)) {
                return super.a(cls);
            }
            try {
                D d6 = (D) cls.getConstructor(Application.class).newInstance(application);
                kotlin.jvm.internal.m.e(d6, "{\n                try {\n…          }\n            }");
                return d6;
            } catch (IllegalAccessException e6) {
                throw new RuntimeException("Cannot create an instance of " + cls, e6);
            } catch (InstantiationException e7) {
                throw new RuntimeException("Cannot create an instance of " + cls, e7);
            } catch (NoSuchMethodException e8) {
                throw new RuntimeException("Cannot create an instance of " + cls, e8);
            } catch (InvocationTargetException e9) {
                throw new RuntimeException("Cannot create an instance of " + cls, e9);
            }
        }

        @Override // androidx.lifecycle.E.c, androidx.lifecycle.E.b
        public D a(Class modelClass) {
            kotlin.jvm.internal.m.f(modelClass, "modelClass");
            Application application = this.f9110e;
            if (application != null) {
                return g(modelClass, application);
            }
            throw new UnsupportedOperationException("AndroidViewModelFactory constructed with empty constructor works only with create(modelClass: Class<T>, extras: CreationExtras).");
        }

        @Override // androidx.lifecycle.E.b
        public D b(Class modelClass, K.a extras) {
            kotlin.jvm.internal.m.f(modelClass, "modelClass");
            kotlin.jvm.internal.m.f(extras, "extras");
            if (this.f9110e != null) {
                return a(modelClass);
            }
            Application application = (Application) extras.a(f9109h);
            if (application != null) {
                return g(modelClass, application);
            }
            if (AbstractC0625a.class.isAssignableFrom(modelClass)) {
                throw new IllegalArgumentException("CreationExtras must have an application by `APPLICATION_KEY`");
            }
            return super.a(modelClass);
        }

        public a() {
            this(null, 0);
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public a(Application application) {
            this(application, 0);
            kotlin.jvm.internal.m.f(application, "application");
        }
    }

    public E(G store, b factory, K.a defaultCreationExtras) {
        kotlin.jvm.internal.m.f(store, "store");
        kotlin.jvm.internal.m.f(factory, "factory");
        kotlin.jvm.internal.m.f(defaultCreationExtras, "defaultCreationExtras");
        this.f9104a = store;
        this.f9105b = factory;
        this.f9106c = defaultCreationExtras;
    }

    public /* synthetic */ E(G g6, b bVar, K.a aVar, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this(g6, bVar, (i6 & 4) != 0 ? a.C0061a.f2772b : aVar);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public E(H owner, b factory) {
        this(owner.getViewModelStore(), factory, F.a(owner));
        kotlin.jvm.internal.m.f(owner, "owner");
        kotlin.jvm.internal.m.f(factory, "factory");
    }
}
