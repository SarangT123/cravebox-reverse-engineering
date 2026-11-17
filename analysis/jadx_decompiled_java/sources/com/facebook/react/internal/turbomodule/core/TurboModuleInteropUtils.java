package com.facebook.react.internal.turbomodule.core;

import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.turbomodule.core.interfaces.TurboModule;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.m;
import m5.AbstractC1715h;
import r1.InterfaceC1858a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class TurboModuleInteropUtils {
    public static final TurboModuleInteropUtils INSTANCE = new TurboModuleInteropUtils();

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class MethodDescriptor {

        @InterfaceC1858a
        public final String jniSignature;

        @InterfaceC1858a
        public final int jsArgCount;

        @InterfaceC1858a
        public final String jsiReturnKind;

        @InterfaceC1858a
        public final String methodName;

        public MethodDescriptor(String methodName, String jniSignature, String jsiReturnKind, int i6) {
            m.f(methodName, "methodName");
            m.f(jniSignature, "jniSignature");
            m.f(jsiReturnKind, "jsiReturnKind");
            this.methodName = methodName;
            this.jniSignature = jniSignature;
            this.jsiReturnKind = jsiReturnKind;
            this.jsArgCount = i6;
        }
    }

    private TurboModuleInteropUtils() {
    }

    private final String convertClassToJniType(Class<?> cls) {
        String canonicalName = cls.getCanonicalName();
        if (canonicalName == null) {
            throw new IllegalArgumentException("Class must have a canonical name");
        }
        return "L" + AbstractC1715h.C(canonicalName, '.', '/', false, 4, null) + ";";
    }

    private final String convertParamClassToJniType(String str, String str2, Class<?> cls) {
        if (m.b(cls, Boolean.TYPE)) {
            return "Z";
        }
        if (m.b(cls, Integer.TYPE)) {
            return "I";
        }
        if (m.b(cls, Double.TYPE)) {
            return "D";
        }
        if (m.b(cls, Float.TYPE)) {
            return "F";
        }
        if (m.b(cls, Boolean.class) || m.b(cls, Integer.class) || m.b(cls, Double.class) || m.b(cls, Float.class) || m.b(cls, String.class) || m.b(cls, Callback.class) || m.b(cls, Promise.class) || m.b(cls, ReadableMap.class) || m.b(cls, ReadableArray.class) || m.b(cls, Dynamic.class)) {
            return convertClassToJniType(cls);
        }
        throw new ParsingException(str, str2, "Unable to parse JNI signature. Detected unsupported parameter class: " + cls.getCanonicalName());
    }

    private final String convertReturnClassToJniType(String str, String str2, Class<?> cls) {
        if (m.b(cls, Boolean.TYPE)) {
            return "Z";
        }
        if (m.b(cls, Integer.TYPE)) {
            return "I";
        }
        if (m.b(cls, Double.TYPE)) {
            return "D";
        }
        if (m.b(cls, Float.TYPE)) {
            return "F";
        }
        if (m.b(cls, Void.TYPE)) {
            return "V";
        }
        if (m.b(cls, Boolean.class) || m.b(cls, Integer.class) || m.b(cls, Double.class) || m.b(cls, Float.class) || m.b(cls, String.class) || m.b(cls, WritableMap.class) || m.b(cls, WritableArray.class) || m.b(cls, Map.class)) {
            return convertClassToJniType(cls);
        }
        throw new ParsingException(str, str2, "Unable to parse JNI signature. Detected unsupported return class: " + cls.getCanonicalName());
    }

    private final String createJSIReturnKind(String str, String str2, Class<?>[] clsArr, Class<?> cls) {
        for (int i6 = 0; i6 < clsArr.length; i6++) {
            if (m.b(clsArr[i6], Promise.class)) {
                if (i6 == clsArr.length - 1) {
                    return "PromiseKind";
                }
                throw new ParsingException(str, str2, "Unable to parse JSI return kind. Promises must be used as last parameter only.");
            }
        }
        if (m.b(cls, Boolean.TYPE) || m.b(cls, Boolean.class)) {
            return "BooleanKind";
        }
        if (m.b(cls, Double.TYPE) || m.b(cls, Double.class) || m.b(cls, Float.TYPE) || m.b(cls, Float.class) || m.b(cls, Integer.TYPE) || m.b(cls, Integer.class)) {
            return "NumberKind";
        }
        if (m.b(cls, String.class)) {
            return "StringKind";
        }
        if (m.b(cls, Void.TYPE)) {
            return "VoidKind";
        }
        if (m.b(cls, WritableMap.class) || m.b(cls, Map.class)) {
            return "ObjectKind";
        }
        if (m.b(cls, WritableArray.class)) {
            return "ArrayKind";
        }
        throw new ParsingException(str, str2, "Unable to parse JSI return kind. Detected unsupported return class: " + cls.getCanonicalName());
    }

    private final String createJniSignature(String str, String str2, Class<?>[] clsArr, Class<?> cls) {
        StringBuilder sb = new StringBuilder("(");
        for (Class<?> cls2 : clsArr) {
            sb.append(convertParamClassToJniType(str, str2, cls2));
        }
        sb.append(")");
        sb.append(convertReturnClassToJniType(str, str2, cls));
        String string = sb.toString();
        m.e(string, "toString(...)");
        return string;
    }

    private final int getJsArgCount(String str, String str2, Class<?>[] clsArr) {
        for (int i6 = 0; i6 < clsArr.length; i6++) {
            if (m.b(clsArr[i6], Promise.class)) {
                if (i6 == clsArr.length - 1) {
                    return clsArr.length - 1;
                }
                throw new ParsingException(str, str2, "Unable to parse JavaScript arg count. Promises must be used as last parameter only.");
            }
        }
        return clsArr.length;
    }

    public static final List<MethodDescriptor> getMethodDescriptorsFromModule(NativeModule module) throws SecurityException {
        m.f(module, "module");
        Method[] methodsFromModule = INSTANCE.getMethodsFromModule(module);
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        for (Method method : methodsFromModule) {
            ReactMethod reactMethod = (ReactMethod) method.getAnnotation(ReactMethod.class);
            String name = module.getName();
            m.e(name, "getName(...)");
            String name2 = method.getName();
            if (reactMethod != null || m.b("getConstants", name2)) {
                if (hashSet.contains(name2)) {
                    throw new ParsingException(name, "Module exports two methods to JavaScript with the same name: \"" + name2);
                }
                m.c(name2);
                hashSet.add(name2);
                Class<?>[] parameterTypes = method.getParameterTypes();
                Class<?> returnType = method.getReturnType();
                if (m.b("getConstants", name2)) {
                    if (!m.b(returnType, Map.class)) {
                        throw new ParsingException(name, "getConstants must return a Map");
                    }
                } else if (reactMethod != null) {
                    boolean zIsBlockingSynchronousMethod = reactMethod.isBlockingSynchronousMethod();
                    Class cls = Void.TYPE;
                    if ((zIsBlockingSynchronousMethod && m.b(returnType, cls)) || (!reactMethod.isBlockingSynchronousMethod() && !m.b(returnType, cls))) {
                        throw new ParsingException(name, "TurboModule system assumes returnType == void iff the method is synchronous.");
                    }
                }
                TurboModuleInteropUtils turboModuleInteropUtils = INSTANCE;
                m.c(parameterTypes);
                m.c(returnType);
                arrayList.add(new MethodDescriptor(name2, turboModuleInteropUtils.createJniSignature(name, name2, parameterTypes, returnType), turboModuleInteropUtils.createJSIReturnKind(name, name2, parameterTypes, returnType), turboModuleInteropUtils.getJsArgCount(name, name2, parameterTypes)));
            }
        }
        return arrayList;
    }

    private final Method[] getMethodsFromModule(NativeModule nativeModule) throws SecurityException {
        Class<?> cls = nativeModule.getClass();
        Class<? super Object> superclass = cls.getSuperclass();
        if (superclass == null) {
            superclass = null;
        }
        if (superclass != null && TurboModule.class.isAssignableFrom(superclass)) {
            cls = superclass;
        }
        Method[] declaredMethods = cls.getDeclaredMethods();
        m.e(declaredMethods, "getDeclaredMethods(...)");
        return declaredMethods;
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private static final class ParsingException extends RuntimeException {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ParsingException(String moduleName, String message) {
            super("Unable to parse @ReactMethod annotations from native module: " + moduleName + ". Details: " + message);
            m.f(moduleName, "moduleName");
            m.f(message, "message");
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ParsingException(String moduleName, String methodName, String message) {
            super("Unable to parse @ReactMethod annotation from native module method: " + moduleName + "." + methodName + "(). Details: " + message);
            m.f(moduleName, "moduleName");
            m.f(methodName, "methodName");
            m.f(message, "message");
        }
    }
}
