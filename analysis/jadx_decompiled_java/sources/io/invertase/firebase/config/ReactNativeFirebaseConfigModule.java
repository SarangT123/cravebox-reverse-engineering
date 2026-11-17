package io.invertase.firebase.config;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.WritableMap;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigException;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigFetchThrottledException;
import io.invertase.firebase.common.ReactNativeFirebaseModule;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import s4.C1896b;
import s4.C1901g;
import y2.AbstractC2124j;
import y2.InterfaceC2119e;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class ReactNativeFirebaseConfigModule extends ReactNativeFirebaseModule {
    private static final String SERVICE_NAME = "Config";
    private static HashMap<String, A3.d> mConfigUpdateRegistrations = new HashMap<>();
    private final o module;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class a implements A3.c {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f15815a;

        a(String str) {
            this.f15815a = str;
        }

        @Override // A3.c
        public void a(FirebaseRemoteConfigException firebaseRemoteConfigException) {
            C1901g c1901gI = C1901g.i();
            WritableMap writableMapCreateMap = Arguments.createMap();
            writableMapCreateMap.putString("resultType", "error");
            writableMapCreateMap.putString("appName", this.f15815a);
            int i6 = b.f15817a[firebaseRemoteConfigException.a().ordinal()];
            if (i6 == 1) {
                writableMapCreateMap.putString("code", "config_update_stream_error");
            } else if (i6 == 2) {
                writableMapCreateMap.putString("code", "config_update_message_invalid");
            } else if (i6 == 3) {
                writableMapCreateMap.putString("code", "config_update_not_fetched");
            } else if (i6 == 4) {
                writableMapCreateMap.putString("code", "config_update_unavailable");
            } else if (i6 != 5) {
                writableMapCreateMap.putString("code", "internal");
            } else {
                writableMapCreateMap.putString("code", "unknown");
            }
            writableMapCreateMap.putString("message", firebaseRemoteConfigException.getMessage());
            writableMapCreateMap.putString("nativeErrorMessage", firebaseRemoteConfigException.getMessage());
            c1901gI.o(new C1896b("on_config_updated", writableMapCreateMap, this.f15815a));
        }

        @Override // A3.c
        public void b(A3.b bVar) {
            C1901g c1901gI = C1901g.i();
            ArrayList arrayList = new ArrayList(bVar.b());
            HashMap map = new HashMap();
            map.put("appName", this.f15815a);
            map.put("resultType", "success");
            map.put("updatedKeys", arrayList);
            c1901gI.o(new C1896b("on_config_updated", Arguments.makeNativeMap(map), this.f15815a));
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static /* synthetic */ class b {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f15817a;

        static {
            int[] iArr = new int[FirebaseRemoteConfigException.a.values().length];
            f15817a = iArr;
            try {
                iArr[FirebaseRemoteConfigException.a.CONFIG_UPDATE_STREAM_ERROR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f15817a[FirebaseRemoteConfigException.a.CONFIG_UPDATE_MESSAGE_INVALID.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f15817a[FirebaseRemoteConfigException.a.CONFIG_UPDATE_NOT_FETCHED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f15817a[FirebaseRemoteConfigException.a.CONFIG_UPDATE_UNAVAILABLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f15817a[FirebaseRemoteConfigException.a.UNKNOWN.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    ReactNativeFirebaseConfigModule(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext, SERVICE_NAME);
        this.module = new o(reactApplicationContext, SERVICE_NAME);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$activate$0(Promise promise, AbstractC2124j abstractC2124j) {
        if (abstractC2124j.n()) {
            promise.resolve(resultWithConstants(abstractC2124j.j()));
        } else {
            ReactNativeFirebaseModule.rejectPromiseWithExceptionMap(promise, abstractC2124j.i());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$ensureInitialized$7(Promise promise, AbstractC2124j abstractC2124j) {
        if (abstractC2124j.n()) {
            promise.resolve(resultWithConstants(null));
        } else {
            ReactNativeFirebaseModule.rejectPromiseWithExceptionMap(promise, abstractC2124j.i());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$fetch$1(Promise promise, AbstractC2124j abstractC2124j) {
        if (abstractC2124j.n()) {
            promise.resolve(resultWithConstants(abstractC2124j.j()));
        } else {
            rejectPromiseWithConfigException(promise, abstractC2124j.i());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$fetchAndActivate$2(Promise promise, AbstractC2124j abstractC2124j) {
        if (abstractC2124j.n()) {
            promise.resolve(resultWithConstants(abstractC2124j.j()));
        } else {
            rejectPromiseWithConfigException(promise, abstractC2124j.i());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$reset$3(Promise promise, AbstractC2124j abstractC2124j) {
        if (abstractC2124j.n()) {
            promise.resolve(resultWithConstants(abstractC2124j.j()));
        } else {
            rejectPromiseWithConfigException(promise, abstractC2124j.i());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setConfigSettings$4(Promise promise, AbstractC2124j abstractC2124j) {
        if (abstractC2124j.n()) {
            promise.resolve(resultWithConstants(abstractC2124j.j()));
        } else {
            ReactNativeFirebaseModule.rejectPromiseWithExceptionMap(promise, abstractC2124j.i());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setCustomSignals$8(Promise promise, AbstractC2124j abstractC2124j) {
        if (abstractC2124j.n()) {
            promise.resolve(resultWithConstants(abstractC2124j.j()));
        } else {
            ReactNativeFirebaseModule.rejectPromiseWithExceptionMap(promise, abstractC2124j.i());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setDefaults$5(Promise promise, AbstractC2124j abstractC2124j) {
        if (abstractC2124j.n()) {
            promise.resolve(resultWithConstants(abstractC2124j.j()));
        } else {
            ReactNativeFirebaseModule.rejectPromiseWithExceptionMap(promise, abstractC2124j.i());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setDefaultsFromResource$6(Promise promise, AbstractC2124j abstractC2124j) {
        if (abstractC2124j.n()) {
            promise.resolve(resultWithConstants(abstractC2124j.j()));
            return;
        }
        Exception excI = abstractC2124j.i();
        if (excI != null && excI.getMessage().equals("resource_not_found")) {
            ReactNativeFirebaseModule.rejectPromiseWithCodeAndMessage(promise, "resource_not_found", "The specified resource name was not found.");
        }
        ReactNativeFirebaseModule.rejectPromiseWithExceptionMap(promise, abstractC2124j.i());
    }

    private void rejectPromiseWithConfigException(Promise promise, Exception exc) {
        if (exc == null) {
            ReactNativeFirebaseModule.rejectPromiseWithCodeAndMessage(promise, "unknown", "Operation cannot be completed successfully, due to an unknown error.");
        } else if (exc.getCause() instanceof FirebaseRemoteConfigFetchThrottledException) {
            ReactNativeFirebaseModule.rejectPromiseWithCodeAndMessage(promise, "throttled", "fetch() operation cannot be completed successfully, due to throttling.", exc.getMessage());
        } else {
            ReactNativeFirebaseModule.rejectPromiseWithCodeAndMessage(promise, "failure", "fetch() operation cannot be completed successfully.", exc.getMessage());
        }
    }

    private WritableMap resultWithConstants(Object obj) {
        HashMap map = new HashMap(2);
        map.put("result", obj);
        map.put("constants", this.module.p("[DEFAULT]"));
        return Arguments.makeNativeMap(map);
    }

    @ReactMethod
    public void activate(String str, final Promise promise) {
        this.module.j(str).c(new InterfaceC2119e() { // from class: io.invertase.firebase.config.b
            @Override // y2.InterfaceC2119e
            public final void a(AbstractC2124j abstractC2124j) {
                this.f15820a.lambda$activate$0(promise, abstractC2124j);
            }
        });
    }

    @ReactMethod
    public void ensureInitialized(String str, final Promise promise) {
        this.module.l(str).c(new InterfaceC2119e() { // from class: io.invertase.firebase.config.g
            @Override // y2.InterfaceC2119e
            public final void a(AbstractC2124j abstractC2124j) {
                this.f15830a.lambda$ensureInitialized$7(promise, abstractC2124j);
            }
        });
    }

    @ReactMethod
    public void fetch(String str, double d6, final Promise promise) {
        this.module.m(str, (long) d6).c(new InterfaceC2119e() { // from class: io.invertase.firebase.config.e
            @Override // y2.InterfaceC2119e
            public final void a(AbstractC2124j abstractC2124j) {
                this.f15826a.lambda$fetch$1(promise, abstractC2124j);
            }
        });
    }

    @ReactMethod
    public void fetchAndActivate(String str, final Promise promise) {
        this.module.n(str).c(new InterfaceC2119e() { // from class: io.invertase.firebase.config.d
            @Override // y2.InterfaceC2119e
            public final void a(AbstractC2124j abstractC2124j) {
                this.f15824a.lambda$fetchAndActivate$2(promise, abstractC2124j);
            }
        });
    }

    @Override // io.invertase.firebase.common.ReactNativeFirebaseModule, com.facebook.react.bridge.BaseJavaModule
    public Map<String, Object> getConstants() {
        return this.module.b();
    }

    @Override // io.invertase.firebase.common.ReactNativeFirebaseModule, com.facebook.react.bridge.BaseJavaModule, com.facebook.react.bridge.NativeModule
    public void invalidate() {
        super.invalidate();
        Iterator<Map.Entry<String, A3.d>> it = mConfigUpdateRegistrations.entrySet().iterator();
        while (it.hasNext()) {
            it.next().getValue().remove();
            it.remove();
        }
    }

    @ReactMethod
    public void onConfigUpdated(String str) {
        if (mConfigUpdateRegistrations.get(str) == null) {
            mConfigUpdateRegistrations.put(str, com.google.firebase.remoteconfig.b.s(com.google.firebase.f.p(str)).l(new a(str)));
        }
    }

    @ReactMethod
    public void removeConfigUpdateRegistration(String str) {
        A3.d dVar = mConfigUpdateRegistrations.get(str);
        if (dVar != null) {
            dVar.remove();
            mConfigUpdateRegistrations.remove(str);
        }
    }

    @ReactMethod
    public void reset(String str, final Promise promise) {
        this.module.t(str).c(new InterfaceC2119e() { // from class: io.invertase.firebase.config.a
            @Override // y2.InterfaceC2119e
            public final void a(AbstractC2124j abstractC2124j) {
                this.f15818a.lambda$reset$3(promise, abstractC2124j);
            }
        });
    }

    @ReactMethod
    public void setConfigSettings(String str, ReadableMap readableMap, final Promise promise) {
        this.module.u(str, Arguments.toBundle(readableMap)).c(new InterfaceC2119e() { // from class: io.invertase.firebase.config.c
            @Override // y2.InterfaceC2119e
            public final void a(AbstractC2124j abstractC2124j) {
                this.f15822a.lambda$setConfigSettings$4(promise, abstractC2124j);
            }
        });
    }

    @ReactMethod
    public void setCustomSignals(String str, ReadableMap readableMap, final Promise promise) {
        this.module.v(str, readableMap.toHashMap()).c(new InterfaceC2119e() { // from class: io.invertase.firebase.config.i
            @Override // y2.InterfaceC2119e
            public final void a(AbstractC2124j abstractC2124j) {
                this.f15834a.lambda$setCustomSignals$8(promise, abstractC2124j);
            }
        });
    }

    @ReactMethod
    public void setDefaults(String str, ReadableMap readableMap, final Promise promise) {
        this.module.w(str, readableMap.toHashMap()).c(new InterfaceC2119e() { // from class: io.invertase.firebase.config.f
            @Override // y2.InterfaceC2119e
            public final void a(AbstractC2124j abstractC2124j) {
                this.f15828a.lambda$setDefaults$5(promise, abstractC2124j);
            }
        });
    }

    @ReactMethod
    public void setDefaultsFromResource(String str, String str2, final Promise promise) {
        this.module.x(str, str2).c(new InterfaceC2119e() { // from class: io.invertase.firebase.config.h
            @Override // y2.InterfaceC2119e
            public final void a(AbstractC2124j abstractC2124j) {
                this.f15832a.lambda$setDefaultsFromResource$6(promise, abstractC2124j);
            }
        });
    }
}
