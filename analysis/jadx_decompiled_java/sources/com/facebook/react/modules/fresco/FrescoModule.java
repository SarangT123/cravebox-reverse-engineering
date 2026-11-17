package com.facebook.react.modules.fresco;

import F0.b;
import F0.d;
import H5.n;
import H5.w;
import H5.z;
import Z0.C0455t;
import Z0.C0456u;
import Z0.EnumC0450n;
import android.content.Context;
import com.facebook.imagepipeline.backends.okhttp3.a;
import com.facebook.react.bridge.LifecycleEventListener;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.module.annotations.ReactModule;
import com.facebook.react.modules.common.ModuleDataCleaner;
import com.facebook.react.modules.network.CookieJarContainer;
import com.facebook.react.modules.network.ForwardingCookieHandler;
import com.facebook.react.modules.network.OkHttpClientProvider;
import com.facebook.react.turbomodule.core.interfaces.TurboModule;
import com.microsoft.codepush.react.BuildConfig;
import java.util.HashSet;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.m;
import r0.AbstractC1855a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
@ReactModule(name = FrescoModule.NAME, needsEagerInit = BuildConfig.IS_NEW_ARCHITECTURE_ENABLED)
/* loaded from: classes.dex */
public class FrescoModule extends ReactContextBaseJavaModule implements ModuleDataCleaner.Cleanable, LifecycleEventListener, TurboModule {
    public static final Companion Companion = new Companion(null);
    public static final String NAME = "FrescoModule";
    private static boolean hasBeenInitialized;
    private final boolean clearOnDestroy;
    private C0456u config;
    private C0455t pipeline;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final C0456u getDefaultConfig(ReactContext reactContext) {
            return getDefaultConfigBuilder(reactContext).a();
        }

        public final C0456u.a getDefaultConfigBuilder(ReactContext context) {
            m.f(context, "context");
            HashSet hashSet = new HashSet();
            hashSet.add(new SystraceRequestListener());
            z zVarCreateClient = OkHttpClientProvider.createClient();
            n nVarC = zVarCreateClient.c();
            m.d(nVarC, "null cannot be cast to non-null type com.facebook.react.modules.network.CookieJarContainer");
            ((CookieJarContainer) nVarC).setCookieJar(new w(new ForwardingCookieHandler()));
            Context applicationContext = context.getApplicationContext();
            m.e(applicationContext, "getApplicationContext(...)");
            C0456u.a aVarT = a.a(applicationContext, zVarCreateClient).S(new ReactOkHttpNetworkFetcher(zVarCreateClient)).R(EnumC0450n.f5778n).T(hashSet);
            aVarT.b().d(true);
            return aVarT;
        }

        public final boolean hasBeenInitialized() {
            return FrescoModule.hasBeenInitialized;
        }

        private Companion() {
        }
    }

    public FrescoModule(ReactApplicationContext reactApplicationContext) {
        this(reactApplicationContext, false, null, 6, null);
    }

    public static final C0456u.a getDefaultConfigBuilder(ReactContext reactContext) {
        return Companion.getDefaultConfigBuilder(reactContext);
    }

    private final C0455t getImagePipeline() {
        if (this.pipeline == null) {
            this.pipeline = d.a();
        }
        return this.pipeline;
    }

    public static final boolean hasBeenInitialized() {
        return Companion.hasBeenInitialized();
    }

    @Override // com.facebook.react.modules.common.ModuleDataCleaner.Cleanable
    public void clearSensitiveData() {
        C0455t imagePipeline = getImagePipeline();
        if (imagePipeline != null) {
            imagePipeline.c();
        }
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return NAME;
    }

    @Override // com.facebook.react.bridge.BaseJavaModule, com.facebook.react.bridge.NativeModule, com.facebook.react.turbomodule.core.interfaces.TurboModule
    public void initialize() {
        super.initialize();
        ReactApplicationContext reactApplicationContext = getReactApplicationContext();
        m.e(reactApplicationContext, "getReactApplicationContext(...)");
        reactApplicationContext.addLifecycleEventListener(this);
        Companion companion = Companion;
        if (!companion.hasBeenInitialized()) {
            C0456u defaultConfig = this.config;
            if (defaultConfig == null) {
                defaultConfig = companion.getDefaultConfig(reactApplicationContext);
            }
            b.a aVarE = b.e();
            m.e(aVarE, "newBuilder(...)");
            d.c(reactApplicationContext.getApplicationContext(), defaultConfig, aVarE.e());
            hasBeenInitialized = true;
        } else if (this.config != null) {
            AbstractC1855a.I("ReactNative", "Fresco has already been initialized with a different config. The new Fresco configuration will be ignored!");
        }
        this.config = null;
    }

    @Override // com.facebook.react.bridge.BaseJavaModule, com.facebook.react.bridge.NativeModule
    public void invalidate() {
        getReactApplicationContext().removeLifecycleEventListener(this);
        super.invalidate();
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostDestroy() {
        C0455t imagePipeline;
        if (Companion.hasBeenInitialized() && this.clearOnDestroy && (imagePipeline = getImagePipeline()) != null) {
            imagePipeline.e();
        }
    }

    public FrescoModule(ReactApplicationContext reactApplicationContext, C0455t c0455t) {
        this(reactApplicationContext, c0455t, false, false, 12, null);
    }

    public FrescoModule(ReactApplicationContext reactApplicationContext, C0455t c0455t, boolean z6) {
        this(reactApplicationContext, c0455t, z6, false, 8, null);
    }

    public FrescoModule(ReactApplicationContext reactApplicationContext, boolean z6) {
        this(reactApplicationContext, z6, null, 4, null);
    }

    public /* synthetic */ FrescoModule(ReactApplicationContext reactApplicationContext, boolean z6, C0456u c0456u, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this(reactApplicationContext, (i6 & 2) != 0 ? true : z6, (i6 & 4) != 0 ? null : c0456u);
    }

    public FrescoModule(ReactApplicationContext reactApplicationContext, boolean z6, C0456u c0456u) {
        super(reactApplicationContext);
        this.clearOnDestroy = z6;
        this.config = c0456u;
    }

    public /* synthetic */ FrescoModule(ReactApplicationContext reactApplicationContext, C0455t c0455t, boolean z6, boolean z7, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this(reactApplicationContext, c0455t, (i6 & 4) != 0 ? true : z6, (i6 & 8) != 0 ? false : z7);
    }

    public FrescoModule(ReactApplicationContext reactApplicationContext, C0455t c0455t, boolean z6, boolean z7) {
        this(reactApplicationContext, z6, null, 4, null);
        this.pipeline = c0455t;
        if (z7) {
            hasBeenInitialized = true;
        }
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostPause() {
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostResume() {
    }
}
