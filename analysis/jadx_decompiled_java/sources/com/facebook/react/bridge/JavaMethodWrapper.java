package com.facebook.react.bridge;

import T4.AbstractC0384i;
import com.facebook.react.bridge.JavaModuleWrapper;
import com.facebook.react.common.annotations.internal.LegacyArchitectureLogLevel;
import com.facebook.react.common.annotations.internal.LegacyArchitectureLogger;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Arrays;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class JavaMethodWrapper implements JavaModuleWrapper.NativeMethod {
    private static final ArgumentExtractor<ReadableArray> ARGUMENT_EXTRACTOR_ARRAY;
    private static final ArgumentExtractor<Boolean> ARGUMENT_EXTRACTOR_BOOLEAN;
    private static final ArgumentExtractor<Callback> ARGUMENT_EXTRACTOR_CALLBACK;
    private static final ArgumentExtractor<Double> ARGUMENT_EXTRACTOR_DOUBLE;
    private static final ArgumentExtractor<Dynamic> ARGUMENT_EXTRACTOR_DYNAMIC;
    private static final ArgumentExtractor<Float> ARGUMENT_EXTRACTOR_FLOAT;
    private static final ArgumentExtractor<Integer> ARGUMENT_EXTRACTOR_INTEGER;
    private static final ArgumentExtractor<ReadableMap> ARGUMENT_EXTRACTOR_MAP;
    private static final ArgumentExtractor<Promise> ARGUMENT_EXTRACTOR_PROMISE;
    private static final ArgumentExtractor<String> ARGUMENT_EXTRACTOR_STRING;
    public static final Companion Companion = new Companion(null);
    private static final boolean DEBUG;
    private ArgumentExtractor<?>[] argumentExtractors;
    private Object[] arguments;
    private boolean argumentsProcessed;
    private String internalSignature;
    private int jsArgumentsNeeded;
    private final Method method;
    private final JavaModuleWrapper moduleWrapper;
    private final int paramLength;
    private final Class<?>[] parameterTypes;
    private String type;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static abstract class ArgumentExtractor<T> {
        public abstract T extractArgument(JSInstance jSInstance, ReadableArray readableArray, int i6);

        public int getJSArgumentsNeeded() {
            return 1;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final char commonTypeToChar(Class<?> cls) {
            if (kotlin.jvm.internal.m.b(cls, Boolean.TYPE)) {
                return 'z';
            }
            if (kotlin.jvm.internal.m.b(cls, Boolean.class)) {
                return 'Z';
            }
            if (kotlin.jvm.internal.m.b(cls, Integer.TYPE)) {
                return 'i';
            }
            if (kotlin.jvm.internal.m.b(cls, Integer.class)) {
                return 'I';
            }
            if (kotlin.jvm.internal.m.b(cls, Double.TYPE)) {
                return 'd';
            }
            if (kotlin.jvm.internal.m.b(cls, Double.class)) {
                return 'D';
            }
            if (kotlin.jvm.internal.m.b(cls, Float.TYPE)) {
                return 'f';
            }
            if (kotlin.jvm.internal.m.b(cls, Float.class)) {
                return 'F';
            }
            return kotlin.jvm.internal.m.b(cls, String.class) ? 'S' : (char) 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String createInvokeExceptionMessage(String str) {
            return "Could not invoke " + str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final char paramTypeToChar(Class<?> cls) {
            char cCommonTypeToChar = commonTypeToChar(cls);
            if (cCommonTypeToChar != 0) {
                return cCommonTypeToChar;
            }
            if (kotlin.jvm.internal.m.b(cls, Callback.class)) {
                return 'X';
            }
            if (kotlin.jvm.internal.m.b(cls, Promise.class)) {
                return 'P';
            }
            if (kotlin.jvm.internal.m.b(cls, ReadableMap.class)) {
                return 'M';
            }
            if (kotlin.jvm.internal.m.b(cls, ReadableArray.class)) {
                return 'A';
            }
            if (kotlin.jvm.internal.m.b(cls, Dynamic.class)) {
                return 'Y';
            }
            throw new RuntimeException("Got unknown param class: " + cls.getSimpleName());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final char returnTypeToChar(Class<?> cls) {
            char cCommonTypeToChar = commonTypeToChar(cls);
            if (cCommonTypeToChar != 0) {
                return cCommonTypeToChar;
            }
            if (kotlin.jvm.internal.m.b(cls, Void.TYPE)) {
                return 'v';
            }
            if (kotlin.jvm.internal.m.b(cls, WritableMap.class)) {
                return 'M';
            }
            if (kotlin.jvm.internal.m.b(cls, WritableArray.class)) {
                return 'A';
            }
            throw new RuntimeException("Got unknown return class: " + cls.getSimpleName());
        }

        private Companion() {
        }
    }

    static {
        LegacyArchitectureLogger.assertLegacyArchitecture("JavaMethodWrapper", LegacyArchitectureLogLevel.ERROR);
        ARGUMENT_EXTRACTOR_BOOLEAN = new ArgumentExtractor<Boolean>() { // from class: com.facebook.react.bridge.JavaMethodWrapper$Companion$ARGUMENT_EXTRACTOR_BOOLEAN$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.facebook.react.bridge.JavaMethodWrapper.ArgumentExtractor
            public Boolean extractArgument(JSInstance jsInstance, ReadableArray jsArguments, int i6) {
                kotlin.jvm.internal.m.f(jsInstance, "jsInstance");
                kotlin.jvm.internal.m.f(jsArguments, "jsArguments");
                return Boolean.valueOf(jsArguments.getBoolean(i6));
            }
        };
        ARGUMENT_EXTRACTOR_DOUBLE = new ArgumentExtractor<Double>() { // from class: com.facebook.react.bridge.JavaMethodWrapper$Companion$ARGUMENT_EXTRACTOR_DOUBLE$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.facebook.react.bridge.JavaMethodWrapper.ArgumentExtractor
            public Double extractArgument(JSInstance jsInstance, ReadableArray jsArguments, int i6) {
                kotlin.jvm.internal.m.f(jsInstance, "jsInstance");
                kotlin.jvm.internal.m.f(jsArguments, "jsArguments");
                return Double.valueOf(jsArguments.getDouble(i6));
            }
        };
        ARGUMENT_EXTRACTOR_FLOAT = new ArgumentExtractor<Float>() { // from class: com.facebook.react.bridge.JavaMethodWrapper$Companion$ARGUMENT_EXTRACTOR_FLOAT$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.facebook.react.bridge.JavaMethodWrapper.ArgumentExtractor
            public Float extractArgument(JSInstance jsInstance, ReadableArray jsArguments, int i6) {
                kotlin.jvm.internal.m.f(jsInstance, "jsInstance");
                kotlin.jvm.internal.m.f(jsArguments, "jsArguments");
                return Float.valueOf((float) jsArguments.getDouble(i6));
            }
        };
        ARGUMENT_EXTRACTOR_INTEGER = new ArgumentExtractor<Integer>() { // from class: com.facebook.react.bridge.JavaMethodWrapper$Companion$ARGUMENT_EXTRACTOR_INTEGER$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.facebook.react.bridge.JavaMethodWrapper.ArgumentExtractor
            public Integer extractArgument(JSInstance jsInstance, ReadableArray jsArguments, int i6) {
                kotlin.jvm.internal.m.f(jsInstance, "jsInstance");
                kotlin.jvm.internal.m.f(jsArguments, "jsArguments");
                return Integer.valueOf((int) jsArguments.getDouble(i6));
            }
        };
        ARGUMENT_EXTRACTOR_STRING = new ArgumentExtractor<String>() { // from class: com.facebook.react.bridge.JavaMethodWrapper$Companion$ARGUMENT_EXTRACTOR_STRING$1
            @Override // com.facebook.react.bridge.JavaMethodWrapper.ArgumentExtractor
            public String extractArgument(JSInstance jsInstance, ReadableArray jsArguments, int i6) {
                kotlin.jvm.internal.m.f(jsInstance, "jsInstance");
                kotlin.jvm.internal.m.f(jsArguments, "jsArguments");
                return jsArguments.getString(i6);
            }
        };
        ARGUMENT_EXTRACTOR_ARRAY = new ArgumentExtractor<ReadableArray>() { // from class: com.facebook.react.bridge.JavaMethodWrapper$Companion$ARGUMENT_EXTRACTOR_ARRAY$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.facebook.react.bridge.JavaMethodWrapper.ArgumentExtractor
            public ReadableArray extractArgument(JSInstance jsInstance, ReadableArray jsArguments, int i6) {
                kotlin.jvm.internal.m.f(jsInstance, "jsInstance");
                kotlin.jvm.internal.m.f(jsArguments, "jsArguments");
                return jsArguments.getArray(i6);
            }
        };
        ARGUMENT_EXTRACTOR_DYNAMIC = new ArgumentExtractor<Dynamic>() { // from class: com.facebook.react.bridge.JavaMethodWrapper$Companion$ARGUMENT_EXTRACTOR_DYNAMIC$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.facebook.react.bridge.JavaMethodWrapper.ArgumentExtractor
            public Dynamic extractArgument(JSInstance jsInstance, ReadableArray jsArguments, int i6) {
                kotlin.jvm.internal.m.f(jsInstance, "jsInstance");
                kotlin.jvm.internal.m.f(jsArguments, "jsArguments");
                return DynamicFromArray.Companion.create(jsArguments, i6);
            }
        };
        ARGUMENT_EXTRACTOR_MAP = new ArgumentExtractor<ReadableMap>() { // from class: com.facebook.react.bridge.JavaMethodWrapper$Companion$ARGUMENT_EXTRACTOR_MAP$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.facebook.react.bridge.JavaMethodWrapper.ArgumentExtractor
            public ReadableMap extractArgument(JSInstance jsInstance, ReadableArray jsArguments, int i6) {
                kotlin.jvm.internal.m.f(jsInstance, "jsInstance");
                kotlin.jvm.internal.m.f(jsArguments, "jsArguments");
                return jsArguments.getMap(i6);
            }
        };
        ARGUMENT_EXTRACTOR_CALLBACK = new ArgumentExtractor<Callback>() { // from class: com.facebook.react.bridge.JavaMethodWrapper$Companion$ARGUMENT_EXTRACTOR_CALLBACK$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.facebook.react.bridge.JavaMethodWrapper.ArgumentExtractor
            public Callback extractArgument(JSInstance jsInstance, ReadableArray jsArguments, int i6) {
                kotlin.jvm.internal.m.f(jsInstance, "jsInstance");
                kotlin.jvm.internal.m.f(jsArguments, "jsArguments");
                if (jsArguments.isNull(i6)) {
                    return null;
                }
                return new CallbackImpl(jsInstance, (int) jsArguments.getDouble(i6));
            }
        };
        ARGUMENT_EXTRACTOR_PROMISE = new ArgumentExtractor<Promise>() { // from class: com.facebook.react.bridge.JavaMethodWrapper$Companion$ARGUMENT_EXTRACTOR_PROMISE$1
            @Override // com.facebook.react.bridge.JavaMethodWrapper.ArgumentExtractor
            public int getJSArgumentsNeeded() {
                return 2;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.facebook.react.bridge.JavaMethodWrapper.ArgumentExtractor
            public Promise extractArgument(JSInstance jsInstance, ReadableArray jsArguments, int i6) {
                kotlin.jvm.internal.m.f(jsInstance, "jsInstance");
                kotlin.jvm.internal.m.f(jsArguments, "jsArguments");
                return new PromiseImpl((Callback) JavaMethodWrapper.ARGUMENT_EXTRACTOR_CALLBACK.extractArgument(jsInstance, jsArguments, i6), (Callback) JavaMethodWrapper.ARGUMENT_EXTRACTOR_CALLBACK.extractArgument(jsInstance, jsArguments, i6 + 1));
            }
        };
        DEBUG = C0.c.a().c(D0.a.f296e);
    }

    public JavaMethodWrapper(JavaModuleWrapper moduleWrapper, Method method, boolean z6) throws SecurityException {
        kotlin.jvm.internal.m.f(moduleWrapper, "moduleWrapper");
        kotlin.jvm.internal.m.f(method, "method");
        this.moduleWrapper = moduleWrapper;
        this.method = method;
        this.type = BaseJavaModule.METHOD_TYPE_ASYNC;
        method.setAccessible(true);
        Class<?>[] parameterTypes = method.getParameterTypes();
        kotlin.jvm.internal.m.e(parameterTypes, "getParameterTypes(...)");
        this.parameterTypes = parameterTypes;
        int length = parameterTypes.length;
        this.paramLength = length;
        if (z6) {
            setType(BaseJavaModule.METHOD_TYPE_SYNC);
        } else {
            if (length <= 0 || !kotlin.jvm.internal.m.b(parameterTypes[length - 1], Promise.class)) {
                return;
            }
            setType(BaseJavaModule.METHOD_TYPE_PROMISE);
        }
    }

    private final ArgumentExtractor<?>[] buildArgumentExtractors(Class<?>[] clsArr) {
        ArgumentExtractor argumentExtractor;
        ArgumentExtractor[] argumentExtractorArr = new ArgumentExtractor[clsArr.length];
        int jSArgumentsNeeded = 0;
        while (jSArgumentsNeeded < clsArr.length) {
            Class<?> cls = clsArr[jSArgumentsNeeded];
            if (kotlin.jvm.internal.m.b(cls, Boolean.class) || kotlin.jvm.internal.m.b(cls, Boolean.TYPE)) {
                argumentExtractor = ARGUMENT_EXTRACTOR_BOOLEAN;
            } else if (kotlin.jvm.internal.m.b(cls, Integer.class) || kotlin.jvm.internal.m.b(cls, Integer.TYPE)) {
                argumentExtractor = ARGUMENT_EXTRACTOR_INTEGER;
            } else if (kotlin.jvm.internal.m.b(cls, Double.class) || kotlin.jvm.internal.m.b(cls, Double.TYPE)) {
                argumentExtractor = ARGUMENT_EXTRACTOR_DOUBLE;
            } else if (kotlin.jvm.internal.m.b(cls, Float.class) || kotlin.jvm.internal.m.b(cls, Float.TYPE)) {
                argumentExtractor = ARGUMENT_EXTRACTOR_FLOAT;
            } else if (kotlin.jvm.internal.m.b(cls, String.class)) {
                argumentExtractor = ARGUMENT_EXTRACTOR_STRING;
            } else if (kotlin.jvm.internal.m.b(cls, Callback.class)) {
                argumentExtractor = ARGUMENT_EXTRACTOR_CALLBACK;
            } else if (kotlin.jvm.internal.m.b(cls, Promise.class)) {
                if (jSArgumentsNeeded != clsArr.length - 1) {
                    throw new IllegalStateException("Promise must be used as last parameter only");
                }
                argumentExtractor = ARGUMENT_EXTRACTOR_PROMISE;
            } else if (kotlin.jvm.internal.m.b(cls, ReadableMap.class)) {
                argumentExtractor = ARGUMENT_EXTRACTOR_MAP;
            } else if (kotlin.jvm.internal.m.b(cls, ReadableArray.class)) {
                argumentExtractor = ARGUMENT_EXTRACTOR_ARRAY;
            } else {
                if (!kotlin.jvm.internal.m.b(cls, Dynamic.class)) {
                    throw new RuntimeException("Got unknown argument class: " + cls.getSimpleName());
                }
                argumentExtractor = ARGUMENT_EXTRACTOR_DYNAMIC;
            }
            argumentExtractorArr[jSArgumentsNeeded] = argumentExtractor;
            jSArgumentsNeeded += argumentExtractor.getJSArgumentsNeeded();
        }
        return (ArgumentExtractor[]) AbstractC0384i.H(argumentExtractorArr);
    }

    private final String buildSignature(Method method, Class<?>[] clsArr, boolean z6) {
        StringBuilder sb = new StringBuilder(clsArr.length + 2);
        if (z6) {
            Companion companion = Companion;
            Class<?> returnType = method.getReturnType();
            kotlin.jvm.internal.m.e(returnType, "getReturnType(...)");
            sb.append(companion.returnTypeToChar(returnType));
            sb.append('.');
        } else {
            sb.append("v.");
        }
        int length = clsArr.length;
        for (int i6 = 0; i6 < length; i6++) {
            Class<?> cls = clsArr[i6];
            if (kotlin.jvm.internal.m.b(cls, Promise.class) && i6 != clsArr.length - 1) {
                throw new IllegalStateException("Promise must be used as last parameter only");
            }
            sb.append(Companion.paramTypeToChar(cls));
        }
        return sb.toString();
    }

    private final int calculateJSArgumentsNeeded() {
        ArgumentExtractor<?>[] argumentExtractorArr = this.argumentExtractors;
        if (argumentExtractorArr == null) {
            throw new IllegalStateException("Required value was null.");
        }
        int jSArgumentsNeeded = 0;
        for (ArgumentExtractor<?> argumentExtractor : argumentExtractorArr) {
            jSArgumentsNeeded += argumentExtractor.getJSArgumentsNeeded();
        }
        return jSArgumentsNeeded;
    }

    private final String getAffectedRange(int i6, int i7) {
        if (i7 <= 1) {
            return String.valueOf(i6);
        }
        return i6 + "-" + ((i7 + i6) - 1);
    }

    private final void processArguments() {
        if (this.argumentsProcessed) {
            return;
        }
        C1.b.a(0L, "processArguments").b("method", this.moduleWrapper.getName() + "." + this.method.getName()).c();
        try {
            this.argumentsProcessed = true;
            this.argumentExtractors = buildArgumentExtractors(this.parameterTypes);
            this.internalSignature = buildSignature(this.method, this.parameterTypes, kotlin.jvm.internal.m.b(getType(), BaseJavaModule.METHOD_TYPE_SYNC));
            this.arguments = new Object[this.parameterTypes.length];
            this.jsArgumentsNeeded = calculateJSArgumentsNeeded();
        } finally {
            C1.b.b(0L).c();
        }
    }

    public final Method getMethod() {
        return this.method;
    }

    public final String getSignature() {
        if (!this.argumentsProcessed) {
            processArguments();
        }
        String str = this.internalSignature;
        if (str != null) {
            return str;
        }
        throw new IllegalStateException("Required value was null.");
    }

    @Override // com.facebook.react.bridge.JavaModuleWrapper.NativeMethod
    public String getType() {
        return this.type;
    }

    @Override // com.facebook.react.bridge.JavaModuleWrapper.NativeMethod
    public void invoke(JSInstance jsInstance, ReadableArray parameters) {
        kotlin.jvm.internal.m.f(jsInstance, "jsInstance");
        kotlin.jvm.internal.m.f(parameters, "parameters");
        String str = this.moduleWrapper.getName() + "." + this.method.getName();
        C1.b.a(0L, "callJavaModuleMethod").b("method", str).c();
        if (DEBUG) {
            C0.c.a().b(D0.a.f296e, "JS->Java: %s.%s()", this.moduleWrapper.getName(), this.method.getName());
        }
        try {
            if (!this.argumentsProcessed) {
                processArguments();
            }
            Object[] objArr = this.arguments;
            if (objArr == null) {
                throw new IllegalArgumentException("processArguments failed: 'arguments' is null.");
            }
            ArgumentExtractor<?>[] argumentExtractorArr = this.argumentExtractors;
            if (argumentExtractorArr == null) {
                throw new IllegalArgumentException("processArguments failed: 'argumentExtractors' is null.");
            }
            if (this.jsArgumentsNeeded != parameters.size()) {
                throw new JSApplicationCausedNativeException(str + " got " + parameters.size() + " arguments, expected " + this.jsArgumentsNeeded);
            }
            int jSArgumentsNeeded = 0;
            for (int i6 = 0; i6 < argumentExtractorArr.length; i6++) {
                try {
                    objArr[i6] = argumentExtractorArr[i6].extractArgument(jsInstance, parameters, jSArgumentsNeeded);
                    jSArgumentsNeeded += argumentExtractorArr[i6].getJSArgumentsNeeded();
                } catch (UnexpectedNativeTypeException e6) {
                    throw new JSApplicationCausedNativeException(e6.getMessage() + " (constructing arguments for " + str + " at argument index " + getAffectedRange(jSArgumentsNeeded, argumentExtractorArr[i6].getJSArgumentsNeeded()) + ")", e6);
                } catch (NullPointerException e7) {
                    throw new JSApplicationCausedNativeException(e7.getMessage() + " (constructing arguments for " + str + " at argument index " + getAffectedRange(jSArgumentsNeeded, argumentExtractorArr[i6].getJSArgumentsNeeded()) + ")", e7);
                }
            }
            try {
                this.method.invoke(this.moduleWrapper.getModule(), Arrays.copyOf(objArr, objArr.length));
                C1.b.b(0L).c();
            } catch (IllegalAccessException e8) {
                throw new RuntimeException(Companion.createInvokeExceptionMessage(str), e8);
            } catch (IllegalArgumentException e9) {
                throw new RuntimeException(Companion.createInvokeExceptionMessage(str), e9);
            } catch (InvocationTargetException e10) {
                if (!(e10.getCause() instanceof RuntimeException)) {
                    throw new RuntimeException(Companion.createInvokeExceptionMessage(str), e10);
                }
                Throwable cause = e10.getCause();
                kotlin.jvm.internal.m.d(cause, "null cannot be cast to non-null type java.lang.RuntimeException");
                throw ((RuntimeException) cause);
            }
        } catch (Throwable th) {
            C1.b.b(0L).c();
            throw th;
        }
    }

    public void setType(String str) {
        kotlin.jvm.internal.m.f(str, "<set-?>");
        this.type = str;
    }
}
