package com.facebook.react.packagerconnection;

import W5.k;
import android.net.Uri;
import com.facebook.react.devsupport.StackTraceHelper;
import com.facebook.react.modules.systeminfo.AndroidInfoHelpers;
import com.facebook.react.packagerconnection.ReconnectingWebSocket;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.m;
import org.json.JSONException;
import org.json.JSONObject;
import r0.AbstractC1855a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class JSPackagerClient implements ReconnectingWebSocket.MessageCallback {
    private static final Companion Companion = new Companion(null);
    private static final int PROTOCOL_VERSION = 2;
    private static final String TAG;
    private final Map<String, RequestHandler> requestHandlers;
    private final ReconnectingWebSocket webSocket;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private final class ResponderImpl implements Responder {
        private final Object id;
        final /* synthetic */ JSPackagerClient this$0;

        public ResponderImpl(JSPackagerClient jSPackagerClient, Object id) {
            m.f(id, "id");
            this.this$0 = jSPackagerClient;
            this.id = id;
        }

        @Override // com.facebook.react.packagerconnection.Responder
        public void error(Object error) throws JSONException {
            m.f(error, "error");
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("version", 2);
                jSONObject.put(StackTraceHelper.ID_KEY, this.id);
                jSONObject.put("error", error);
                ReconnectingWebSocket reconnectingWebSocket = this.this$0.webSocket;
                String string = jSONObject.toString();
                m.e(string, "toString(...)");
                reconnectingWebSocket.sendMessage(string);
            } catch (Exception e6) {
                AbstractC1855a.n(JSPackagerClient.TAG, "Responding with error failed", e6);
            }
        }

        @Override // com.facebook.react.packagerconnection.Responder
        public void respond(Object result) throws JSONException {
            m.f(result, "result");
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("version", 2);
                jSONObject.put(StackTraceHelper.ID_KEY, this.id);
                jSONObject.put("result", result);
                ReconnectingWebSocket reconnectingWebSocket = this.this$0.webSocket;
                String string = jSONObject.toString();
                m.e(string, "toString(...)");
                reconnectingWebSocket.sendMessage(string);
            } catch (Exception e6) {
                AbstractC1855a.n(JSPackagerClient.TAG, "Responding failed", e6);
            }
        }
    }

    static {
        String simpleName = JSPackagerClient.class.getSimpleName();
        m.e(simpleName, "getSimpleName(...)");
        TAG = simpleName;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public JSPackagerClient(String clientId, PackagerConnectionSettings settings, Map<String, ? extends RequestHandler> requestHandlers) {
        this(clientId, settings, requestHandlers, null, 8, null);
        m.f(clientId, "clientId");
        m.f(settings, "settings");
        m.f(requestHandlers, "requestHandlers");
    }

    private final void abortOnMessage(Object obj, String str) throws JSONException {
        if (obj != null) {
            new ResponderImpl(this, obj).error(str);
        }
        AbstractC1855a.m(TAG, "Handling the message failed with reason: " + str);
    }

    public final void close() {
        this.webSocket.closeQuietly();
    }

    public final void init() {
        this.webSocket.connect();
    }

    @Override // com.facebook.react.packagerconnection.ReconnectingWebSocket.MessageCallback
    public void onMessage(String text) {
        m.f(text, "text");
        try {
            JSONObject jSONObject = new JSONObject(text);
            int iOptInt = jSONObject.optInt("version");
            String strOptString = jSONObject.optString("method");
            Object objOpt = jSONObject.opt(StackTraceHelper.ID_KEY);
            Object objOpt2 = jSONObject.opt("params");
            if (iOptInt != 2) {
                AbstractC1855a.m(TAG, "Message with incompatible or missing version of protocol received: " + iOptInt);
                return;
            }
            if (strOptString == null) {
                abortOnMessage(objOpt, "No method provided");
                return;
            }
            RequestHandler requestHandler = this.requestHandlers.get(strOptString);
            if (requestHandler == null) {
                abortOnMessage(objOpt, "No request handler for method: " + strOptString);
                return;
            }
            if (objOpt == null) {
                requestHandler.onNotification(objOpt2);
            } else {
                requestHandler.onRequest(objOpt2, new ResponderImpl(this, objOpt));
            }
        } catch (Exception e6) {
            AbstractC1855a.n(TAG, "Handling the message failed", e6);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public JSPackagerClient(String clientId, PackagerConnectionSettings settings, Map<String, ? extends RequestHandler> requestHandlers, ReconnectingWebSocket.ConnectionCallback connectionCallback) {
        m.f(clientId, "clientId");
        m.f(settings, "settings");
        m.f(requestHandlers, "requestHandlers");
        this.requestHandlers = requestHandlers;
        String string = new Uri.Builder().scheme("ws").encodedAuthority(settings.getDebugServerHost()).appendPath("message").appendQueryParameter("device", AndroidInfoHelpers.getFriendlyDeviceName()).appendQueryParameter("app", settings.getPackageName()).appendQueryParameter("clientid", clientId).build().toString();
        m.e(string, "toString(...)");
        this.webSocket = new ReconnectingWebSocket(string, this, connectionCallback);
    }

    @Override // com.facebook.react.packagerconnection.ReconnectingWebSocket.MessageCallback
    public void onMessage(k bytes) {
        m.f(bytes, "bytes");
        AbstractC1855a.I(TAG, "Websocket received message with payload of unexpected type binary");
    }

    public /* synthetic */ JSPackagerClient(String str, PackagerConnectionSettings packagerConnectionSettings, Map map, ReconnectingWebSocket.ConnectionCallback connectionCallback, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, packagerConnectionSettings, map, (i6 & 8) != 0 ? null : connectionCallback);
    }
}
