package com.facebook.react.packagerconnection;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import com.facebook.react.modules.systeminfo.AndroidInfoHelpers;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.m;
import r0.AbstractC1855a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class PackagerConnectionSettings {
    private static final String PREFS_DEBUG_SERVER_HOST_KEY = "debug_http_host";
    private final Map<String, String> _additionalOptionsForPackager;
    private Function1 _packagerOptionsUpdater;
    private final Context appContext;
    private String cachedHost;
    private final String packageName;
    private final SharedPreferences preferences;
    private static final Companion Companion = new Companion(null);
    private static final String TAG = PackagerConnectionSettings.class.getSimpleName();

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public PackagerConnectionSettings(Context appContext) {
        m.f(appContext, "appContext");
        this.appContext = appContext;
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(appContext);
        m.e(defaultSharedPreferences, "getDefaultSharedPreferences(...)");
        this.preferences = defaultSharedPreferences;
        String packageName = appContext.getPackageName();
        m.e(packageName, "getPackageName(...)");
        this.packageName = packageName;
        this._additionalOptionsForPackager = new LinkedHashMap();
        this._packagerOptionsUpdater = new Function1() { // from class: com.facebook.react.packagerconnection.b
            @Override // kotlin.jvm.functions.Function1
            public final Object d(Object obj) {
                return PackagerConnectionSettings._packagerOptionsUpdater$lambda$0((Map) obj);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map _packagerOptionsUpdater$lambda$0(Map it) {
        m.f(it, "it");
        return it;
    }

    public final Map<String, String> getAdditionalOptionsForPackager() {
        return this._additionalOptionsForPackager;
    }

    public String getDebugServerHost() {
        String str = this.cachedHost;
        if (str != null) {
            return str;
        }
        String string = this.preferences.getString(PREFS_DEBUG_SERVER_HOST_KEY, null);
        if (string != null && string.length() != 0) {
            return string;
        }
        String serverHost = AndroidInfoHelpers.getServerHost(this.appContext);
        if (m.b(serverHost, AndroidInfoHelpers.DEVICE_LOCALHOST)) {
            AbstractC1855a.I(TAG, "You seem to be running on device. Run '" + AndroidInfoHelpers.getAdbReverseTcpCommand(this.appContext) + "' to forward the debug server's port to the device.");
        }
        this.cachedHost = serverHost;
        return serverHost;
    }

    public final String getPackageName() {
        return this.packageName;
    }

    public void resetDebugServerHost() {
        this.cachedHost = null;
    }

    public final void setAdditionalOptionForPackager(String key, String value) {
        m.f(key, "key");
        m.f(value, "value");
        this._additionalOptionsForPackager.put(key, value);
    }

    public void setDebugServerHost(String host) {
        m.f(host, "host");
        if (host.length() == 0) {
            this.cachedHost = null;
        } else {
            this.cachedHost = host;
        }
    }

    public final void setPackagerOptionsUpdater(Function1 queryMapper) {
        m.f(queryMapper, "queryMapper");
        this._packagerOptionsUpdater = queryMapper;
    }

    public final Map<String, String> updatePackagerOptions(Map<String, String> options) {
        m.f(options, "options");
        return (Map) this._packagerOptionsUpdater.d(options);
    }
}
