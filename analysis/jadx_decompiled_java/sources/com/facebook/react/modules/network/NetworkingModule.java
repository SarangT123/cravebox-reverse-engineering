package com.facebook.react.modules.network;

import H5.C;
import H5.E;
import H5.n;
import H5.t;
import H5.w;
import H5.x;
import H5.y;
import H5.z;
import S4.j;
import S4.v;
import android.content.Context;
import android.net.Uri;
import com.facebook.fbreact.specs.NativeNetworkingAndroidSpec;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableType;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.common.network.OkHttpCallUtil;
import com.facebook.react.module.annotations.ReactModule;
import com.facebook.react.uimanager.events.PointerEventHelper;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.m;
import r0.AbstractC1855a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
@ReactModule(name = "Networking")
/* loaded from: classes.dex */
public final class NetworkingModule extends NativeNetworkingAndroidSpec {
    private static final int CHUNK_TIMEOUT_NS = 100000000;
    private static final String CONTENT_ENCODING_HEADER_NAME = "content-encoding";
    private static final String CONTENT_TYPE_HEADER_NAME = "content-type";
    public static final Companion Companion = new Companion(null);
    private static final int MAX_CHUNK_SIZE_BETWEEN_FLUSHES = 8192;
    public static final String NAME = "Networking";
    private static final String REQUEST_BODY_KEY_BASE64 = "base64";
    private static final String REQUEST_BODY_KEY_FORMDATA = "formData";
    private static final String REQUEST_BODY_KEY_STRING = "string";
    private static final String REQUEST_BODY_KEY_URI = "uri";
    private static final String REQUEST_DATA_KEY_DEVTOOLS_REQUEST_ID = "devToolsRequestId";
    private static final String TAG = "Networking";
    private static final String USER_AGENT_HEADER_NAME = "user-agent";
    private static com.facebook.react.modules.network.CustomClientBuilder customClientBuilder;
    private final z client;
    private final ForwardingCookieHandler cookieHandler;
    private CookieJarContainer cookieJarContainer;
    private final String defaultUserAgent;
    private final List<RequestBodyHandler> requestBodyHandlers;
    private final Set<Integer> requestIds;
    private final List<ResponseHandler> responseHandlers;
    private boolean shuttingDown;
    private final List<UriHandler> uriHandlers;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void applyCustomBuilder(z.a aVar) {
            com.facebook.react.modules.network.CustomClientBuilder customClientBuilder = NetworkingModule.customClientBuilder;
            if (customClientBuilder != null) {
                customClientBuilder.apply(aVar);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean shouldDispatch(long j6, long j7) {
            return j7 + ((long) NetworkingModule.CHUNK_TIMEOUT_NS) < j6;
        }

        public final void setCustomClientBuilder(com.facebook.react.modules.network.CustomClientBuilder customClientBuilder) {
            NetworkingModule.customClientBuilder = customClientBuilder;
        }

        private Companion() {
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public interface CustomClientBuilder extends com.facebook.react.modules.network.CustomClientBuilder {
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public interface RequestBodyHandler {
        boolean supports(ReadableMap readableMap);

        C toRequestBody(ReadableMap readableMap, String str);
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public interface ResponseHandler {
        boolean supports(String str);

        WritableMap toResponseData(byte[] bArr);
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public interface UriHandler {
        j fetch(Uri uri);

        boolean supports(Uri uri, String str);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NetworkingModule(ReactApplicationContext reactContext, String str, z client, List<? extends NetworkInterceptorCreator> list) {
        super(reactContext);
        m.f(reactContext, "reactContext");
        m.f(client, "client");
        this.cookieHandler = new ForwardingCookieHandler();
        this.requestIds = new HashSet();
        this.requestBodyHandlers = new ArrayList();
        this.uriHandlers = new ArrayList();
        this.responseHandlers = new ArrayList();
        if (list != null) {
            z.a aVarH = client.H();
            Iterator<? extends NetworkInterceptorCreator> it = list.iterator();
            while (it.hasNext()) {
                aVarH.a(it.next().create());
            }
            client = aVarH.b();
        }
        this.client = client;
        n nVarC = client.c();
        this.cookieJarContainer = nVarC instanceof CookieJarContainer ? (CookieJarContainer) nVarC : null;
        this.defaultUserAgent = str;
    }

    private final synchronized void addRequest(int i6) {
        this.requestIds.add(Integer.valueOf(i6));
    }

    private final synchronized void cancelAllRequests() {
        try {
            Iterator<Integer> it = this.requestIds.iterator();
            while (it.hasNext()) {
                cancelRequest(it.next().intValue());
            }
            this.requestIds.clear();
        } catch (Throwable th) {
            throw th;
        }
    }

    private final void cancelRequest(int i6) {
        OkHttpCallUtil.cancelTag(this.client, Integer.valueOf(i6));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final y.a constructMultipartBody(ReadableArray readableArray, String str, int i6, String str2) {
        x xVarA;
        ReactApplicationContext reactApplicationContextIfActiveOrWarn = getReactApplicationContextIfActiveOrWarn();
        y.a aVar = new y.a(null, 1, 0 == true ? 1 : 0);
        x xVarA2 = x.f2367g.a(str);
        if (xVarA2 == null) {
            NetworkEventUtil.onRequestError(reactApplicationContextIfActiveOrWarn, i6, str2, "Invalid media type.", null);
            return null;
        }
        aVar.d(xVarA2);
        int size = readableArray.size();
        for (int i7 = 0; i7 < size; i7++) {
            ReadableMap map = readableArray.getMap(i7);
            if (map == null) {
                NetworkEventUtil.onRequestError(reactApplicationContextIfActiveOrWarn, i6, str2, "Unrecognized FormData part.", null);
                return null;
            }
            t tVarExtractHeaders = extractHeaders(map.getArray("headers"), null);
            if (tVarExtractHeaders == null) {
                NetworkEventUtil.onRequestError(reactApplicationContextIfActiveOrWarn, i6, str2, "Missing or invalid header format for FormData part.", null);
                return null;
            }
            String strD = tVarExtractHeaders.d(CONTENT_TYPE_HEADER_NAME);
            if (strD != null) {
                xVarA = x.f2367g.a(strD);
                tVarExtractHeaders = tVarExtractHeaders.i().h(CONTENT_TYPE_HEADER_NAME).e();
            } else {
                xVarA = null;
            }
            if (map.hasKey(REQUEST_BODY_KEY_STRING) && map.getString(REQUEST_BODY_KEY_STRING) != null) {
                String string = map.getString(REQUEST_BODY_KEY_STRING);
                if (string == null) {
                    string = PointerEventHelper.POINTER_TYPE_UNKNOWN;
                }
                aVar.a(tVarExtractHeaders, C.Companion.c(xVarA, string));
            } else if (!map.hasKey(REQUEST_BODY_KEY_URI) || map.getString(REQUEST_BODY_KEY_URI) == null) {
                NetworkEventUtil.onRequestError(reactApplicationContextIfActiveOrWarn, i6, str2, "Unrecognized FormData part.", null);
                v vVar = v.f4429a;
            } else {
                if (xVarA == null) {
                    NetworkEventUtil.onRequestError(reactApplicationContextIfActiveOrWarn, i6, str2, "Binary FormData part needs a content-type header.", null);
                    return null;
                }
                String string2 = map.getString(REQUEST_BODY_KEY_URI);
                if (string2 == null) {
                    NetworkEventUtil.onRequestError(reactApplicationContextIfActiveOrWarn, i6, str2, "Body must have a valid file uri", null);
                    return null;
                }
                ReactApplicationContext reactApplicationContext = getReactApplicationContext();
                m.e(reactApplicationContext, "getReactApplicationContext(...)");
                InputStream fileInputStream = RequestBodyUtil.getFileInputStream(reactApplicationContext, string2);
                if (fileInputStream == null) {
                    NetworkEventUtil.onRequestError(reactApplicationContextIfActiveOrWarn, i6, str2, "Could not retrieve file for uri " + string2, null);
                    return null;
                }
                aVar.a(tVarExtractHeaders, RequestBodyUtil.create(xVarA, fileInputStream));
            }
        }
        return aVar;
    }

    private final t extractHeaders(ReadableArray readableArray, ReadableMap readableMap) {
        String str;
        if (readableArray == null) {
            return null;
        }
        t.a aVar = new t.a();
        int size = readableArray.size();
        for (int i6 = 0; i6 < size; i6++) {
            ReadableArray array = readableArray.getArray(i6);
            if (array != null && array.size() == 2) {
                String string = array.getString(0);
                if (string != null) {
                    string = HeaderUtil.Companion.stripHeaderName(string);
                }
                String string2 = array.getString(1);
                if (string != null && string2 != null) {
                    aVar.d(string, string2);
                }
            }
            return null;
        }
        if (aVar.f(USER_AGENT_HEADER_NAME) == null && (str = this.defaultUserAgent) != null) {
            aVar.a(USER_AGENT_HEADER_NAME, str);
        }
        if (readableMap == null || !readableMap.hasKey(REQUEST_BODY_KEY_STRING)) {
            aVar.h(CONTENT_ENCODING_HEADER_NAME);
        }
        return aVar.e();
    }

    private final String extractOrGenerateDevToolsRequestId(ReadableMap readableMap) {
        String string = (readableMap != null && readableMap.hasKey(REQUEST_DATA_KEY_DEVTOOLS_REQUEST_ID) && readableMap.getType(REQUEST_DATA_KEY_DEVTOOLS_REQUEST_ID) == ReadableType.String) ? readableMap.getString(REQUEST_DATA_KEY_DEVTOOLS_REQUEST_ID) : null;
        if (string != null) {
            return string;
        }
        String string2 = UUID.randomUUID().toString();
        m.e(string2, "toString(...)");
        return string2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void readWithProgress(int i6, String str, E e6) throws IOException {
        long j6;
        Charset charsetC;
        long jContentLength = -1;
        try {
            m.d(e6, "null cannot be cast to non-null type com.facebook.react.modules.network.ProgressResponseBody");
            ProgressResponseBody progressResponseBody = (ProgressResponseBody) e6;
            j6 = progressResponseBody.totalBytesRead();
            try {
                jContentLength = progressResponseBody.contentLength();
            } catch (ClassCastException unused) {
            }
        } catch (ClassCastException unused2) {
            j6 = -1;
        }
        long j7 = jContentLength;
        long j8 = j6;
        if (e6.contentType() == null) {
            charsetC = StandardCharsets.UTF_8;
        } else {
            x xVarContentType = e6.contentType();
            charsetC = xVarContentType != null ? xVarContentType.c(StandardCharsets.UTF_8) : null;
            if (charsetC == null) {
                throw new IllegalStateException(("Null character set for Content-Type: " + e6.contentType()).toString());
            }
        }
        m.c(charsetC);
        ProgressiveStringDecoder progressiveStringDecoder = new ProgressiveStringDecoder(charsetC);
        InputStream inputStreamByteStream = e6.byteStream();
        try {
            byte[] bArr = new byte[MAX_CHUNK_SIZE_BETWEEN_FLUSHES];
            ReactApplicationContext reactApplicationContextIfActiveOrWarn = getReactApplicationContextIfActiveOrWarn();
            while (true) {
                int i7 = inputStreamByteStream.read(bArr);
                if (i7 == -1) {
                    return;
                } else {
                    NetworkEventUtil.onIncrementalDataReceived(reactApplicationContextIfActiveOrWarn, i6, str, progressiveStringDecoder.decodeNext(bArr, i7), j8, j7);
                }
            }
        } finally {
            inputStreamByteStream.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final synchronized void removeRequest(int i6) {
        this.requestIds.remove(Integer.valueOf(i6));
    }

    /* JADX WARN: Removed duplicated region for block: B:122:0x0276  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void sendRequestInternalReal(java.lang.String r23, final java.lang.String r24, final int r25, com.facebook.react.bridge.ReadableArray r26, com.facebook.react.bridge.ReadableMap r27, final java.lang.String r28, final boolean r29, int r30, boolean r31, final java.lang.String r32) {
        /*
            Method dump skipped, instructions count: 690
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.react.modules.network.NetworkingModule.sendRequestInternalReal(java.lang.String, java.lang.String, int, com.facebook.react.bridge.ReadableArray, com.facebook.react.bridge.ReadableMap, java.lang.String, boolean, int, boolean, java.lang.String):void");
    }

    public static final void setCustomClientBuilder(com.facebook.react.modules.network.CustomClientBuilder customClientBuilder2) {
        Companion.setCustomClientBuilder(customClientBuilder2);
    }

    private final C wrapRequestBodyWithProgressEmitter(C c6, final int i6) {
        if (c6 == null) {
            return null;
        }
        final ReactApplicationContext reactApplicationContextIfActiveOrWarn = getReactApplicationContextIfActiveOrWarn();
        return RequestBodyUtil.createProgressRequest(c6, new ProgressListener() { // from class: com.facebook.react.modules.network.NetworkingModule.wrapRequestBodyWithProgressEmitter.1
            private long last = System.nanoTime();

            public final long getLast() {
                return this.last;
            }

            @Override // com.facebook.react.modules.network.ProgressListener
            public void onProgress(long j6, long j7, boolean z6) {
                long jNanoTime = System.nanoTime();
                if (z6 || NetworkingModule.Companion.shouldDispatch(jNanoTime, this.last)) {
                    NetworkEventUtil.onDataSend(reactApplicationContextIfActiveOrWarn, i6, j6, j7);
                    this.last = jNanoTime;
                }
            }

            public final void setLast(long j6) {
                this.last = j6;
            }
        });
    }

    @Override // com.facebook.fbreact.specs.NativeNetworkingAndroidSpec
    public void abortRequest(double d6) {
        int i6 = (int) d6;
        cancelRequest(i6);
        removeRequest(i6);
    }

    public final void addRequestBodyHandler$ReactAndroid_release(RequestBodyHandler handler) {
        m.f(handler, "handler");
        this.requestBodyHandlers.add(handler);
    }

    public final void addResponseHandler$ReactAndroid_release(ResponseHandler handler) {
        m.f(handler, "handler");
        this.responseHandlers.add(handler);
    }

    public final void addUriHandler$ReactAndroid_release(UriHandler handler) {
        m.f(handler, "handler");
        this.uriHandlers.add(handler);
    }

    @Override // com.facebook.fbreact.specs.NativeNetworkingAndroidSpec
    @ReactMethod
    public void clearCookies(Callback callback) {
        m.f(callback, "callback");
        this.cookieHandler.clearCookies(callback);
    }

    @Override // com.facebook.react.bridge.BaseJavaModule, com.facebook.react.bridge.NativeModule, com.facebook.react.turbomodule.core.interfaces.TurboModule
    public void initialize() {
        CookieJarContainer cookieJarContainer = this.cookieJarContainer;
        if (cookieJarContainer != null) {
            cookieJarContainer.setCookieJar(new w(this.cookieHandler));
        }
    }

    @Override // com.facebook.react.bridge.BaseJavaModule, com.facebook.react.bridge.NativeModule
    public void invalidate() {
        this.shuttingDown = true;
        cancelAllRequests();
        this.cookieHandler.destroy();
        CookieJarContainer cookieJarContainer = this.cookieJarContainer;
        if (cookieJarContainer != null) {
            cookieJarContainer.removeCookieJar();
        }
        this.requestBodyHandlers.clear();
        this.responseHandlers.clear();
        this.uriHandlers.clear();
    }

    public final void removeRequestBodyHandler$ReactAndroid_release(RequestBodyHandler handler) {
        m.f(handler, "handler");
        this.requestBodyHandlers.remove(handler);
    }

    public final void removeResponseHandler$ReactAndroid_release(ResponseHandler handler) {
        m.f(handler, "handler");
        this.responseHandlers.remove(handler);
    }

    public final void removeUriHandler$ReactAndroid_release(UriHandler handler) {
        m.f(handler, "handler");
        this.uriHandlers.remove(handler);
    }

    @Override // com.facebook.fbreact.specs.NativeNetworkingAndroidSpec
    public void sendRequest(String method, String url, double d6, ReadableArray readableArray, ReadableMap readableMap, String responseType, boolean z6, double d7, boolean z7) {
        m.f(method, "method");
        m.f(url, "url");
        m.f(responseType, "responseType");
        int i6 = (int) d6;
        int i7 = (int) d7;
        String strExtractOrGenerateDevToolsRequestId = extractOrGenerateDevToolsRequestId(readableMap);
        try {
            sendRequestInternalReal(method, url, i6, readableArray, readableMap, responseType, z6, i7, z7, strExtractOrGenerateDevToolsRequestId);
        } catch (Throwable th) {
            AbstractC1855a.n("Networking", "Failed to send url request: " + url, th);
            NetworkEventUtil.onRequestError(getReactApplicationContextIfActiveOrWarn(), i6, strExtractOrGenerateDevToolsRequestId, th.getMessage(), th);
        }
    }

    public final void sendRequestInternal(String method, String str, int i6, ReadableArray readableArray, ReadableMap readableMap, String responseType, boolean z6, int i7, boolean z7) {
        m.f(method, "method");
        m.f(responseType, "responseType");
        sendRequestInternalReal(method, str, i6, readableArray, readableMap, responseType, z6, i7, z7, extractOrGenerateDevToolsRequestId(readableMap));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public NetworkingModule(ReactApplicationContext context, String str, z client) {
        this(context, str, client, null);
        m.f(context, "context");
        m.f(client, "client");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public NetworkingModule(ReactApplicationContext context) {
        m.f(context, "context");
        Context applicationContext = context.getApplicationContext();
        m.e(applicationContext, "getApplicationContext(...)");
        this(context, null, OkHttpClientProvider.createClient(applicationContext), null);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public NetworkingModule(ReactApplicationContext context, List<? extends NetworkInterceptorCreator> list) {
        m.f(context, "context");
        Context applicationContext = context.getApplicationContext();
        m.e(applicationContext, "getApplicationContext(...)");
        this(context, null, OkHttpClientProvider.createClient(applicationContext), list);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public NetworkingModule(ReactApplicationContext context, String str) {
        m.f(context, "context");
        Context applicationContext = context.getApplicationContext();
        m.e(applicationContext, "getApplicationContext(...)");
        this(context, str, OkHttpClientProvider.createClient(applicationContext), null);
    }

    @Override // com.facebook.fbreact.specs.NativeNetworkingAndroidSpec
    public void addListener(String str) {
    }

    @Override // com.facebook.fbreact.specs.NativeNetworkingAndroidSpec
    public void removeListeners(double d6) {
    }
}
