package androidx.lifecycle;

import T4.AbstractC0390o;
import com.facebook.react.uimanager.events.PointerEventHelper;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import m5.AbstractC1715h;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class n {

    /* renamed from: a, reason: collision with root package name */
    public static final n f9178a = new n();

    /* renamed from: b, reason: collision with root package name */
    private static final Map f9179b = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    private static final Map f9180c = new HashMap();

    private n() {
    }

    private final InterfaceC0629e a(Constructor constructor, Object obj) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        try {
            Object objNewInstance = constructor.newInstance(obj);
            kotlin.jvm.internal.m.e(objNewInstance, "{\n            constructo…tance(`object`)\n        }");
            androidx.appcompat.app.y.a(objNewInstance);
            return null;
        } catch (IllegalAccessException e6) {
            throw new RuntimeException(e6);
        } catch (InstantiationException e7) {
            throw new RuntimeException(e7);
        } catch (InvocationTargetException e8) {
            throw new RuntimeException(e8);
        }
    }

    private final Constructor b(Class cls) throws NoSuchMethodException, ClassNotFoundException, SecurityException {
        try {
            Package r02 = cls.getPackage();
            String name = cls.getCanonicalName();
            String fullPackage = r02 != null ? r02.getName() : PointerEventHelper.POINTER_TYPE_UNKNOWN;
            kotlin.jvm.internal.m.e(fullPackage, "fullPackage");
            if (fullPackage.length() != 0) {
                kotlin.jvm.internal.m.e(name, "name");
                name = name.substring(fullPackage.length() + 1);
                kotlin.jvm.internal.m.e(name, "this as java.lang.String).substring(startIndex)");
            }
            kotlin.jvm.internal.m.e(name, "if (fullPackage.isEmpty(…g(fullPackage.length + 1)");
            String strC = c(name);
            if (fullPackage.length() != 0) {
                strC = fullPackage + '.' + strC;
            }
            Class<?> cls2 = Class.forName(strC);
            kotlin.jvm.internal.m.d(cls2, "null cannot be cast to non-null type java.lang.Class<out androidx.lifecycle.GeneratedAdapter>");
            Constructor<?> declaredConstructor = cls2.getDeclaredConstructor(cls);
            if (!declaredConstructor.isAccessible()) {
                declaredConstructor.setAccessible(true);
            }
            return declaredConstructor;
        } catch (ClassNotFoundException unused) {
            return null;
        } catch (NoSuchMethodException e6) {
            throw new RuntimeException(e6);
        }
    }

    public static final String c(String className) {
        kotlin.jvm.internal.m.f(className, "className");
        return AbstractC1715h.D(className, ".", "_", false, 4, null) + "_LifecycleAdapter";
    }

    private final int d(Class cls) throws NoSuchMethodException, ClassNotFoundException, SecurityException {
        Map map = f9179b;
        Integer num = (Integer) map.get(cls);
        if (num != null) {
            return num.intValue();
        }
        int iG = g(cls);
        map.put(cls, Integer.valueOf(iG));
        return iG;
    }

    private final boolean e(Class cls) {
        return cls != null && k.class.isAssignableFrom(cls);
    }

    public static final InterfaceC0634j f(Object object) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        kotlin.jvm.internal.m.f(object, "object");
        boolean z6 = object instanceof InterfaceC0634j;
        boolean z7 = object instanceof InterfaceC0627c;
        if (z6 && z7) {
            return new DefaultLifecycleObserverAdapter((InterfaceC0627c) object, (InterfaceC0634j) object);
        }
        if (z7) {
            return new DefaultLifecycleObserverAdapter((InterfaceC0627c) object, null);
        }
        if (z6) {
            return (InterfaceC0634j) object;
        }
        Class<?> cls = object.getClass();
        n nVar = f9178a;
        if (nVar.d(cls) != 2) {
            return new ReflectiveGenericLifecycleObserver(object);
        }
        Object obj = f9180c.get(cls);
        kotlin.jvm.internal.m.c(obj);
        List list = (List) obj;
        if (list.size() == 1) {
            nVar.a((Constructor) list.get(0), object);
            return new SingleGeneratedAdapterObserver(null);
        }
        int size = list.size();
        InterfaceC0629e[] interfaceC0629eArr = new InterfaceC0629e[size];
        for (int i6 = 0; i6 < size; i6++) {
            f9178a.a((Constructor) list.get(i6), object);
            interfaceC0629eArr[i6] = null;
        }
        return new CompositeGeneratedAdaptersObserver(interfaceC0629eArr);
    }

    private final int g(Class cls) throws NoSuchMethodException, ClassNotFoundException, SecurityException {
        ArrayList arrayList;
        if (cls.getCanonicalName() == null) {
            return 1;
        }
        Constructor constructorB = b(cls);
        if (constructorB != null) {
            f9180c.put(cls, AbstractC0390o.d(constructorB));
            return 2;
        }
        if (C0626b.f9149c.d(cls)) {
            return 1;
        }
        Class superclass = cls.getSuperclass();
        if (e(superclass)) {
            kotlin.jvm.internal.m.e(superclass, "superclass");
            if (d(superclass) == 1) {
                return 1;
            }
            Object obj = f9180c.get(superclass);
            kotlin.jvm.internal.m.c(obj);
            arrayList = new ArrayList((Collection) obj);
        } else {
            arrayList = null;
        }
        Class<?>[] interfaces = cls.getInterfaces();
        kotlin.jvm.internal.m.e(interfaces, "klass.interfaces");
        for (Class<?> intrface : interfaces) {
            if (e(intrface)) {
                kotlin.jvm.internal.m.e(intrface, "intrface");
                if (d(intrface) == 1) {
                    return 1;
                }
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                Object obj2 = f9180c.get(intrface);
                kotlin.jvm.internal.m.c(obj2);
                arrayList.addAll((Collection) obj2);
            }
        }
        if (arrayList == null) {
            return 1;
        }
        f9180c.put(cls, arrayList);
        return 2;
    }
}
