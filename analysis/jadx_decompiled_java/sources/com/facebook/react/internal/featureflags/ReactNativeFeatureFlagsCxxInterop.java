package com.facebook.react.internal.featureflags;

import com.facebook.soloader.SoLoader;
import r1.InterfaceC1858a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
@InterfaceC1858a
/* loaded from: classes.dex */
public final class ReactNativeFeatureFlagsCxxInterop {
    public static final ReactNativeFeatureFlagsCxxInterop INSTANCE = new ReactNativeFeatureFlagsCxxInterop();

    static {
        SoLoader.t("react_featureflagsjni");
    }

    private ReactNativeFeatureFlagsCxxInterop() {
    }

    @InterfaceC1858a
    public static final native boolean cdpInteractionMetricsEnabled();

    @InterfaceC1858a
    public static final native boolean commonTestFlag();

    @InterfaceC1858a
    public static final native boolean cxxNativeAnimatedEnabled();

    @InterfaceC1858a
    public static final native boolean cxxNativeAnimatedRemoveJsSync();

    @InterfaceC1858a
    public static final native String dangerouslyForceOverride(Object obj);

    @InterfaceC1858a
    public static final native void dangerouslyReset();

    @InterfaceC1858a
    public static final native boolean disableEarlyViewCommandExecution();

    @InterfaceC1858a
    public static final native boolean disableFabricCommitInCXXAnimated();

    @InterfaceC1858a
    public static final native boolean disableMountItemReorderingAndroid();

    @InterfaceC1858a
    public static final native boolean disableOldAndroidAttachmentMetricsWorkarounds();

    @InterfaceC1858a
    public static final native boolean disableTextLayoutManagerCacheAndroid();

    @InterfaceC1858a
    public static final native boolean enableAccessibilityOrder();

    @InterfaceC1858a
    public static final native boolean enableAccumulatedUpdatesInRawPropsAndroid();

    @InterfaceC1858a
    public static final native boolean enableAndroidLinearText();

    @InterfaceC1858a
    public static final native boolean enableAndroidTextMeasurementOptimizations();

    @InterfaceC1858a
    public static final native boolean enableBridgelessArchitecture();

    @InterfaceC1858a
    public static final native boolean enableCppPropsIteratorSetter();

    @InterfaceC1858a
    public static final native boolean enableCustomFocusSearchOnClippedElementsAndroid();

    @InterfaceC1858a
    public static final native boolean enableDestroyShadowTreeRevisionAsync();

    @InterfaceC1858a
    public static final native boolean enableDoubleMeasurementFixAndroid();

    @InterfaceC1858a
    public static final native boolean enableEagerMainQueueModulesOnIOS();

    @InterfaceC1858a
    public static final native boolean enableEagerRootViewAttachment();

    @InterfaceC1858a
    public static final native boolean enableFabricLogs();

    @InterfaceC1858a
    public static final native boolean enableFabricRenderer();

    @InterfaceC1858a
    public static final native boolean enableFontScaleChangesUpdatingLayout();

    @InterfaceC1858a
    public static final native boolean enableIOSTextBaselineOffsetPerLine();

    @InterfaceC1858a
    public static final native boolean enableIOSViewClipToPaddingBox();

    @InterfaceC1858a
    public static final native boolean enableImagePrefetchingAndroid();

    @InterfaceC1858a
    public static final native boolean enableImagePrefetchingOnUiThreadAndroid();

    @InterfaceC1858a
    public static final native boolean enableImmediateUpdateModeForContentOffsetChanges();

    @InterfaceC1858a
    public static final native boolean enableImperativeFocus();

    @InterfaceC1858a
    public static final native boolean enableInteropViewManagerClassLookUpOptimizationIOS();

    @InterfaceC1858a
    public static final native boolean enableIntersectionObserverByDefault();

    @InterfaceC1858a
    public static final native boolean enableKeyEvents();

    @InterfaceC1858a
    public static final native boolean enableLayoutAnimationsOnAndroid();

    @InterfaceC1858a
    public static final native boolean enableLayoutAnimationsOnIOS();

    @InterfaceC1858a
    public static final native boolean enableMainQueueCoordinatorOnIOS();

    @InterfaceC1858a
    public static final native boolean enableModuleArgumentNSNullConversionIOS();

    @InterfaceC1858a
    public static final native boolean enableNativeCSSParsing();

    @InterfaceC1858a
    public static final native boolean enableNetworkEventReporting();

    @InterfaceC1858a
    public static final native boolean enablePreparedTextLayout();

    @InterfaceC1858a
    public static final native boolean enablePropsUpdateReconciliationAndroid();

    @InterfaceC1858a
    public static final native boolean enableResourceTimingAPI();

    @InterfaceC1858a
    public static final native boolean enableSwiftUIBasedFilters();

    @InterfaceC1858a
    public static final native boolean enableViewCulling();

    @InterfaceC1858a
    public static final native boolean enableViewRecycling();

    @InterfaceC1858a
    public static final native boolean enableViewRecyclingForImage();

    @InterfaceC1858a
    public static final native boolean enableViewRecyclingForScrollView();

    @InterfaceC1858a
    public static final native boolean enableViewRecyclingForText();

    @InterfaceC1858a
    public static final native boolean enableViewRecyclingForView();

    @InterfaceC1858a
    public static final native boolean enableVirtualViewClippingWithoutScrollViewClipping();

    @InterfaceC1858a
    public static final native boolean enableVirtualViewContainerStateExperimental();

    @InterfaceC1858a
    public static final native boolean enableVirtualViewDebugFeatures();

    @InterfaceC1858a
    public static final native boolean enableVirtualViewRenderState();

    @InterfaceC1858a
    public static final native boolean enableVirtualViewWindowFocusDetection();

    @InterfaceC1858a
    public static final native boolean enableWebPerformanceAPIsByDefault();

    @InterfaceC1858a
    public static final native boolean fixMappingOfEventPrioritiesBetweenFabricAndReact();

    @InterfaceC1858a
    public static final native boolean fuseboxAssertSingleHostState();

    @InterfaceC1858a
    public static final native boolean fuseboxEnabledRelease();

    @InterfaceC1858a
    public static final native boolean fuseboxNetworkInspectionEnabled();

    @InterfaceC1858a
    public static final native boolean hideOffscreenVirtualViewsOnIOS();

    @InterfaceC1858a
    public static final native void override(Object obj);

    @InterfaceC1858a
    public static final native boolean overrideBySynchronousMountPropsAtMountingAndroid();

    @InterfaceC1858a
    public static final native boolean perfIssuesEnabled();

    @InterfaceC1858a
    public static final native boolean perfMonitorV2Enabled();

    @InterfaceC1858a
    public static final native double preparedTextCacheSize();

    @InterfaceC1858a
    public static final native boolean preventShadowTreeCommitExhaustion();

    @InterfaceC1858a
    public static final native boolean shouldPressibilityUseW3CPointerEventsForHover();

    @InterfaceC1858a
    public static final native boolean shouldTriggerResponderTransferOnScrollAndroid();

    @InterfaceC1858a
    public static final native boolean skipActivityIdentityAssertionOnHostPause();

    @InterfaceC1858a
    public static final native boolean sweepActiveTouchOnChildNativeGesturesAndroid();

    @InterfaceC1858a
    public static final native boolean traceTurboModulePromiseRejectionsOnAndroid();

    @InterfaceC1858a
    public static final native boolean updateRuntimeShadowNodeReferencesOnCommit();

    @InterfaceC1858a
    public static final native boolean useAlwaysAvailableJSErrorHandling();

    @InterfaceC1858a
    public static final native boolean useFabricInterop();

    @InterfaceC1858a
    public static final native boolean useNativeEqualsInNativeReadableArrayAndroid();

    @InterfaceC1858a
    public static final native boolean useNativeTransformHelperAndroid();

    @InterfaceC1858a
    public static final native boolean useNativeViewConfigsInBridgelessMode();

    @InterfaceC1858a
    public static final native boolean useOptimizedEventBatchingOnAndroid();

    @InterfaceC1858a
    public static final native boolean useRawPropsJsiValue();

    @InterfaceC1858a
    public static final native boolean useShadowNodeStateOnClone();

    @InterfaceC1858a
    public static final native boolean useSharedAnimatedBackend();

    @InterfaceC1858a
    public static final native boolean useTraitHiddenOnAndroid();

    @InterfaceC1858a
    public static final native boolean useTurboModuleInterop();

    @InterfaceC1858a
    public static final native boolean useTurboModules();

    @InterfaceC1858a
    public static final native double viewCullingOutsetRatio();

    @InterfaceC1858a
    public static final native double virtualViewHysteresisRatio();

    @InterfaceC1858a
    public static final native double virtualViewPrerenderRatio();
}
