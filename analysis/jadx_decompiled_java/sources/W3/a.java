package W3;

import com.nimbusds.jose.shaded.gson.JsonIOException;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    private static final b f5252a;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private static abstract class b {
        private b() {
        }

        public abstract Method a(Class cls, Field field);

        abstract Constructor b(Class cls);

        abstract String[] c(Class cls);

        abstract boolean d(Class cls);
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private static class c extends b {
        private c() {
            super();
        }

        @Override // W3.a.b
        public Method a(Class cls, Field field) {
            throw new UnsupportedOperationException("Records are not supported on this JVM, this method should not be called");
        }

        @Override // W3.a.b
        Constructor b(Class cls) {
            throw new UnsupportedOperationException("Records are not supported on this JVM, this method should not be called");
        }

        @Override // W3.a.b
        String[] c(Class cls) {
            throw new UnsupportedOperationException("Records are not supported on this JVM, this method should not be called");
        }

        @Override // W3.a.b
        boolean d(Class cls) {
            return false;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private static class d extends b {

        /* renamed from: a, reason: collision with root package name */
        private final Method f5253a;

        /* renamed from: b, reason: collision with root package name */
        private final Method f5254b;

        /* renamed from: c, reason: collision with root package name */
        private final Method f5255c;

        /* renamed from: d, reason: collision with root package name */
        private final Method f5256d;

        @Override // W3.a.b
        public Method a(Class cls, Field field) {
            try {
                return cls.getMethod(field.getName(), null);
            } catch (ReflectiveOperationException e6) {
                throw a.d(e6);
            }
        }

        @Override // W3.a.b
        public Constructor b(Class cls) {
            try {
                Object[] objArr = (Object[]) this.f5254b.invoke(cls, null);
                Class<?>[] clsArr = new Class[objArr.length];
                for (int i6 = 0; i6 < objArr.length; i6++) {
                    clsArr[i6] = (Class) this.f5256d.invoke(objArr[i6], null);
                }
                return cls.getDeclaredConstructor(clsArr);
            } catch (ReflectiveOperationException e6) {
                throw a.d(e6);
            }
        }

        @Override // W3.a.b
        String[] c(Class cls) {
            try {
                Object[] objArr = (Object[]) this.f5254b.invoke(cls, null);
                String[] strArr = new String[objArr.length];
                for (int i6 = 0; i6 < objArr.length; i6++) {
                    strArr[i6] = (String) this.f5255c.invoke(objArr[i6], null);
                }
                return strArr;
            } catch (ReflectiveOperationException e6) {
                throw a.d(e6);
            }
        }

        @Override // W3.a.b
        boolean d(Class cls) {
            try {
                return ((Boolean) this.f5253a.invoke(cls, null)).booleanValue();
            } catch (ReflectiveOperationException e6) {
                throw a.d(e6);
            }
        }

        private d() throws NoSuchMethodException, SecurityException {
            super();
            this.f5253a = Class.class.getMethod("isRecord", null);
            Method method = Class.class.getMethod("getRecordComponents", null);
            this.f5254b = method;
            Class<?> componentType = method.getReturnType().getComponentType();
            this.f5255c = componentType.getMethod("getName", null);
            this.f5256d = componentType.getMethod("getType", null);
        }
    }

    static {
        b cVar;
        try {
            cVar = new d();
        } catch (NoSuchMethodException unused) {
            cVar = new c();
        }
        f5252a = cVar;
    }

    private static void b(AccessibleObject accessibleObject, StringBuilder sb) {
        sb.append('(');
        Class<?>[] parameterTypes = accessibleObject instanceof Method ? ((Method) accessibleObject).getParameterTypes() : ((Constructor) accessibleObject).getParameterTypes();
        for (int i6 = 0; i6 < parameterTypes.length; i6++) {
            if (i6 > 0) {
                sb.append(", ");
            }
            sb.append(parameterTypes[i6].getSimpleName());
        }
        sb.append(')');
    }

    public static String c(Constructor constructor) {
        StringBuilder sb = new StringBuilder(constructor.getDeclaringClass().getName());
        b(constructor, sb);
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static RuntimeException d(ReflectiveOperationException reflectiveOperationException) {
        throw new RuntimeException("Unexpected ReflectiveOperationException occurred (Gson 2.10.1). To support Java records, reflection is utilized to read out information about records. All these invocations happens after it is established that records exist in the JVM. This exception is unexpected behavior.", reflectiveOperationException);
    }

    public static RuntimeException e(IllegalAccessException illegalAccessException) {
        throw new RuntimeException("Unexpected IllegalAccessException occurred (Gson 2.10.1). Certain ReflectionAccessFilter features require Java >= 9 to work correctly. If you are not using ReflectionAccessFilter, report this to the Gson maintainers.", illegalAccessException);
    }

    public static String f(Field field) {
        return field.getDeclaringClass().getName() + "#" + field.getName();
    }

    public static String g(AccessibleObject accessibleObject, boolean z6) {
        String str;
        if (accessibleObject instanceof Field) {
            str = "field '" + f((Field) accessibleObject) + "'";
        } else if (accessibleObject instanceof Method) {
            Method method = (Method) accessibleObject;
            StringBuilder sb = new StringBuilder(method.getName());
            b(method, sb);
            str = "method '" + method.getDeclaringClass().getName() + "#" + sb.toString() + "'";
        } else if (accessibleObject instanceof Constructor) {
            str = "constructor '" + c((Constructor) accessibleObject) + "'";
        } else {
            str = "<unknown AccessibleObject> " + accessibleObject.toString();
        }
        if (!z6 || !Character.isLowerCase(str.charAt(0))) {
            return str;
        }
        return Character.toUpperCase(str.charAt(0)) + str.substring(1);
    }

    public static Method h(Class cls, Field field) {
        return f5252a.a(cls, field);
    }

    public static Constructor i(Class cls) {
        return f5252a.b(cls);
    }

    public static String[] j(Class cls) {
        return f5252a.c(cls);
    }

    public static boolean k(Class cls) {
        return f5252a.d(cls);
    }

    public static void l(AccessibleObject accessibleObject) throws SecurityException {
        try {
            accessibleObject.setAccessible(true);
        } catch (Exception e6) {
            throw new JsonIOException("Failed making " + g(accessibleObject, false) + " accessible; either increase its visibility or write a custom TypeAdapter for its declaring type.", e6);
        }
    }

    public static String m(Constructor constructor) throws SecurityException {
        try {
            constructor.setAccessible(true);
            return null;
        } catch (Exception e6) {
            return "Failed making constructor '" + c(constructor) + "' accessible; either increase its visibility or write a custom InstanceCreator or TypeAdapter for its declaring type: " + e6.getMessage();
        }
    }
}
