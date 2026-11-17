package com.facebook.react.packagerconnection;

import S4.v;
import T4.AbstractC0390o;
import android.os.Handler;
import android.os.Looper;
import android.util.Base64;
import com.facebook.react.uimanager.events.PointerEventHelper;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.E;
import kotlin.jvm.internal.m;
import org.json.JSONObject;
import r0.AbstractC1855a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class FileIoHandler implements Runnable {
    private static final Companion Companion = new Companion(null);
    private static final long FILE_TTL = 30000;
    private static final String TAG;
    private final Map<String, RequestHandler> requestHandlers;
    private int nextHandle = 1;
    private final Handler handler = new Handler(Looper.getMainLooper());
    private final Map<Integer, TtlFileInputStream> openFiles = new LinkedHashMap();

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private static final class TtlFileInputStream {
        private final FileInputStream stream;
        private long ttl = System.currentTimeMillis() + FileIoHandler.FILE_TTL;

        public TtlFileInputStream(String str) {
            this.stream = new FileInputStream(str);
        }

        private final void extendTtl() {
            this.ttl = System.currentTimeMillis() + FileIoHandler.FILE_TTL;
        }

        public final void close() throws IOException {
            this.stream.close();
        }

        public final boolean expiredTtl() {
            return System.currentTimeMillis() >= this.ttl;
        }

        public final String read(int i6) {
            extendTtl();
            byte[] bArr = new byte[i6];
            String strEncodeToString = Base64.encodeToString(bArr, 0, this.stream.read(bArr), 0);
            m.e(strEncodeToString, "encodeToString(...)");
            return strEncodeToString;
        }
    }

    static {
        String simpleName = JSPackagerClient.class.getSimpleName();
        m.e(simpleName, "getSimpleName(...)");
        TAG = simpleName;
    }

    public FileIoHandler() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.requestHandlers = linkedHashMap;
        linkedHashMap.put("fopen", new RequestOnlyHandler() { // from class: com.facebook.react.packagerconnection.FileIoHandler.1
            @Override // com.facebook.react.packagerconnection.RequestOnlyHandler, com.facebook.react.packagerconnection.RequestHandler
            public void onRequest(Object obj, Responder responder) {
                JSONObject jSONObject;
                m.f(responder, "responder");
                Map map = FileIoHandler.this.openFiles;
                FileIoHandler fileIoHandler = FileIoHandler.this;
                synchronized (map) {
                    try {
                        try {
                            jSONObject = (JSONObject) obj;
                        } catch (Exception e6) {
                            responder.error(e6.toString());
                        }
                        if (jSONObject == null) {
                            throw new Exception("params must be an object { mode: string, filename: string }");
                        }
                        String strOptString = jSONObject.optString("mode");
                        if (strOptString == null) {
                            throw new Exception("missing params.mode");
                        }
                        String strOptString2 = jSONObject.optString("filename");
                        if (strOptString2 == null) {
                            throw new Exception("missing params.filename");
                        }
                        if (!m.b(strOptString, "r")) {
                            throw new IllegalArgumentException(("unsupported mode: " + strOptString).toString());
                        }
                        responder.respond(Integer.valueOf(fileIoHandler.addOpenFile(strOptString2)));
                        v vVar = v.f4429a;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        });
        linkedHashMap.put("fclose", new RequestOnlyHandler() { // from class: com.facebook.react.packagerconnection.FileIoHandler.2
            @Override // com.facebook.react.packagerconnection.RequestOnlyHandler, com.facebook.react.packagerconnection.RequestHandler
            public void onRequest(Object obj, Responder responder) {
                m.f(responder, "responder");
                Map map = FileIoHandler.this.openFiles;
                FileIoHandler fileIoHandler = FileIoHandler.this;
                synchronized (map) {
                    try {
                        try {
                        } catch (Exception e6) {
                            responder.error(e6.toString());
                        }
                        if (!(obj instanceof Number)) {
                            throw new Exception("params must be a file handle");
                        }
                        TtlFileInputStream ttlFileInputStream = (TtlFileInputStream) fileIoHandler.openFiles.get(obj);
                        if (ttlFileInputStream == null) {
                            throw new Exception("invalid file handle, it might have timed out");
                        }
                        E.a(fileIoHandler.openFiles).remove(obj);
                        ttlFileInputStream.close();
                        responder.respond(PointerEventHelper.POINTER_TYPE_UNKNOWN);
                        v vVar = v.f4429a;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        });
        linkedHashMap.put("fread", new RequestOnlyHandler() { // from class: com.facebook.react.packagerconnection.FileIoHandler.3
            @Override // com.facebook.react.packagerconnection.RequestOnlyHandler, com.facebook.react.packagerconnection.RequestHandler
            public void onRequest(Object obj, Responder responder) {
                JSONObject jSONObject;
                m.f(responder, "responder");
                Map map = FileIoHandler.this.openFiles;
                FileIoHandler fileIoHandler = FileIoHandler.this;
                synchronized (map) {
                    try {
                        try {
                            jSONObject = (JSONObject) obj;
                        } catch (Exception e6) {
                            responder.error(e6.toString());
                        }
                        if (jSONObject == null) {
                            throw new Exception("params must be an object { file: handle, size: number }");
                        }
                        int iOptInt = jSONObject.optInt("file");
                        if (iOptInt == 0) {
                            throw new Exception("invalid or missing file handle");
                        }
                        int iOptInt2 = jSONObject.optInt("size");
                        if (iOptInt2 == 0) {
                            throw new Exception("invalid or missing read size");
                        }
                        TtlFileInputStream ttlFileInputStream = (TtlFileInputStream) fileIoHandler.openFiles.get(Integer.valueOf(iOptInt));
                        if (ttlFileInputStream == null) {
                            throw new Exception("invalid file handle, it might have timed out");
                        }
                        responder.respond(ttlFileInputStream.read(iOptInt2));
                        v vVar = v.f4429a;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int addOpenFile(String str) {
        int i6 = this.nextHandle;
        this.nextHandle = i6 + 1;
        this.openFiles.put(Integer.valueOf(i6), new TtlFileInputStream(str));
        if (this.openFiles.size() == 1) {
            this.handler.postDelayed(this, FILE_TTL);
        }
        return i6;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean run$lambda$1$lambda$0(Map.Entry entry) {
        m.f(entry, "<destruct>");
        TtlFileInputStream ttlFileInputStream = (TtlFileInputStream) entry.getValue();
        if (!ttlFileInputStream.expiredTtl()) {
            return false;
        }
        try {
            ttlFileInputStream.close();
            return true;
        } catch (IOException e6) {
            AbstractC1855a.n(TAG, "Failed to close expired file", e6);
            return true;
        }
    }

    public final Map<String, RequestHandler> handlers() {
        return this.requestHandlers;
    }

    @Override // java.lang.Runnable
    public void run() {
        synchronized (this.openFiles) {
            try {
                AbstractC0390o.x(this.openFiles.entrySet(), new Function1() { // from class: com.facebook.react.packagerconnection.a
                    @Override // kotlin.jvm.functions.Function1
                    public final Object d(Object obj) {
                        return Boolean.valueOf(FileIoHandler.run$lambda$1$lambda$0((Map.Entry) obj));
                    }
                });
                if (!this.openFiles.isEmpty()) {
                    this.handler.postDelayed(this, FILE_TTL);
                }
                v vVar = v.f4429a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
