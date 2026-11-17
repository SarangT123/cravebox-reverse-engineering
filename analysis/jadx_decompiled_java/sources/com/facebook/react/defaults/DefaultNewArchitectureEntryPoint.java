package com.facebook.react.defaults;

import S4.j;
import S4.o;
import com.facebook.react.common.ReleaseLevel;
import com.facebook.react.common.annotations.VisibleForTesting;
import com.facebook.react.internal.featureflags.ReactNativeFeatureFlags;
import com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsOverrides_RNOSS_Canary_Android;
import com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsOverrides_RNOSS_Experimental_Android;
import com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsOverrides_RNOSS_Stable_Android;
import com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider;
import com.facebook.react.uimanager.events.PointerEventHelper;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.m;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class DefaultNewArchitectureEntryPoint {
    private static boolean privateBridgelessEnabled;
    private static boolean privateConcurrentReactEnabled;
    private static boolean privateFabricEnabled;
    private static boolean privateTurboModulesEnabled;
    public static final DefaultNewArchitectureEntryPoint INSTANCE = new DefaultNewArchitectureEntryPoint();
    private static ReleaseLevel releaseLevel = ReleaseLevel.STABLE;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ReleaseLevel.values().length];
            try {
                iArr[ReleaseLevel.EXPERIMENTAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ReleaseLevel.CANARY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ReleaseLevel.STABLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private DefaultNewArchitectureEntryPoint() {
    }

    public static final boolean getBridgelessEnabled() {
        return privateBridgelessEnabled;
    }

    public static final boolean getConcurrentReactEnabled() {
        return privateConcurrentReactEnabled;
    }

    public static final boolean getFabricEnabled() {
        return privateFabricEnabled;
    }

    public static final boolean getTurboModulesEnabled() {
        return privateTurboModulesEnabled;
    }

    public static final void load() {
        load(true, true, true);
    }

    public static /* synthetic */ void load$default(boolean z6, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            z6 = true;
        }
        load(z6);
    }

    public static final void loadWithFeatureFlags$ReactAndroid_release(ReactNativeFeatureFlagsProvider featureFlags) {
        m.f(featureFlags, "featureFlags");
        ReactNativeFeatureFlags.override(featureFlags);
        privateFabricEnabled = featureFlags.enableFabricRenderer();
        privateTurboModulesEnabled = featureFlags.useTurboModules();
        privateConcurrentReactEnabled = featureFlags.enableFabricRenderer();
        boolean zEnableBridgelessArchitecture = featureFlags.enableBridgelessArchitecture();
        privateBridgelessEnabled = zEnableBridgelessArchitecture;
        j jVarIsConfigurationValid = INSTANCE.isConfigurationValid(privateTurboModulesEnabled, privateFabricEnabled, zEnableBridgelessArchitecture);
        boolean zBooleanValue = ((Boolean) jVarIsConfigurationValid.a()).booleanValue();
        String str = (String) jVarIsConfigurationValid.b();
        if (!zBooleanValue) {
            throw new IllegalStateException(str.toString());
        }
        DefaultSoLoader.maybeLoadSoLibrary();
    }

    public final ReleaseLevel getReleaseLevel() {
        return releaseLevel;
    }

    @VisibleForTesting
    public final j isConfigurationValid(boolean z6, boolean z7, boolean z8) {
        if (z6 && z7 && z8) {
            return o.a(Boolean.TRUE, PointerEventHelper.POINTER_TYPE_UNKNOWN);
        }
        return o.a(Boolean.FALSE, "You cannot load React Native with the New Architecture disabled. Please use DefaultNewArchitectureEntryPoint.load() instead of DefaultNewArchitectureEntryPoint.load(turboModulesEnabled=" + z6 + ", fabricEnabled=" + z7 + ", bridgelessEnabled=" + z8 + ")");
    }

    public final void setReleaseLevel(ReleaseLevel releaseLevel2) {
        m.f(releaseLevel2, "<set-?>");
        releaseLevel = releaseLevel2;
    }

    public static final void load(boolean z6) {
        load(z6, true, true);
    }

    public static /* synthetic */ void load$default(boolean z6, boolean z7, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            z6 = true;
        }
        if ((i6 & 2) != 0) {
            z7 = true;
        }
        load(z6, z7);
    }

    public static final void load(boolean z6, boolean z7) {
        load(z6, z7, true);
    }

    public static /* synthetic */ void load$default(boolean z6, boolean z7, boolean z8, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            z6 = true;
        }
        if ((i6 & 2) != 0) {
            z7 = true;
        }
        if ((i6 & 4) != 0) {
            z8 = true;
        }
        load(z6, z7, z8);
    }

    public static final void load(boolean z6, boolean z7, boolean z8) {
        j jVarIsConfigurationValid = INSTANCE.isConfigurationValid(z6, z7, z8);
        boolean zBooleanValue = ((Boolean) jVarIsConfigurationValid.a()).booleanValue();
        String str = (String) jVarIsConfigurationValid.b();
        if (zBooleanValue) {
            int i6 = WhenMappings.$EnumSwitchMapping$0[releaseLevel.ordinal()];
            if (i6 == 1) {
                ReactNativeFeatureFlags.override(new ReactNativeFeatureFlagsOverrides_RNOSS_Experimental_Android());
            } else if (i6 == 2) {
                ReactNativeFeatureFlags.override(new ReactNativeFeatureFlagsOverrides_RNOSS_Canary_Android());
            } else if (i6 == 3) {
                ReactNativeFeatureFlags.override(new ReactNativeFeatureFlagsOverrides_RNOSS_Stable_Android());
            } else {
                throw new NoWhenBranchMatchedException();
            }
            privateFabricEnabled = z7;
            privateTurboModulesEnabled = z6;
            privateConcurrentReactEnabled = z7;
            privateBridgelessEnabled = z8;
            DefaultSoLoader.maybeLoadSoLibrary();
            return;
        }
        throw new IllegalStateException(str.toString());
    }

    public static /* synthetic */ void getBridgelessEnabled$annotations() {
    }

    public static /* synthetic */ void getConcurrentReactEnabled$annotations() {
    }

    public static /* synthetic */ void getFabricEnabled$annotations() {
    }

    public static /* synthetic */ void getTurboModulesEnabled$annotations() {
    }
}
