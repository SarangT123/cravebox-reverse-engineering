package androidx.lifecycle;

import androidx.lifecycle.AbstractC0631g;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: androidx.lifecycle.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
final class C0626b {

    /* renamed from: c, reason: collision with root package name */
    static C0626b f9149c = new C0626b();

    /* renamed from: a, reason: collision with root package name */
    private final Map f9150a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    private final Map f9151b = new HashMap();

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: androidx.lifecycle.b$a */
    static class a {

        /* renamed from: a, reason: collision with root package name */
        final Map f9152a = new HashMap();

        /* renamed from: b, reason: collision with root package name */
        final Map f9153b;

        a(Map map) {
            this.f9153b = map;
            for (Map.Entry entry : map.entrySet()) {
                AbstractC0631g.a aVar = (AbstractC0631g.a) entry.getValue();
                List arrayList = (List) this.f9152a.get(aVar);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    this.f9152a.put(aVar, arrayList);
                }
                arrayList.add((C0181b) entry.getKey());
            }
        }

        private static void b(List list, l lVar, AbstractC0631g.a aVar, Object obj) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    ((C0181b) list.get(size)).a(lVar, aVar, obj);
                }
            }
        }

        void a(l lVar, AbstractC0631g.a aVar, Object obj) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            b((List) this.f9152a.get(aVar), lVar, aVar, obj);
            b((List) this.f9152a.get(AbstractC0631g.a.ON_ANY), lVar, aVar, obj);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: androidx.lifecycle.b$b, reason: collision with other inner class name */
    static final class C0181b {

        /* renamed from: a, reason: collision with root package name */
        final int f9154a;

        /* renamed from: b, reason: collision with root package name */
        final Method f9155b;

        C0181b(int i6, Method method) throws SecurityException {
            this.f9154a = i6;
            this.f9155b = method;
            method.setAccessible(true);
        }

        void a(l lVar, AbstractC0631g.a aVar, Object obj) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            try {
                int i6 = this.f9154a;
                if (i6 == 0) {
                    this.f9155b.invoke(obj, null);
                } else if (i6 == 1) {
                    this.f9155b.invoke(obj, lVar);
                } else {
                    if (i6 != 2) {
                        return;
                    }
                    this.f9155b.invoke(obj, lVar, aVar);
                }
            } catch (IllegalAccessException e6) {
                throw new RuntimeException(e6);
            } catch (InvocationTargetException e7) {
                throw new RuntimeException("Failed to call observer method", e7.getCause());
            }
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0181b)) {
                return false;
            }
            C0181b c0181b = (C0181b) obj;
            return this.f9154a == c0181b.f9154a && this.f9155b.getName().equals(c0181b.f9155b.getName());
        }

        public int hashCode() {
            return (this.f9154a * 31) + this.f9155b.getName().hashCode();
        }
    }

    C0626b() {
    }

    private a a(Class cls, Method[] methodArr) {
        int i6;
        a aVarC;
        Class superclass = cls.getSuperclass();
        HashMap map = new HashMap();
        if (superclass != null && (aVarC = c(superclass)) != null) {
            map.putAll(aVarC.f9153b);
        }
        for (Class<?> cls2 : cls.getInterfaces()) {
            for (Map.Entry entry : c(cls2).f9153b.entrySet()) {
                e(map, (C0181b) entry.getKey(), (AbstractC0631g.a) entry.getValue(), cls);
            }
        }
        if (methodArr == null) {
            methodArr = b(cls);
        }
        boolean z6 = false;
        for (Method method : methodArr) {
            r rVar = (r) method.getAnnotation(r.class);
            if (rVar != null) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length <= 0) {
                    i6 = 0;
                } else {
                    if (!l.class.isAssignableFrom(parameterTypes[0])) {
                        throw new IllegalArgumentException("invalid parameter type. Must be one and instanceof LifecycleOwner");
                    }
                    i6 = 1;
                }
                AbstractC0631g.a aVarValue = rVar.value();
                if (parameterTypes.length > 1) {
                    if (!AbstractC0631g.a.class.isAssignableFrom(parameterTypes[1])) {
                        throw new IllegalArgumentException("invalid parameter type. second arg must be an event");
                    }
                    if (aVarValue != AbstractC0631g.a.ON_ANY) {
                        throw new IllegalArgumentException("Second arg is supported only for ON_ANY value");
                    }
                    i6 = 2;
                }
                if (parameterTypes.length > 2) {
                    throw new IllegalArgumentException("cannot have more than 2 params");
                }
                e(map, new C0181b(i6, method), aVarValue, cls);
                z6 = true;
            }
        }
        a aVar = new a(map);
        this.f9150a.put(cls, aVar);
        this.f9151b.put(cls, Boolean.valueOf(z6));
        return aVar;
    }

    private Method[] b(Class cls) {
        try {
            return cls.getDeclaredMethods();
        } catch (NoClassDefFoundError e6) {
            throw new IllegalArgumentException("The observer class has some methods that use newer APIs which are not available in the current OS version. Lifecycles cannot access even other methods so you should make sure that your observer classes only access framework classes that are available in your min API level OR use lifecycle:compiler annotation processor.", e6);
        }
    }

    private void e(Map map, C0181b c0181b, AbstractC0631g.a aVar, Class cls) {
        AbstractC0631g.a aVar2 = (AbstractC0631g.a) map.get(c0181b);
        if (aVar2 == null || aVar == aVar2) {
            if (aVar2 == null) {
                map.put(c0181b, aVar);
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Method " + c0181b.f9155b.getName() + " in " + cls.getName() + " already declared with different @OnLifecycleEvent value: previous value " + aVar2 + ", new value " + aVar);
    }

    a c(Class cls) {
        a aVar = (a) this.f9150a.get(cls);
        return aVar != null ? aVar : a(cls, null);
    }

    boolean d(Class cls) {
        Boolean bool = (Boolean) this.f9151b.get(cls);
        if (bool != null) {
            return bool.booleanValue();
        }
        Method[] methodArrB = b(cls);
        for (Method method : methodArrB) {
            if (((r) method.getAnnotation(r.class)) != null) {
                a(cls, methodArrB);
                return true;
            }
        }
        this.f9151b.put(cls, Boolean.FALSE);
        return false;
    }
}
