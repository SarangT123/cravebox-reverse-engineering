package com.facebook.react.devsupport;

import H5.B;
import H5.InterfaceC0346e;
import H5.InterfaceC0347f;
import W5.AbstractC0427c;
import W5.C0432h;
import com.facebook.react.common.DebugServerException;
import com.facebook.react.devsupport.MultipartStreamReader;
import com.facebook.react.devsupport.interfaces.DevBundleDownloadListener;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import d5.AbstractC1418b;
import java.io.File;
import java.io.IOException;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import m5.AbstractC1715h;
import org.json.JSONException;
import org.json.JSONObject;
import r0.AbstractC1855a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class BundleDownloader {
    public static final Companion Companion = new Companion(null);
    private static final int FILES_CHANGED_COUNT_NOT_BUILT_BY_BUNDLER = -2;
    private static final String TAG = "BundleDownloader";
    private final H5.z client;
    private InterfaceC0346e downloadBundleFromURLCall;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class BundleInfo {
        public static final Companion Companion = new Companion(null);
        private String _url;
        private int filesChangedCount;

        /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final BundleInfo fromJSONString(String str) {
                if (str == null) {
                    return null;
                }
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    BundleInfo bundleInfo = new BundleInfo();
                    bundleInfo.set_url$ReactAndroid_release(jSONObject.getString("url"));
                    bundleInfo.setFilesChangedCount$ReactAndroid_release(jSONObject.getInt("filesChangedCount"));
                    return bundleInfo;
                } catch (JSONException e6) {
                    AbstractC1855a.n(BundleDownloader.TAG, "Invalid bundle info: ", e6);
                    return null;
                }
            }

            private Companion() {
            }
        }

        public static final BundleInfo fromJSONString(String str) {
            return Companion.fromJSONString(str);
        }

        public final int getFilesChangedCount() {
            return this.filesChangedCount;
        }

        public final String getUrl() {
            String str = this._url;
            return str == null ? "unknown" : str;
        }

        public final String get_url$ReactAndroid_release() {
            return this._url;
        }

        public final void setFilesChangedCount$ReactAndroid_release(int i6) {
            this.filesChangedCount = i6;
        }

        public final void set_url$ReactAndroid_release(String str) {
            this._url = str;
        }

        public final String toJSONString() throws JSONException {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("url", this._url);
                jSONObject.put("filesChangedCount", this.filesChangedCount);
                return jSONObject.toString();
            } catch (JSONException e6) {
                AbstractC1855a.n(BundleDownloader.TAG, "Can't serialize bundle info: ", e6);
                return null;
            }
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void populateBundleInfo(String str, H5.t tVar, BundleInfo bundleInfo) {
            bundleInfo.set_url$ReactAndroid_release(str);
            String strD = tVar.d("X-Metro-Files-Changed-Count");
            if (strD != null) {
                try {
                    bundleInfo.setFilesChangedCount$ReactAndroid_release(Integer.parseInt(strD));
                } catch (NumberFormatException e6) {
                    bundleInfo.setFilesChangedCount$ReactAndroid_release(BundleDownloader.FILES_CHANGED_COUNT_NOT_BUILT_BY_BUNDLER);
                    AbstractC1855a.n(BundleDownloader.TAG, "Can't populate bundle info: ", e6);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean storePlainJSInFile(W5.j jVar, File file) throws IOException {
            W5.C c6 = AbstractC0427c.a().c(file);
            try {
                jVar.K(c6);
                AbstractC1418b.a(c6, null);
                return true;
            } finally {
            }
        }

        private Companion() {
        }
    }

    public BundleDownloader(H5.z client) {
        kotlin.jvm.internal.m.f(client, "client");
        this.client = client;
    }

    public static /* synthetic */ void downloadBundleFromURL$default(BundleDownloader bundleDownloader, DevBundleDownloadListener devBundleDownloadListener, File file, String str, BundleInfo bundleInfo, B.a aVar, int i6, Object obj) {
        if ((i6 & 16) != 0) {
            aVar = new B.a();
        }
        bundleDownloader.downloadBundleFromURL(devBundleDownloadListener, file, str, bundleInfo, aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void processBundleResult(String str, int i6, H5.t tVar, W5.j jVar, File file, BundleInfo bundleInfo, DevBundleDownloadListener devBundleDownloadListener) throws JSONException, IOException {
        if (i6 == 200) {
            if (bundleInfo != null) {
                Companion.populateBundleInfo(str, tVar, bundleInfo);
            }
            File file2 = new File(file.getPath() + ".tmp");
            if (!Companion.storePlainJSInFile(jVar, file2) || file2.renameTo(file)) {
                devBundleDownloadListener.onSuccess();
                return;
            }
            throw new IOException("Couldn't rename " + file2 + " to " + file);
        }
        String strC0 = jVar.c0();
        DebugServerException debugServerException = DebugServerException.Companion.parse(str, strC0);
        if (debugServerException != null) {
            devBundleDownloadListener.onFailure(debugServerException);
            return;
        }
        String str2 = "The development server returned response error code: " + i6 + "\n\nURL: " + str + "\n\nBody:\n" + strC0;
        kotlin.jvm.internal.m.e(str2, "toString(...)");
        devBundleDownloadListener.onFailure(new DebugServerException(str2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void processMultipartResponse(final String str, final H5.D d6, String str2, final File file, final BundleInfo bundleInfo, final DevBundleDownloadListener devBundleDownloadListener) {
        if (d6.f() == null) {
            devBundleDownloadListener.onFailure(new DebugServerException(AbstractC1715h.j("\n                    Error while reading multipart response.\n                    \n                    Response body was empty: " + d6.h() + "\n                    \n                    URL: " + str + "\n                    \n                    \n                    ")));
            return;
        }
        H5.E eF = d6.f();
        W5.j jVarSource = eF != null ? eF.source() : null;
        if (jVarSource == null) {
            throw new IllegalStateException("Required value was null.");
        }
        if (new MultipartStreamReader(jVarSource, str2).readAllParts(new MultipartStreamReader.ChunkListener() { // from class: com.facebook.react.devsupport.BundleDownloader$processMultipartResponse$completed$1
            @Override // com.facebook.react.devsupport.MultipartStreamReader.ChunkListener
            public void onChunkComplete(Map<String, String> headers, C0432h body, boolean z6) throws JSONException, NumberFormatException, IOException {
                kotlin.jvm.internal.m.f(headers, "headers");
                kotlin.jvm.internal.m.f(body, "body");
                if (z6) {
                    int iH = d6.h();
                    if (headers.containsKey("X-Http-Status")) {
                        iH = Integer.parseInt(headers.getOrDefault("X-Http-Status", "0"));
                    }
                    this.processBundleResult(str, iH, H5.t.f2340n.a(headers), body, file, bundleInfo, devBundleDownloadListener);
                    return;
                }
                if (headers.containsKey("Content-Type") && kotlin.jvm.internal.m.b(headers.get("Content-Type"), "application/json")) {
                    try {
                        JSONObject jSONObject = new JSONObject(body.c0());
                        devBundleDownloadListener.onProgress(jSONObject.has("status") ? jSONObject.getString("status") : "Bundling", jSONObject.has("done") ? Integer.valueOf(jSONObject.getInt("done")) : null, jSONObject.has("total") ? Integer.valueOf(jSONObject.getInt("total")) : null);
                    } catch (JSONException e6) {
                        AbstractC1855a.m("ReactNative", "Error parsing progress JSON. " + e6);
                    }
                }
            }

            @Override // com.facebook.react.devsupport.MultipartStreamReader.ChunkListener
            public void onChunkProgress(Map<String, String> headers, long j6, long j7) {
                kotlin.jvm.internal.m.f(headers, "headers");
                if (kotlin.jvm.internal.m.b("application/javascript", headers.get("Content-Type"))) {
                    DevBundleDownloadListener devBundleDownloadListener2 = devBundleDownloadListener;
                    long j8 = IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET;
                    devBundleDownloadListener2.onProgress("Downloading", Integer.valueOf((int) (j6 / j8)), Integer.valueOf((int) (j7 / j8)));
                }
            }
        })) {
            return;
        }
        devBundleDownloadListener.onFailure(new DebugServerException(AbstractC1715h.j("\n                    Error while reading multipart response.\n                    \n                    Response code: " + d6.h() + "\n                    \n                    URL: " + str + "\n                    \n                    \n                    ")));
    }

    public final void downloadBundleFromURL(DevBundleDownloadListener callback, File outputFile, String str, BundleInfo bundleInfo) {
        kotlin.jvm.internal.m.f(callback, "callback");
        kotlin.jvm.internal.m.f(outputFile, "outputFile");
        downloadBundleFromURL$default(this, callback, outputFile, str, bundleInfo, null, 16, null);
    }

    public final void downloadBundleFromURL(final DevBundleDownloadListener callback, final File outputFile, String str, final BundleInfo bundleInfo, B.a requestBuilder) {
        kotlin.jvm.internal.m.f(callback, "callback");
        kotlin.jvm.internal.m.f(outputFile, "outputFile");
        kotlin.jvm.internal.m.f(requestBuilder, "requestBuilder");
        if (str == null) {
            throw new IllegalStateException("Required value was null.");
        }
        InterfaceC0346e interfaceC0346eA = this.client.a(requestBuilder.m(str).a("Accept", "multipart/mixed").b());
        this.downloadBundleFromURLCall = interfaceC0346eA;
        if (interfaceC0346eA == null) {
            throw new IllegalStateException("Required value was null.");
        }
        interfaceC0346eA.i(new InterfaceC0347f() { // from class: com.facebook.react.devsupport.BundleDownloader.downloadBundleFromURL.1
            @Override // H5.InterfaceC0347f
            public void onFailure(InterfaceC0346e call, IOException e6) {
                InterfaceC0346e interfaceC0346e;
                kotlin.jvm.internal.m.f(call, "call");
                kotlin.jvm.internal.m.f(e6, "e");
                if (BundleDownloader.this.downloadBundleFromURLCall == null || ((interfaceC0346e = BundleDownloader.this.downloadBundleFromURLCall) != null && interfaceC0346e.t())) {
                    BundleDownloader.this.downloadBundleFromURLCall = null;
                    return;
                }
                BundleDownloader.this.downloadBundleFromURLCall = null;
                String string = call.f().d().toString();
                callback.onFailure(DebugServerException.Companion.makeGeneric(string, "Could not connect to development server.", "URL: " + string, e6));
            }

            /* JADX WARN: Code restructure failed: missing block: B:9:0x0024, code lost:
            
                if (r11.t() == true) goto L10;
             */
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r11v15, types: [H5.D] */
            /* JADX WARN: Type inference failed for: r11v17 */
            /* JADX WARN: Type inference failed for: r11v2 */
            /* JADX WARN: Type inference failed for: r11v4 */
            /* JADX WARN: Type inference failed for: r11v5, types: [H5.e] */
            /* JADX WARN: Type inference failed for: r11v6 */
            @Override // H5.InterfaceC0347f
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public void onResponse(H5.InterfaceC0346e r11, H5.D r12) throws java.io.IOException {
                /*
                    r10 = this;
                    java.lang.String r0 = "call"
                    kotlin.jvm.internal.m.f(r11, r0)
                    java.lang.String r11 = "response"
                    kotlin.jvm.internal.m.f(r12, r11)
                    com.facebook.react.devsupport.BundleDownloader r0 = com.facebook.react.devsupport.BundleDownloader.this
                    java.io.File r4 = r3
                    com.facebook.react.devsupport.BundleDownloader$BundleInfo r5 = r4
                    com.facebook.react.devsupport.interfaces.DevBundleDownloadListener r6 = r2
                    H5.e r11 = com.facebook.react.devsupport.BundleDownloader.access$getDownloadBundleFromURLCall$p(r0)     // Catch: java.lang.Throwable -> L79
                    r8 = 0
                    if (r11 == 0) goto L26
                    H5.e r11 = com.facebook.react.devsupport.BundleDownloader.access$getDownloadBundleFromURLCall$p(r0)     // Catch: java.lang.Throwable -> L79
                    r1 = 1
                    if (r11 == 0) goto L30
                    boolean r11 = r11.t()     // Catch: java.lang.Throwable -> L29
                    if (r11 != r1) goto L30
                L26:
                    r11 = r12
                    goto Lad
                L29:
                    r0 = move-exception
                    r11 = r0
                    r9 = r12
                    r12 = r11
                    r11 = r9
                    goto Lb4
                L30:
                    com.facebook.react.devsupport.BundleDownloader.access$setDownloadBundleFromURLCall$p(r0, r8)     // Catch: java.lang.Throwable -> L79
                    H5.B r11 = r12.k()     // Catch: java.lang.Throwable -> L79
                    H5.u r11 = r11.d()     // Catch: java.lang.Throwable -> L79
                    java.lang.String r11 = r11.toString()     // Catch: java.lang.Throwable -> L79
                    java.lang.String r2 = "content-type"
                    r3 = 2
                    java.lang.String r2 = H5.D.W(r12, r2, r8, r3, r8)     // Catch: java.lang.Throwable -> L79
                    if (r2 != 0) goto L4a
                    java.lang.String r2 = ""
                L4a:
                    java.lang.String r3 = "multipart/mixed;.*boundary=\"([^\"]+)\""
                    java.util.regex.Pattern r3 = java.util.regex.Pattern.compile(r3)     // Catch: java.lang.Throwable -> L79
                    java.util.regex.Matcher r3 = r3.matcher(r2)     // Catch: java.lang.Throwable -> L79
                    int r2 = r2.length()     // Catch: java.lang.Throwable -> L79
                    if (r2 <= 0) goto L7c
                    boolean r2 = r3.find()     // Catch: java.lang.Throwable -> L79
                    if (r2 == 0) goto L7c
                    java.lang.String r1 = r3.group(r1)     // Catch: java.lang.Throwable -> L79
                    java.lang.Object r1 = p1.AbstractC1798a.c(r1)     // Catch: java.lang.Throwable -> L79
                    r3 = r1
                    java.lang.String r3 = (java.lang.String) r3     // Catch: java.lang.Throwable -> L79
                    kotlin.jvm.internal.m.c(r3)     // Catch: java.lang.Throwable -> L79
                    r1 = r11
                    r2 = r12
                    com.facebook.react.devsupport.BundleDownloader.access$processMultipartResponse(r0, r1, r2, r3, r4, r5, r6)     // Catch: java.lang.Throwable -> L75
                    r11 = r2
                    goto L9f
                L75:
                    r0 = move-exception
                    r11 = r2
                L77:
                    r12 = r0
                    goto Lb4
                L79:
                    r0 = move-exception
                    r11 = r12
                    goto L77
                L7c:
                    r1 = r11
                    r11 = r12
                    H5.E r12 = r11.f()     // Catch: java.lang.Throwable -> La5
                    if (r12 == 0) goto L9a
                    int r2 = r11.h()     // Catch: java.lang.Throwable -> L97
                    H5.t r3 = r11.i()     // Catch: java.lang.Throwable -> L97
                    r7 = r6
                    r6 = r5
                    r5 = r4
                    W5.j r4 = r12.source()     // Catch: java.lang.Throwable -> L97
                    com.facebook.react.devsupport.BundleDownloader.access$processBundleResult(r0, r1, r2, r3, r4, r5, r6, r7)     // Catch: java.lang.Throwable -> L97
                    goto L9a
                L97:
                    r0 = move-exception
                    r1 = r0
                    goto La7
                L9a:
                    S4.v r0 = S4.v.f4429a     // Catch: java.lang.Throwable -> L97
                    d5.AbstractC1418b.a(r12, r8)     // Catch: java.lang.Throwable -> La5
                L9f:
                    S4.v r12 = S4.v.f4429a     // Catch: java.lang.Throwable -> La5
                    d5.AbstractC1418b.a(r11, r8)
                    return
                La5:
                    r0 = move-exception
                    goto L77
                La7:
                    throw r1     // Catch: java.lang.Throwable -> La8
                La8:
                    r0 = move-exception
                    d5.AbstractC1418b.a(r12, r1)     // Catch: java.lang.Throwable -> La5
                    throw r0     // Catch: java.lang.Throwable -> La5
                Lad:
                    com.facebook.react.devsupport.BundleDownloader.access$setDownloadBundleFromURLCall$p(r0, r8)     // Catch: java.lang.Throwable -> La5
                    d5.AbstractC1418b.a(r11, r8)
                    return
                Lb4:
                    throw r12     // Catch: java.lang.Throwable -> Lb5
                Lb5:
                    r0 = move-exception
                    d5.AbstractC1418b.a(r11, r12)
                    throw r0
                */
                throw new UnsupportedOperationException("Method not decompiled: com.facebook.react.devsupport.BundleDownloader.AnonymousClass1.onResponse(H5.e, H5.D):void");
            }
        });
    }
}
