package com.facebook.react.bridge;

import android.content.Context;
import android.content.res.AssetManager;
import com.facebook.react.common.DebugServerException;
import com.facebook.react.uimanager.events.PointerEventHelper;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class JSBundleLoader {
    public static final Companion Companion = new Companion(null);

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final JSBundleLoader createAssetLoader(final Context context, final String assetUrl, final boolean z6) {
            kotlin.jvm.internal.m.f(context, "context");
            kotlin.jvm.internal.m.f(assetUrl, "assetUrl");
            return new JSBundleLoader() { // from class: com.facebook.react.bridge.JSBundleLoader$Companion$createAssetLoader$1
                @Override // com.facebook.react.bridge.JSBundleLoader
                public String loadScript(JSBundleLoaderDelegate delegate) {
                    kotlin.jvm.internal.m.f(delegate, "delegate");
                    AssetManager assets = context.getAssets();
                    kotlin.jvm.internal.m.e(assets, "getAssets(...)");
                    delegate.loadScriptFromAssets(assets, assetUrl, z6);
                    return assetUrl;
                }
            };
        }

        public final JSBundleLoader createCachedBundleFromNetworkLoader(final String sourceURL, final String cachedFileLocation) {
            kotlin.jvm.internal.m.f(sourceURL, "sourceURL");
            kotlin.jvm.internal.m.f(cachedFileLocation, "cachedFileLocation");
            return new JSBundleLoader() { // from class: com.facebook.react.bridge.JSBundleLoader$Companion$createCachedBundleFromNetworkLoader$1
                @Override // com.facebook.react.bridge.JSBundleLoader
                public String loadScript(JSBundleLoaderDelegate delegate) {
                    kotlin.jvm.internal.m.f(delegate, "delegate");
                    try {
                        delegate.loadScriptFromFile(cachedFileLocation, sourceURL, false);
                        return sourceURL;
                    } catch (Exception e6) {
                        DebugServerException.Companion companion = DebugServerException.Companion;
                        String str = sourceURL;
                        String message = e6.getMessage();
                        if (message == null) {
                            message = PointerEventHelper.POINTER_TYPE_UNKNOWN;
                        }
                        throw companion.makeGeneric(str, message, e6);
                    }
                }
            };
        }

        public final JSBundleLoader createCachedSplitBundleFromNetworkLoader(final String sourceURL, final String cachedFileLocation) {
            kotlin.jvm.internal.m.f(sourceURL, "sourceURL");
            kotlin.jvm.internal.m.f(cachedFileLocation, "cachedFileLocation");
            return new JSBundleLoader() { // from class: com.facebook.react.bridge.JSBundleLoader$Companion$createCachedSplitBundleFromNetworkLoader$1
                @Override // com.facebook.react.bridge.JSBundleLoader
                public String loadScript(JSBundleLoaderDelegate delegate) {
                    kotlin.jvm.internal.m.f(delegate, "delegate");
                    try {
                        delegate.loadSplitBundleFromFile(cachedFileLocation, sourceURL);
                        return sourceURL;
                    } catch (Exception e6) {
                        DebugServerException.Companion companion = DebugServerException.Companion;
                        String str = sourceURL;
                        String message = e6.getMessage();
                        if (message == null) {
                            message = PointerEventHelper.POINTER_TYPE_UNKNOWN;
                        }
                        throw companion.makeGeneric(str, message, e6);
                    }
                }
            };
        }

        public final JSBundleLoader createFileLoader(String fileName) {
            kotlin.jvm.internal.m.f(fileName, "fileName");
            return createFileLoader(fileName, fileName, false);
        }

        private Companion() {
        }

        public final JSBundleLoader createFileLoader(final String fileName, final String assetUrl, final boolean z6) {
            kotlin.jvm.internal.m.f(fileName, "fileName");
            kotlin.jvm.internal.m.f(assetUrl, "assetUrl");
            return new JSBundleLoader() { // from class: com.facebook.react.bridge.JSBundleLoader$Companion$createFileLoader$1
                @Override // com.facebook.react.bridge.JSBundleLoader
                public String loadScript(JSBundleLoaderDelegate delegate) {
                    kotlin.jvm.internal.m.f(delegate, "delegate");
                    delegate.loadScriptFromFile(fileName, assetUrl, z6);
                    return fileName;
                }
            };
        }
    }

    public static final JSBundleLoader createAssetLoader(Context context, String str, boolean z6) {
        return Companion.createAssetLoader(context, str, z6);
    }

    public static final JSBundleLoader createCachedBundleFromNetworkLoader(String str, String str2) {
        return Companion.createCachedBundleFromNetworkLoader(str, str2);
    }

    public static final JSBundleLoader createCachedSplitBundleFromNetworkLoader(String str, String str2) {
        return Companion.createCachedSplitBundleFromNetworkLoader(str, str2);
    }

    public static final JSBundleLoader createFileLoader(String str) {
        return Companion.createFileLoader(str);
    }

    public abstract String loadScript(JSBundleLoaderDelegate jSBundleLoaderDelegate);

    public static final JSBundleLoader createFileLoader(String str, String str2, boolean z6) {
        return Companion.createFileLoader(str, str2, z6);
    }
}
