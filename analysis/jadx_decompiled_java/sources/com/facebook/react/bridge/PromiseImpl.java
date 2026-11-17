package com.facebook.react.bridge;

import kotlin.jvm.internal.DefaultConstructorMarker;
import r1.InterfaceC1858a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
@InterfaceC1858a
/* loaded from: classes.dex */
public final class PromiseImpl implements Promise {
    private static final Companion Companion = new Companion(null);
    private static final String ERROR_DEFAULT_CODE = "EUNSPECIFIED";
    private static final String ERROR_DEFAULT_MESSAGE = "Error not specified.";
    private static final String ERROR_MAP_KEY_CODE = "code";
    private static final String ERROR_MAP_KEY_MESSAGE = "message";
    private static final String ERROR_MAP_KEY_NAME = "name";
    private static final String ERROR_MAP_KEY_NATIVE_STACK = "nativeStackAndroid";
    private static final String ERROR_MAP_KEY_USER_INFO = "userInfo";
    private static final int ERROR_STACK_FRAME_LIMIT = 50;
    private static final String STACK_FRAME_KEY_CLASS = "class";
    private static final String STACK_FRAME_KEY_FILE = "file";
    private static final String STACK_FRAME_KEY_LINE_NUMBER = "lineNumber";
    private static final String STACK_FRAME_KEY_METHOD_NAME = "methodName";
    private Callback reject;
    private Callback resolve;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    @InterfaceC1858a
    public PromiseImpl(Callback callback, Callback callback2) {
        this.resolve = callback;
        this.reject = callback2;
    }

    @Override // com.facebook.react.bridge.Promise
    public void reject(String code, String str) {
        kotlin.jvm.internal.m.f(code, "code");
        reject(code, str, null, null);
    }

    @Override // com.facebook.react.bridge.Promise
    public void resolve(Object obj) {
        Callback callback = this.resolve;
        if (callback != null) {
            callback.invoke(obj);
            this.resolve = null;
            this.reject = null;
        }
    }

    @Override // com.facebook.react.bridge.Promise
    public void reject(String code, Throwable th) {
        kotlin.jvm.internal.m.f(code, "code");
        reject(code, null, th, null);
    }

    @Override // com.facebook.react.bridge.Promise
    public void reject(String code, String str, Throwable th) {
        kotlin.jvm.internal.m.f(code, "code");
        reject(code, str, th, null);
    }

    @Override // com.facebook.react.bridge.Promise
    public void reject(Throwable throwable) {
        kotlin.jvm.internal.m.f(throwable, "throwable");
        reject(null, null, throwable, null);
    }

    @Override // com.facebook.react.bridge.Promise
    public void reject(Throwable throwable, WritableMap userInfo) {
        kotlin.jvm.internal.m.f(throwable, "throwable");
        kotlin.jvm.internal.m.f(userInfo, "userInfo");
        reject(null, null, throwable, userInfo);
    }

    @Override // com.facebook.react.bridge.Promise
    public void reject(String code, WritableMap userInfo) {
        kotlin.jvm.internal.m.f(code, "code");
        kotlin.jvm.internal.m.f(userInfo, "userInfo");
        reject(code, null, null, userInfo);
    }

    @Override // com.facebook.react.bridge.Promise
    public void reject(String code, Throwable th, WritableMap userInfo) {
        kotlin.jvm.internal.m.f(code, "code");
        kotlin.jvm.internal.m.f(userInfo, "userInfo");
        reject(code, null, th, userInfo);
    }

    @Override // com.facebook.react.bridge.Promise
    public void reject(String code, String str, WritableMap userInfo) {
        kotlin.jvm.internal.m.f(code, "code");
        kotlin.jvm.internal.m.f(userInfo, "userInfo");
        reject(code, str, null, userInfo);
    }

    @Override // com.facebook.react.bridge.Promise
    public void reject(String str, String str2, Throwable th, WritableMap writableMap) {
        if (this.reject == null) {
            this.resolve = null;
            return;
        }
        WritableNativeMap writableNativeMap = new WritableNativeMap();
        if (str == null) {
            writableNativeMap.putString(ERROR_MAP_KEY_CODE, ERROR_DEFAULT_CODE);
        } else {
            writableNativeMap.putString(ERROR_MAP_KEY_CODE, str);
        }
        if (str2 != null) {
            writableNativeMap.putString("message", str2);
        } else if (th == null) {
            writableNativeMap.putString("message", ERROR_DEFAULT_MESSAGE);
        } else {
            String message = th.getMessage();
            if (message == null || message.length() == 0) {
                message = th.getClass().getCanonicalName();
            }
            writableNativeMap.putString("message", message);
        }
        if (writableMap != null) {
            writableNativeMap.putMap(ERROR_MAP_KEY_USER_INFO, writableMap);
        } else {
            writableNativeMap.putNull(ERROR_MAP_KEY_USER_INFO);
        }
        if (th == null) {
            writableNativeMap.putArray(ERROR_MAP_KEY_NATIVE_STACK, new WritableNativeArray());
        } else {
            writableNativeMap.putString("name", th.getClass().getCanonicalName());
            StackTraceElement[] stackTrace = th.getStackTrace();
            WritableNativeArray writableNativeArray = new WritableNativeArray();
            for (int i6 = 0; i6 < stackTrace.length && i6 < ERROR_STACK_FRAME_LIMIT; i6++) {
                StackTraceElement stackTraceElement = stackTrace[i6];
                WritableNativeMap writableNativeMap2 = new WritableNativeMap();
                writableNativeMap2.putString(STACK_FRAME_KEY_CLASS, stackTraceElement.getClassName());
                writableNativeMap2.putString("file", stackTraceElement.getFileName());
                writableNativeMap2.putInt("lineNumber", stackTraceElement.getLineNumber());
                writableNativeMap2.putString("methodName", stackTraceElement.getMethodName());
                writableNativeArray.pushMap(writableNativeMap2);
            }
            writableNativeMap.putArray(ERROR_MAP_KEY_NATIVE_STACK, writableNativeArray);
        }
        Callback callback = this.reject;
        if (callback != null) {
            callback.invoke(writableNativeMap);
        }
        this.resolve = null;
        this.reject = null;
    }

    @Override // com.facebook.react.bridge.Promise
    public void reject(String message) {
        kotlin.jvm.internal.m.f(message, "message");
        reject(null, message, null, null);
    }
}
