package com.facebook.react.internal.featureflags;

import r1.InterfaceC1858a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
@InterfaceC1858a
/* loaded from: classes.dex */
public interface ReactNativeFeatureFlagsProvider {
    @InterfaceC1858a
    boolean cdpInteractionMetricsEnabled();

    @InterfaceC1858a
    boolean commonTestFlag();

    @InterfaceC1858a
    boolean cxxNativeAnimatedEnabled();

    @InterfaceC1858a
    boolean cxxNativeAnimatedRemoveJsSync();

    @InterfaceC1858a
    boolean disableEarlyViewCommandExecution();

    @InterfaceC1858a
    boolean disableFabricCommitInCXXAnimated();

    @InterfaceC1858a
    boolean disableMountItemReorderingAndroid();

    @InterfaceC1858a
    boolean disableOldAndroidAttachmentMetricsWorkarounds();

    @InterfaceC1858a
    boolean disableTextLayoutManagerCacheAndroid();

    @InterfaceC1858a
    boolean enableAccessibilityOrder();

    @InterfaceC1858a
    boolean enableAccumulatedUpdatesInRawPropsAndroid();

    @InterfaceC1858a
    boolean enableAndroidLinearText();

    @InterfaceC1858a
    boolean enableAndroidTextMeasurementOptimizations();

    @InterfaceC1858a
    boolean enableBridgelessArchitecture();

    @InterfaceC1858a
    boolean enableCppPropsIteratorSetter();

    @InterfaceC1858a
    boolean enableCustomFocusSearchOnClippedElementsAndroid();

    @InterfaceC1858a
    boolean enableDestroyShadowTreeRevisionAsync();

    @InterfaceC1858a
    boolean enableDoubleMeasurementFixAndroid();

    @InterfaceC1858a
    boolean enableEagerMainQueueModulesOnIOS();

    @InterfaceC1858a
    boolean enableEagerRootViewAttachment();

    @InterfaceC1858a
    boolean enableFabricLogs();

    @InterfaceC1858a
    boolean enableFabricRenderer();

    @InterfaceC1858a
    boolean enableFontScaleChangesUpdatingLayout();

    @InterfaceC1858a
    boolean enableIOSTextBaselineOffsetPerLine();

    @InterfaceC1858a
    boolean enableIOSViewClipToPaddingBox();

    @InterfaceC1858a
    boolean enableImagePrefetchingAndroid();

    @InterfaceC1858a
    boolean enableImagePrefetchingOnUiThreadAndroid();

    @InterfaceC1858a
    boolean enableImmediateUpdateModeForContentOffsetChanges();

    @InterfaceC1858a
    boolean enableImperativeFocus();

    @InterfaceC1858a
    boolean enableInteropViewManagerClassLookUpOptimizationIOS();

    @InterfaceC1858a
    boolean enableIntersectionObserverByDefault();

    @InterfaceC1858a
    boolean enableKeyEvents();

    @InterfaceC1858a
    boolean enableLayoutAnimationsOnAndroid();

    @InterfaceC1858a
    boolean enableLayoutAnimationsOnIOS();

    @InterfaceC1858a
    boolean enableMainQueueCoordinatorOnIOS();

    @InterfaceC1858a
    boolean enableModuleArgumentNSNullConversionIOS();

    @InterfaceC1858a
    boolean enableNativeCSSParsing();

    @InterfaceC1858a
    boolean enableNetworkEventReporting();

    @InterfaceC1858a
    boolean enablePreparedTextLayout();

    @InterfaceC1858a
    boolean enablePropsUpdateReconciliationAndroid();

    @InterfaceC1858a
    boolean enableResourceTimingAPI();

    @InterfaceC1858a
    boolean enableSwiftUIBasedFilters();

    @InterfaceC1858a
    boolean enableViewCulling();

    @InterfaceC1858a
    boolean enableViewRecycling();

    @InterfaceC1858a
    boolean enableViewRecyclingForImage();

    @InterfaceC1858a
    boolean enableViewRecyclingForScrollView();

    @InterfaceC1858a
    boolean enableViewRecyclingForText();

    @InterfaceC1858a
    boolean enableViewRecyclingForView();

    @InterfaceC1858a
    boolean enableVirtualViewClippingWithoutScrollViewClipping();

    @InterfaceC1858a
    boolean enableVirtualViewContainerStateExperimental();

    @InterfaceC1858a
    boolean enableVirtualViewDebugFeatures();

    @InterfaceC1858a
    boolean enableVirtualViewRenderState();

    @InterfaceC1858a
    boolean enableVirtualViewWindowFocusDetection();

    @InterfaceC1858a
    boolean enableWebPerformanceAPIsByDefault();

    @InterfaceC1858a
    boolean fixMappingOfEventPrioritiesBetweenFabricAndReact();

    @InterfaceC1858a
    boolean fuseboxAssertSingleHostState();

    @InterfaceC1858a
    boolean fuseboxEnabledRelease();

    @InterfaceC1858a
    boolean fuseboxNetworkInspectionEnabled();

    @InterfaceC1858a
    boolean hideOffscreenVirtualViewsOnIOS();

    @InterfaceC1858a
    boolean overrideBySynchronousMountPropsAtMountingAndroid();

    @InterfaceC1858a
    boolean perfIssuesEnabled();

    @InterfaceC1858a
    boolean perfMonitorV2Enabled();

    @InterfaceC1858a
    double preparedTextCacheSize();

    @InterfaceC1858a
    boolean preventShadowTreeCommitExhaustion();

    @InterfaceC1858a
    boolean shouldPressibilityUseW3CPointerEventsForHover();

    @InterfaceC1858a
    boolean shouldTriggerResponderTransferOnScrollAndroid();

    @InterfaceC1858a
    boolean skipActivityIdentityAssertionOnHostPause();

    @InterfaceC1858a
    boolean sweepActiveTouchOnChildNativeGesturesAndroid();

    @InterfaceC1858a
    boolean traceTurboModulePromiseRejectionsOnAndroid();

    @InterfaceC1858a
    boolean updateRuntimeShadowNodeReferencesOnCommit();

    @InterfaceC1858a
    boolean useAlwaysAvailableJSErrorHandling();

    @InterfaceC1858a
    boolean useFabricInterop();

    @InterfaceC1858a
    boolean useNativeEqualsInNativeReadableArrayAndroid();

    @InterfaceC1858a
    boolean useNativeTransformHelperAndroid();

    @InterfaceC1858a
    boolean useNativeViewConfigsInBridgelessMode();

    @InterfaceC1858a
    boolean useOptimizedEventBatchingOnAndroid();

    @InterfaceC1858a
    boolean useRawPropsJsiValue();

    @InterfaceC1858a
    boolean useShadowNodeStateOnClone();

    @InterfaceC1858a
    boolean useSharedAnimatedBackend();

    @InterfaceC1858a
    boolean useTraitHiddenOnAndroid();

    @InterfaceC1858a
    boolean useTurboModuleInterop();

    @InterfaceC1858a
    boolean useTurboModules();

    @InterfaceC1858a
    double viewCullingOutsetRatio();

    @InterfaceC1858a
    double virtualViewHysteresisRatio();

    @InterfaceC1858a
    double virtualViewPrerenderRatio();
}
