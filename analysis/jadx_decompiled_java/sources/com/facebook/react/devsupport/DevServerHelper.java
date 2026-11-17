package com.facebook.react.devsupport;

import H5.B;
import H5.InterfaceC0346e;
import H5.InterfaceC0347f;
import H5.z;
import W5.AbstractC0427c;
import W5.C0426b;
import android.annotation.SuppressLint;
import android.content.Context;
import android.net.Uri;
import android.os.AsyncTask;
import android.provider.Settings;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.devsupport.BundleDownloader;
import com.facebook.react.devsupport.interfaces.DevBundleDownloadListener;
import com.facebook.react.devsupport.interfaces.PackagerStatusCallback;
import com.facebook.react.modules.debug.interfaces.DeveloperSettings;
import com.facebook.react.modules.systeminfo.AndroidInfoHelpers;
import com.facebook.react.packagerconnection.FileIoHandler;
import com.facebook.react.packagerconnection.JSPackagerClient;
import com.facebook.react.packagerconnection.NotificationOnlyHandler;
import com.facebook.react.packagerconnection.PackagerConnectionSettings;
import com.facebook.react.packagerconnection.ReconnectingWebSocket;
import com.facebook.react.packagerconnection.RequestHandler;
import com.facebook.react.uimanager.events.PointerEventHelper;
import com.facebook.react.util.RNLog;
import d5.AbstractC1418b;
import java.io.File;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;
import m5.AbstractC1715h;
import r0.AbstractC1855a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
@SuppressLint({"StaticFieldLeak"})
/* loaded from: classes.dex */
public class DevServerHelper {
    private static final Companion Companion = new Companion(null);
    private static final String DEBUGGER_MSG_DISABLE = "{ \"id\":1,\"method\":\"Debugger.disable\" }";
    private static final int HTTP_CONNECT_TIMEOUT_MS = 5000;
    private final Context applicationContext;
    private final BundleDownloader bundleDownloader;
    private final H5.z client;
    private IInspectorPackagerConnection inspectorPackagerConnection;
    private final String packageName;
    private JSPackagerClient packagerClient;
    private final PackagerConnectionSettings packagerConnectionSettings;
    private final PackagerStatusCheck packagerStatusCheck;
    private final DeveloperSettings settings;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private static final class BundleType {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ BundleType[] $VALUES;
        public static final BundleType BUNDLE = new BundleType("BUNDLE", 0, "bundle");
        public static final BundleType MAP = new BundleType("MAP", 1, "map");
        private final String typeID;

        private static final /* synthetic */ BundleType[] $values() {
            return new BundleType[]{BUNDLE, MAP};
        }

        static {
            BundleType[] bundleTypeArr$values = $values();
            $VALUES = bundleTypeArr$values;
            $ENTRIES = Z4.a.a(bundleTypeArr$values);
        }

        private BundleType(String str, int i6, String str2) {
            this.typeID = str2;
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static BundleType valueOf(String str) {
            return (BundleType) Enum.valueOf(BundleType.class, str);
        }

        public static BundleType[] values() {
            return (BundleType[]) $VALUES.clone();
        }

        public final String getTypeID() {
            return this.typeID;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String createResourceURL(String str, String str2) {
            if (AbstractC1715h.H(str2, "/", false, 2, null)) {
                AbstractC1855a.I("ReactNative", "Resource path should not begin with `/`, removing it.");
                str2 = str2.substring(1);
                kotlin.jvm.internal.m.e(str2, "substring(...)");
            }
            kotlin.jvm.internal.D d6 = kotlin.jvm.internal.D.f16155a;
            String str3 = String.format(Locale.US, "http://%s/%s", Arrays.copyOf(new Object[]{str, str2}, 2));
            kotlin.jvm.internal.m.e(str3, "format(...)");
            return str3;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String getSHA256(String str) throws NoSuchAlgorithmException {
            try {
                MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
                messageDigest.reset();
                try {
                    Charset charsetForName = Charset.forName("UTF-8");
                    kotlin.jvm.internal.m.e(charsetForName, "forName(...)");
                    byte[] bytes = str.getBytes(charsetForName);
                    kotlin.jvm.internal.m.e(bytes, "getBytes(...)");
                    byte[] bArrDigest = messageDigest.digest(bytes);
                    kotlin.jvm.internal.D d6 = kotlin.jvm.internal.D.f16155a;
                    String str2 = String.format("%02x%02x%02x%02x%02x%02x%02x%02x%02x%02x%02x%02x%02x%02x%02x%02x%02x%02x%02x%02x", Arrays.copyOf(new Object[]{Byte.valueOf(bArrDigest[0]), Byte.valueOf(bArrDigest[1]), Byte.valueOf(bArrDigest[2]), Byte.valueOf(bArrDigest[3]), Byte.valueOf(bArrDigest[4]), Byte.valueOf(bArrDigest[5]), Byte.valueOf(bArrDigest[6]), Byte.valueOf(bArrDigest[7]), Byte.valueOf(bArrDigest[8]), Byte.valueOf(bArrDigest[9]), Byte.valueOf(bArrDigest[10]), Byte.valueOf(bArrDigest[11]), Byte.valueOf(bArrDigest[12]), Byte.valueOf(bArrDigest[13]), Byte.valueOf(bArrDigest[14]), Byte.valueOf(bArrDigest[15]), Byte.valueOf(bArrDigest[16]), Byte.valueOf(bArrDigest[17]), Byte.valueOf(bArrDigest[18]), Byte.valueOf(bArrDigest[19])}, 20));
                    kotlin.jvm.internal.m.e(str2, "format(...)");
                    return str2;
                } catch (UnsupportedEncodingException e6) {
                    throw new AssertionError("This environment doesn't support UTF-8 encoding", e6);
                }
            } catch (NoSuchAlgorithmException e7) {
                throw new AssertionError("Could not get standard SHA-256 algorithm", e7);
            }
        }

        private Companion() {
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public interface PackagerCommandListener {
        Map<String, RequestHandler> customCommandHandlers();

        void onPackagerConnected();

        void onPackagerDevMenuCommand();

        void onPackagerDisconnected();

        void onPackagerReloadCommand();
    }

    public DevServerHelper(DeveloperSettings settings, Context applicationContext, PackagerConnectionSettings packagerConnectionSettings) {
        kotlin.jvm.internal.m.f(settings, "settings");
        kotlin.jvm.internal.m.f(applicationContext, "applicationContext");
        kotlin.jvm.internal.m.f(packagerConnectionSettings, "packagerConnectionSettings");
        this.settings = settings;
        this.applicationContext = applicationContext;
        this.packagerConnectionSettings = packagerConnectionSettings;
        z.a aVar = new z.a();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        H5.z zVarB = aVar.e(5000L, timeUnit).M(0L, timeUnit).N(0L, timeUnit).b();
        this.client = zVarB;
        this.bundleDownloader = new BundleDownloader(zVarB);
        this.packagerStatusCheck = new PackagerStatusCheck(zVarB);
        String packageName = applicationContext.getPackageName();
        kotlin.jvm.internal.m.e(packageName, "getPackageName(...)");
        this.packageName = packageName;
    }

    private final String createBundleURL(String str, BundleType bundleType, String str2, boolean z6, boolean z7) {
        boolean devMode = getDevMode();
        StringBuilder sb = new StringBuilder();
        PackagerConnectionSettings packagerConnectionSettings = this.packagerConnectionSettings;
        for (Map.Entry<String, String> entry : packagerConnectionSettings.updatePackagerOptions(packagerConnectionSettings.getAdditionalOptionsForPackager()).entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            if (value.length() != 0) {
                sb.append("&" + key + "=" + Uri.encode(value));
            }
        }
        kotlin.jvm.internal.D d6 = kotlin.jvm.internal.D.f16155a;
        String str3 = String.format(Locale.US, "http://%s/%s.%s?platform=android&dev=%s&lazy=%s&minify=%s&app=%s&modulesOnly=%s&runModule=%s", Arrays.copyOf(new Object[]{str2, str, bundleType.getTypeID(), Boolean.valueOf(devMode), Boolean.valueOf(devMode), Boolean.valueOf(getJSMinifyMode()), this.packageName, z6 ? "true" : "false", z7 ? "true" : "false"}, 9));
        kotlin.jvm.internal.m.e(str3, "format(...)");
        return str3 + (InspectorFlags.getFuseboxEnabled() ? "&excludeSource=true&sourcePaths=url-server" : PointerEventHelper.POINTER_TYPE_UNKNOWN) + ((Object) sb);
    }

    static /* synthetic */ String createBundleURL$default(DevServerHelper devServerHelper, String str, BundleType bundleType, String str2, boolean z6, boolean z7, int i6, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createBundleURL");
        }
        if ((i6 & 4) != 0) {
            str2 = devServerHelper.packagerConnectionSettings.getDebugServerHost();
        }
        String str3 = str2;
        if ((i6 & 8) != 0) {
            z6 = false;
        }
        boolean z8 = z6;
        if ((i6 & 16) != 0) {
            z7 = true;
        }
        return devServerHelper.createBundleURL(str, bundleType, str3, z8, z7);
    }

    private final String createSplitBundleURL(String str, String str2) {
        return createBundleURL(str, BundleType.BUNDLE, str2, true, false);
    }

    public static /* synthetic */ void downloadBundleFromURL$default(DevServerHelper devServerHelper, DevBundleDownloadListener devBundleDownloadListener, File file, String str, BundleDownloader.BundleInfo bundleInfo, B.a aVar, int i6, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: downloadBundleFromURL");
        }
        if ((i6 & 16) != 0) {
            aVar = new B.a();
        }
        devServerHelper.downloadBundleFromURL(devBundleDownloadListener, file, str, bundleInfo, aVar);
    }

    private final boolean getDevMode() {
        return this.settings.isJSDevModeEnabled();
    }

    private final String getInspectorDeviceId() {
        String str = this.packageName;
        String string = Settings.Secure.getString(this.applicationContext.getContentResolver(), "android_id");
        kotlin.jvm.internal.D d6 = kotlin.jvm.internal.D.f16155a;
        String str2 = String.format(Locale.US, "android-%s-%s-%s", Arrays.copyOf(new Object[]{str, string, InspectorFlags.getFuseboxEnabled() ? "fusebox" : "legacy"}, 3));
        kotlin.jvm.internal.m.e(str2, "format(...)");
        return Companion.getSHA256(str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getInspectorDeviceUrl() {
        kotlin.jvm.internal.D d6 = kotlin.jvm.internal.D.f16155a;
        String str = String.format(Locale.US, "http://%s/inspector/device?name=%s&app=%s&device=%s&profiling=%b", Arrays.copyOf(new Object[]{this.packagerConnectionSettings.getDebugServerHost(), Uri.encode(AndroidInfoHelpers.getFriendlyDeviceName()), Uri.encode(this.packageName), Uri.encode(getInspectorDeviceId()), Boolean.valueOf(InspectorFlags.getIsProfilingBuild())}, 5));
        kotlin.jvm.internal.m.e(str, "format(...)");
        return str;
    }

    private final boolean getJSMinifyMode() {
        return this.settings.isJSMinifyEnabled();
    }

    public final void closeInspectorConnection() {
        new AsyncTask<Void, Void, Void>() { // from class: com.facebook.react.devsupport.DevServerHelper.closeInspectorConnection.1
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // android.os.AsyncTask
            public Void doInBackground(Void... params) {
                kotlin.jvm.internal.m.f(params, "params");
                IInspectorPackagerConnection iInspectorPackagerConnection = DevServerHelper.this.inspectorPackagerConnection;
                if (iInspectorPackagerConnection != null) {
                    iInspectorPackagerConnection.closeQuietly();
                }
                DevServerHelper.this.inspectorPackagerConnection = null;
                return null;
            }
        }.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
    }

    public final void closePackagerConnection() {
        new AsyncTask<Void, Void, Void>() { // from class: com.facebook.react.devsupport.DevServerHelper.closePackagerConnection.1
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // android.os.AsyncTask
            public Void doInBackground(Void... params) {
                kotlin.jvm.internal.m.f(params, "params");
                JSPackagerClient jSPackagerClient = DevServerHelper.this.packagerClient;
                if (jSPackagerClient != null) {
                    jSPackagerClient.close();
                }
                DevServerHelper.this.packagerClient = null;
                return null;
            }
        }.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
    }

    public final void disableDebugger() {
        IInspectorPackagerConnection iInspectorPackagerConnection = this.inspectorPackagerConnection;
        if (iInspectorPackagerConnection != null) {
            iInspectorPackagerConnection.sendEventToAllConnections(DEBUGGER_MSG_DISABLE);
        }
    }

    public final void downloadBundleFromURL(DevBundleDownloadListener callback, File outputFile, String str, BundleDownloader.BundleInfo bundleInfo) {
        kotlin.jvm.internal.m.f(callback, "callback");
        kotlin.jvm.internal.m.f(outputFile, "outputFile");
        downloadBundleFromURL$default(this, callback, outputFile, str, bundleInfo, null, 16, null);
    }

    public final File downloadBundleResourceFromUrlSync(String resourcePath, File outputFile) {
        kotlin.jvm.internal.m.f(resourcePath, "resourcePath");
        kotlin.jvm.internal.m.f(outputFile, "outputFile");
        try {
            H5.D dExecute = this.client.a(new B.a().m(Companion.createResourceURL(this.packagerConnectionSettings.getDebugServerHost(), resourcePath)).b()).execute();
            try {
                if (dExecute.Z() && dExecute.f() != null) {
                    W5.C c6 = AbstractC0427c.a().c(outputFile);
                    try {
                        C0426b c0426bA = AbstractC0427c.a();
                        H5.E eF = dExecute.f();
                        W5.j jVarSource = eF != null ? eF.source() : null;
                        kotlin.jvm.internal.m.c(jVarSource);
                        c0426bA.b(jVarSource).K(c6);
                        AbstractC1418b.a(c6, null);
                        AbstractC1418b.a(dExecute, null);
                        return outputFile;
                    } finally {
                    }
                }
                AbstractC1418b.a(dExecute, null);
                return null;
            } finally {
            }
        } catch (Exception e6) {
            AbstractC1855a.o("ReactNative", "Failed to fetch resource synchronously - resourcePath: \"%s\", outputFile: \"%s\"", resourcePath, outputFile.getAbsolutePath(), e6);
            return null;
        }
    }

    public String getDevServerBundleURL(String jsModulePath) {
        kotlin.jvm.internal.m.f(jsModulePath, "jsModulePath");
        return createBundleURL$default(this, jsModulePath, BundleType.BUNDLE, this.packagerConnectionSettings.getDebugServerHost(), false, false, 24, null);
    }

    public String getDevServerSplitBundleURL(String jsModulePath) {
        kotlin.jvm.internal.m.f(jsModulePath, "jsModulePath");
        return createSplitBundleURL(jsModulePath, this.packagerConnectionSettings.getDebugServerHost());
    }

    public String getSourceMapUrl(String mainModuleName) {
        kotlin.jvm.internal.m.f(mainModuleName, "mainModuleName");
        return createBundleURL$default(this, mainModuleName, BundleType.MAP, null, false, false, 28, null);
    }

    public String getSourceUrl(String mainModuleName) {
        kotlin.jvm.internal.m.f(mainModuleName, "mainModuleName");
        return createBundleURL$default(this, mainModuleName, BundleType.BUNDLE, null, false, false, 28, null);
    }

    public final String getWebsocketProxyURL() {
        return "ws://" + this.packagerConnectionSettings.getDebugServerHost() + "/debugger-proxy?role=client";
    }

    public void isPackagerRunning(PackagerStatusCallback callback) {
        kotlin.jvm.internal.m.f(callback, "callback");
        this.packagerStatusCheck.run(this.packagerConnectionSettings.getDebugServerHost(), callback);
    }

    public final void openDebugger(final ReactContext reactContext, final String str, String str2) {
        StringBuilder sb = new StringBuilder();
        kotlin.jvm.internal.D d6 = kotlin.jvm.internal.D.f16155a;
        String str3 = String.format(Locale.US, "http://%s/open-debugger?device=%s", Arrays.copyOf(new Object[]{this.packagerConnectionSettings.getDebugServerHost(), Uri.encode(getInspectorDeviceId())}, 2));
        kotlin.jvm.internal.m.e(str3, "format(...)");
        sb.append(str3);
        if (str2 != null) {
            sb.append("&panel=" + Uri.encode(str2));
        }
        B.a aVar = new B.a();
        String string = sb.toString();
        kotlin.jvm.internal.m.e(string, "toString(...)");
        this.client.a(aVar.m(string).g("POST", H5.C.Companion.c(null, PointerEventHelper.POINTER_TYPE_UNKNOWN)).b()).i(new InterfaceC0347f() { // from class: com.facebook.react.devsupport.DevServerHelper.openDebugger.1
            @Override // H5.InterfaceC0347f
            public void onFailure(InterfaceC0346e call, IOException e6) {
                kotlin.jvm.internal.m.f(call, "call");
                kotlin.jvm.internal.m.f(e6, "e");
                ReactContext reactContext2 = reactContext;
                String str4 = str;
                if (str4 == null) {
                    str4 = "openDebugger error";
                }
                RNLog.w(reactContext2, str4);
            }

            @Override // H5.InterfaceC0347f
            public void onResponse(InterfaceC0346e call, H5.D response) {
                kotlin.jvm.internal.m.f(call, "call");
                kotlin.jvm.internal.m.f(response, "response");
            }
        });
    }

    public final void openInspectorConnection() {
        if (this.inspectorPackagerConnection != null) {
            AbstractC1855a.I("ReactNative", "Inspector connection already open, nooping.");
        } else {
            new AsyncTask<Void, Void, Void>() { // from class: com.facebook.react.devsupport.DevServerHelper.openInspectorConnection.1
                /* JADX INFO: Access modifiers changed from: protected */
                @Override // android.os.AsyncTask
                public Void doInBackground(Void... params) {
                    kotlin.jvm.internal.m.f(params, "params");
                    String str = AndroidInfoHelpers.getInspectorHostMetadata(DevServerHelper.this.applicationContext).get("deviceName");
                    if (str == null) {
                        AbstractC1855a.I("ReactNative", "Could not get device name from Inspector Host Metadata.");
                        return null;
                    }
                    DevServerHelper devServerHelper = DevServerHelper.this;
                    CxxInspectorPackagerConnection cxxInspectorPackagerConnection = new CxxInspectorPackagerConnection(DevServerHelper.this.getInspectorDeviceUrl(), str, DevServerHelper.this.packageName);
                    cxxInspectorPackagerConnection.connect();
                    devServerHelper.inspectorPackagerConnection = cxxInspectorPackagerConnection;
                    return null;
                }
            }.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
        }
    }

    public final void openPackagerConnection(final String str, final PackagerCommandListener commandListener) {
        kotlin.jvm.internal.m.f(commandListener, "commandListener");
        if (this.packagerClient != null) {
            AbstractC1855a.I("ReactNative", "Packager connection already open, nooping.");
        } else {
            new AsyncTask<Void, Void, Void>() { // from class: com.facebook.react.devsupport.DevServerHelper.openPackagerConnection.1
                /* JADX INFO: Access modifiers changed from: protected */
                @Override // android.os.AsyncTask
                public Void doInBackground(Void... backgroundParams) {
                    kotlin.jvm.internal.m.f(backgroundParams, "backgroundParams");
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    final PackagerCommandListener packagerCommandListener = commandListener;
                    linkedHashMap.put("reload", new NotificationOnlyHandler() { // from class: com.facebook.react.devsupport.DevServerHelper$openPackagerConnection$1$doInBackground$1
                        @Override // com.facebook.react.packagerconnection.NotificationOnlyHandler, com.facebook.react.packagerconnection.RequestHandler
                        public void onNotification(Object obj) {
                            packagerCommandListener.onPackagerReloadCommand();
                        }
                    });
                    final PackagerCommandListener packagerCommandListener2 = commandListener;
                    linkedHashMap.put("devMenu", new NotificationOnlyHandler() { // from class: com.facebook.react.devsupport.DevServerHelper$openPackagerConnection$1$doInBackground$2
                        @Override // com.facebook.react.packagerconnection.NotificationOnlyHandler, com.facebook.react.packagerconnection.RequestHandler
                        public void onNotification(Object obj) {
                            packagerCommandListener2.onPackagerDevMenuCommand();
                        }
                    });
                    Map<String, RequestHandler> mapCustomCommandHandlers = commandListener.customCommandHandlers();
                    if (mapCustomCommandHandlers != null) {
                        linkedHashMap.putAll(mapCustomCommandHandlers);
                    }
                    linkedHashMap.putAll(new FileIoHandler().handlers());
                    final PackagerCommandListener packagerCommandListener3 = commandListener;
                    ReconnectingWebSocket.ConnectionCallback connectionCallback = new ReconnectingWebSocket.ConnectionCallback() { // from class: com.facebook.react.devsupport.DevServerHelper$openPackagerConnection$1$doInBackground$onPackagerConnectedCallback$1
                        @Override // com.facebook.react.packagerconnection.ReconnectingWebSocket.ConnectionCallback
                        public void onConnected() {
                            packagerCommandListener3.onPackagerConnected();
                        }

                        @Override // com.facebook.react.packagerconnection.ReconnectingWebSocket.ConnectionCallback
                        public void onDisconnected() {
                            packagerCommandListener3.onPackagerDisconnected();
                        }
                    };
                    if (str == null) {
                        throw new IllegalStateException("Required value was null.");
                    }
                    DevServerHelper devServerHelper = this;
                    JSPackagerClient jSPackagerClient = new JSPackagerClient(str, this.packagerConnectionSettings, linkedHashMap, connectionCallback);
                    jSPackagerClient.init();
                    devServerHelper.packagerClient = jSPackagerClient;
                    return null;
                }
            }.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
        }
    }

    public final void downloadBundleFromURL(DevBundleDownloadListener callback, File outputFile, String str, BundleDownloader.BundleInfo bundleInfo, B.a requestBuilder) {
        kotlin.jvm.internal.m.f(callback, "callback");
        kotlin.jvm.internal.m.f(outputFile, "outputFile");
        kotlin.jvm.internal.m.f(requestBuilder, "requestBuilder");
        this.bundleDownloader.downloadBundleFromURL(callback, outputFile, str, bundleInfo, requestBuilder);
    }
}
