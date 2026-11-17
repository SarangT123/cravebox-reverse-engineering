package com.facebook.react.packagerconnection;

import H5.B;
import H5.D;
import H5.H;
import H5.I;
import H5.z;
import W5.k;
import android.os.Handler;
import android.os.Looper;
import com.facebook.react.views.progressbar.ProgressBarContainerView;
import java.nio.channels.ClosedChannelException;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.m;
import r0.AbstractC1855a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class ReconnectingWebSocket extends I {
    private static final Companion Companion = new Companion(null);
    private static final long RECONNECT_DELAY_MS = 2000;
    private static final String TAG;
    private boolean closed;
    private final ConnectionCallback connectionCallback;
    private final Handler handler;
    private MessageCallback messageCallback;
    private final z okHttpClient;
    private boolean suppressConnectionErrors;
    private final String url;
    private H webSocket;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public interface ConnectionCallback {
        void onConnected();

        void onDisconnected();
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public interface MessageCallback {
        void onMessage(k kVar);

        void onMessage(String str);
    }

    static {
        String simpleName = ReconnectingWebSocket.class.getSimpleName();
        m.e(simpleName, "getSimpleName(...)");
        TAG = simpleName;
    }

    public ReconnectingWebSocket(String url, MessageCallback messageCallback, ConnectionCallback connectionCallback) {
        m.f(url, "url");
        this.url = url;
        this.messageCallback = messageCallback;
        this.connectionCallback = connectionCallback;
        this.handler = new Handler(Looper.getMainLooper());
        z.a aVar = new z.a();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        this.okHttpClient = aVar.e(10L, timeUnit).N(10L, timeUnit).M(0L, TimeUnit.MINUTES).b();
    }

    private final void abort(String str, Throwable th) {
        AbstractC1855a.n(TAG, "Error occurred, shutting down websocket connection: " + str, th);
        closeWebSocketQuietly();
    }

    private final void closeWebSocketQuietly() {
        try {
            H h6 = this.webSocket;
            if (h6 != null) {
                h6.c(ProgressBarContainerView.MAX_PROGRESS, "End of session");
            }
        } catch (Exception unused) {
        }
        this.webSocket = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final synchronized void delayedReconnect() {
        if (!this.closed) {
            connect();
        }
    }

    private final void reconnect() {
        if (this.closed) {
            throw new IllegalStateException("Can't reconnect closed client");
        }
        if (!this.suppressConnectionErrors) {
            AbstractC1855a.I(TAG, "Couldn't connect to \"" + this.url + "\", will silently retry");
            this.suppressConnectionErrors = true;
        }
        this.handler.postDelayed(new Runnable() { // from class: com.facebook.react.packagerconnection.c
            @Override // java.lang.Runnable
            public final void run() {
                this.f10832m.delayedReconnect();
            }
        }, RECONNECT_DELAY_MS);
    }

    public final void closeQuietly() {
        this.closed = true;
        closeWebSocketQuietly();
        this.messageCallback = null;
        ConnectionCallback connectionCallback = this.connectionCallback;
        if (connectionCallback != null) {
            connectionCallback.onDisconnected();
        }
    }

    public final void connect() {
        if (this.closed) {
            throw new IllegalStateException("Can't connect closed client");
        }
        this.okHttpClient.I(new B.a().m(this.url).b(), this);
    }

    @Override // H5.I
    public synchronized void onClosed(H webSocket, int i6, String reason) {
        try {
            m.f(webSocket, "webSocket");
            m.f(reason, "reason");
            this.webSocket = null;
            if (!this.closed) {
                ConnectionCallback connectionCallback = this.connectionCallback;
                if (connectionCallback != null) {
                    connectionCallback.onDisconnected();
                }
                reconnect();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // H5.I
    public synchronized void onFailure(H webSocket, Throwable t6, D d6) {
        try {
            m.f(webSocket, "webSocket");
            m.f(t6, "t");
            if (this.webSocket != null) {
                abort("Websocket exception", t6);
            }
            if (!this.closed) {
                ConnectionCallback connectionCallback = this.connectionCallback;
                if (connectionCallback != null) {
                    connectionCallback.onDisconnected();
                }
                reconnect();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // H5.I
    public synchronized void onMessage(H webSocket, String text) {
        m.f(webSocket, "webSocket");
        m.f(text, "text");
        MessageCallback messageCallback = this.messageCallback;
        if (messageCallback != null) {
            messageCallback.onMessage(text);
        }
    }

    @Override // H5.I
    public synchronized void onOpen(H webSocket, D response) {
        m.f(webSocket, "webSocket");
        m.f(response, "response");
        this.webSocket = webSocket;
        this.suppressConnectionErrors = false;
        ConnectionCallback connectionCallback = this.connectionCallback;
        if (connectionCallback != null) {
            connectionCallback.onConnected();
        }
    }

    public final synchronized void sendMessage(String message) {
        m.f(message, "message");
        H h6 = this.webSocket;
        if (h6 == null) {
            throw new ClosedChannelException();
        }
        h6.send(message);
    }

    @Override // H5.I
    public synchronized void onMessage(H webSocket, k bytes) {
        m.f(webSocket, "webSocket");
        m.f(bytes, "bytes");
        MessageCallback messageCallback = this.messageCallback;
        if (messageCallback != null) {
            messageCallback.onMessage(bytes);
        }
    }

    public final synchronized void sendMessage(k message) {
        m.f(message, "message");
        H h6 = this.webSocket;
        if (h6 == null) {
            throw new ClosedChannelException();
        }
        h6.f(message);
    }
}
