package io.invertase.firebase.messaging;

import android.app.Activity;
import android.content.Intent;
import android.util.Log;
import com.facebook.react.bridge.ActivityEventListener;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.bridge.WritableNativeMap;
import com.google.firebase.messaging.FirebaseMessaging;
import com.google.firebase.messaging.W;
import io.invertase.firebase.common.ReactNativeFirebaseModule;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import s4.C1901g;
import y2.AbstractC2124j;
import y2.AbstractC2127m;
import y2.InterfaceC2119e;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class ReactNativeFirebaseMessagingModule extends ReactNativeFirebaseModule implements ActivityEventListener {
    private static final String TAG = "Messaging";
    ReadableMap initialNotification;
    private HashMap<String, Boolean> initialNotificationMap;

    ReactNativeFirebaseMessagingModule(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext, TAG);
        this.initialNotification = null;
        this.initialNotificationMap = new HashMap<>();
        reactApplicationContext.addActivityEventListener(this);
    }

    public static /* synthetic */ void a(Promise promise, AbstractC2124j abstractC2124j) {
        if (abstractC2124j.n()) {
            promise.resolve(abstractC2124j.j());
        } else {
            ReactNativeFirebaseModule.rejectPromiseWithExceptionMap(promise, abstractC2124j.i());
        }
    }

    public static /* synthetic */ void b(Promise promise, AbstractC2124j abstractC2124j) {
        if (abstractC2124j.n()) {
            promise.resolve(Boolean.valueOf(FirebaseMessaging.t().E()));
        } else {
            ReactNativeFirebaseModule.rejectPromiseWithExceptionMap(promise, abstractC2124j.i());
        }
    }

    public static /* synthetic */ void c(Promise promise, AbstractC2124j abstractC2124j) {
        if (abstractC2124j.n()) {
            promise.resolve(abstractC2124j.j());
        } else {
            ReactNativeFirebaseModule.rejectPromiseWithExceptionMap(promise, abstractC2124j.i());
        }
    }

    public static /* synthetic */ void d(Promise promise, AbstractC2124j abstractC2124j) {
        if (abstractC2124j.n()) {
            promise.resolve(Boolean.valueOf(FirebaseMessaging.t().q()));
        } else {
            ReactNativeFirebaseModule.rejectPromiseWithExceptionMap(promise, abstractC2124j.i());
        }
    }

    public static /* synthetic */ void f(Promise promise, AbstractC2124j abstractC2124j) {
        if (abstractC2124j.n()) {
            promise.resolve(abstractC2124j.j());
        } else {
            ReactNativeFirebaseModule.rejectPromiseWithExceptionMap(promise, abstractC2124j.i());
        }
    }

    public static /* synthetic */ Object g(FirebaseMessaging firebaseMessaging) throws InterruptedException {
        AbstractC2127m.a(firebaseMessaging.p());
        return null;
    }

    public static /* synthetic */ void h(Promise promise, AbstractC2124j abstractC2124j) {
        if (abstractC2124j.n()) {
            promise.resolve(abstractC2124j.j());
        } else {
            ReactNativeFirebaseModule.rejectPromiseWithExceptionMap(promise, abstractC2124j.i());
        }
    }

    public static /* synthetic */ Object i(Boolean bool) {
        FirebaseMessaging.t().G(bool.booleanValue());
        return null;
    }

    public static /* synthetic */ void j(Promise promise, AbstractC2124j abstractC2124j) {
        if (abstractC2124j.n()) {
            promise.resolve(abstractC2124j.j());
        } else {
            ReactNativeFirebaseModule.rejectPromiseWithExceptionMap(promise, abstractC2124j.i());
        }
    }

    public static /* synthetic */ Object k(Boolean bool) {
        FirebaseMessaging.t().H(bool.booleanValue());
        return null;
    }

    public static /* synthetic */ void l(Promise promise, AbstractC2124j abstractC2124j) {
        if (abstractC2124j.n()) {
            promise.resolve(Integer.valueOf(((Boolean) abstractC2124j.j()).booleanValue() ? 1 : 0));
        } else {
            ReactNativeFirebaseModule.rejectPromiseWithExceptionMap(promise, abstractC2124j.i());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Boolean lambda$hasPermission$10() {
        return Boolean.valueOf(androidx.core.app.n.b(getReactApplicationContext()).a());
    }

    public static /* synthetic */ Object m(ReadableMap readableMap) {
        FirebaseMessaging.t().F(u.e(readableMap));
        return null;
    }

    public static /* synthetic */ Object n(Boolean bool) {
        FirebaseMessaging.t().I(bool.booleanValue());
        return null;
    }

    public static /* synthetic */ void o(Promise promise, AbstractC2124j abstractC2124j) {
        if (abstractC2124j.n()) {
            promise.resolve(abstractC2124j.j());
        } else {
            ReactNativeFirebaseModule.rejectPromiseWithExceptionMap(promise, abstractC2124j.i());
        }
    }

    public static /* synthetic */ Object p() {
        FirebaseMessaging.t().E();
        return null;
    }

    private WritableMap popRemoteMessageMapFromMessagingStore(String str) {
        v vVarB = w.a().b();
        WritableMap writableMapA = vVarB.a(str);
        vVarB.b(str);
        return writableMapA;
    }

    public static /* synthetic */ void q(Promise promise, AbstractC2124j abstractC2124j) {
        if (abstractC2124j.n()) {
            promise.resolve(Boolean.valueOf(FirebaseMessaging.t().C()));
        } else {
            ReactNativeFirebaseModule.rejectPromiseWithExceptionMap(promise, abstractC2124j.i());
        }
    }

    public static /* synthetic */ String r(FirebaseMessaging firebaseMessaging) {
        return (String) AbstractC2127m.a(firebaseMessaging.w());
    }

    @ReactMethod
    public void deleteToken(String str, String str2, final Promise promise) {
        final FirebaseMessaging firebaseMessaging = (FirebaseMessaging) com.google.firebase.f.p(str).k(FirebaseMessaging.class);
        AbstractC2127m.c(getExecutor(), new Callable() { // from class: io.invertase.firebase.messaging.g
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return ReactNativeFirebaseMessagingModule.g(firebaseMessaging);
            }
        }).c(new InterfaceC2119e() { // from class: io.invertase.firebase.messaging.h
            @Override // y2.InterfaceC2119e
            public final void a(AbstractC2124j abstractC2124j) {
                ReactNativeFirebaseMessagingModule.f(promise, abstractC2124j);
            }
        });
    }

    @Override // io.invertase.firebase.common.ReactNativeFirebaseModule, com.facebook.react.bridge.BaseJavaModule
    public Map<String, Object> getConstants() {
        HashMap map = new HashMap();
        map.put("isAutoInitEnabled", Boolean.valueOf(FirebaseMessaging.t().C()));
        map.put("isDeliveryMetricsExportToBigQueryEnabled", Boolean.valueOf(FirebaseMessaging.t().q()));
        map.put("isNotificationDelegationEnabled", Boolean.valueOf(FirebaseMessaging.t().E()));
        return map;
    }

    @ReactMethod
    public void getInitialNotification(Promise promise) {
        ReadableMap readableMap = this.initialNotification;
        if (readableMap != null) {
            promise.resolve(readableMap);
            this.initialNotification = null;
            return;
        }
        Activity currentActivity = getCurrentActivity();
        if (currentActivity != null) {
            Intent intent = currentActivity.getIntent();
            if (intent != null && intent.getExtras() != null) {
                String string = intent.getExtras().getString("google.message_id");
                if (string == null) {
                    string = intent.getExtras().getString("message_id");
                }
                if (string != null && this.initialNotificationMap.get(string) == null) {
                    W w6 = (W) ReactNativeFirebaseMessagingReceiver.f15848a.get(string);
                    WritableMap writableMapPopRemoteMessageMapFromMessagingStore = w6 == null ? popRemoteMessageMapFromMessagingStore(string) : u.i(w6);
                    if (writableMapPopRemoteMessageMapFromMessagingStore != null) {
                        promise.resolve(writableMapPopRemoteMessageMapFromMessagingStore);
                        this.initialNotificationMap.put(string, Boolean.TRUE);
                        return;
                    }
                }
            }
        } else {
            Log.w(TAG, "Attempt to call getInitialNotification failed. The current activity is not ready, try calling the method later in the React lifecycle.");
        }
        promise.resolve(null);
    }

    @ReactMethod
    public void getToken(String str, String str2, final Promise promise) {
        final FirebaseMessaging firebaseMessaging = (FirebaseMessaging) com.google.firebase.f.p(str).k(FirebaseMessaging.class);
        AbstractC2127m.c(getExecutor(), new Callable() { // from class: io.invertase.firebase.messaging.n
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return ReactNativeFirebaseMessagingModule.r(firebaseMessaging);
            }
        }).c(new InterfaceC2119e() { // from class: io.invertase.firebase.messaging.o
            @Override // y2.InterfaceC2119e
            public final void a(AbstractC2124j abstractC2124j) {
                ReactNativeFirebaseMessagingModule.h(promise, abstractC2124j);
            }
        });
    }

    @ReactMethod
    public void hasPermission(final Promise promise) {
        AbstractC2127m.c(getExecutor(), new Callable() { // from class: io.invertase.firebase.messaging.l
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f15859m.lambda$hasPermission$10();
            }
        }).c(new InterfaceC2119e() { // from class: io.invertase.firebase.messaging.m
            @Override // y2.InterfaceC2119e
            public final void a(AbstractC2124j abstractC2124j) {
                ReactNativeFirebaseMessagingModule.l(promise, abstractC2124j);
            }
        });
    }

    @ReactMethod
    public void isNotificationDelegationEnabled(final Promise promise) {
        AbstractC2127m.c(getExecutor(), new Callable() { // from class: io.invertase.firebase.messaging.b
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return ReactNativeFirebaseMessagingModule.p();
            }
        }).c(new InterfaceC2119e() { // from class: io.invertase.firebase.messaging.k
            @Override // y2.InterfaceC2119e
            public final void a(AbstractC2124j abstractC2124j) {
                ReactNativeFirebaseMessagingModule.a(promise, abstractC2124j);
            }
        });
    }

    @Override // com.facebook.react.bridge.ActivityEventListener
    public void onNewIntent(Intent intent) {
        if (intent == null || intent.getExtras() == null) {
            return;
        }
        String string = intent.getExtras().getString("google.message_id");
        if (string == null) {
            string = intent.getExtras().getString("message_id");
        }
        if (string != null) {
            W w6 = (W) ReactNativeFirebaseMessagingReceiver.f15848a.get(string);
            WritableMap writableMapPopRemoteMessageMapFromMessagingStore = w6 == null ? popRemoteMessageMapFromMessagingStore(string) : u.i(w6);
            if (writableMapPopRemoteMessageMapFromMessagingStore != null) {
                WritableNativeMap writableNativeMap = new WritableNativeMap();
                writableNativeMap.merge(writableMapPopRemoteMessageMapFromMessagingStore);
                this.initialNotification = writableNativeMap;
                ReactNativeFirebaseMessagingReceiver.f15848a.remove(string);
                C1901g.i().o(u.f(writableMapPopRemoteMessageMapFromMessagingStore, Boolean.TRUE));
            }
        }
    }

    @ReactMethod
    public void sendMessage(final ReadableMap readableMap, final Promise promise) {
        AbstractC2127m.c(getExecutor(), new Callable() { // from class: io.invertase.firebase.messaging.p
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return ReactNativeFirebaseMessagingModule.m(readableMap);
            }
        }).c(new InterfaceC2119e() { // from class: io.invertase.firebase.messaging.q
            @Override // y2.InterfaceC2119e
            public final void a(AbstractC2124j abstractC2124j) {
                ReactNativeFirebaseMessagingModule.c(promise, abstractC2124j);
            }
        });
    }

    @ReactMethod
    public void setAutoInitEnabled(final Boolean bool, final Promise promise) {
        AbstractC2127m.c(getExecutor(), new Callable() { // from class: io.invertase.firebase.messaging.i
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return ReactNativeFirebaseMessagingModule.i(bool);
            }
        }).c(new InterfaceC2119e() { // from class: io.invertase.firebase.messaging.j
            @Override // y2.InterfaceC2119e
            public final void a(AbstractC2124j abstractC2124j) {
                ReactNativeFirebaseMessagingModule.q(promise, abstractC2124j);
            }
        });
    }

    @ReactMethod
    public void setDeliveryMetricsExportToBigQuery(final Boolean bool, final Promise promise) {
        AbstractC2127m.c(getExecutor(), new Callable() { // from class: io.invertase.firebase.messaging.s
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return ReactNativeFirebaseMessagingModule.k(bool);
            }
        }).c(new InterfaceC2119e() { // from class: io.invertase.firebase.messaging.c
            @Override // y2.InterfaceC2119e
            public final void a(AbstractC2124j abstractC2124j) {
                ReactNativeFirebaseMessagingModule.d(promise, abstractC2124j);
            }
        });
    }

    @ReactMethod
    public void setNotificationDelegationEnabled(final Boolean bool, final Promise promise) {
        AbstractC2127m.c(getExecutor(), new Callable() { // from class: io.invertase.firebase.messaging.d
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return ReactNativeFirebaseMessagingModule.n(bool);
            }
        }).c(new InterfaceC2119e() { // from class: io.invertase.firebase.messaging.e
            @Override // y2.InterfaceC2119e
            public final void a(AbstractC2124j abstractC2124j) {
                ReactNativeFirebaseMessagingModule.b(promise, abstractC2124j);
            }
        });
    }

    @ReactMethod
    public void subscribeToTopic(String str, final Promise promise) {
        FirebaseMessaging.t().N(str).c(new InterfaceC2119e() { // from class: io.invertase.firebase.messaging.f
            @Override // y2.InterfaceC2119e
            public final void a(AbstractC2124j abstractC2124j) {
                ReactNativeFirebaseMessagingModule.o(promise, abstractC2124j);
            }
        });
    }

    @ReactMethod
    public void unsubscribeFromTopic(String str, final Promise promise) {
        FirebaseMessaging.t().Q(str).c(new InterfaceC2119e() { // from class: io.invertase.firebase.messaging.r
            @Override // y2.InterfaceC2119e
            public final void a(AbstractC2124j abstractC2124j) {
                ReactNativeFirebaseMessagingModule.j(promise, abstractC2124j);
            }
        });
    }

    @Override // com.facebook.react.bridge.ActivityEventListener
    public void onActivityResult(Activity activity, int i6, int i7, Intent intent) {
    }
}
