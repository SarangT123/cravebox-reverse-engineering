package com.facebook.react.modules.network;

import H5.A;
import H5.B;
import H5.C;
import H5.D;
import H5.E;
import H5.t;
import S4.v;
import android.os.Bundle;
import android.util.Base64;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableArrayBuilder;
import com.facebook.react.bridge.ReadableMapKeySetIterator;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.common.build.ReactBuildConfig;
import com.facebook.react.internal.featureflags.ReactNativeFeatureFlags;
import com.facebook.react.uimanager.events.PointerEventHelper;
import java.net.SocketTimeoutException;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.m;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class NetworkEventUtil {
    public static final NetworkEventUtil INSTANCE = new NetworkEventUtil();

    private NetworkEventUtil() {
    }

    private final Map<String, String> okHttpHeadersToMap(t tVar) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int iC = tVar.c();
        for (int i6 = 0; i6 < iC; i6++) {
            String strE = tVar.e(i6);
            if (linkedHashMap.containsKey(strE)) {
                linkedHashMap.put(strE, linkedHashMap.get(strE) + ", " + tVar.l(i6));
            } else {
                linkedHashMap.put(strE, tVar.l(i6));
            }
        }
        return linkedHashMap;
    }

    public static final void onCreateRequest(String devToolsRequestId, B request) {
        String bodyPreview;
        m.f(devToolsRequestId, "devToolsRequestId");
        m.f(request, "request");
        if (ReactNativeFeatureFlags.enableNetworkEventReporting()) {
            Map<String, String> mapOkHttpHeadersToMap = INSTANCE.okHttpHeadersToMap(request.b());
            boolean z6 = ReactBuildConfig.DEBUG;
            String str = PointerEventHelper.POINTER_TYPE_UNKNOWN;
            if (z6) {
                C cA = request.a();
                ProgressRequestBody progressRequestBody = cA instanceof ProgressRequestBody ? (ProgressRequestBody) cA : null;
                if (progressRequestBody == null || (bodyPreview = progressRequestBody.getBodyPreview()) == null) {
                    C cA2 = request.a();
                    String string = cA2 != null ? cA2.toString() : null;
                    if (string != null) {
                        str = string;
                    }
                } else {
                    str = bodyPreview;
                }
            }
            String str2 = str;
            String string2 = request.d().toString();
            String strC = request.c();
            C cA3 = request.a();
            InspectorNetworkReporter.reportRequestStart(devToolsRequestId, string2, strC, mapOkHttpHeadersToMap, str2, cA3 != null ? cA3.contentLength() : 0L);
            InspectorNetworkReporter.reportConnectionTiming(devToolsRequestId, mapOkHttpHeadersToMap);
        }
    }

    public static final void onDataReceived(ReactApplicationContext reactApplicationContext, int i6, String devToolsRequestId, String str, String responseType) {
        m.f(devToolsRequestId, "devToolsRequestId");
        m.f(responseType, "responseType");
        if (ReactNativeFeatureFlags.enableNetworkEventReporting()) {
            InspectorNetworkReporter.maybeStoreResponseBody(devToolsRequestId, str == null ? PointerEventHelper.POINTER_TYPE_UNKNOWN : str, m.b(responseType, "base64"));
        }
        if (reactApplicationContext != null) {
            WritableArray writableArrayCreateArray = Arguments.createArray();
            ReadableArrayBuilder readableArrayBuilder = new ReadableArrayBuilder(writableArrayCreateArray);
            readableArrayBuilder.add(i6);
            readableArrayBuilder.add(str);
            v vVar = v.f4429a;
            reactApplicationContext.emitDeviceEvent("didReceiveNetworkData", writableArrayCreateArray);
        }
    }

    public static final void onDataReceivedProgress(ReactApplicationContext reactApplicationContext, int i6, long j6, long j7) {
        if (reactApplicationContext != null) {
            WritableArray writableArrayCreateArray = Arguments.createArray();
            ReadableArrayBuilder readableArrayBuilder = new ReadableArrayBuilder(writableArrayCreateArray);
            readableArrayBuilder.add(i6);
            readableArrayBuilder.add((int) j6);
            readableArrayBuilder.add((int) j7);
            v vVar = v.f4429a;
            reactApplicationContext.emitDeviceEvent("didReceiveNetworkDataProgress", writableArrayCreateArray);
        }
    }

    public static final void onDataSend(ReactApplicationContext reactApplicationContext, int i6, long j6, long j7) {
        if (reactApplicationContext != null) {
            WritableArray writableArrayCreateArray = Arguments.createArray();
            ReadableArrayBuilder readableArrayBuilder = new ReadableArrayBuilder(writableArrayCreateArray);
            readableArrayBuilder.add(i6);
            readableArrayBuilder.add((int) j6);
            readableArrayBuilder.add((int) j7);
            v vVar = v.f4429a;
            reactApplicationContext.emitDeviceEvent("didSendNetworkData", writableArrayCreateArray);
        }
    }

    public static final void onIncrementalDataReceived(ReactApplicationContext reactApplicationContext, int i6, String devToolsRequestId, String str, long j6, long j7) {
        m.f(devToolsRequestId, "devToolsRequestId");
        if (ReactNativeFeatureFlags.enableNetworkEventReporting() && str != null) {
            InspectorNetworkReporter.reportDataReceived(devToolsRequestId, str);
            InspectorNetworkReporter.maybeStoreResponseBodyIncremental(devToolsRequestId, str);
        }
        if (reactApplicationContext != null) {
            WritableArray writableArrayCreateArray = Arguments.createArray();
            ReadableArrayBuilder readableArrayBuilder = new ReadableArrayBuilder(writableArrayCreateArray);
            readableArrayBuilder.add(i6);
            readableArrayBuilder.add(str);
            readableArrayBuilder.add((int) j6);
            readableArrayBuilder.add((int) j7);
            v vVar = v.f4429a;
            reactApplicationContext.emitDeviceEvent("didReceiveNetworkIncrementalData", writableArrayCreateArray);
        }
    }

    public static final void onRequestError(ReactApplicationContext reactApplicationContext, int i6, String devToolsRequestId, String str, Throwable th) {
        m.f(devToolsRequestId, "devToolsRequestId");
        if (ReactNativeFeatureFlags.enableNetworkEventReporting()) {
            InspectorNetworkReporter.reportRequestFailed(devToolsRequestId, false);
        }
        if (reactApplicationContext != null) {
            WritableArray writableArrayCreateArray = Arguments.createArray();
            ReadableArrayBuilder readableArrayBuilder = new ReadableArrayBuilder(writableArrayCreateArray);
            readableArrayBuilder.add(i6);
            readableArrayBuilder.add(str);
            if (m.b(th != null ? th.getClass() : null, SocketTimeoutException.class)) {
                readableArrayBuilder.add(true);
            }
            v vVar = v.f4429a;
            reactApplicationContext.emitDeviceEvent("didCompleteNetworkResponse", writableArrayCreateArray);
        }
    }

    public static final void onRequestSuccess(ReactApplicationContext reactApplicationContext, int i6, String devToolsRequestId, long j6) {
        m.f(devToolsRequestId, "devToolsRequestId");
        if (ReactNativeFeatureFlags.enableNetworkEventReporting()) {
            InspectorNetworkReporter.reportResponseEnd(devToolsRequestId, j6);
        }
        if (reactApplicationContext != null) {
            WritableArray writableArrayCreateArray = Arguments.createArray();
            ReadableArrayBuilder readableArrayBuilder = new ReadableArrayBuilder(writableArrayCreateArray);
            readableArrayBuilder.add(i6);
            readableArrayBuilder.addNull();
            v vVar = v.f4429a;
            reactApplicationContext.emitDeviceEvent("didCompleteNetworkResponse", writableArrayCreateArray);
        }
    }

    public static final void onResponseReceived(ReactApplicationContext reactApplicationContext, int i6, String devToolsRequestId, String str, D response) {
        m.f(devToolsRequestId, "devToolsRequestId");
        m.f(response, "response");
        Map<String, String> mapOkHttpHeadersToMap = INSTANCE.okHttpHeadersToMap(response.i());
        Bundle bundle = new Bundle();
        for (Map.Entry<String, String> entry : mapOkHttpHeadersToMap.entrySet()) {
            bundle.putString(entry.getKey(), entry.getValue());
        }
        if (ReactNativeFeatureFlags.enableNetworkEventReporting()) {
            String str2 = str == null ? PointerEventHelper.POINTER_TYPE_UNKNOWN : str;
            int iH = response.h();
            E eF = response.f();
            InspectorNetworkReporter.reportResponseStart(devToolsRequestId, str2, iH, mapOkHttpHeadersToMap, eF != null ? eF.contentLength() : 0L);
        }
        if (reactApplicationContext != null) {
            WritableArray writableArrayCreateArray = Arguments.createArray();
            writableArrayCreateArray.pushInt(i6);
            writableArrayCreateArray.pushInt(response.h());
            writableArrayCreateArray.pushMap(Arguments.fromBundle(bundle));
            writableArrayCreateArray.pushString(str);
            v vVar = v.f4429a;
            reactApplicationContext.emitDeviceEvent("didReceiveNetworkResponse", writableArrayCreateArray);
        }
    }

    public static final void onDataReceived(ReactApplicationContext reactApplicationContext, int i6, String devToolsRequestId, WritableMap data, byte[] rawData) {
        m.f(devToolsRequestId, "devToolsRequestId");
        m.f(data, "data");
        m.f(rawData, "rawData");
        if (ReactNativeFeatureFlags.enableNetworkEventReporting()) {
            String strEncodeToString = Base64.encodeToString(rawData, 2);
            m.e(strEncodeToString, "encodeToString(...)");
            InspectorNetworkReporter.maybeStoreResponseBody(devToolsRequestId, strEncodeToString, true);
        }
        if (reactApplicationContext != null) {
            WritableArray writableArrayCreateArray = Arguments.createArray();
            writableArrayCreateArray.pushInt(i6);
            writableArrayCreateArray.pushMap(data);
            v vVar = v.f4429a;
            reactApplicationContext.emitDeviceEvent("didReceiveNetworkData", writableArrayCreateArray);
        }
    }

    public static final void onResponseReceived(ReactApplicationContext reactApplicationContext, int i6, String devToolsRequestId, int i7, WritableMap writableMap, String str) {
        m.f(devToolsRequestId, "devToolsRequestId");
        t.a aVar = new t.a();
        if (writableMap != null) {
            ReadableMapKeySetIterator readableMapKeySetIteratorKeySetIterator = writableMap.keySetIterator();
            while (readableMapKeySetIteratorKeySetIterator.hasNextKey()) {
                String strNextKey = readableMapKeySetIteratorKeySetIterator.nextKey();
                String string = writableMap.getString(strNextKey);
                if (string != null) {
                    aVar.a(strNextKey, string);
                }
            }
        }
        onResponseReceived(reactApplicationContext, i6, devToolsRequestId, str, new D.a().p(A.HTTP_1_1).r(new B.a().m(str == null ? PointerEventHelper.POINTER_TYPE_UNKNOWN : str).b()).k(aVar.e()).g(i7).m(PointerEventHelper.POINTER_TYPE_UNKNOWN).c());
    }
}
